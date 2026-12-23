package com.consentwise.app.model;

/**
 * Shared model owned by Member 1 for a directed source -> target check.
 */
public class VisibilityObservation {
    private final String scanId;
    private final String sourcePackage;
    private final String targetPackage;
    private final VisibilityStatus status;
    private final String method;
    private final String reason;

    public VisibilityObservation(String scanId, String sourcePackage, String targetPackage,
                                 VisibilityStatus status, String method, String reason) {
        this.scanId = scanId;
        this.sourcePackage = sourcePackage;
        this.targetPackage = targetPackage;
        this.status = status == null ? VisibilityStatus.UNKNOWN : status;
        this.method = method == null ? "UNSPECIFIED" : method;
        this.reason = reason == null ? "" : reason;
    }

    public String getScanId() { return scanId; }
    public String getSourcePackage() { return sourcePackage; }
    public String getTargetPackage() { return targetPackage; }
    public VisibilityStatus getStatus() { return status; }
    public String getMethod() { return method; }
    public String getReason() { return reason; }
}
