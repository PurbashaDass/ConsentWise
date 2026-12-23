package com.consentwise.app.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Local SQLite database powered by Room.
 * Destructive migration is intentionally disabled to preserve actual scan history.
 */
@Database(
        entities = {
                ScanEntity.class,
                ApplicationEntity.class,
                PermissionEntity.class,
                VisibilityCheckEntity.class,
                EvidenceEntity.class,
                AssessmentEntity.class
        },
        version = 1,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;
    public static final ExecutorService DATABASE_EXECUTOR = Executors.newSingleThreadExecutor();

    public abstract ConsentWiseDao consentWiseDao();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "consentwise_local.db")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
