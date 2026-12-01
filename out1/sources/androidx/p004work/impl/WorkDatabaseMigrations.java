package androidx.p004work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p004work.impl.utils.IdGenerator;
import androidx.p004work.impl.utils.PreferenceUtils;
import m2.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class WorkDatabaseMigrations {
    private static final String CREATE_INDEX_PERIOD_START_TIME = "CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)";
    private static final String CREATE_OUT_OF_QUOTA_POLICY = "ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0";
    private static final String CREATE_PREFERENCE = "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))";
    private static final String CREATE_RUN_IN_FOREGROUND = "ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0";
    private static final String CREATE_SYSTEM_ID_INFO = "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";
    private static final String CREATE_WORK_PROGRESS = "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";
    public static final String INSERT_PREFERENCE = "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)";
    private static final String MIGRATE_ALARM_INFO_TO_SYSTEM_ID_INFO = "INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo";

    @NonNull
    public static b MIGRATION_3_4 = null;

    @NonNull
    public static b MIGRATION_4_5 = null;

    @NonNull
    public static b MIGRATION_6_7 = null;

    @NonNull
    public static b MIGRATION_7_8 = null;

    @NonNull
    public static b MIGRATION_8_9 = null;
    private static final String PERIODIC_WORK_SET_SCHEDULE_REQUESTED_AT = "UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0";
    private static final String REMOVE_ALARM_INFO = "DROP TABLE IF EXISTS alarmInfo";
    public static final int VERSION_1 = 1;
    public static final int VERSION_10 = 10;
    public static final int VERSION_11 = 11;
    public static final int VERSION_12 = 12;
    public static final int VERSION_2 = 2;
    public static final int VERSION_3 = 3;
    public static final int VERSION_4 = 4;
    public static final int VERSION_5 = 5;
    public static final int VERSION_6 = 6;
    public static final int VERSION_7 = 7;
    public static final int VERSION_8 = 8;
    public static final int VERSION_9 = 9;
    private static final String WORKSPEC_ADD_TRIGGER_MAX_CONTENT_DELAY = "ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1";
    private static final String WORKSPEC_ADD_TRIGGER_UPDATE_DELAY = "ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1";

    @NonNull
    public static b MIGRATION_1_2 = new b(1, 2) { // from class: androidx.work.impl.WorkDatabaseMigrations.1
        @Override // m2.b
        public void migrate(@NonNull o2.b bVar) {
            bVar.b(WorkDatabaseMigrations.CREATE_SYSTEM_ID_INFO);
            bVar.b(WorkDatabaseMigrations.MIGRATE_ALARM_INFO_TO_SYSTEM_ID_INFO);
            bVar.b(WorkDatabaseMigrations.REMOVE_ALARM_INFO);
            bVar.b("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    };

    @NonNull
    public static b MIGRATION_11_12 = new b(11, 12) { // from class: androidx.work.impl.WorkDatabaseMigrations.7
        @Override // m2.b
        public void migrate(@NonNull o2.b bVar) {
            bVar.b(WorkDatabaseMigrations.CREATE_OUT_OF_QUOTA_POLICY);
        }
    };

    public static class RescheduleMigration extends b {
        final Context mContext;

        public RescheduleMigration(@NonNull Context context, int i10, int i11) {
            super(i10, i11);
            this.mContext = context;
        }

        @Override // m2.b
        public void migrate(@NonNull o2.b bVar) {
            if (this.endVersion >= 10) {
                bVar.U(new Object[]{PreferenceUtils.KEY_RESCHEDULE_NEEDED, 1});
            } else {
                this.mContext.getSharedPreferences(PreferenceUtils.PREFERENCES_FILE_NAME, 0).edit().putBoolean(PreferenceUtils.KEY_RESCHEDULE_NEEDED, true).apply();
            }
        }
    }

    public static class WorkMigration9To10 extends b {
        final Context mContext;

        public WorkMigration9To10(@NonNull Context context) {
            super(9, 10);
            this.mContext = context;
        }

        @Override // m2.b
        public void migrate(@NonNull o2.b bVar) {
            bVar.b(WorkDatabaseMigrations.CREATE_PREFERENCE);
            PreferenceUtils.migrateLegacyPreferences(this.mContext, bVar);
            IdGenerator.migrateLegacyIdGenerator(this.mContext, bVar);
        }
    }

    static {
        int i10 = 4;
        MIGRATION_3_4 = new b(3, i10) { // from class: androidx.work.impl.WorkDatabaseMigrations.2
            @Override // m2.b
            public void migrate(@NonNull o2.b bVar) {
                if (Build.VERSION.SDK_INT >= 23) {
                    bVar.b(WorkDatabaseMigrations.PERIODIC_WORK_SET_SCHEDULE_REQUESTED_AT);
                }
            }
        };
        MIGRATION_4_5 = new b(i10, 5) { // from class: androidx.work.impl.WorkDatabaseMigrations.3
            @Override // m2.b
            public void migrate(@NonNull o2.b bVar) {
                bVar.b(WorkDatabaseMigrations.WORKSPEC_ADD_TRIGGER_UPDATE_DELAY);
                bVar.b(WorkDatabaseMigrations.WORKSPEC_ADD_TRIGGER_MAX_CONTENT_DELAY);
            }
        };
        int i11 = 7;
        MIGRATION_6_7 = new b(6, i11) { // from class: androidx.work.impl.WorkDatabaseMigrations.4
            @Override // m2.b
            public void migrate(@NonNull o2.b bVar) {
                bVar.b(WorkDatabaseMigrations.CREATE_WORK_PROGRESS);
            }
        };
        int i12 = 8;
        MIGRATION_7_8 = new b(i11, i12) { // from class: androidx.work.impl.WorkDatabaseMigrations.5
            @Override // m2.b
            public void migrate(@NonNull o2.b bVar) {
                bVar.b(WorkDatabaseMigrations.CREATE_INDEX_PERIOD_START_TIME);
            }
        };
        MIGRATION_8_9 = new b(i12, 9) { // from class: androidx.work.impl.WorkDatabaseMigrations.6
            @Override // m2.b
            public void migrate(@NonNull o2.b bVar) {
                bVar.b(WorkDatabaseMigrations.CREATE_RUN_IN_FOREGROUND);
            }
        };
    }

    private WorkDatabaseMigrations() {
    }
}
