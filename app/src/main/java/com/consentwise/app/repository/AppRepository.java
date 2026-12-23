package com.consentwise.app.repository;

import com.consentwise.app.model.AppInfo;
import com.consentwise.app.model.PermissionInfo;

import java.util.List;

/**
 * Abstraction for app metadata and permissions.
 */
public interface AppRepository {
    List<AppInfo> getAppsForScan(String scanId);
    List<PermissionInfo> getPermissionsForApp(String scanId, String packageName);
}
