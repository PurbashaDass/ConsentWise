package com.consentwise.app.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;

@Entity(tableName = "visibility_checks", primaryKeys = {"scanId", "sourcePackage", "targetPackage"})
public class VisibilityCheckEntity {
    @NonNull
    public String scanId;
    @NonNull
    public String sourcePackage;
    @NonNull
    public String targetPackage;
    public String status;
    public String method;
    public String reason;

    public VisibilityCheckEntity(@NonNull String scanId, @NonNull String sourcePackage,
                                 @NonNull String targetPackage, String status,
                                 String method, String reason) {
        this.scanId = scanId;
        this.sourcePackage = sourcePackage;
        this.targetPackage = targetPackage;
        this.status = status;
        this.method = method;
        this.reason = reason;
    }
}
