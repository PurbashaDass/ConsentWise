package com.consentwise.app.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;

@Entity(tableName = "applications", primaryKeys = {"scanId", "packageName"})
public class ApplicationEntity {
    @NonNull
    public String scanId;
    @NonNull
    public String packageName;
    public String label;
    public long versionCode;
    public String category;
    public long lastUpdateTime;

    public ApplicationEntity(@NonNull String scanId, @NonNull String packageName, String label,
                             long versionCode, String category, long lastUpdateTime) {
        this.scanId = scanId;
        this.packageName = packageName;
        this.label = label;
        this.versionCode = versionCode;
        this.category = category;
        this.lastUpdateTime = lastUpdateTime;
    }
}
