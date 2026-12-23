
package com.consentwise.app.repository;

import android.content.Context;
import android.os.Build;

import com.consentwise.app.database.AppDatabase;
import com.consentwise.app.database.ApplicationEntity;
import com.consentwise.app.database.AssessmentEntity;
import com.consentwise.app.database.ConsentWiseDao;
import com.consentwise.app.database.EvidenceEntity;
import com.consentwise.app.database.PermissionEntity;
import com.consentwise.app.database.ScanEntity;
import com.consentwise.app.database.VisibilityCheckEntity;
import com.consentwise.app.integration.PrivacyIntelligenceEngine;
import com.consentwise.app.integration.ScannerEngine;
import com.consentwise.app.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class LiveScanRepository implements ScanRepository {

    private final ScannerEngine scanner;
    private final PrivacyIntelligenceEngine intelligence;
    private final ConsentWiseDao dao;

    public LiveScanRepository(
            Context context,
            ScannerEngine scanner,
            PrivacyIntelligenceEngine intelligence) {

        this.scanner = scanner;
        this.intelligence = intelligence;
        this.dao = AppDatabase.getInstance(context).consentWiseDao();
    }

    @Override
    public ScanResult runDemoOrLiveScan(boolean useAlternateSnapshot) {

        String scanId = UUID.randomUUID().toString();

        // MEMBER 1: Collect installed apps, permissions and observations.
        List<AppInfo> apps = scanner.scanInstalledApps();
        List<PermissionInfo> permissions = scanner.scanPermissions(apps);
        List<VisibilityObservation> observations =
                scanner.verifyVisibility(scanId, null, apps);

        // MEMBER 2: Collect evidence, build graph and assess exposure.
        List<ManifestEvidence> evidence =
                intelligence.loadManifestEvidence(apps);

        GraphResult graph = intelligence.buildGraph(observations);

        List<AssessmentResult> assessments =
                intelligence.assessExposure(
                        apps, observations, evidence, graph);

        int resolved = 0;
        int eligible = observations.size();

        for (VisibilityObservation observation : observations) {
            if (observation.getStatus() == VisibilityStatus.VISIBLE
                    || observation.getStatus() == VisibilityStatus.NOT_VISIBLE) {
                resolved++;
            }
        }

        String status = eligible > 0 && resolved == eligible
                ? "COMPLETE"
                : "PARTIAL";

        ScanRecord record = new ScanRecord(
                scanId,
                System.currentTimeMillis(),
                Build.VERSION.SDK_INT,
                "INSTALLED_APPS",
                "none",
                status,
                resolved,
                eligible,
                false
        );

        ScanResult result = new ScanResult(
                record, apps, permissions, observations,
                evidence, graph, assessments
        );

        persistScan(result);
        return result;
    }

    @Override
    public void persistScan(ScanResult result) {

        ScanRecord record = result.getScanRecord();
        String scanId = record.getId();

        List<ApplicationEntity> appRows = new ArrayList<>();
        for (AppInfo app : result.getApps()) {
            appRows.add(new ApplicationEntity(
                    scanId, app.getPackageName(), app.getLabel(),
                    app.getVersionCode(), app.getCategory(),
                    app.getLastUpdateTime()
            ));
        }

        List<PermissionEntity> permissionRows = new ArrayList<>();
        for (PermissionInfo p : result.getPermissions()) {
            permissionRows.add(new PermissionEntity(
                    scanId, p.getPackageName(), p.getName(),
                    p.isRequested(), p.getGrantStatus(),
                    p.getNecessityLabel()
            ));
        }

        List<VisibilityCheckEntity> visibilityRows = new ArrayList<>();
        for (VisibilityObservation v : result.getObservations()) {
            visibilityRows.add(new VisibilityCheckEntity(
                    scanId, v.getSourcePackage(), v.getTargetPackage(),
                    v.getStatus().name(), v.getMethod(), v.getReason()
            ));
        }

        List<EvidenceEntity> evidenceRows = new ArrayList<>();
        for (ManifestEvidence e : result.getEvidenceList()) {
            evidenceRows.add(new EvidenceEntity(
                    e.getEvidenceId(), scanId, e.getSourcePackage(),
                    e.getTargetPackage(), e.getVersionCode(),
                    e.getMechanism(), e.getTargetCapability(),
                    e.getEvidenceSource(), e.getHash()
            ));
        }

        List<AssessmentEntity> assessmentRows = new ArrayList<>();
        for (AssessmentResult a : result.getAssessments()) {
            assessmentRows.add(new AssessmentEntity(
                    scanId, a.getSourcePackage(), a.getScore(),
                    a.getCoveragePercent(), a.getResolvedCount(),
                    a.getEligibleCount(), a.getSensitivityWeight(),
                    a.getEvidenceSummary(), a.getCaveats(),
                    a.getRulesVersion()
            ));
        }

        ScanEntity scanRow = new ScanEntity(
                scanId, record.getTimestamp(), record.getAndroidApi(),
                record.getScope(), record.getComparedVersion(),
                record.getCompletionStatus(), record.getResolvedPairs(),
                record.getEligiblePairs(), false
        );

        dao.insertFullScan(
                scanRow, appRows, permissionRows,
                visibilityRows, evidenceRows, assessmentRows
        );
    }

    @Override
    public List<ScanResult> getSavedScans() {
        List<ScanResult> results = new ArrayList<>();

        for (ScanEntity scan : dao.getAllScans()) {
            String scanId = scan.scanId;

            List<AppInfo> apps = new ArrayList<>();
            for (ApplicationEntity a : dao.getApplicationsForScan(scanId)) {
                apps.add(new AppInfo(
                        a.packageName, a.label, a.versionCode,
                        a.category, a.lastUpdateTime
                ));
            }

            List<PermissionInfo> permissions = new ArrayList<>();
            for (PermissionEntity p : dao.getPermissionsForScan(scanId)) {
                permissions.add(new PermissionInfo(
                        p.packageName, p.permissionName,
                        p.requested, p.grantStatus, p.necessityLabel
                ));
            }

            List<VisibilityObservation> observations = new ArrayList<>();
            java.util.Map<String, java.util.Set<String>> outgoing =
                    new java.util.HashMap<>();
            java.util.Map<String, java.util.Set<String>> incoming =
                    new java.util.HashMap<>();
            java.util.Map<String, VisibilityStatus> statuses =
                    new java.util.HashMap<>();

            for (VisibilityCheckEntity v :
                    dao.getVisibilityChecksForScan(scanId)) {

                VisibilityStatus visibilityStatus;
                try {
                    visibilityStatus = VisibilityStatus.valueOf(v.status);
                } catch (Exception e) {
                    visibilityStatus = VisibilityStatus.UNKNOWN;
                }

                observations.add(new VisibilityObservation(
                        scanId, v.sourcePackage, v.targetPackage,
                        visibilityStatus, v.method, v.reason
                ));

                String key = GraphResult.pairKey(
                        v.sourcePackage, v.targetPackage
                );
                statuses.put(key, visibilityStatus);

                if (visibilityStatus == VisibilityStatus.VISIBLE) {
                    outgoing.computeIfAbsent(v.sourcePackage,
                            k -> new java.util.HashSet<>()).add(v.targetPackage);

                    incoming.computeIfAbsent(v.targetPackage,
                            k -> new java.util.HashSet<>()).add(v.sourcePackage);
                }
            }

            GraphResult graph = new GraphResult(outgoing, incoming, statuses);

            List<ManifestEvidence> evidence = new ArrayList<>();
            for (EvidenceEntity e : dao.getEvidenceForScan(scanId)) {
                evidence.add(new ManifestEvidence(
                        e.evidenceId, e.sourcePackage, e.targetPackage,
                        e.versionCode, e.mechanism, e.targetCapability,
                        e.evidenceSource, e.hash
                ));
            }

            List<AssessmentResult> assessments = new ArrayList<>();
            for (AssessmentEntity a : dao.getAssessmentsForScan(scanId)) {
                assessments.add(new AssessmentResult(
                        a.sourcePackage, a.score, a.coveragePercent,
                        a.resolvedCount, a.eligibleCount,
                        a.sensitivityWeight, a.evidenceSummary,
                        a.caveats, a.rulesVersion
                ));
            }

            ScanRecord record = new ScanRecord(
                    scan.scanId, scan.timestamp, scan.androidApi,
                    scan.scope, scan.comparedVersion,
                    scan.completionStatus, scan.resolvedPairs,
                    scan.eligiblePairs, scan.syntheticDemo
            );

            results.add(new ScanResult(
                    record, apps, permissions, observations,
                    evidence, graph, assessments
            ));
        }

        return results;
    }
}
