package com.consentwise.app.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;

import java.util.List;

@Dao
public abstract class ConsentWiseDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    public abstract void insertScan(ScanEntity scan);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    public abstract void insertApplications(List<ApplicationEntity> apps);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    public abstract void insertPermissions(List<PermissionEntity> permissions);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    public abstract void insertVisibilityChecks(List<VisibilityCheckEntity> checks);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    public abstract void insertEvidence(List<EvidenceEntity> evidence);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    public abstract void insertAssessments(List<AssessmentEntity> assessments);

    @Transaction
    public void insertFullScan(ScanEntity scan,
                               List<ApplicationEntity> apps,
                               List<PermissionEntity> permissions,
                               List<VisibilityCheckEntity> checks,
                               List<EvidenceEntity> evidence,
                               List<AssessmentEntity> assessments) {
        insertScan(scan);
        if (apps != null && !apps.isEmpty()) insertApplications(apps);
        if (permissions != null && !permissions.isEmpty()) insertPermissions(permissions);
        if (checks != null && !checks.isEmpty()) insertVisibilityChecks(checks);
        if (evidence != null && !evidence.isEmpty()) insertEvidence(evidence);
        if (assessments != null && !assessments.isEmpty()) insertAssessments(assessments);
    }

    @Query("SELECT * FROM scans ORDER BY timestamp DESC")
    public abstract List<ScanEntity> getAllScans();

    @Query("SELECT * FROM applications WHERE scanId = :scanId ORDER BY label ASC")
    public abstract List<ApplicationEntity> getApplicationsForScan(String scanId);

    @Query("SELECT * FROM permissions WHERE scanId = :scanId AND packageName = :packageName")
    public abstract List<PermissionEntity> getPermissionsForApp(String scanId, String packageName);
    @Query("SELECT * FROM permissions WHERE scanId = :scanId")
    public abstract List<PermissionEntity> getPermissionsForScan(String scanId);

    @Query("SELECT * FROM visibility_checks WHERE scanId = :scanId")
    public abstract List<VisibilityCheckEntity> getVisibilityChecksForScan(String scanId);

    @Query("SELECT * FROM visibility_checks WHERE scanId = :scanId AND sourcePackage = :pkg")
    public abstract List<VisibilityCheckEntity> getOutgoingChecks(String scanId, String pkg);

    @Query("SELECT * FROM visibility_checks WHERE scanId = :scanId AND targetPackage = :pkg")
    public abstract List<VisibilityCheckEntity> getIncomingChecks(String scanId, String pkg);

    @Query("SELECT * FROM evidence WHERE scanId = :scanId")
    public abstract List<EvidenceEntity> getEvidenceForScan(String scanId);

    @Query("SELECT * FROM assessments WHERE scanId = :scanId")
    public abstract List<AssessmentEntity> getAssessmentsForScan(String scanId);

    @Query("DELETE FROM permissions WHERE scanId = :scanId")
    public abstract void deletePermissionsForScan(String scanId);

    @Query("DELETE FROM applications WHERE scanId = :scanId")
    public abstract void deleteApplicationsForScan(String scanId);

    @Query("DELETE FROM visibility_checks WHERE scanId = :scanId")
    public abstract void deleteVisibilityChecksForScan(String scanId);

    @Query("DELETE FROM evidence WHERE scanId = :scanId")
    public abstract void deleteEvidenceForScan(String scanId);

    @Query("DELETE FROM assessments WHERE scanId = :scanId")
    public abstract void deleteAssessmentsForScan(String scanId);

    @Transaction
    public void deleteScan(String scanId) {
        deletePermissionsForScan(scanId);
        deleteApplicationsForScan(scanId);
        deleteVisibilityChecksForScan(scanId);
        deleteEvidenceForScan(scanId);
        deleteAssessmentsForScan(scanId);
        deleteScanRow(scanId);
    }

    @Query("DELETE FROM scans WHERE scanId = :scanId")
    public abstract void deleteScanRow(String scanId);
}
