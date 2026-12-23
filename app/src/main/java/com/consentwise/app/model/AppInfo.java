package com.consentwise.app.model;

/**
 * Shared model owned by Member 1 representing a discovered application.
 */
public class AppInfo {
    private final String packageName;
    private final String label;
    private final long versionCode;
    private final String category;
    private final long lastUpdateTime;

    public AppInfo(String packageName, String label, long versionCode,
                   String category, long lastUpdateTime) {
        this.packageName = packageName;
        this.label = label;
        this.versionCode = versionCode;
        this.category = category == null ? "UNKNOWN" : category;
        this.lastUpdateTime = lastUpdateTime;
    }

    public String getPackageName() { return packageName; }
    public String getLabel() { return label; }
    public long getVersionCode() { return versionCode; }
    public String getCategory() { return category; }
    public long getLastUpdateTime() { return lastUpdateTime; }
}
