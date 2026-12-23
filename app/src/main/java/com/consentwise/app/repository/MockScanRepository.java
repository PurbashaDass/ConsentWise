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
import com.consentwise.app.model.AppInfo;
import com.consentwise.app.model.AssessmentResult;
import com.consentwise.app.model.GraphResult;
import com.consentwise.app.model.ManifestEvidence;
import com.consentwise.app.model.PermissionInfo;
import com.consentwise.app.model.ScanRecord;
import com.consentwise.app.model.ScanResult;
import com.consentwise.app.model.VisibilityObservation;
import com.consentwise.app.model.VisibilityStatus;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Synthetic mock repository used until Member 1 (ScannerEngine) and
 * Member 2 (PrivacyIntelligenceEngine) are connected.
 *
 * IMPORTANT: All apps, permissions, and visibility relationships here are
 * fabricated fictional fixtures for UI/Room testing ONLY. They are NOT real
 * device scan results or verified relationships.
 */
public class MockScanRepository implements ScanRepository, AppRepository {

    private final ConsentWiseDao dao;
    private final List<ScanResult> inMemoryScans = new ArrayList<>();
    private String lastScanId = "none";

    public MockScanRepository(Context context) {
        this.dao = AppDatabase.getInstance(context).consentWiseDao();
    }

