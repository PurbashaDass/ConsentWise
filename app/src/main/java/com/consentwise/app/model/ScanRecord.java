package com.consentwise.app.model;

/**
 * Shared model owned by Member 3 recording scan metadata and status.
 */
public class ScanRecord {
    private final String id;
    private final long timestamp;
    private final int androidApi;
    private final String scope;
    private final String comparedVersion;
    private final String completionStatus; // PENDING, PARTIAL, COMPLETE, CANCELLED, ERROR
    private final int resolvedPairs;
    private final int eligiblePairs;
    private final boolean syntheticDemo;

    public ScanRecord(String id, long timestamp, int androidApi, String scope,
                      String comparedVersion, String completionStatus,
                      int resolvedPairs, int eligiblePairs, boolean syntheticDemo) {
        this.id = id;
        this.timestamp = timestamp;
        this.androidApi = androidApi;
        this.scope = scope == null ? "DEMO_FIXTURE" : scope;
        this.comparedVersion = comparedVersion == null ? "none" : comparedVersion;
        this.completionStatus = completionStatus == null ? "UNKNOWN" : completionStatus;
        this.resolvedPairs = resolvedPairs;
        this.eligiblePairs = eligiblePairs;
        this.syntheticDemo = syntheticDemo;
    }

    public String getId() { return id; }
    public long getTimestamp() { return timestamp; }
    public int getAndroidApi() { return androidApi; }
    public String getScope() { return scope; }
    public String getComparedVersion() { return comparedVersion; }
    public String getCompletionStatus() { return completionStatus; }
    public int getResolvedPairs() { return resolvedPairs; }
    public int getEligiblePairs() { return eligiblePairs; }
    public boolean isSyntheticDemo() { return syntheticDemo; }

    public double getCoveragePercent() {
        if (eligiblePairs <= 0) return 0.0;
        return (resolvedPairs * 100.0) / eligiblePairs;
    }
}
