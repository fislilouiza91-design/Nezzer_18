package com.braintreepayments.api;

import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import com.facebook.AuthenticationTokenClaims;
import com.taobao.accs.connection.ConnectionServiceManager;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class AnalyticsDatabase_Impl extends AnalyticsDatabase {
    public volatile j c;

    @Override // com.braintreepayments.api.AnalyticsDatabase
    public final g a() {
        j jVar;
        if (this.c != null) {
            return this.c;
        }
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = new j(this);
                }
                jVar = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    public final void clearAllTables() {
        super.assertNotMainThread();
        o2.b bVarY = super.getOpenHelper().Y();
        try {
            super.beginTransaction();
            bVarY.b("DELETE FROM `analytics_event`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            bVarY.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!bVarY.c0()) {
                bVarY.b("VACUUM");
            }
        }
    }

    public final androidx.room.h createInvalidationTracker() {
        return new androidx.room.h(this, new HashMap(0), new HashMap(0), new String[]{"analytics_event"});
    }

    public final o2.c createOpenHelper(androidx.room.c cVar) {
        androidx.room.k kVar = new androidx.room.k(cVar, new a(), "be2819613b2d28975a74cd80ed788cd5", "ca942fe81090897f832e6cb9a393c469");
        o2.c.b.a aVarA = o2.c.b.a(cVar.b);
        aVarA.b = cVar.c;
        aVarA.c = kVar;
        return cVar.a.create(aVarA.a());
    }

    public final List<m2.b> getAutoMigrations(@NonNull Map<Class<? extends m2.a>, m2.a> map) {
        return Arrays.asList(new b(1, 2), new c(2, 3), new d(3, 4), new e(4, 5));
    }

    public final Set<Class<? extends m2.a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(g.class, Collections.EMPTY_LIST);
        return map;
    }

    public class a extends androidx.room.k.a {
        public a() {
            super(5);
        }

        public final void createAllTables(o2.b bVar) {
            bVar.b("CREATE TABLE IF NOT EXISTS `analytics_event` (`name` TEXT NOT NULL, `paypal_context_id` TEXT, `link_type` TEXT, `timestamp` INTEGER NOT NULL, `venmo_installed` INTEGER NOT NULL DEFAULT 0, `is_vault` INTEGER NOT NULL DEFAULT 0, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
            bVar.b("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            bVar.b("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'be2819613b2d28975a74cd80ed788cd5')");
        }

        public final void dropAllTables(o2.b bVar) {
            bVar.b("DROP TABLE IF EXISTS `analytics_event`");
            AnalyticsDatabase_Impl analyticsDatabase_Impl = AnalyticsDatabase_Impl.this;
            if (((RoomDatabase) analyticsDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) analyticsDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) analyticsDatabase_Impl).mCallbacks.get(i)).onDestructiveMigration(bVar);
                }
            }
        }

        public final void onCreate(o2.b bVar) {
            AnalyticsDatabase_Impl analyticsDatabase_Impl = AnalyticsDatabase_Impl.this;
            if (((RoomDatabase) analyticsDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) analyticsDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) analyticsDatabase_Impl).mCallbacks.get(i)).onCreate(bVar);
                }
            }
        }

        public final void onOpen(o2.b bVar) {
            AnalyticsDatabase_Impl analyticsDatabase_Impl = AnalyticsDatabase_Impl.this;
            ((RoomDatabase) analyticsDatabase_Impl).mDatabase = bVar;
            analyticsDatabase_Impl.internalInitInvalidationTracker(bVar);
            if (((RoomDatabase) analyticsDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) analyticsDatabase_Impl).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.b) ((RoomDatabase) analyticsDatabase_Impl).mCallbacks.get(i)).onOpen(bVar);
                }
            }
        }

        public final void onPreMigrate(o2.b bVar) {
            n2.b.a(bVar);
        }

        public final androidx.room.k.b onValidateSchema(o2.b bVar) {
            HashMap map = new HashMap(7);
            map.put(AuthenticationTokenClaims.JSON_KEY_NAME, new n2.d.a(AuthenticationTokenClaims.JSON_KEY_NAME, "TEXT", true, 0, (String) null, 1));
            map.put("paypal_context_id", new n2.d.a("paypal_context_id", "TEXT", false, 0, (String) null, 1));
            map.put("link_type", new n2.d.a("link_type", "TEXT", false, 0, (String) null, 1));
            map.put("timestamp", new n2.d.a("timestamp", "INTEGER", true, 0, (String) null, 1));
            map.put("venmo_installed", new n2.d.a("venmo_installed", "INTEGER", true, 0, ConnectionServiceManager.TYPE_NONE, 1));
            map.put("is_vault", new n2.d.a("is_vault", "INTEGER", true, 0, ConnectionServiceManager.TYPE_NONE, 1));
            map.put("_id", new n2.d.a("_id", "INTEGER", true, 1, (String) null, 1));
            n2.d dVar = new n2.d("analytics_event", map, new HashSet(0), new HashSet(0));
            n2.d dVarA = n2.d.a(bVar, "analytics_event");
            if (dVar.equals(dVarA)) {
                return new androidx.room.k.b(true, (String) null);
            }
            return new androidx.room.k.b(false, "analytics_event(com.braintreepayments.api.AnalyticsEvent).\n Expected:\n" + dVar + "\n Found:\n" + dVarA);
        }

        public final void onPostMigrate(o2.b bVar) {
        }
    }
}
