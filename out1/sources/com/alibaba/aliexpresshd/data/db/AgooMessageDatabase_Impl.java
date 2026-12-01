package com.alibaba.aliexpresshd.data.db;

import androidx.room.RoomDatabase;
import androidx.room.k;
import com.alibaba.aliexpress.android.search.core.net.datasource.bean.TabBeanV2;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import n2.d;
import o2.b;
import o2.c;
import zf.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AgooMessageDatabase_Impl extends AgooMessageDatabase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile h f8138a;

    public class a extends k.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
            super(1);
        }

        @Override // androidx.room.k.a
        public final void createAllTables(b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "870562246")) {
                iSurgeon.surgeon$dispatch("870562246", new Object[]{this, bVar});
                return;
            }
            bVar.b("CREATE TABLE IF NOT EXISTS `agoo_push_message_table` (`message_id` TEXT NOT NULL, `notify_content_target_url` TEXT, `command` TEXT, `message_type` TEXT, `message_source` TEXT, `view_type` INTEGER, `template_type` TEXT, `title` TEXT, `text` TEXT, `sound` TEXT, `url` TEXT, `img` TEXT, `exts` TEXT, `content` TEXT, `recall_status` INTEGER, `recall_display_count` INTEGER, `recall_display_time` INTEGER, `recall_receive_time` INTEGER, `recall_priority` INTEGER, `recall_notify_id` INTEGER, PRIMARY KEY(`message_id`))");
            bVar.b("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            bVar.b("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"727e8a8bf18f19a8ad0d73ea9f124854\")");
        }

        @Override // androidx.room.k.a
        public final void dropAllTables(b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-791433479")) {
                iSurgeon.surgeon$dispatch("-791433479", new Object[]{this, bVar});
            } else {
                bVar.b("DROP TABLE IF EXISTS `agoo_push_message_table`");
            }
        }

        @Override // androidx.room.k.a
        public final void onCreate(b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-288545127")) {
                iSurgeon.surgeon$dispatch("-288545127", new Object[]{this, bVar});
                return;
            }
            AgooMessageDatabase_Impl agooMessageDatabase_Impl = AgooMessageDatabase_Impl.this;
            if (((RoomDatabase) agooMessageDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) agooMessageDatabase_Impl).mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((RoomDatabase.b) ((RoomDatabase) agooMessageDatabase_Impl).mCallbacks.get(i10)).onCreate(bVar);
                }
            }
        }

        @Override // androidx.room.k.a
        public final void onOpen(b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "807473355")) {
                iSurgeon.surgeon$dispatch("807473355", new Object[]{this, bVar});
                return;
            }
            AgooMessageDatabase_Impl agooMessageDatabase_Impl = AgooMessageDatabase_Impl.this;
            ((RoomDatabase) agooMessageDatabase_Impl).mDatabase = bVar;
            agooMessageDatabase_Impl.internalInitInvalidationTracker(bVar);
            if (((RoomDatabase) agooMessageDatabase_Impl).mCallbacks != null) {
                int size = ((RoomDatabase) agooMessageDatabase_Impl).mCallbacks.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((RoomDatabase.b) ((RoomDatabase) agooMessageDatabase_Impl).mCallbacks.get(i10)).onOpen(bVar);
                }
            }
        }

        @Override // androidx.room.k.a
        public final void validateMigration(b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1879934088")) {
                iSurgeon.surgeon$dispatch("-1879934088", new Object[]{this, bVar});
                return;
            }
            HashMap map = new HashMap(20);
            map.put("message_id", new d.a("message_id", 1, "TEXT", true));
            map.put("notify_content_target_url", new d.a("notify_content_target_url", 0, "TEXT", false));
            map.put("command", new d.a("command", 0, "TEXT", false));
            map.put("message_type", new d.a("message_type", 0, "TEXT", false));
            map.put("message_source", new d.a("message_source", 0, "TEXT", false));
            map.put("view_type", new d.a("view_type", 0, "INTEGER", false));
            map.put("template_type", new d.a("template_type", 0, "TEXT", false));
            map.put("title", new d.a("title", 0, "TEXT", false));
            map.put("text", new d.a("text", 0, "TEXT", false));
            map.put("sound", new d.a("sound", 0, "TEXT", false));
            map.put("url", new d.a("url", 0, "TEXT", false));
            map.put(TabBeanV2.TYPE_IMAGE, new d.a(TabBeanV2.TYPE_IMAGE, 0, "TEXT", false));
            map.put("exts", new d.a("exts", 0, "TEXT", false));
            map.put("content", new d.a("content", 0, "TEXT", false));
            map.put("recall_status", new d.a("recall_status", 0, "INTEGER", false));
            map.put("recall_display_count", new d.a("recall_display_count", 0, "INTEGER", false));
            map.put("recall_display_time", new d.a("recall_display_time", 0, "INTEGER", false));
            map.put("recall_receive_time", new d.a("recall_receive_time", 0, "INTEGER", false));
            map.put("recall_priority", new d.a("recall_priority", 0, "INTEGER", false));
            map.put("recall_notify_id", new d.a("recall_notify_id", 0, "INTEGER", false));
            d dVar = new d("agoo_push_message_table", map, new HashSet(0), new HashSet(0));
            d dVarA = d.a(bVar, "agoo_push_message_table");
            if (dVar.equals(dVarA)) {
                return;
            }
            throw new IllegalStateException("Migration didn't properly handle agoo_push_message_table(com.alibaba.aliexpresshd.data.model.AgooPushMessage).\n Expected:\n" + dVar + "\n Found:\n" + dVarA);
        }
    }

    @Override // com.alibaba.aliexpresshd.data.db.AgooMessageDatabase
    public final zf.a b() {
        h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1125126564")) {
            return (zf.a) iSurgeon.surgeon$dispatch("1125126564", new Object[]{this});
        }
        if (this.f8138a != null) {
            return this.f8138a;
        }
        synchronized (this) {
            try {
                if (this.f8138a == null) {
                    this.f8138a = new h(this);
                }
                hVar = this.f8138a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hVar;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561857883")) {
            iSurgeon.surgeon$dispatch("561857883", new Object[]{this});
            return;
        }
        super.assertNotMainThread();
        b bVarY = super.getOpenHelper().Y();
        try {
            super.beginTransaction();
            bVarY.b("DELETE FROM `agoo_push_message_table`");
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
    public final androidx.room.h createInvalidationTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1225043459") ? (androidx.room.h) iSurgeon.surgeon$dispatch("-1225043459", new Object[]{this}) : new androidx.room.h(this, new HashMap(), Collections.EMPTY_MAP, "agoo_push_message_table");
    }

    @Override // androidx.room.RoomDatabase
    public final c createOpenHelper(androidx.room.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "535713010")) {
            return (c) iSurgeon.surgeon$dispatch("535713010", new Object[]{this, cVar});
        }
        k kVar = new k(cVar, new a(), "727e8a8bf18f19a8ad0d73ea9f124854", "41b38fc872924cf2dde76ca4fdc74b28");
        c.b.a aVarA = c.b.a(cVar.f3287b);
        aVarA.f14964b = cVar.f3288c;
        aVarA.f14965c = kVar;
        return cVar.f3286a.create(aVarA.a());
    }
}
