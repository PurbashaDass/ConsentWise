package com.consentwise.app.integration;

import com.consentwise.app.model.AppInfo;
import com.consentwise.app.model.PermissionInfo;
import com.consentwise.app.model.VisibilityObservation;

import java.util.List;

/**
 * Plug-in contract for Member 1 (Android Systems).
 * Implement this interface using PackageManager APIs (API 33+).
 * Do not map lookup exceptions to NOT_VISIBLE; emit UNKNOWN instead.
 */
public interface ScannerEngine {
    List<AppInfo> scanInstalledApps();

    List<PermissionInfo> scanPermissions(List<AppInfo> apps);

    List<VisibilityObservation> verifyVisibility(String scanId,
                                                 String selectedPackageOrNull,
                                                 List<AppInfo> apps);
}
