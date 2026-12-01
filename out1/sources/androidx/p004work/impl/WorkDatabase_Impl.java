package androidx.p004work.impl;

import android.taobao.windvane.jsbridge.WVPluginManager;
import androidx.p004work.impl.model.DependencyDao;
import androidx.p004work.impl.model.DependencyDao_Impl;
import androidx.p004work.impl.model.PreferenceDao;
import androidx.p004work.impl.model.PreferenceDao_Impl;
import androidx.p004work.impl.model.RawWorkInfoDao;
import androidx.p004work.impl.model.RawWorkInfoDao_Impl;
import androidx.p004work.impl.model.SystemIdInfoDao;
import androidx.p004work.impl.model.SystemIdInfoDao_Impl;
import androidx.p004work.impl.model.WorkNameDao;
import androidx.p004work.impl.model.WorkNameDao_Impl;
import androidx.p004work.impl.model.WorkProgressDao;
import androidx.p004work.impl.model.WorkProgressDao_Impl;
import androidx.p004work.impl.model.WorkSpecDao;
import androidx.p004work.impl.model.WorkSpecDao_Impl;
import androidx.p004work.impl.model.WorkTagDao;
import androidx.p004work.impl.model.WorkTagDao_Impl;
import androidx.room.RoomDatabase;
import androidx.room.h;
import androidx.room.k;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import n2.d;
import o2.b;
import o2.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    private volatile DependencyDao _dependencyDao;
    private volatile PreferenceDao _preferenceDao;
    private volatile RawWorkInfoDao _rawWorkInfoDao;
    private volatile SystemIdInfoDao _systemIdInfoDao;
    private volatile WorkNameDao _workNameDao;
    private volatile WorkProgressDao _workProgressDao;
    private volatile WorkSpecDao _workSpecDao;
    private volatile WorkTagDao _workTagDao;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        b bVarY = super.getOpenHelper().Y();
        try {
            super.beginTransaction();
            bVarY.b("PRAGMA defer_foreign_keys = TRUE");
            bVarY.b("DELETE FROM `Dependency`");
            bVarY.b("DELETE FROM `WorkSpec`");
            bVarY.b("DELETE FROM `WorkTag`");
            bVarY.b("DELETE FROM `SystemIdInfo`");
            bVarY.b("DELETE FROM `WorkName`");
            bVarY.b("DELETE FROM `WorkProgress`");
            bVarY.b("DELETE FROM `Preference`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            bVarY.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!bVarY.c0()) {
                bVarY.b("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public h createInvalidationTracker() {
        return new h(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.RoomDatabase
    public c createOpenHelper(androidx.room.c cVar) {
        k kVar = new k(cVar, new k.a(12) { // from class: androidx.work.impl.WorkDatabase_Impl.1
            @Override // androidx.room.k.a
            public void createAllTables(b bVar) {
                bVar.b("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                bVar.b("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
                bVar.b("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
                bVar.b("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
                bVar.b("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
                bVar.b("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
                bVar.b("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                bVar.b("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
                bVar.b("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                bVar.b("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                bVar.b("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
                bVar.b("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                bVar.b("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                bVar.b("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                bVar.b("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
            }

            @Override // androidx.room.k.a
            public void dropAllTables(b bVar) {
                bVar.b("DROP TABLE IF EXISTS `Dependency`");
                bVar.b("DROP TABLE IF EXISTS `WorkSpec`");
                bVar.b("DROP TABLE IF EXISTS `WorkTag`");
                bVar.b("DROP TABLE IF EXISTS `SystemIdInfo`");
                bVar.b("DROP TABLE IF EXISTS `WorkName`");
                bVar.b("DROP TABLE IF EXISTS `WorkProgress`");
                bVar.b("DROP TABLE IF EXISTS `Preference`");
                if (((RoomDatabase) WorkDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) WorkDatabase_Impl.this).mCallbacks.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((RoomDatabase.b) ((RoomDatabase) WorkDatabase_Impl.this).mCallbacks.get(i10)).onDestructiveMigration(bVar);
                    }
                }
            }

            @Override // androidx.room.k.a
            public void onCreate(b bVar) {
                if (((RoomDatabase) WorkDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) WorkDatabase_Impl.this).mCallbacks.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((RoomDatabase.b) ((RoomDatabase) WorkDatabase_Impl.this).mCallbacks.get(i10)).onCreate(bVar);
                    }
                }
            }

            @Override // androidx.room.k.a
            public void onOpen(b bVar) {
                ((RoomDatabase) WorkDatabase_Impl.this).mDatabase = bVar;
                bVar.b("PRAGMA foreign_keys = ON");
                WorkDatabase_Impl.this.internalInitInvalidationTracker(bVar);
                if (((RoomDatabase) WorkDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) WorkDatabase_Impl.this).mCallbacks.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((RoomDatabase.b) ((RoomDatabase) WorkDatabase_Impl.this).mCallbacks.get(i10)).onOpen(bVar);
                    }
                }
            }

            @Override // androidx.room.k.a
            public void onPreMigrate(b bVar) {
                n2.b.a(bVar);
            }

            @Override // androidx.room.k.a
            public k.b onValidateSchema(b bVar) {
                HashMap map = new HashMap(2);
                map.put("work_spec_id", new d.a("work_spec_id", "TEXT", true, 1, null, 1));
                map.put("prerequisite_id", new d.a("prerequisite_id", "TEXT", true, 2, null, 1));
                HashSet hashSet = new HashSet(2);
                hashSet.add(new d.b("WorkSpec", "CASCADE", Arrays.asList("work_spec_id"), "CASCADE", Arrays.asList("id")));
                hashSet.add(new d.b("WorkSpec", "CASCADE", Arrays.asList("prerequisite_id"), "CASCADE", Arrays.asList("id")));
                HashSet hashSet2 = new HashSet(2);
                hashSet2.add(new d.C0165d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), null));
                hashSet2.add(new d.C0165d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), null));
                d dVar = new d("Dependency", map, hashSet, hashSet2);
                d dVarA = d.a(bVar, "Dependency");
                if (!dVar.equals(dVarA)) {
                    return new k.b(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + dVar + "\n Found:\n" + dVarA);
                }
                HashMap map2 = new HashMap(25);
                map2.put("id", new d.a("id", "TEXT", true, 1, null, 1));
                map2.put("state", new d.a("state", "INTEGER", true, 0, null, 1));
                map2.put("worker_class_name", new d.a("worker_class_name", "TEXT", true, 0, null, 1));
                map2.put("input_merger_class_name", new d.a("input_merger_class_name", "TEXT", false, 0, null, 1));
                map2.put("input", new d.a("input", "BLOB", true, 0, null, 1));
                map2.put("output", new d.a("output", "BLOB", true, 0, null, 1));
                map2.put("initial_delay", new d.a("initial_delay", "INTEGER", true, 0, null, 1));
                map2.put("interval_duration", new d.a("interval_duration", "INTEGER", true, 0, null, 1));
                map2.put("flex_duration", new d.a("flex_duration", "INTEGER", true, 0, null, 1));
                map2.put("run_attempt_count", new d.a("run_attempt_count", "INTEGER", true, 0, null, 1));
                map2.put("backoff_policy", new d.a("backoff_policy", "INTEGER", true, 0, null, 1));
                map2.put("backoff_delay_duration", new d.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
                map2.put("period_start_time", new d.a("period_start_time", "INTEGER", true, 0, null, 1));
                map2.put("minimum_retention_duration", new d.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
                map2.put("schedule_requested_at", new d.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
                map2.put("run_in_foreground", new d.a("run_in_foreground", "INTEGER", true, 0, null, 1));
                map2.put("out_of_quota_policy", new d.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
                map2.put("required_network_type", new d.a("required_network_type", "INTEGER", false, 0, null, 1));
                map2.put("requires_charging", new d.a("requires_charging", "INTEGER", true, 0, null, 1));
                map2.put("requires_device_idle", new d.a("requires_device_idle", "INTEGER", true, 0, null, 1));
                map2.put("requires_battery_not_low", new d.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
                map2.put("requires_storage_not_low", new d.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
                map2.put("trigger_content_update_delay", new d.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
                map2.put("trigger_max_content_delay", new d.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
                map2.put("content_uri_triggers", new d.a("content_uri_triggers", "BLOB", false, 0, null, 1));
                HashSet hashSet3 = new HashSet(0);
                HashSet hashSet4 = new HashSet(2);
                hashSet4.add(new d.C0165d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), null));
                hashSet4.add(new d.C0165d("index_WorkSpec_period_start_time", false, Arrays.asList("period_start_time"), null));
                d dVar2 = new d("WorkSpec", map2, hashSet3, hashSet4);
                d dVarA2 = d.a(bVar, "WorkSpec");
                if (!dVar2.equals(dVarA2)) {
                    return new k.b(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + dVar2 + "\n Found:\n" + dVarA2);
                }
                HashMap map3 = new HashMap(2);
                map3.put("tag", new d.a("tag", "TEXT", true, 1, null, 1));
                map3.put("work_spec_id", new d.a("work_spec_id", "TEXT", true, 2, null, 1));
                HashSet hashSet5 = new HashSet(1);
                hashSet5.add(new d.b("WorkSpec", "CASCADE", Arrays.asList("work_spec_id"), "CASCADE", Arrays.asList("id")));
                HashSet hashSet6 = new HashSet(1);
                hashSet6.add(new d.C0165d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), null));
                d dVar3 = new d("WorkTag", map3, hashSet5, hashSet6);
                d dVarA3 = d.a(bVar, "WorkTag");
                if (!dVar3.equals(dVarA3)) {
                    return new k.b(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + dVar3 + "\n Found:\n" + dVarA3);
                }
                HashMap map4 = new HashMap(2);
                map4.put("work_spec_id", new d.a("work_spec_id", "TEXT", true, 1, null, 1));
                map4.put("system_id", new d.a("system_id", "INTEGER", true, 0, null, 1));
                HashSet hashSet7 = new HashSet(1);
                hashSet7.add(new d.b("WorkSpec", "CASCADE", Arrays.asList("work_spec_id"), "CASCADE", Arrays.asList("id")));
                d dVar4 = new d("SystemIdInfo", map4, hashSet7, new HashSet(0));
                d dVarA4 = d.a(bVar, "SystemIdInfo");
                if (!dVar4.equals(dVarA4)) {
                    return new k.b(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + dVar4 + "\n Found:\n" + dVarA4);
                }
                HashMap map5 = new HashMap(2);
                map5.put(WVPluginManager.KEY_NAME, new d.a(WVPluginManager.KEY_NAME, "TEXT", true, 1, null, 1));
                map5.put("work_spec_id", new d.a("work_spec_id", "TEXT", true, 2, null, 1));
                HashSet hashSet8 = new HashSet(1);
                hashSet8.add(new d.b("WorkSpec", "CASCADE", Arrays.asList("work_spec_id"), "CASCADE", Arrays.asList("id")));
                HashSet hashSet9 = new HashSet(1);
                hashSet9.add(new d.C0165d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), null));
                d dVar5 = new d("WorkName", map5, hashSet8, hashSet9);
                d dVarA5 = d.a(bVar, "WorkName");
                if (!dVar5.equals(dVarA5)) {
                    return new k.b(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + dVar5 + "\n Found:\n" + dVarA5);
                }
                HashMap map6 = new HashMap(2);
                map6.put("work_spec_id", new d.a("work_spec_id", "TEXT", true, 1, null, 1));
                map6.put("progress", new d.a("progress", "BLOB", true, 0, null, 1));
                HashSet hashSet10 = new HashSet(1);
                hashSet10.add(new d.b("WorkSpec", "CASCADE", Arrays.asList("work_spec_id"), "CASCADE", Arrays.asList("id")));
                d dVar6 = new d("WorkProgress", map6, hashSet10, new HashSet(0));
                d dVarA6 = d.a(bVar, "WorkProgress");
                if (!dVar6.equals(dVarA6)) {
                    return new k.b(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + dVar6 + "\n Found:\n" + dVarA6);
                }
                HashMap map7 = new HashMap(2);
                map7.put("key", new d.a("key", "TEXT", true, 1, null, 1));
                map7.put("long_value", new d.a("long_value", "INTEGER", false, 0, null, 1));
                d dVar7 = new d("Preference", map7, new HashSet(0), new HashSet(0));
                d dVarA7 = d.a(bVar, "Preference");
                if (dVar7.equals(dVarA7)) {
                    return new k.b(true, null);
                }
                return new k.b(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + dVar7 + "\n Found:\n" + dVarA7);
            }

            @Override // androidx.room.k.a
            public void onPostMigrate(b bVar) {
            }
        }, "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6");
        c.b.a aVarA = c.b.a(cVar.f3287b);
        aVarA.f14964b = cVar.f3288c;
        aVarA.f14965c = kVar;
        return cVar.f3286a.create(aVarA.a());
    }

    @Override // androidx.p004work.impl.WorkDatabase
    public DependencyDao dependencyDao() {
        DependencyDao dependencyDao;
        if (this._dependencyDao != null) {
            return this._dependencyDao;
        }
        synchronized (this) {
            try {
                if (this._dependencyDao == null) {
                    this._dependencyDao = new DependencyDao_Impl(this);
                }
                dependencyDao = this._dependencyDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dependencyDao;
    }

    @Override // androidx.p004work.impl.WorkDatabase
    public PreferenceDao preferenceDao() {
        PreferenceDao preferenceDao;
        if (this._preferenceDao != null) {
            return this._preferenceDao;
        }
        synchronized (this) {
            try {
                if (this._preferenceDao == null) {
                    this._preferenceDao = new PreferenceDao_Impl(this);
                }
                preferenceDao = this._preferenceDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return preferenceDao;
    }

    @Override // androidx.p004work.impl.WorkDatabase
    public RawWorkInfoDao rawWorkInfoDao() {
        RawWorkInfoDao rawWorkInfoDao;
        if (this._rawWorkInfoDao != null) {
            return this._rawWorkInfoDao;
        }
        synchronized (this) {
            try {
                if (this._rawWorkInfoDao == null) {
                    this._rawWorkInfoDao = new RawWorkInfoDao_Impl(this);
                }
                rawWorkInfoDao = this._rawWorkInfoDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rawWorkInfoDao;
    }

    @Override // androidx.p004work.impl.WorkDatabase
    public SystemIdInfoDao systemIdInfoDao() {
        SystemIdInfoDao systemIdInfoDao;
        if (this._systemIdInfoDao != null) {
            return this._systemIdInfoDao;
        }
        synchronized (this) {
            try {
                if (this._systemIdInfoDao == null) {
                    this._systemIdInfoDao = new SystemIdInfoDao_Impl(this);
                }
                systemIdInfoDao = this._systemIdInfoDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return systemIdInfoDao;
    }

    @Override // androidx.p004work.impl.WorkDatabase
    public WorkNameDao workNameDao() {
        WorkNameDao workNameDao;
        if (this._workNameDao != null) {
            return this._workNameDao;
        }
        synchronized (this) {
            try {
                if (this._workNameDao == null) {
                    this._workNameDao = new WorkNameDao_Impl(this);
                }
                workNameDao = this._workNameDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return workNameDao;
    }

    @Override // androidx.p004work.impl.WorkDatabase
    public WorkProgressDao workProgressDao() {
        WorkProgressDao workProgressDao;
        if (this._workProgressDao != null) {
            return this._workProgressDao;
        }
        synchronized (this) {
            try {
                if (this._workProgressDao == null) {
                    this._workProgressDao = new WorkProgressDao_Impl(this);
                }
                workProgressDao = this._workProgressDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return workProgressDao;
    }

    @Override // androidx.p004work.impl.WorkDatabase
    public WorkSpecDao workSpecDao() {
        WorkSpecDao workSpecDao;
        if (this._workSpecDao != null) {
            return this._workSpecDao;
        }
        synchronized (this) {
            try {
                if (this._workSpecDao == null) {
                    this._workSpecDao = new WorkSpecDao_Impl(this);
                }
                workSpecDao = this._workSpecDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return workSpecDao;
    }

    @Override // androidx.p004work.impl.WorkDatabase
    public WorkTagDao workTagDao() {
        WorkTagDao workTagDao;
        if (this._workTagDao != null) {
            return this._workTagDao;
        }
        synchronized (this) {
            try {
                if (this._workTagDao == null) {
                    this._workTagDao = new WorkTagDao_Impl(this);
                }
                workTagDao = this._workTagDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return workTagDao;
    }
}