    @Override
    public ScanResult runDemoOrLiveScan(boolean useAlternateSnapshot) {
        // Every run gets a distinct ID so Room history is not overwritten.
        String scanId = "demo-" + UUID.randomUUID();
        if ("none".equals(lastScanId)) {
            List<ScanEntity> savedScans = dao.getAllScans();

            if (!savedScans.isEmpty()) {
                lastScanId = savedScans.get(0).scanId;
            }
        }
        long now = System.currentTimeMillis();
        int api = Build.VERSION.SDK_INT;

        List<AppInfo> apps = Arrays.asList(
                new AppInfo("com.example.cw.bank", "Demo Bank", useAlternateSnapshot ? 202 : 201, "Finance", now - 86400000L),
                new AppInfo("com.example.cw.health", "Demo Health", 110, "Health", now - 172800000L),
                new AppInfo("com.example.cw.chat", "Demo Chat", 305, "Social / Communication", now - 43200000L),
                new AppInfo("com.example.cw.social", "Demo Social", 412, "Social / Communication", now - 64800000L),
                new AppInfo("com.example.cw.shop", "Demo Shop", 150, "Entertainment / Shopping", now - 259200000L),
                new AppInfo("com.example.cw.utils", "Demo Calc", 104, "Utilities", now - 604800000L)
        );

        List<PermissionInfo> permissions = Arrays.asList(
                new PermissionInfo("com.example.cw.bank", "android.permission.CAMERA", true, "GRANTED", "REVIEW"),
                new PermissionInfo("com.example.cw.bank", "android.permission.INTERNET", true, "GRANTED", "EXPECTED"),
                new PermissionInfo("com.example.cw.health", "android.permission.ACTIVITY_RECOGNITION", true, "GRANTED", "EXPECTED"),
                new PermissionInfo("com.example.cw.health", "android.permission.ACCESS_FINE_LOCATION", true, "DENIED", "REVIEW"),
                new PermissionInfo("com.example.cw.chat", "android.permission.READ_CONTACTS", true, "GRANTED", "EXPECTED"),
                new PermissionInfo("com.example.cw.chat", "android.permission.RECORD_AUDIO", true, "GRANTED", "EXPECTED"),
                new PermissionInfo("com.example.cw.social", "android.permission.ACCESS_COARSE_LOCATION", true, "GRANTED", "REVIEW"),
                new PermissionInfo("com.example.cw.social", "android.permission.POST_NOTIFICATIONS", true, "DENIED", "EXPECTED"),
                new PermissionInfo("com.example.cw.shop", "android.permission.CAMERA", true, "DENIED", "REVIEW"),
                new PermissionInfo("com.example.cw.utils", "android.permission.RECORD_AUDIO", true, "DENIED", "POTENTIALLY_UNNECESSARY")
        );

        // Synthetic pairs covering VISIBLE, NOT_VISIBLE, UNKNOWN, and NOT_CHECKED
        List<VisibilityObservation> observations = new ArrayList<>();
        // Snapshot 1 vs Snapshot 2 diffs let Change History demonstrate all 3 transitions
        observations.add(new VisibilityObservation(scanId, "com.example.cw.social", "com.example.cw.bank",
                VisibilityStatus.VISIBLE, "SYNTHETIC_FIXTURE", "Mock package query fixture"));
        observations.add(new VisibilityObservation(scanId, "com.example.cw.social", "com.example.cw.health",
                useAlternateSnapshot ? VisibilityStatus.VISIBLE : VisibilityStatus.NOT_VISIBLE,
                "SYNTHETIC_FIXTURE", "Mock transition: NOT_VISIBLE -> VISIBLE"));
        observations.add(new VisibilityObservation(scanId, "com.example.cw.social", "com.example.cw.chat",
                VisibilityStatus.VISIBLE, "SYNTHETIC_FIXTURE", "Mock intent query fixture"));
        observations.add(new VisibilityObservation(scanId, "com.example.cw.chat", "com.example.cw.health",
                useAlternateSnapshot ? VisibilityStatus.NOT_VISIBLE : VisibilityStatus.VISIBLE,
                "SYNTHETIC_FIXTURE", "Mock transition: VISIBLE -> NOT_VISIBLE"));
        observations.add(new VisibilityObservation(scanId, "com.example.cw.chat", "com.example.cw.shop",
                VisibilityStatus.NOT_VISIBLE, "SYNTHETIC_FIXTURE", "Mock negative observation"));
        observations.add(new VisibilityObservation(scanId, "com.example.cw.shop", "com.example.cw.bank",
                useAlternateSnapshot ? VisibilityStatus.VISIBLE : VisibilityStatus.UNKNOWN,
                "SYNTHETIC_FIXTURE", "Mock transition: UNKNOWN -> VISIBLE (newly resolved)"));
        observations.add(new VisibilityObservation(scanId, "com.example.cw.shop", "com.example.cw.utils",
                VisibilityStatus.NOT_CHECKED, "SYNTHETIC_FIXTURE", "Mock cancelled/skipped pair"));
        observations.add(new VisibilityObservation(scanId, "com.example.cw.bank", "com.example.cw.utils",
                VisibilityStatus.VISIBLE, "SYNTHETIC_FIXTURE", "Mock utility lookup"));
        observations.add(new VisibilityObservation(scanId, "com.example.cw.health", "com.example.cw.utils",
                VisibilityStatus.UNKNOWN, "SYNTHETIC_FIXTURE", "Mock NameNotFoundException simulation"));

        List<ManifestEvidence> evidence = Arrays.asList(
                new ManifestEvidence("ev-1-" + scanId, "com.example.cw.social", "com.example.cw.bank",
                        412, "Package query", "com.example.cw.bank", "synthetic-manifest.xml", "mock-sha256-001"),
                new ManifestEvidence("ev-2-" + scanId, "com.example.cw.social", "com.example.cw.chat",
                        412, "Intent query", "android.intent.action.SEND", "synthetic-manifest.xml", "mock-sha256-002"),
                new ManifestEvidence("ev-3-" + scanId, "com.example.cw.bank", "com.example.cw.utils",
                        useAlternateSnapshot ? 202 : 201, "Provider query", "com.example.cw.utils.provider", "synthetic-manifest.xml", "mock-sha256-003")
        );

        Map<String, Set<String>> outgoing = new HashMap<>();
        Map<String, Set<String>> incoming = new HashMap<>();
        Map<String, VisibilityStatus> statusMap = new HashMap<>();
        int resolved = 0;
        for (VisibilityObservation obs : observations) {
            statusMap.put(GraphResult.pairKey(obs.getSourcePackage(), obs.getTargetPackage()), obs.getStatus());
            if (obs.getStatus() == VisibilityStatus.VISIBLE || obs.getStatus() == VisibilityStatus.NOT_VISIBLE) {
                resolved++;
            }
            if (obs.getStatus() == VisibilityStatus.VISIBLE) {
                outgoing.computeIfAbsent(obs.getSourcePackage(), k -> new HashSet<>()).add(obs.getTargetPackage());
                incoming.computeIfAbsent(obs.getTargetPackage(), k -> new HashSet<>()).add(obs.getSourcePackage());
            }
        }
        GraphResult graph = new GraphResult(outgoing, incoming, statusMap);

        Map<String, Integer> weights = new HashMap<>();
        weights.put("com.example.cw.bank", 4);
        weights.put("com.example.cw.health", 5);
        weights.put("com.example.cw.chat", 3);
        weights.put("com.example.cw.social", 3);
        weights.put("com.example.cw.shop", 2);
        weights.put("com.example.cw.utils", 1);

        List<AssessmentResult> assessments = new ArrayList<>();
        for (AppInfo app : apps) {
            String pkg = app.getPackageName();
            int resolvedWeight = 0;
            int visibleWeight = 0;
            int appResolved = 0;
            int appEligible = 0;
            for (VisibilityObservation obs : observations) {
                if (!obs.getSourcePackage().equals(pkg)) continue;
                appEligible++;
                Integer w = weights.get(obs.getTargetPackage());
                if (obs.getStatus() == VisibilityStatus.VISIBLE || obs.getStatus() == VisibilityStatus.NOT_VISIBLE) {
                    appResolved++;
                    if (w != null) {
                        resolvedWeight += w;
                        if (obs.getStatus() == VisibilityStatus.VISIBLE) {
                            visibleWeight += w;
                        }
                    }
                }
            }
            Double score = resolvedWeight > 0 ? (visibleWeight * 100.0) / resolvedWeight : null;
            double coverage = appEligible > 0 ? (appResolved * 100.0) / appEligible : 0.0;
            int selfWeight = weights.getOrDefault(pkg, 0);
            assessments.add(new AssessmentResult(
                    pkg,
                    score,
                    coverage,
                    appResolved,
                    appEligible,
                    selfWeight,
                    "Synthetic fixture only; awaiting Member 2 manifest correlation.",
                    "Mock data only: not verified visibility, not proof of data access or transmission.",
                    "demo-rules-v1"
            ));
        }

        ScanRecord record = new ScanRecord(
                scanId,
                now,
                api,
                "SYNTHETIC_FIXTURE_6_APPS",
                lastScanId,
                "PARTIAL",
                resolved,
                observations.size(),
                true
        );

        ScanResult result = new ScanResult(record, apps, permissions, observations, evidence, graph, assessments);
        persistScan(result);
        inMemoryScans.add(0, result);
        lastScanId = scanId;
        return result;
    }


