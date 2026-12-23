package com.consentwise.app.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile ConsentWiseDao _consentWiseDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `scans` (`scanId` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `androidApi` INTEGER NOT NULL, `scope` TEXT, `comparedVersion` TEXT, `completionStatus` TEXT, `resolvedPairs` INTEGER NOT NULL, `eligiblePairs` INTEGER NOT NULL, `syntheticDemo` INTEGER NOT NULL, PRIMARY KEY(`scanId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `applications` (`scanId` TEXT NOT NULL, `packageName` TEXT NOT NULL, `label` TEXT, `versionCode` INTEGER NOT NULL, `category` TEXT, `lastUpdateTime` INTEGER NOT NULL, PRIMARY KEY(`scanId`, `packageName`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `permissions` (`scanId` TEXT NOT NULL, `packageName` TEXT NOT NULL, `permissionName` TEXT NOT NULL, `requested` INTEGER NOT NULL, `grantStatus` TEXT, `necessityLabel` TEXT, PRIMARY KEY(`scanId`, `packageName`, `permissionName`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `visibility_checks` (`scanId` TEXT NOT NULL, `sourcePackage` TEXT NOT NULL, `targetPackage` TEXT NOT NULL, `status` TEXT, `method` TEXT, `reason` TEXT, PRIMARY KEY(`scanId`, `sourcePackage`, `targetPackage`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `evidence` (`evidenceId` TEXT NOT NULL, `scanId` TEXT, `sourcePackage` TEXT, `targetPackage` TEXT, `versionCode` INTEGER NOT NULL, `mechanism` TEXT, `targetCapability` TEXT, `evidenceSource` TEXT, `hash` TEXT, PRIMARY KEY(`evidenceId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `assessments` (`scanId` TEXT NOT NULL, `sourcePackage` TEXT NOT NULL, `score` REAL, `coveragePercent` REAL NOT NULL, `resolvedCount` INTEGER NOT NULL, `eligibleCount` INTEGER NOT NULL, `sensitivityWeight` INTEGER NOT NULL, `evidenceSummary` TEXT, `caveats` TEXT, `rulesVersion` TEXT, PRIMARY KEY(`scanId`, `sourcePackage`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f73d19c553b30129b467b1b7b82f6c68')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `scans`");
        db.execSQL("DROP TABLE IF EXISTS `applications`");
        db.execSQL("DROP TABLE IF EXISTS `permissions`");
        db.execSQL("DROP TABLE IF EXISTS `visibility_checks`");
        db.execSQL("DROP TABLE IF EXISTS `evidence`");
        db.execSQL("DROP TABLE IF EXISTS `assessments`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsScans = new HashMap<String, TableInfo.Column>(9);
        _columnsScans.put("scanId", new TableInfo.Column("scanId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScans.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScans.put("androidApi", new TableInfo.Column("androidApi", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScans.put("scope", new TableInfo.Column("scope", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScans.put("comparedVersion", new TableInfo.Column("comparedVersion", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScans.put("completionStatus", new TableInfo.Column("completionStatus", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScans.put("resolvedPairs", new TableInfo.Column("resolvedPairs", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScans.put("eligiblePairs", new TableInfo.Column("eligiblePairs", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScans.put("syntheticDemo", new TableInfo.Column("syntheticDemo", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysScans = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesScans = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoScans = new TableInfo("scans", _columnsScans, _foreignKeysScans, _indicesScans);
        final TableInfo _existingScans = TableInfo.read(db, "scans");
        if (!_infoScans.equals(_existingScans)) {
          return new RoomOpenHelper.ValidationResult(false, "scans(com.consentwise.app.database.ScanEntity).\n"
                  + " Expected:\n" + _infoScans + "\n"
                  + " Found:\n" + _existingScans);
        }
        final HashMap<String, TableInfo.Column> _columnsApplications = new HashMap<String, TableInfo.Column>(6);
        _columnsApplications.put("scanId", new TableInfo.Column("scanId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsApplications.put("packageName", new TableInfo.Column("packageName", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsApplications.put("label", new TableInfo.Column("label", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsApplications.put("versionCode", new TableInfo.Column("versionCode", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsApplications.put("category", new TableInfo.Column("category", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsApplications.put("lastUpdateTime", new TableInfo.Column("lastUpdateTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysApplications = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesApplications = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoApplications = new TableInfo("applications", _columnsApplications, _foreignKeysApplications, _indicesApplications);
        final TableInfo _existingApplications = TableInfo.read(db, "applications");
        if (!_infoApplications.equals(_existingApplications)) {
          return new RoomOpenHelper.ValidationResult(false, "applications(com.consentwise.app.database.ApplicationEntity).\n"
                  + " Expected:\n" + _infoApplications + "\n"
                  + " Found:\n" + _existingApplications);
        }
        final HashMap<String, TableInfo.Column> _columnsPermissions = new HashMap<String, TableInfo.Column>(6);
        _columnsPermissions.put("scanId", new TableInfo.Column("scanId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPermissions.put("packageName", new TableInfo.Column("packageName", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPermissions.put("permissionName", new TableInfo.Column("permissionName", "TEXT", true, 3, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPermissions.put("requested", new TableInfo.Column("requested", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPermissions.put("grantStatus", new TableInfo.Column("grantStatus", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPermissions.put("necessityLabel", new TableInfo.Column("necessityLabel", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPermissions = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPermissions = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPermissions = new TableInfo("permissions", _columnsPermissions, _foreignKeysPermissions, _indicesPermissions);
        final TableInfo _existingPermissions = TableInfo.read(db, "permissions");
        if (!_infoPermissions.equals(_existingPermissions)) {
          return new RoomOpenHelper.ValidationResult(false, "permissions(com.consentwise.app.database.PermissionEntity).\n"
                  + " Expected:\n" + _infoPermissions + "\n"
                  + " Found:\n" + _existingPermissions);
        }
        final HashMap<String, TableInfo.Column> _columnsVisibilityChecks = new HashMap<String, TableInfo.Column>(6);
        _columnsVisibilityChecks.put("scanId", new TableInfo.Column("scanId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisibilityChecks.put("sourcePackage", new TableInfo.Column("sourcePackage", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisibilityChecks.put("targetPackage", new TableInfo.Column("targetPackage", "TEXT", true, 3, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisibilityChecks.put("status", new TableInfo.Column("status", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisibilityChecks.put("method", new TableInfo.Column("method", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisibilityChecks.put("reason", new TableInfo.Column("reason", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysVisibilityChecks = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesVisibilityChecks = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoVisibilityChecks = new TableInfo("visibility_checks", _columnsVisibilityChecks, _foreignKeysVisibilityChecks, _indicesVisibilityChecks);
        final TableInfo _existingVisibilityChecks = TableInfo.read(db, "visibility_checks");
        if (!_infoVisibilityChecks.equals(_existingVisibilityChecks)) {
          return new RoomOpenHelper.ValidationResult(false, "visibility_checks(com.consentwise.app.database.VisibilityCheckEntity).\n"
                  + " Expected:\n" + _infoVisibilityChecks + "\n"
                  + " Found:\n" + _existingVisibilityChecks);
        }
        final HashMap<String, TableInfo.Column> _columnsEvidence = new HashMap<String, TableInfo.Column>(9);
        _columnsEvidence.put("evidenceId", new TableInfo.Column("evidenceId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvidence.put("scanId", new TableInfo.Column("scanId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvidence.put("sourcePackage", new TableInfo.Column("sourcePackage", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvidence.put("targetPackage", new TableInfo.Column("targetPackage", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvidence.put("versionCode", new TableInfo.Column("versionCode", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvidence.put("mechanism", new TableInfo.Column("mechanism", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvidence.put("targetCapability", new TableInfo.Column("targetCapability", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvidence.put("evidenceSource", new TableInfo.Column("evidenceSource", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvidence.put("hash", new TableInfo.Column("hash", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysEvidence = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesEvidence = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoEvidence = new TableInfo("evidence", _columnsEvidence, _foreignKeysEvidence, _indicesEvidence);
        final TableInfo _existingEvidence = TableInfo.read(db, "evidence");
        if (!_infoEvidence.equals(_existingEvidence)) {
          return new RoomOpenHelper.ValidationResult(false, "evidence(com.consentwise.app.database.EvidenceEntity).\n"
                  + " Expected:\n" + _infoEvidence + "\n"
                  + " Found:\n" + _existingEvidence);
        }
        final HashMap<String, TableInfo.Column> _columnsAssessments = new HashMap<String, TableInfo.Column>(10);
        _columnsAssessments.put("scanId", new TableInfo.Column("scanId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssessments.put("sourcePackage", new TableInfo.Column("sourcePackage", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssessments.put("score", new TableInfo.Column("score", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssessments.put("coveragePercent", new TableInfo.Column("coveragePercent", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssessments.put("resolvedCount", new TableInfo.Column("resolvedCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssessments.put("eligibleCount", new TableInfo.Column("eligibleCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssessments.put("sensitivityWeight", new TableInfo.Column("sensitivityWeight", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssessments.put("evidenceSummary", new TableInfo.Column("evidenceSummary", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssessments.put("caveats", new TableInfo.Column("caveats", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssessments.put("rulesVersion", new TableInfo.Column("rulesVersion", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAssessments = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAssessments = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAssessments = new TableInfo("assessments", _columnsAssessments, _foreignKeysAssessments, _indicesAssessments);
        final TableInfo _existingAssessments = TableInfo.read(db, "assessments");
        if (!_infoAssessments.equals(_existingAssessments)) {
          return new RoomOpenHelper.ValidationResult(false, "assessments(com.consentwise.app.database.AssessmentEntity).\n"
                  + " Expected:\n" + _infoAssessments + "\n"
                  + " Found:\n" + _existingAssessments);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "f73d19c553b30129b467b1b7b82f6c68", "860acfa39b2cc401b06923df125ca0c9");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "scans","applications","permissions","visibility_checks","evidence","assessments");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `scans`");
      _db.execSQL("DELETE FROM `applications`");
      _db.execSQL("DELETE FROM `permissions`");
      _db.execSQL("DELETE FROM `visibility_checks`");
      _db.execSQL("DELETE FROM `evidence`");
      _db.execSQL("DELETE FROM `assessments`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(ConsentWiseDao.class, ConsentWiseDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public ConsentWiseDao consentWiseDao() {
    if (_consentWiseDao != null) {
      return _consentWiseDao;
    } else {
      synchronized(this) {
        if(_consentWiseDao == null) {
          _consentWiseDao = new ConsentWiseDao_Impl(this);
        }
        return _consentWiseDao;
      }
    }
  }
}
