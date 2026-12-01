package com.aliexpress.android.aeflash.reach;

import androidx.room.RoomDatabase;
import androidx.room.h;
import androidx.room.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import java.util.HashMap;
import java.util.HashSet;
import n2.d;
import o2.b;
import o2.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class TRDatabase_Impl extends TRDatabase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private volatile TRRuleConsumedTimeDAO _tRRuleConsumedTimeDAO;
    private volatile TRRuleDAO _tRRuleDAO;

    public void clearAllTables() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-672218352")) {
            iSurgeon.surgeon$dispatch("-672218352", new Object[]{this});
            return;
        }
        super.assertNotMainThread();
        b bVarY = super.getOpenHelper().Y();
        try {
            super.beginTransaction();
            bVarY.b("DELETE FROM `trrule`");
            bVarY.b("DELETE FROM `trrule_consume`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            bVarY.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!bVarY.c0()) {
                bVarY.b("VACUUM");
            }
        }
    }

    @Override // com.aliexpress.android.aeflash.reach.TRDatabase
    public TRRuleConsumedTimeDAO consumedTimeDAO() {
        TRRuleConsumedTimeDAO tRRuleConsumedTimeDAO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912271796")) {
            return (TRRuleConsumedTimeDAO) iSurgeon.surgeon$dispatch("-1912271796", new Object[]{this});
        }
        if (this._tRRuleConsumedTimeDAO != null) {
            return this._tRRuleConsumedTimeDAO;
        }
        synchronized (this) {
            try {
                if (this._tRRuleConsumedTimeDAO == null) {
                    this._tRRuleConsumedTimeDAO = new TRRuleConsumedTimeDAO_Impl(this);
                }
                tRRuleConsumedTimeDAO = this._tRRuleConsumedTimeDAO;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tRRuleConsumedTimeDAO;
    }

    public h createInvalidationTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-975694232") ? (h) iSurgeon.surgeon$dispatch("-975694232", new Object[]{this}) : new h(this, new HashMap(0), new HashMap(0), new String[]{TRRuleRemoteService.ORANGE_KEY_TRRULE, "trrule_consume"});
    }

    public c createOpenHelper(androidx.room.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476626279")) {
            return (c) iSurgeon.surgeon$dispatch("1476626279", new Object[]{this, cVar});
        }
        k kVar = new k(cVar, new k.a(4) { // from class: com.aliexpress.android.aeflash.reach.TRDatabase_Impl.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void createAllTables(b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1119911473")) {
                    iSurgeon2.surgeon$dispatch("1119911473", new Object[]{this, bVar});
                    return;
                }
                bVar.b("CREATE TABLE IF NOT EXISTS `trrule` (`activityId` TEXT NOT NULL, `scene` TEXT, `track` TEXT, `priority` INTEGER NOT NULL, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `times` INTEGER, `interval` INTEGER, `commandName` TEXT, `args` TEXT, PRIMARY KEY(`activityId`))");
                bVar.b("CREATE TABLE IF NOT EXISTS `trrule_consume` (`activityId` TEXT NOT NULL, `consumedFreq` INTEGER NOT NULL, `consumedTime` INTEGER NOT NULL, PRIMARY KEY(`activityId`))");
                bVar.b("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                bVar.b("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '76feae33cdaead810d885ea4ce0ffc9e')");
            }

            public void dropAllTables(b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "509383204")) {
                    iSurgeon2.surgeon$dispatch("509383204", new Object[]{this, bVar});
                } else {
                    bVar.b("DROP TABLE IF EXISTS `trrule`");
                    bVar.b("DROP TABLE IF EXISTS `trrule_consume`");
                }
            }

            public void onCreate(b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-555240306")) {
                    iSurgeon2.surgeon$dispatch("-555240306", new Object[]{this, bVar});
                } else if (((RoomDatabase) TRDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) TRDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.b) ((RoomDatabase) TRDatabase_Impl.this).mCallbacks.get(i)).onCreate(bVar);
                    }
                }
            }

            public void onOpen(b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "436246528")) {
                    iSurgeon2.surgeon$dispatch("436246528", new Object[]{this, bVar});
                    return;
                }
                ((RoomDatabase) TRDatabase_Impl.this).mDatabase = bVar;
                TRDatabase_Impl.this.internalInitInvalidationTracker(bVar);
                if (((RoomDatabase) TRDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) TRDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.b) ((RoomDatabase) TRDatabase_Impl.this).mCallbacks.get(i)).onOpen(bVar);
                    }
                }
            }

            public void onPostMigrate(b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1405869073")) {
                    iSurgeon2.surgeon$dispatch("-1405869073", new Object[]{this, bVar});
                }
            }

            public void onPreMigrate(b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-337348734")) {
                    iSurgeon2.surgeon$dispatch("-337348734", new Object[]{this, bVar});
                } else {
                    n2.b.a(bVar);
                }
            }

            public void validateMigration(b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1521471779")) {
                    iSurgeon2.surgeon$dispatch("1521471779", new Object[]{this, bVar});
                    return;
                }
                HashMap map = new HashMap(10);
                map.put("activityId", new d.a("activityId", 1, "TEXT", true));
                map.put("scene", new d.a("scene", 0, "TEXT", false));
                map.put(TrackConst.TRACK, new d.a(TrackConst.TRACK, 0, "TEXT", false));
                map.put("priority", new d.a("priority", 0, "INTEGER", true));
                map.put("startTime", new d.a("startTime", 0, "INTEGER", true));
                map.put("endTime", new d.a("endTime", 0, "INTEGER", true));
                map.put("times", new d.a("times", 0, "INTEGER", false));
                map.put("interval", new d.a("interval", 0, "INTEGER", false));
                map.put("commandName", new d.a("commandName", 0, "TEXT", false));
                map.put("args", new d.a("args", 0, "TEXT", false));
                d dVar = new d(TRRuleRemoteService.ORANGE_KEY_TRRULE, map, new HashSet(0), new HashSet(0));
                d dVarA = d.a(bVar, TRRuleRemoteService.ORANGE_KEY_TRRULE);
                if (!dVar.equals(dVarA)) {
                    throw new IllegalStateException("Migration didn't properly handle trrule(com.aliexpress.android.aeflash.reach.TRRule).\n Expected:\n" + dVar + "\n Found:\n" + dVarA);
                }
                HashMap map2 = new HashMap(3);
                map2.put("activityId", new d.a("activityId", 1, "TEXT", true));
                map2.put("consumedFreq", new d.a("consumedFreq", 0, "INTEGER", true));
                map2.put("consumedTime", new d.a("consumedTime", 0, "INTEGER", true));
                d dVar2 = new d("trrule_consume", map2, new HashSet(0), new HashSet(0));
                d dVarA2 = d.a(bVar, "trrule_consume");
                if (dVar2.equals(dVarA2)) {
                    return;
                }
                throw new IllegalStateException("Migration didn't properly handle trrule_consume(com.aliexpress.android.aeflash.reach.TRRuleConsumedTime).\n Expected:\n" + dVar2 + "\n Found:\n" + dVarA2);
            }
        }, "76feae33cdaead810d885ea4ce0ffc9e", "6ca290246abe27a665361ab1399ee2c3");
        c.b.a aVarA = c.b.a(cVar.b);
        aVarA.b = cVar.c;
        aVarA.c = kVar;
        return cVar.a.create(aVarA.a());
    }

    @Override // com.aliexpress.android.aeflash.reach.TRDatabase
    public TRRuleDAO trRuleDAO() {
        TRRuleDAO tRRuleDAO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264760014")) {
            return (TRRuleDAO) iSurgeon.surgeon$dispatch("-264760014", new Object[]{this});
        }
        if (this._tRRuleDAO != null) {
            return this._tRRuleDAO;
        }
        synchronized (this) {
            try {
                if (this._tRRuleDAO == null) {
                    this._tRRuleDAO = new TRRuleDAO_Impl(this);
                }
                tRRuleDAO = this._tRRuleDAO;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tRRuleDAO;
    }
}
