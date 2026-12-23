package com.consentwise.app.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "scans")
public class ScanEntity {
    @PrimaryKey
    @NonNull
    public String scanId;
    public long timestamp;
    public int androidApi;
    public String scope;
    public String comparedVersion;
    public String completionStatus;
    public int resolvedPairs;
    public int eligiblePairs;
    public boolean syntheticDemo;

    public ScanEntity(@NonNull String scanId, long timestamp, int androidApi, String scope,
                      String comparedVersion, String completionStatus,
                      int resolvedPairs, int eligiblePairs, boolean syntheticDemo) {
        this.scanId = scanId;
        this.timestamp = timestamp;
        this.androidApi = androidApi;
        this.scope = scope;
        this.comparedVersion = comparedVersion;
        this.completionStatus = completionStatus;
        this.resolvedPairs = resolvedPairs;
        this.eligiblePairs = eligiblePairs;
        this.syntheticDemo = syntheticDemo;
    }
}