    @Override
    public List<ScanResult> getSavedScans() {
        List<ScanResult> results = new ArrayList<>();

        for (ScanEntity scan : dao.getAllScans()) {
            String scanId = scan.scanId;

            List<AppInfo> apps = new ArrayList<>();
            for (ApplicationEntity a : dao.getApplicationsForScan(scanId)) {
                apps.add(new AppInfo(
                        a.packageName,
                        a.label,
                        a.versionCode,
                        a.category,
                        a.lastUpdateTime
                ));
            }

            List<PermissionInfo> permissions = new ArrayList<>();
            for (PermissionEntity p : dao.getPermissionsForScan(scanId)) {
                permissions.add(new PermissionInfo(
                        p.packageName,
                        p.permissionName,
                        p.requested,
                        p.grantStatus,
                        p.necessityLabel
                ));
            }

            List<VisibilityObservation> observations = new ArrayList<>();
            Map<String, Set<String>> outgoing = new HashMap<>();
            Map<String, Set<String>> incoming = new HashMap<>();
            Map<String, VisibilityStatus> statuses = new HashMap<>();

            for (VisibilityCheckEntity v :
                    dao.getVisibilityChecksForScan(scanId)) {

                VisibilityStatus visibilityStatus;
                try {
                    visibilityStatus = VisibilityStatus.valueOf(v.status);
                } catch (Exception e) {
                    visibilityStatus = VisibilityStatus.UNKNOWN;
                }

                observations.add(new VisibilityObservation(
                        scanId,
                        v.sourcePackage,
                        v.targetPackage,
                        visibilityStatus,
                        v.method,
                        v.reason
                ));

                statuses.put(
                        GraphResult.pairKey(v.sourcePackage, v.targetPackage),
                        visibilityStatus
                );

                if (visibilityStatus == VisibilityStatus.VISIBLE) {
                    outgoing.computeIfAbsent(
                            v.sourcePackage, k -> new HashSet<>()
                    ).add(v.targetPackage);

                    incoming.computeIfAbsent(
                            v.targetPackage, k -> new HashSet<>()
                    ).add(v.sourcePackage);
                }
            }

            GraphResult graph = new GraphResult(outgoing, incoming, statuses);

            List<ManifestEvidence> evidence = new ArrayList<>();
            for (EvidenceEntity e : dao.getEvidenceForScan(scanId)) {
                evidence.add(new ManifestEvidence(
                        e.evidenceId,
                        e.sourcePackage,
                        e.targetPackage,
                        e.versionCode,
                        e.mechanism,
                        e.targetCapability,
                        e.evidenceSource,
                        e.hash
                ));
            }

            List<AssessmentResult> assessments = new ArrayList<>();
            for (AssessmentEntity a : dao.getAssessmentsForScan(scanId)) {
                assessments.add(new AssessmentResult(
                        a.sourcePackage,
                        a.score,
                        a.coveragePercent,
                        a.resolvedCount,
                        a.eligibleCount,
                        a.sensitivityWeight,
                        a.evidenceSummary,
                        a.caveats,
                        a.rulesVersion
                ));
            }

            ScanRecord record = new ScanRecord(
                    scan.scanId,
                    scan.timestamp,
                    scan.androidApi,
                    scan.scope,
                    scan.comparedVersion,
                    scan.completionStatus,
                    scan.resolvedPairs,
                    scan.eligiblePairs,
                    scan.syntheticDemo
            );

            results.add(new ScanResult(
                    record,
                    apps,
                    permissions,
                    observations,
                    evidence,
                    graph,
                    assessments
            ));
        }

        return results;
    }


