package androidx.p004work.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p004work.Data;
import androidx.p004work.impl.model.Dependency;
import androidx.p004work.impl.model.DependencyDao;
import androidx.p004work.impl.model.Preference;
import androidx.p004work.impl.model.PreferenceDao;
import androidx.p004work.impl.model.RawWorkInfoDao;
import androidx.p004work.impl.model.SystemIdInfo;
import androidx.p004work.impl.model.SystemIdInfoDao;
import androidx.p004work.impl.model.WorkName;
import androidx.p004work.impl.model.WorkNameDao;
import androidx.p004work.impl.model.WorkProgress;
import androidx.p004work.impl.model.WorkProgressDao;
import androidx.p004work.impl.model.WorkSpec;
import androidx.p004work.impl.model.WorkSpecDao;
import androidx.p004work.impl.model.WorkTag;
import androidx.p004work.impl.model.WorkTagDao;
import androidx.p004work.impl.model.WorkTypeConverters;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.i;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import o2.c;
import p2.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@TypeConverters({Data.class, WorkTypeConverters.class})
@Database(entities = {Dependency.class, WorkSpec.class, WorkTag.class, SystemIdInfo.class, WorkName.class, WorkProgress.class, Preference.class}, version = 12)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class WorkDatabase extends RoomDatabase {
    private static final String PRUNE_SQL_FORMAT_PREFIX = "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < ";
    private static final String PRUNE_SQL_FORMAT_SUFFIX = " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    private static final long PRUNE_THRESHOLD_MILLIS = TimeUnit.DAYS.toMillis(1);

    @NonNull
    public static WorkDatabase create(@NonNull final Context context, @NonNull Executor executor, boolean z10) {
        RoomDatabase.a aVarA;
        if (z10) {
            aVarA = new RoomDatabase.a(context, WorkDatabase.class, null);
            aVarA.f3279h = true;
        } else {
            aVarA = i.a(context, WorkDatabase.class, WorkDatabasePathHelper.getWorkDatabaseName());
            aVarA.f3278g = new c.InterfaceC0169c() { // from class: androidx.work.impl.WorkDatabase.1
                @Override // o2.c.InterfaceC0169c
                @NonNull
                public c create(@NonNull c.b bVar) {
                    c.b.a aVarA2 = c.b.a(context);
                    aVarA2.f14964b = bVar.f14960b;
                    aVarA2.f14965c = bVar.f14961c;
                    aVarA2.f14966d = true;
                    c.b bVarA = aVarA2.a();
                    return new b(bVarA.f14959a, bVarA.f14960b, bVarA.f14961c, bVarA.f14962d);
                }
            };
        }
        aVarA.f3276e = executor;
        RoomDatabase.b bVarGenerateCleanupCallback = generateCleanupCallback();
        if (aVarA.f3275d == null) {
            aVarA.f3275d = new ArrayList<>();
        }
        aVarA.f3275d.add(bVarGenerateCleanupCallback);
        aVarA.a(WorkDatabaseMigrations.MIGRATION_1_2);
        aVarA.a(new WorkDatabaseMigrations.RescheduleMigration(context, 2, 3));
        aVarA.a(WorkDatabaseMigrations.MIGRATION_3_4);
        aVarA.a(WorkDatabaseMigrations.MIGRATION_4_5);
        aVarA.a(new WorkDatabaseMigrations.RescheduleMigration(context, 5, 6));
        aVarA.a(WorkDatabaseMigrations.MIGRATION_6_7);
        aVarA.a(WorkDatabaseMigrations.MIGRATION_7_8);
        aVarA.a(WorkDatabaseMigrations.MIGRATION_8_9);
        aVarA.a(new WorkDatabaseMigrations.WorkMigration9To10(context));
        aVarA.a(new WorkDatabaseMigrations.RescheduleMigration(context, 10, 11));
        aVarA.a(WorkDatabaseMigrations.MIGRATION_11_12);
        aVarA.f3281j = false;
        aVarA.f3282k = true;
        return (WorkDatabase) aVarA.b();
    }

    public static RoomDatabase.b generateCleanupCallback() {
        return new RoomDatabase.b() { // from class: androidx.work.impl.WorkDatabase.2
            @Override // androidx.room.RoomDatabase.b
            public void onOpen(@NonNull o2.b bVar) {
                super.onOpen(bVar);
                bVar.a();
                try {
                    bVar.b(WorkDatabase.getPruneSQL());
                    bVar.e();
                } finally {
                    bVar.g();
                }
            }
        };
    }

    public static long getPruneDate() {
        return System.currentTimeMillis() - PRUNE_THRESHOLD_MILLIS;
    }

    @NonNull
    public static String getPruneSQL() {
        return PRUNE_SQL_FORMAT_PREFIX + getPruneDate() + PRUNE_SQL_FORMAT_SUFFIX;
    }

    @NonNull
    public abstract DependencyDao dependencyDao();

    @NonNull
    public abstract PreferenceDao preferenceDao();

    @NonNull
    public abstract RawWorkInfoDao rawWorkInfoDao();

    @NonNull
    public abstract SystemIdInfoDao systemIdInfoDao();

    @NonNull
    public abstract WorkNameDao workNameDao();

    @NonNull
    public abstract WorkProgressDao workProgressDao();

    @NonNull
    public abstract WorkSpecDao workSpecDao();

    @NonNull
    public abstract WorkTagDao workTagDao();
}
