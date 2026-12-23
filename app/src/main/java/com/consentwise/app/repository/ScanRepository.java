package com.consentwise.app.repository;

import com.consentwise.app.model.ScanResult;

import java.util.List;

/**
 * Repository contract separating UI/ViewModel from mock fixtures vs. live
 * Member 1/2 production pipeline + Room persistence.
 */
public interface ScanRepository {
    ScanResult runDemoOrLiveScan(boolean useAlternateSnapshot);
    List<ScanResult> getSavedScans();
    void persistScan(ScanResult result);
}
