package com.consentwise.app.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;

@Entity(tableName = "permissions", primaryKeys = {"scanId", "packageName", "permissionName"})
public class PermissionEntity {
    @NonNull
    public String scanId;
    @NonNull
    public String packageName;
    @NonNull
    public String permissionName;
    public boolean requested;
    public String grantStatus;
    public String necessityLabel;

    public PermissionEntity(@NonNull String scanId, @NonNull String packageName,
                            @NonNull String permissionName, boolean requested,
                            String grantStatus, String necessityLabel) {
        this.scanId = scanId;
        this.packageName = packageName;
        this.permissionName = permissionName;
        this.requested = requested;
        this.grantStatus = grantStatus;
        this.necessityLabel = necessityLabel;
    }
}
