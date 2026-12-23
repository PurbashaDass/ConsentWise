package com.consentwise.app.model;

/**
 * Shared model owned by Member 2 representing weighted exposure and caveats.
 * score is nullable when the denominator is zero (unavailable).
 */
public class AssessmentResult {
    private final String sourcePackage;
    private final Double score; // nullable percentage (0..100)
    private final double coveragePercent;
    private final int resolvedCount;
    private final int eligibleCount;
    private final int sensitivityWeight;
    private final String evidenceSummary;
    private final String caveats;
    private final String rulesVersion;

    public AssessmentResult(String sourcePackage, Double score, double coveragePercent,
                            int resolvedCount, int eligibleCount, int sensitivityWeight,
                            String evidenceSummary, String caveats, String rulesVersion) {
        this.sourcePackage = sourcePackage;
        this.score = score;
        this.coveragePercent = coveragePercent;
        this.resolvedCount = resolvedCount;
        this.eligibleCount = eligibleCount;
        this.sensitivityWeight = sensitivityWeight;
        this.evidenceSummary = evidenceSummary == null ? "" : evidenceSummary;
        this.caveats = caveats == null ? "" : caveats;
        this.rulesVersion = rulesVersion == null ? "demo-v1" : rulesVersion;
    }

    public String getSourcePackage() { return sourcePackage; }
    public Double getScore() { return score; }
    public double getCoveragePercent() { return coveragePercent; }
    public int getResolvedCount() { return resolvedCount; }
    public int getEligibleCount() { return eligibleCount; }
    public int getSensitivityWeight() { return sensitivityWeight; }
    public String getEvidenceSummary() { return evidenceSummary; }
    public String getCaveats() { return caveats; }
    public String getRulesVersion() { return rulesVersion; }
}
