package com.consentwise.app.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "evidence")
public class EvidenceEntity {
    @PrimaryKey
    @NonNull
    public String evidenceId;
    public String scanId;
    public String sourcePackage;
    public String targetPackage;
    public long versionCode;
    public String mechanism;
    public String targetCapability;
    public String evidenceSource;
    public String hash;

    public EvidenceEntity(@NonNull String evidenceId, String scanId, String sourcePackage,
                          String targetPackage, long versionCode, String mechanism,
                          String targetCapability, String evidenceSource, String hash) {
        this.evidenceId = evidenceId;
        this.scanId = scanId;
        this.sourcePackage = sourcePackage;
        this.targetPackage = targetPackage;
        this.versionCode = versionCode;
        this.mechanism = mechanism;
        this.targetCapability = targetCapability;
        this.evidenceSource = evidenceSource;
        this.hash = hash;
    }
}