    @Override
    public void persistScan(ScanResult result) {
        ScanRecord r = result.getScanRecord();
        ScanEntity scanEntity = new ScanEntity(
                r.getId(), r.getTimestamp(), r.getAndroidApi(), r.getScope(),
                r.getComparedVersion(), r.getCompletionStatus(),
                r.getResolvedPairs(), r.getEligiblePairs(), r.isSyntheticDemo()
        );

        List<ApplicationEntity> appEntities = new ArrayList<>();
        for (AppInfo a : result.getApps()) {
            appEntities.add(new ApplicationEntity(r.getId(), a.getPackageName(), a.getLabel(),
                    a.getVersionCode(), a.getCategory(), a.getLastUpdateTime()));
        }

        List<PermissionEntity> permEntities = new ArrayList<>();
        for (PermissionInfo p : result.getPermissions()) {
            permEntities.add(new PermissionEntity(r.getId(), p.getPackageName(), p.getName(),
                    p.isRequested(), p.getGrantStatus(), p.getNecessityLabel()));
        }

        List<VisibilityCheckEntity> checkEntities = new ArrayList<>();
        for (VisibilityObservation o : result.getObservations()) {
            checkEntities.add(new VisibilityCheckEntity(r.getId(), o.getSourcePackage(),
                    o.getTargetPackage(), o.getStatus().name(), o.getMethod(), o.getReason()));
        }

        List<EvidenceEntity> evEntities = new ArrayList<>();
        for (ManifestEvidence e : result.getEvidenceList()) {
            evEntities.add(new EvidenceEntity(e.getEvidenceId(), r.getId(), e.getSourcePackage(),
                    e.getTargetPackage(), e.getVersionCode(), e.getMechanism(),
                    e.getTargetCapability(), e.getEvidenceSource(), e.getHash()));
        }

        List<AssessmentEntity> assEntities = new ArrayList<>();
        for (AssessmentResult a : result.getAssessments()) {
            assEntities.add(new AssessmentEntity(r.getId(), a.getSourcePackage(), a.getScore(),
                    a.getCoveragePercent(), a.getResolvedCount(), a.getEligibleCount(),
                    a.getSensitivityWeight(), a.getEvidenceSummary(), a.getCaveats(), a.getRulesVersion()));
        }

        dao.insertFullScan(scanEntity, appEntities, permEntities, checkEntities, evEntities, assEntities);
    }

    @Override
    public List<AppInfo> getAppsForScan(String scanId) {
        List<AppInfo> apps = new ArrayList<>();

        for (ApplicationEntity a : dao.getApplicationsForScan(scanId)) {
            apps.add(new AppInfo(
                    a.packageName,
                    a.label,
                    a.versionCode,
                    a.category,
                    a.lastUpdateTime
            ));
        }

        return apps;
    }

    @Override
    public List<PermissionInfo> getPermissionsForApp(
            String scanId, String packageName) {

        List<PermissionInfo> permissions = new ArrayList<>();

        for (PermissionEntity p :
                dao.getPermissionsForApp(scanId, packageName)) {

            permissions.add(new PermissionInfo(
                    p.packageName,
                    p.permissionName,
                    p.requested,
                    p.grantStatus,
                    p.necessityLabel
            ));
        }

        return permissions;
    }


}
