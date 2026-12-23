package com.consentwise.app.database;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Double;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ConsentWiseDao_Impl extends ConsentWiseDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ScanEntity> __insertionAdapterOfScanEntity;

  private final EntityInsertionAdapter<ApplicationEntity> __insertionAdapterOfApplicationEntity;

  private final EntityInsertionAdapter<PermissionEntity> __insertionAdapterOfPermissionEntity;

  private final EntityInsertionAdapter<VisibilityCheckEntity> __insertionAdapterOfVisibilityCheckEntity;

  private final EntityInsertionAdapter<EvidenceEntity> __insertionAdapterOfEvidenceEntity;

  private final EntityInsertionAdapter<AssessmentEntity> __insertionAdapterOfAssessmentEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeletePermissionsForScan;

  private final SharedSQLiteStatement __preparedStmtOfDeleteApplicationsForScan;

  private final SharedSQLiteStatement __preparedStmtOfDeleteVisibilityChecksForScan;

  private final SharedSQLiteStatement __preparedStmtOfDeleteEvidenceForScan;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAssessmentsForScan;

  private final SharedSQLiteStatement __preparedStmtOfDeleteScanRow;

  public ConsentWiseDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfScanEntity = new EntityInsertionAdapter<ScanEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `scans` (`scanId`,`timestamp`,`androidApi`,`scope`,`comparedVersion`,`completionStatus`,`resolvedPairs`,`eligiblePairs`,`syntheticDemo`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final ScanEntity entity) {
        if (entity.scanId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.scanId);
        }
        statement.bindLong(2, entity.timestamp);
        statement.bindLong(3, entity.androidApi);
        if (entity.scope == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.scope);
        }
        if (entity.comparedVersion == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.comparedVersion);
        }
        if (entity.completionStatus == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.completionStatus);
        }
        statement.bindLong(7, entity.resolvedPairs);
        statement.bindLong(8, entity.eligiblePairs);
        final int _tmp = entity.syntheticDemo ? 1 : 0;
        statement.bindLong(9, _tmp);
      }
    };
    this.__insertionAdapterOfApplicationEntity = new EntityInsertionAdapter<ApplicationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `applications` (`scanId`,`packageName`,`label`,`versionCode`,`category`,`lastUpdateTime`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final ApplicationEntity entity) {
        if (entity.scanId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.scanId);
        }
        if (entity.packageName == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.packageName);
        }
        if (entity.label == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.label);
        }
        statement.bindLong(4, entity.versionCode);
        if (entity.category == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.category);
        }
        statement.bindLong(6, entity.lastUpdateTime);
      }
    };
    this.__insertionAdapterOfPermissionEntity = new EntityInsertionAdapter<PermissionEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `permissions` (`scanId`,`packageName`,`permissionName`,`requested`,`grantStatus`,`necessityLabel`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final PermissionEntity entity) {
        if (entity.scanId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.scanId);
        }
        if (entity.packageName == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.packageName);
        }
        if (entity.permissionName == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.permissionName);
        }
        final int _tmp = entity.requested ? 1 : 0;
        statement.bindLong(4, _tmp);
        if (entity.grantStatus == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.grantStatus);
        }
        if (entity.necessityLabel == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.necessityLabel);
        }
      }
    };
    this.__insertionAdapterOfVisibilityCheckEntity = new EntityInsertionAdapter<VisibilityCheckEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `visibility_checks` (`scanId`,`sourcePackage`,`targetPackage`,`status`,`method`,`reason`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final VisibilityCheckEntity entity) {
        if (entity.scanId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.scanId);
        }
        if (entity.sourcePackage == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.sourcePackage);
        }
        if (entity.targetPackage == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.targetPackage);
        }
        if (entity.status == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.status);
        }
        if (entity.method == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.method);
        }
        if (entity.reason == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.reason);
        }
      }
    };
    this.__insertionAdapterOfEvidenceEntity = new EntityInsertionAdapter<EvidenceEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `evidence` (`evidenceId`,`scanId`,`sourcePackage`,`targetPackage`,`versionCode`,`mechanism`,`targetCapability`,`evidenceSource`,`hash`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final EvidenceEntity entity) {
        if (entity.evidenceId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.evidenceId);
        }
        if (entity.scanId == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.scanId);
        }
        if (entity.sourcePackage == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.sourcePackage);
        }
        if (entity.targetPackage == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.targetPackage);
        }
        statement.bindLong(5, entity.versionCode);
        if (entity.mechanism == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.mechanism);
        }
        if (entity.targetCapability == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.targetCapability);
        }
        if (entity.evidenceSource == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.evidenceSource);
        }
        if (entity.hash == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.hash);
        }
      }
    };
    this.__insertionAdapterOfAssessmentEntity = new EntityInsertionAdapter<AssessmentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `assessments` (`scanId`,`sourcePackage`,`score`,`coveragePercent`,`resolvedCount`,`eligibleCount`,`sensitivityWeight`,`evidenceSummary`,`caveats`,`rulesVersion`) VALUES (?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final AssessmentEntity entity) {
        if (entity.scanId == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.scanId);
        }
        if (entity.sourcePackage == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.sourcePackage);
        }
        if (entity.score == null) {
          statement.bindNull(3);
        } else {
          statement.bindDouble(3, entity.score);
        }
        statement.bindDouble(4, entity.coveragePercent);
        statement.bindLong(5, entity.resolvedCount);
        statement.bindLong(6, entity.eligibleCount);
        statement.bindLong(7, entity.sensitivityWeight);
        if (entity.evidenceSummary == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.evidenceSummary);
        }
        if (entity.caveats == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.caveats);
        }
        if (entity.rulesVersion == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.rulesVersion);
        }
      }
    };
    this.__preparedStmtOfDeletePermissionsForScan = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM permissions WHERE scanId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteApplicationsForScan = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM applications WHERE scanId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteVisibilityChecksForScan = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM visibility_checks WHERE scanId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteEvidenceForScan = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM evidence WHERE scanId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAssessmentsForScan = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM assessments WHERE scanId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteScanRow = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM scans WHERE scanId = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertScan(final ScanEntity scan) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfScanEntity.insert(scan);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertApplications(final List<ApplicationEntity> apps) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfApplicationEntity.insert(apps);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertPermissions(final List<PermissionEntity> permissions) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfPermissionEntity.insert(permissions);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertVisibilityChecks(final List<VisibilityCheckEntity> checks) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfVisibilityCheckEntity.insert(checks);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertEvidence(final List<EvidenceEntity> evidence) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfEvidenceEntity.insert(evidence);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertAssessments(final List<AssessmentEntity> assessments) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfAssessmentEntity.insert(assessments);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertFullScan(final ScanEntity scan, final List<ApplicationEntity> apps,
      final List<PermissionEntity> permissions, final List<VisibilityCheckEntity> checks,
      final List<EvidenceEntity> evidence, final List<AssessmentEntity> assessments) {
    __db.beginTransaction();
    try {
      ConsentWiseDao_Impl.super.insertFullScan(scan, apps, permissions, checks, evidence, assessments);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteScan(final String scanId) {
    __db.beginTransaction();
    try {
      ConsentWiseDao_Impl.super.deleteScan(scanId);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deletePermissionsForScan(final String scanId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeletePermissionsForScan.acquire();
    int _argIndex = 1;
    if (scanId == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, scanId);
    }
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeletePermissionsForScan.release(_stmt);
    }
  }

  @Override
  public void deleteApplicationsForScan(final String scanId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteApplicationsForScan.acquire();
    int _argIndex = 1;
    if (scanId == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, scanId);
    }
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteApplicationsForScan.release(_stmt);
    }
  }

  @Override
  public void deleteVisibilityChecksForScan(final String scanId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteVisibilityChecksForScan.acquire();
    int _argIndex = 1;
    if (scanId == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, scanId);
    }
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteVisibilityChecksForScan.release(_stmt);
    }
  }

  @Override
  public void deleteEvidenceForScan(final String scanId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteEvidenceForScan.acquire();
    int _argIndex = 1;
    if (scanId == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, scanId);
    }
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteEvidenceForScan.release(_stmt);
    }
  }

  @Override
  public void deleteAssessmentsForScan(final String scanId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAssessmentsForScan.acquire();
    int _argIndex = 1;
    if (scanId == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, scanId);
    }
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteAssessmentsForScan.release(_stmt);
    }
  }

  @Override
  public void deleteScanRow(final String scanId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteScanRow.acquire();
    int _argIndex = 1;
    if (scanId == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, scanId);
    }
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDeleteScanRow.release(_stmt);
    }
  }

  @Override
  public List<ScanEntity> getAllScans() {
    final String _sql = "SELECT * FROM scans ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfScanId = CursorUtil.getColumnIndexOrThrow(_cursor, "scanId");
      final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
      final int _cursorIndexOfAndroidApi = CursorUtil.getColumnIndexOrThrow(_cursor, "androidApi");
      final int _cursorIndexOfScope = CursorUtil.getColumnIndexOrThrow(_cursor, "scope");
      final int _cursorIndexOfComparedVersion = CursorUtil.getColumnIndexOrThrow(_cursor, "comparedVersion");
      final int _cursorIndexOfCompletionStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "completionStatus");
      final int _cursorIndexOfResolvedPairs = CursorUtil.getColumnIndexOrThrow(_cursor, "resolvedPairs");
      final int _cursorIndexOfEligiblePairs = CursorUtil.getColumnIndexOrThrow(_cursor, "eligiblePairs");
      final int _cursorIndexOfSyntheticDemo = CursorUtil.getColumnIndexOrThrow(_cursor, "syntheticDemo");
      final List<ScanEntity> _result = new ArrayList<ScanEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final ScanEntity _item;
        final String _tmpScanId;
        if (_cursor.isNull(_cursorIndexOfScanId)) {
          _tmpScanId = null;
        } else {
          _tmpScanId = _cursor.getString(_cursorIndexOfScanId);
        }
        final long _tmpTimestamp;
        _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
        final int _tmpAndroidApi;
        _tmpAndroidApi = _cursor.getInt(_cursorIndexOfAndroidApi);
        final String _tmpScope;
        if (_cursor.isNull(_cursorIndexOfScope)) {
          _tmpScope = null;
        } else {
          _tmpScope = _cursor.getString(_cursorIndexOfScope);
        }
        final String _tmpComparedVersion;
        if (_cursor.isNull(_cursorIndexOfComparedVersion)) {
          _tmpComparedVersion = null;
        } else {
          _tmpComparedVersion = _cursor.getString(_cursorIndexOfComparedVersion);
        }
        final String _tmpCompletionStatus;
        if (_cursor.isNull(_cursorIndexOfCompletionStatus)) {
          _tmpCompletionStatus = null;
        } else {
          _tmpCompletionStatus = _cursor.getString(_cursorIndexOfCompletionStatus);
        }
        final int _tmpResolvedPairs;
        _tmpResolvedPairs = _cursor.getInt(_cursorIndexOfResolvedPairs);
        final int _tmpEligiblePairs;
        _tmpEligiblePairs = _cursor.getInt(_cursorIndexOfEligiblePairs);
        final boolean _tmpSyntheticDemo;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfSyntheticDemo);
        _tmpSyntheticDemo = _tmp != 0;
        _item = new ScanEntity(_tmpScanId,_tmpTimestamp,_tmpAndroidApi,_tmpScope,_tmpComparedVersion,_tmpCompletionStatus,_tmpResolvedPairs,_tmpEligiblePairs,_tmpSyntheticDemo);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<ApplicationEntity> getApplicationsForScan(final String scanId) {
    final String _sql = "SELECT * FROM applications WHERE scanId = ? ORDER BY label ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (scanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, scanId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfScanId = CursorUtil.getColumnIndexOrThrow(_cursor, "scanId");
      final int _cursorIndexOfPackageName = CursorUtil.getColumnIndexOrThrow(_cursor, "packageName");
      final int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
      final int _cursorIndexOfVersionCode = CursorUtil.getColumnIndexOrThrow(_cursor, "versionCode");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfLastUpdateTime = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdateTime");
      final List<ApplicationEntity> _result = new ArrayList<ApplicationEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final ApplicationEntity _item;
        final String _tmpScanId;
        if (_cursor.isNull(_cursorIndexOfScanId)) {
          _tmpScanId = null;
        } else {
          _tmpScanId = _cursor.getString(_cursorIndexOfScanId);
        }
        final String _tmpPackageName;
        if (_cursor.isNull(_cursorIndexOfPackageName)) {
          _tmpPackageName = null;
        } else {
          _tmpPackageName = _cursor.getString(_cursorIndexOfPackageName);
        }
        final String _tmpLabel;
        if (_cursor.isNull(_cursorIndexOfLabel)) {
          _tmpLabel = null;
        } else {
          _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
        }
        final long _tmpVersionCode;
        _tmpVersionCode = _cursor.getLong(_cursorIndexOfVersionCode);
        final String _tmpCategory;
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _tmpCategory = null;
        } else {
          _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
        }
        final long _tmpLastUpdateTime;
        _tmpLastUpdateTime = _cursor.getLong(_cursorIndexOfLastUpdateTime);
        _item = new ApplicationEntity(_tmpScanId,_tmpPackageName,_tmpLabel,_tmpVersionCode,_tmpCategory,_tmpLastUpdateTime);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<PermissionEntity> getPermissionsForApp(final String scanId,
      final String packageName) {
    final String _sql = "SELECT * FROM permissions WHERE scanId = ? AND packageName = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (scanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, scanId);
    }
    _argIndex = 2;
    if (packageName == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, packageName);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfScanId = CursorUtil.getColumnIndexOrThrow(_cursor, "scanId");
      final int _cursorIndexOfPackageName = CursorUtil.getColumnIndexOrThrow(_cursor, "packageName");
      final int _cursorIndexOfPermissionName = CursorUtil.getColumnIndexOrThrow(_cursor, "permissionName");
      final int _cursorIndexOfRequested = CursorUtil.getColumnIndexOrThrow(_cursor, "requested");
      final int _cursorIndexOfGrantStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "grantStatus");
      final int _cursorIndexOfNecessityLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "necessityLabel");
      final List<PermissionEntity> _result = new ArrayList<PermissionEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final PermissionEntity _item;
        final String _tmpScanId;
        if (_cursor.isNull(_cursorIndexOfScanId)) {
          _tmpScanId = null;
        } else {
          _tmpScanId = _cursor.getString(_cursorIndexOfScanId);
        }
        final String _tmpPackageName;
        if (_cursor.isNull(_cursorIndexOfPackageName)) {
          _tmpPackageName = null;
        } else {
          _tmpPackageName = _cursor.getString(_cursorIndexOfPackageName);
        }
        final String _tmpPermissionName;
        if (_cursor.isNull(_cursorIndexOfPermissionName)) {
          _tmpPermissionName = null;
        } else {
          _tmpPermissionName = _cursor.getString(_cursorIndexOfPermissionName);
        }
        final boolean _tmpRequested;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfRequested);
        _tmpRequested = _tmp != 0;
        final String _tmpGrantStatus;
        if (_cursor.isNull(_cursorIndexOfGrantStatus)) {
          _tmpGrantStatus = null;
        } else {
          _tmpGrantStatus = _cursor.getString(_cursorIndexOfGrantStatus);
        }
        final String _tmpNecessityLabel;
        if (_cursor.isNull(_cursorIndexOfNecessityLabel)) {
          _tmpNecessityLabel = null;
        } else {
          _tmpNecessityLabel = _cursor.getString(_cursorIndexOfNecessityLabel);
        }
        _item = new PermissionEntity(_tmpScanId,_tmpPackageName,_tmpPermissionName,_tmpRequested,_tmpGrantStatus,_tmpNecessityLabel);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<PermissionEntity> getPermissionsForScan(final String scanId) {
    final String _sql = "SELECT * FROM permissions WHERE scanId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (scanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, scanId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfScanId = CursorUtil.getColumnIndexOrThrow(_cursor, "scanId");
      final int _cursorIndexOfPackageName = CursorUtil.getColumnIndexOrThrow(_cursor, "packageName");
      final int _cursorIndexOfPermissionName = CursorUtil.getColumnIndexOrThrow(_cursor, "permissionName");
      final int _cursorIndexOfRequested = CursorUtil.getColumnIndexOrThrow(_cursor, "requested");
      final int _cursorIndexOfGrantStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "grantStatus");
      final int _cursorIndexOfNecessityLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "necessityLabel");
      final List<PermissionEntity> _result = new ArrayList<PermissionEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final PermissionEntity _item;
        final String _tmpScanId;
        if (_cursor.isNull(_cursorIndexOfScanId)) {
          _tmpScanId = null;
        } else {
          _tmpScanId = _cursor.getString(_cursorIndexOfScanId);
        }
        final String _tmpPackageName;
        if (_cursor.isNull(_cursorIndexOfPackageName)) {
          _tmpPackageName = null;
        } else {
          _tmpPackageName = _cursor.getString(_cursorIndexOfPackageName);
        }
        final String _tmpPermissionName;
        if (_cursor.isNull(_cursorIndexOfPermissionName)) {
          _tmpPermissionName = null;
        } else {
          _tmpPermissionName = _cursor.getString(_cursorIndexOfPermissionName);
        }
        final boolean _tmpRequested;
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfRequested);
        _tmpRequested = _tmp != 0;
        final String _tmpGrantStatus;
        if (_cursor.isNull(_cursorIndexOfGrantStatus)) {
          _tmpGrantStatus = null;
        } else {
          _tmpGrantStatus = _cursor.getString(_cursorIndexOfGrantStatus);
        }
        final String _tmpNecessityLabel;
        if (_cursor.isNull(_cursorIndexOfNecessityLabel)) {
          _tmpNecessityLabel = null;
        } else {
          _tmpNecessityLabel = _cursor.getString(_cursorIndexOfNecessityLabel);
        }
        _item = new PermissionEntity(_tmpScanId,_tmpPackageName,_tmpPermissionName,_tmpRequested,_tmpGrantStatus,_tmpNecessityLabel);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<VisibilityCheckEntity> getVisibilityChecksForScan(final String scanId) {
    final String _sql = "SELECT * FROM visibility_checks WHERE scanId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (scanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, scanId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfScanId = CursorUtil.getColumnIndexOrThrow(_cursor, "scanId");
      final int _cursorIndexOfSourcePackage = CursorUtil.getColumnIndexOrThrow(_cursor, "sourcePackage");
      final int _cursorIndexOfTargetPackage = CursorUtil.getColumnIndexOrThrow(_cursor, "targetPackage");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final int _cursorIndexOfMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "method");
      final int _cursorIndexOfReason = CursorUtil.getColumnIndexOrThrow(_cursor, "reason");
      final List<VisibilityCheckEntity> _result = new ArrayList<VisibilityCheckEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final VisibilityCheckEntity _item;
        final String _tmpScanId;
        if (_cursor.isNull(_cursorIndexOfScanId)) {
          _tmpScanId = null;
        } else {
          _tmpScanId = _cursor.getString(_cursorIndexOfScanId);
        }
        final String _tmpSourcePackage;
        if (_cursor.isNull(_cursorIndexOfSourcePackage)) {
          _tmpSourcePackage = null;
        } else {
          _tmpSourcePackage = _cursor.getString(_cursorIndexOfSourcePackage);
        }
        final String _tmpTargetPackage;
        if (_cursor.isNull(_cursorIndexOfTargetPackage)) {
          _tmpTargetPackage = null;
        } else {
          _tmpTargetPackage = _cursor.getString(_cursorIndexOfTargetPackage);
        }
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        final String _tmpMethod;
        if (_cursor.isNull(_cursorIndexOfMethod)) {
          _tmpMethod = null;
        } else {
          _tmpMethod = _cursor.getString(_cursorIndexOfMethod);
        }
        final String _tmpReason;
        if (_cursor.isNull(_cursorIndexOfReason)) {
          _tmpReason = null;
        } else {
          _tmpReason = _cursor.getString(_cursorIndexOfReason);
        }
        _item = new VisibilityCheckEntity(_tmpScanId,_tmpSourcePackage,_tmpTargetPackage,_tmpStatus,_tmpMethod,_tmpReason);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<VisibilityCheckEntity> getOutgoingChecks(final String scanId, final String pkg) {
    final String _sql = "SELECT * FROM visibility_checks WHERE scanId = ? AND sourcePackage = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (scanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, scanId);
    }
    _argIndex = 2;
    if (pkg == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, pkg);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfScanId = CursorUtil.getColumnIndexOrThrow(_cursor, "scanId");
      final int _cursorIndexOfSourcePackage = CursorUtil.getColumnIndexOrThrow(_cursor, "sourcePackage");
      final int _cursorIndexOfTargetPackage = CursorUtil.getColumnIndexOrThrow(_cursor, "targetPackage");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final int _cursorIndexOfMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "method");
      final int _cursorIndexOfReason = CursorUtil.getColumnIndexOrThrow(_cursor, "reason");
      final List<VisibilityCheckEntity> _result = new ArrayList<VisibilityCheckEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final VisibilityCheckEntity _item;
        final String _tmpScanId;
        if (_cursor.isNull(_cursorIndexOfScanId)) {
          _tmpScanId = null;
        } else {
          _tmpScanId = _cursor.getString(_cursorIndexOfScanId);
        }
        final String _tmpSourcePackage;
        if (_cursor.isNull(_cursorIndexOfSourcePackage)) {
          _tmpSourcePackage = null;
        } else {
          _tmpSourcePackage = _cursor.getString(_cursorIndexOfSourcePackage);
        }
        final String _tmpTargetPackage;
        if (_cursor.isNull(_cursorIndexOfTargetPackage)) {
          _tmpTargetPackage = null;
        } else {
          _tmpTargetPackage = _cursor.getString(_cursorIndexOfTargetPackage);
        }
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        final String _tmpMethod;
        if (_cursor.isNull(_cursorIndexOfMethod)) {
          _tmpMethod = null;
        } else {
          _tmpMethod = _cursor.getString(_cursorIndexOfMethod);
        }
        final String _tmpReason;
        if (_cursor.isNull(_cursorIndexOfReason)) {
          _tmpReason = null;
        } else {
          _tmpReason = _cursor.getString(_cursorIndexOfReason);
        }
        _item = new VisibilityCheckEntity(_tmpScanId,_tmpSourcePackage,_tmpTargetPackage,_tmpStatus,_tmpMethod,_tmpReason);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<VisibilityCheckEntity> getIncomingChecks(final String scanId, final String pkg) {
    final String _sql = "SELECT * FROM visibility_checks WHERE scanId = ? AND targetPackage = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (scanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, scanId);
    }
    _argIndex = 2;
    if (pkg == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, pkg);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfScanId = CursorUtil.getColumnIndexOrThrow(_cursor, "scanId");
      final int _cursorIndexOfSourcePackage = CursorUtil.getColumnIndexOrThrow(_cursor, "sourcePackage");
      final int _cursorIndexOfTargetPackage = CursorUtil.getColumnIndexOrThrow(_cursor, "targetPackage");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final int _cursorIndexOfMethod = CursorUtil.getColumnIndexOrThrow(_cursor, "method");
      final int _cursorIndexOfReason = CursorUtil.getColumnIndexOrThrow(_cursor, "reason");
      final List<VisibilityCheckEntity> _result = new ArrayList<VisibilityCheckEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final VisibilityCheckEntity _item;
        final String _tmpScanId;
        if (_cursor.isNull(_cursorIndexOfScanId)) {
          _tmpScanId = null;
        } else {
          _tmpScanId = _cursor.getString(_cursorIndexOfScanId);
        }
        final String _tmpSourcePackage;
        if (_cursor.isNull(_cursorIndexOfSourcePackage)) {
          _tmpSourcePackage = null;
        } else {
          _tmpSourcePackage = _cursor.getString(_cursorIndexOfSourcePackage);
        }
        final String _tmpTargetPackage;
        if (_cursor.isNull(_cursorIndexOfTargetPackage)) {
          _tmpTargetPackage = null;
        } else {
          _tmpTargetPackage = _cursor.getString(_cursorIndexOfTargetPackage);
        }
        final String _tmpStatus;
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _tmpStatus = null;
        } else {
          _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
        }
        final String _tmpMethod;
        if (_cursor.isNull(_cursorIndexOfMethod)) {
          _tmpMethod = null;
        } else {
          _tmpMethod = _cursor.getString(_cursorIndexOfMethod);
        }
        final String _tmpReason;
        if (_cursor.isNull(_cursorIndexOfReason)) {
          _tmpReason = null;
        } else {
          _tmpReason = _cursor.getString(_cursorIndexOfReason);
        }
        _item = new VisibilityCheckEntity(_tmpScanId,_tmpSourcePackage,_tmpTargetPackage,_tmpStatus,_tmpMethod,_tmpReason);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<EvidenceEntity> getEvidenceForScan(final String scanId) {
    final String _sql = "SELECT * FROM evidence WHERE scanId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (scanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, scanId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfEvidenceId = CursorUtil.getColumnIndexOrThrow(_cursor, "evidenceId");
      final int _cursorIndexOfScanId = CursorUtil.getColumnIndexOrThrow(_cursor, "scanId");
      final int _cursorIndexOfSourcePackage = CursorUtil.getColumnIndexOrThrow(_cursor, "sourcePackage");
      final int _cursorIndexOfTargetPackage = CursorUtil.getColumnIndexOrThrow(_cursor, "targetPackage");
      final int _cursorIndexOfVersionCode = CursorUtil.getColumnIndexOrThrow(_cursor, "versionCode");
      final int _cursorIndexOfMechanism = CursorUtil.getColumnIndexOrThrow(_cursor, "mechanism");
      final int _cursorIndexOfTargetCapability = CursorUtil.getColumnIndexOrThrow(_cursor, "targetCapability");
      final int _cursorIndexOfEvidenceSource = CursorUtil.getColumnIndexOrThrow(_cursor, "evidenceSource");
      final int _cursorIndexOfHash = CursorUtil.getColumnIndexOrThrow(_cursor, "hash");
      final List<EvidenceEntity> _result = new ArrayList<EvidenceEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final EvidenceEntity _item;
        final String _tmpEvidenceId;
        if (_cursor.isNull(_cursorIndexOfEvidenceId)) {
          _tmpEvidenceId = null;
        } else {
          _tmpEvidenceId = _cursor.getString(_cursorIndexOfEvidenceId);
        }
        final String _tmpScanId;
        if (_cursor.isNull(_cursorIndexOfScanId)) {
          _tmpScanId = null;
        } else {
          _tmpScanId = _cursor.getString(_cursorIndexOfScanId);
        }
        final String _tmpSourcePackage;
        if (_cursor.isNull(_cursorIndexOfSourcePackage)) {
          _tmpSourcePackage = null;
        } else {
          _tmpSourcePackage = _cursor.getString(_cursorIndexOfSourcePackage);
        }
        final String _tmpTargetPackage;
        if (_cursor.isNull(_cursorIndexOfTargetPackage)) {
          _tmpTargetPackage = null;
        } else {
          _tmpTargetPackage = _cursor.getString(_cursorIndexOfTargetPackage);
        }
        final long _tmpVersionCode;
        _tmpVersionCode = _cursor.getLong(_cursorIndexOfVersionCode);
        final String _tmpMechanism;
        if (_cursor.isNull(_cursorIndexOfMechanism)) {
          _tmpMechanism = null;
        } else {
          _tmpMechanism = _cursor.getString(_cursorIndexOfMechanism);
        }
        final String _tmpTargetCapability;
        if (_cursor.isNull(_cursorIndexOfTargetCapability)) {
          _tmpTargetCapability = null;
        } else {
          _tmpTargetCapability = _cursor.getString(_cursorIndexOfTargetCapability);
        }
        final String _tmpEvidenceSource;
        if (_cursor.isNull(_cursorIndexOfEvidenceSource)) {
          _tmpEvidenceSource = null;
        } else {
          _tmpEvidenceSource = _cursor.getString(_cursorIndexOfEvidenceSource);
        }
        final String _tmpHash;
        if (_cursor.isNull(_cursorIndexOfHash)) {
          _tmpHash = null;
        } else {
          _tmpHash = _cursor.getString(_cursorIndexOfHash);
        }
        _item = new EvidenceEntity(_tmpEvidenceId,_tmpScanId,_tmpSourcePackage,_tmpTargetPackage,_tmpVersionCode,_tmpMechanism,_tmpTargetCapability,_tmpEvidenceSource,_tmpHash);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<AssessmentEntity> getAssessmentsForScan(final String scanId) {
    final String _sql = "SELECT * FROM assessments WHERE scanId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (scanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, scanId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfScanId = CursorUtil.getColumnIndexOrThrow(_cursor, "scanId");
      final int _cursorIndexOfSourcePackage = CursorUtil.getColumnIndexOrThrow(_cursor, "sourcePackage");
      final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
      final int _cursorIndexOfCoveragePercent = CursorUtil.getColumnIndexOrThrow(_cursor, "coveragePercent");
      final int _cursorIndexOfResolvedCount = CursorUtil.getColumnIndexOrThrow(_cursor, "resolvedCount");
      final int _cursorIndexOfEligibleCount = CursorUtil.getColumnIndexOrThrow(_cursor, "eligibleCount");
      final int _cursorIndexOfSensitivityWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "sensitivityWeight");
      final int _cursorIndexOfEvidenceSummary = CursorUtil.getColumnIndexOrThrow(_cursor, "evidenceSummary");
      final int _cursorIndexOfCaveats = CursorUtil.getColumnIndexOrThrow(_cursor, "caveats");
      final int _cursorIndexOfRulesVersion = CursorUtil.getColumnIndexOrThrow(_cursor, "rulesVersion");
      final List<AssessmentEntity> _result = new ArrayList<AssessmentEntity>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final AssessmentEntity _item;
        final String _tmpScanId;
        if (_cursor.isNull(_cursorIndexOfScanId)) {
          _tmpScanId = null;
        } else {
          _tmpScanId = _cursor.getString(_cursorIndexOfScanId);
        }
        final String _tmpSourcePackage;
        if (_cursor.isNull(_cursorIndexOfSourcePackage)) {
          _tmpSourcePackage = null;
        } else {
          _tmpSourcePackage = _cursor.getString(_cursorIndexOfSourcePackage);
        }
        final Double _tmpScore;
        if (_cursor.isNull(_cursorIndexOfScore)) {
          _tmpScore = null;
        } else {
          _tmpScore = _cursor.getDouble(_cursorIndexOfScore);
        }
        final double _tmpCoveragePercent;
        _tmpCoveragePercent = _cursor.getDouble(_cursorIndexOfCoveragePercent);
        final int _tmpResolvedCount;
        _tmpResolvedCount = _cursor.getInt(_cursorIndexOfResolvedCount);
        final int _tmpEligibleCount;
        _tmpEligibleCount = _cursor.getInt(_cursorIndexOfEligibleCount);
        final int _tmpSensitivityWeight;
        _tmpSensitivityWeight = _cursor.getInt(_cursorIndexOfSensitivityWeight);
        final String _tmpEvidenceSummary;
        if (_cursor.isNull(_cursorIndexOfEvidenceSummary)) {
          _tmpEvidenceSummary = null;
        } else {
          _tmpEvidenceSummary = _cursor.getString(_cursorIndexOfEvidenceSummary);
        }
        final String _tmpCaveats;
        if (_cursor.isNull(_cursorIndexOfCaveats)) {
          _tmpCaveats = null;
        } else {
          _tmpCaveats = _cursor.getString(_cursorIndexOfCaveats);
        }
        final String _tmpRulesVersion;
        if (_cursor.isNull(_cursorIndexOfRulesVersion)) {
          _tmpRulesVersion = null;
        } else {
          _tmpRulesVersion = _cursor.getString(_cursorIndexOfRulesVersion);
        }
        _item = new AssessmentEntity(_tmpScanId,_tmpSourcePackage,_tmpScore,_tmpCoveragePercent,_tmpResolvedCount,_tmpEligibleCount,_tmpSensitivityWeight,_tmpEvidenceSummary,_tmpCaveats,_tmpRulesVersion);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
