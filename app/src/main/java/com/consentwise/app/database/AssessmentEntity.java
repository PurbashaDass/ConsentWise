package com.consentwise.app.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;

@Entity(tableName = "assessments", primaryKeys = {"scanId", "sourcePackage"})
public class AssessmentEntity {
    @NonNull
    public String scanId;
    @NonNull
    public String sourcePackage;
    public Double score; // nullable when unavailable
    public double coveragePercent;
    public int resolvedCount;
    public int eligibleCount;
    public int sensitivityWeight;
    public String evidenceSummary;
    public String caveats;
    public String rulesVersion;

    public AssessmentEntity(@NonNull String scanId, @NonNull String sourcePackage,
                            Double score, double coveragePercent, int resolvedCount,
                            int eligibleCount, int sensitivityWeight,
                            String evidenceSummary, String caveats, String rulesVersion) {
        this.scanId = scanId;
        this.sourcePackage = sourcePackage;
        this.score = score;
        this.coveragePercent = coveragePercent;
        this.resolvedCount = resolvedCount;
        this.eligibleCount = eligibleCount;
        this.sensitivityWeight = sensitivityWeight;
        this.evidenceSummary = evidenceSummary;
        this.caveats = caveats;
        this.rulesVersion = rulesVersion;
    }
}
