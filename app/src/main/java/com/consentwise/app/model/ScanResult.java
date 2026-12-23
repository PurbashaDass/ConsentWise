package com.consentwise.app.model;

import java.util.Collections;
import java.util.List;

/**
 * Aggregated result object connecting Member 1 observations, Member 2 graph/assessments,
 * and Member 3 persistence/UI layers.
 */
public class ScanResult {
    private final ScanRecord scanRecord;
    private final List<AppInfo> apps;
    private final List<PermissionInfo> permissions;
    private final List<VisibilityObservation> observations;
    private final List<ManifestEvidence> evidenceList;
    private final GraphResult graphResult;
    private final List<AssessmentResult> assessments;

    public ScanResult(ScanRecord scanRecord,
                      List<AppInfo> apps,
                      List<PermissionInfo> permissions,
                      List<VisibilityObservation> observations,
                      List<ManifestEvidence> evidenceList,
                      GraphResult graphResult,
                      List<AssessmentResult> assessments) {
        this.scanRecord = scanRecord;
        this.apps = apps == null ? Collections.emptyList() : apps;
        this.permissions = permissions == null ? Collections.emptyList() : permissions;
        this.observations = observations == null ? Collections.emptyList() : observations;
        this.evidenceList = evidenceList == null ? Collections.emptyList() : evidenceList;
        this.graphResult = graphResult;
        this.assessments = assessments == null ? Collections.emptyList() : assessments;
    }

    public ScanRecord getScanRecord() { return scanRecord; }
    public List<AppInfo> getApps() { return apps; }
    public List<PermissionInfo> getPermissions() { return permissions; }
    public List<VisibilityObservation> getObservations() { return observations; }
    public List<ManifestEvidence> getEvidenceList() { return evidenceList; }
    public GraphResult getGraphResult() { return graphResult; }
    public List<AssessmentResult> getAssessments() { return assessments; }
}
