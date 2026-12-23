package com.consentwise.app.model;

/**
 * Shared model owned by Member 1 representing a requested/granted permission.
 */
public class PermissionInfo {
    private final String packageName;
    private final String name;
    private final boolean requested;
    private final String grantStatus; // GRANTED, DENIED, UNKNOWN
    private final String necessityLabel; // EXPECTED, REVIEW, POTENTIALLY_UNNECESSARY, UNKNOWN

    public PermissionInfo(String packageName, String name, boolean requested,
                          String grantStatus, String necessityLabel) {
        this.packageName = packageName;
        this.name = name;
        this.requested = requested;
        this.grantStatus = grantStatus == null ? "UNKNOWN" : grantStatus;
        this.necessityLabel = necessityLabel == null ? "UNKNOWN" : necessityLabel;
    }

    public String getPackageName() { return packageName; }
    public String getName() { return name; }
    public boolean isRequested() { return requested; }
    public String getGrantStatus() { return grantStatus; }
    public String getNecessityLabel() { return necessityLabel; }
}
