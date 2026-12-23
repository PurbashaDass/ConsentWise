package com.consentwise.app.model;

/**
 * Shared model owned by Member 2 representing static manifest evidence.
 */
public class ManifestEvidence {
    private final String evidenceId;
    private final String sourcePackage;
    private final String targetPackage;
    private final long versionCode;
    private final String mechanism;
    private final String targetCapability;
    private final String evidenceSource;
    private final String hash;

    public ManifestEvidence(String evidenceId, String sourcePackage, String targetPackage,
                            long versionCode, String mechanism, String targetCapability,
                            String evidenceSource, String hash) {
        this.evidenceId = evidenceId;
        this.sourcePackage = sourcePackage;
        this.targetPackage = targetPackage;
        this.versionCode = versionCode;
        this.mechanism = mechanism == null ? "UNKNOWN" : mechanism;
        this.targetCapability = targetCapability == null ? "" : targetCapability;
        this.evidenceSource = evidenceSource == null ? "" : evidenceSource;
        this.hash = hash == null ? "" : hash;
    }

    public String getEvidenceId() { return evidenceId; }
    public String getSourcePackage() { return sourcePackage; }
    public String getTargetPackage() { return targetPackage; }
    public long getVersionCode() { return versionCode; }
    public String getMechanism() { return mechanism; }
    public String getTargetCapability() { return targetCapability; }
    public String getEvidenceSource() { return evidenceSource; }
    public String getHash() { return hash; }
}
