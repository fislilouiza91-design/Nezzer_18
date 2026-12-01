package com.aliexpress.android.aeflash.reach;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.f;
import androidx.room.l;
import androidx.room.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.config.pojo.CommandData;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import java.util.ArrayList;
import java.util.List;
import n2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class TRRuleDAO_Impl implements TRRuleDAO {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final RoomDatabase __db;
    private final e __deletionAdapterOfTRRule;
    private final f __insertionAdapterOfTRRule;
    private final o __preparedStmtOfDeleteAll;
    private final e __updateAdapterOfTRRule;

    public TRRuleDAO_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfTRRule = new f<TRRule>(roomDatabase) { // from class: com.aliexpress.android.aeflash.reach.TRRuleDAO_Impl.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public String createQuery() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1877720103") ? (String) iSurgeon.surgeon$dispatch("1877720103", new Object[]{this}) : "INSERT OR REPLACE INTO `trrule`(`activityId`,`scene`,`track`,`priority`,`startTime`,`endTime`,`times`,`interval`,`commandName`,`args`) VALUES (?,?,?,?,?,?,?,?,?,?)";
            }

            public void bind(o2.f fVar, TRRule tRRule) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1589608184")) {
                    iSurgeon.surgeon$dispatch("-1589608184", new Object[]{this, fVar, tRRule});
                    return;
                }
                String str = tRRule.activityId;
                if (str == null) {
                    fVar.b0(1);
                } else {
                    fVar.M(1, str);
                }
                String str2 = tRRule.scene;
                if (str2 == null) {
                    fVar.b0(2);
                } else {
                    fVar.M(2, str2);
                }
                String str3 = tRRule.track;
                if (str3 == null) {
                    fVar.b0(3);
                } else {
                    fVar.M(3, str3);
                }
                fVar.T(4, tRRule.priority);
                fVar.T(5, tRRule.startTime);
                fVar.T(6, tRRule.endTime);
                TRRuleFatigue tRRuleFatigue = tRRule.fatigueRule;
                if (tRRuleFatigue != null) {
                    fVar.T(7, tRRuleFatigue.times);
                    fVar.T(8, tRRuleFatigue.interval);
                } else {
                    fVar.b0(7);
                    fVar.b0(8);
                }
                CommandData commandData = tRRule.commandObj;
                if (commandData == null) {
                    fVar.b0(9);
                    fVar.b0(10);
                    return;
                }
                String str4 = commandData.commandName;
                if (str4 == null) {
                    fVar.b0(9);
                } else {
                    fVar.M(9, str4);
                }
                String dataString = Converters.toDataString(commandData.args);
                if (dataString == null) {
                    fVar.b0(10);
                } else {
                    fVar.M(10, dataString);
                }
            }
        };
        this.__deletionAdapterOfTRRule = new e<TRRule>(roomDatabase) { // from class: com.aliexpress.android.aeflash.reach.TRRuleDAO_Impl.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public String createQuery() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1391755194") ? (String) iSurgeon.surgeon$dispatch("-1391755194", new Object[]{this}) : "DELETE FROM `trrule` WHERE `activityId` = ?";
            }

            public void bind(o2.f fVar, TRRule tRRule) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1752157479")) {
                    iSurgeon.surgeon$dispatch("1752157479", new Object[]{this, fVar, tRRule});
                    return;
                }
                String str = tRRule.activityId;
                if (str == null) {
                    fVar.b0(1);
                } else {
                    fVar.M(1, str);
                }
            }
        };
        this.__updateAdapterOfTRRule = new e<TRRule>(roomDatabase) { // from class: com.aliexpress.android.aeflash.reach.TRRuleDAO_Impl.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public String createQuery() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-366263195") ? (String) iSurgeon.surgeon$dispatch("-366263195", new Object[]{this}) : "UPDATE OR ABORT `trrule` SET `activityId` = ?,`scene` = ?,`track` = ?,`priority` = ?,`startTime` = ?,`endTime` = ?,`times` = ?,`interval` = ?,`commandName` = ?,`args` = ? WHERE `activityId` = ?";
            }

            public void bind(o2.f fVar, TRRule tRRule) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "798955846")) {
                    iSurgeon.surgeon$dispatch("798955846", new Object[]{this, fVar, tRRule});
                    return;
                }
                String str = tRRule.activityId;
                if (str == null) {
                    fVar.b0(1);
                } else {
                    fVar.M(1, str);
                }
                String str2 = tRRule.scene;
                if (str2 == null) {
                    fVar.b0(2);
                } else {
                    fVar.M(2, str2);
                }
                String str3 = tRRule.track;
                if (str3 == null) {
                    fVar.b0(3);
                } else {
                    fVar.M(3, str3);
                }
                fVar.T(4, tRRule.priority);
                fVar.T(5, tRRule.startTime);
                fVar.T(6, tRRule.endTime);
                TRRuleFatigue tRRuleFatigue = tRRule.fatigueRule;
                if (tRRuleFatigue != null) {
                    fVar.T(7, tRRuleFatigue.times);
                    fVar.T(8, tRRuleFatigue.interval);
                } else {
                    fVar.b0(7);
                    fVar.b0(8);
                }
                CommandData commandData = tRRule.commandObj;
                if (commandData != null) {
                    String str4 = commandData.commandName;
                    if (str4 == null) {
                        fVar.b0(9);
                    } else {
                        fVar.M(9, str4);
                    }
                    String dataString = Converters.toDataString(commandData.args);
                    if (dataString == null) {
                        fVar.b0(10);
                    } else {
                        fVar.M(10, dataString);
                    }
                } else {
                    fVar.b0(9);
                    fVar.b0(10);
                }
                String str5 = tRRule.activityId;
                if (str5 == null) {
                    fVar.b0(11);
                } else {
                    fVar.M(11, str5);
                }
            }
        };
        this.__preparedStmtOfDeleteAll = new o(roomDatabase) { // from class: com.aliexpress.android.aeflash.reach.TRRuleDAO_Impl.4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public String createQuery() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "659228804") ? (String) iSurgeon.surgeon$dispatch("659228804", new Object[]{this}) : "DELETE from trrule";
            }
        };
    }

    @Override // com.aliexpress.android.aeflash.reach.TRRuleDAO
    public void addItem(TRRule tRRule) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1952927317")) {
            iSurgeon.surgeon$dispatch("1952927317", new Object[]{this, tRRule});
            return;
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfTRRule.insert(tRRule);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.aliexpress.android.aeflash.reach.TRRuleDAO
    public void addItemList(List<TRRule> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1963136553")) {
            iSurgeon.surgeon$dispatch("-1963136553", new Object[]{this, list});
            return;
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfTRRule.insert(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.aliexpress.android.aeflash.reach.TRRuleDAO
    public void delete(TRRule tRRule) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1286597166")) {
            iSurgeon.surgeon$dispatch("-1286597166", new Object[]{this, tRRule});
            return;
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfTRRule.handle(tRRule);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.aliexpress.android.aeflash.reach.TRRuleDAO
    public void deleteAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1600768702")) {
            iSurgeon.surgeon$dispatch("-1600768702", new Object[]{this});
            return;
        }
        this.__db.assertNotSuspendingTransaction();
        o2.f fVarAcquire = this.__preparedStmtOfDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            fVarAcquire.o();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(fVarAcquire);
        }
    }

    @Override // com.aliexpress.android.aeflash.reach.TRRuleDAO
    public List<TRRule> getAll() throws Throwable {
        l lVar;
        TRRuleFatigue tRRuleFatigue;
        CommandData commandData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "192337120")) {
            return (List) iSurgeon.surgeon$dispatch("192337120", new Object[]{this});
        }
        l lVarI = l.i(0, "SELECT * FROM trrule");
        this.__db.assertNotSuspendingTransaction();
        TRRuleFatigue tRRuleFatigue2 = null;
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iB = a.b(cursorQuery, "activityId");
            int iB2 = a.b(cursorQuery, "scene");
            int iB3 = a.b(cursorQuery, TrackConst.TRACK);
            int iB4 = a.b(cursorQuery, "priority");
            int iB5 = a.b(cursorQuery, "startTime");
            int iB6 = a.b(cursorQuery, "endTime");
            int iB7 = a.b(cursorQuery, "times");
            int iB8 = a.b(cursorQuery, "interval");
            int iB9 = a.b(cursorQuery, "commandName");
            int iB10 = a.b(cursorQuery, "args");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                if (cursorQuery.isNull(iB7) && cursorQuery.isNull(iB8)) {
                    tRRuleFatigue = tRRuleFatigue2;
                } else {
                    tRRuleFatigue = new TRRuleFatigue();
                    tRRuleFatigue.times = cursorQuery.getInt(iB7);
                    tRRuleFatigue.interval = cursorQuery.getLong(iB8);
                }
                try {
                    if (cursorQuery.isNull(iB9) && cursorQuery.isNull(iB10)) {
                        commandData = null;
                    } else {
                        commandData = new CommandData();
                        commandData.commandName = cursorQuery.getString(iB9);
                        commandData.args = Converters.fromDataString(cursorQuery.getString(iB10));
                    }
                    TRRule tRRule = new TRRule();
                    lVar = lVarI;
                    try {
                        tRRule.activityId = cursorQuery.getString(iB);
                        tRRule.scene = cursorQuery.getString(iB2);
                        tRRule.track = cursorQuery.getString(iB3);
                        tRRule.priority = cursorQuery.getInt(iB4);
                        int i = iB2;
                        int i2 = iB3;
                        tRRule.startTime = cursorQuery.getLong(iB5);
                        tRRule.endTime = cursorQuery.getLong(iB6);
                        tRRule.fatigueRule = tRRuleFatigue;
                        tRRule.commandObj = commandData;
                        arrayList.add(tRRule);
                        iB2 = i;
                        lVarI = lVar;
                        iB3 = i2;
                        tRRuleFatigue2 = null;
                    } catch (Throwable th) {
                        th = th;
                        cursorQuery.close();
                        lVar.k();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    lVar = lVarI;
                }
            }
            cursorQuery.close();
            lVarI.k();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lVar = lVarI;
        }
    }

    @Override // com.aliexpress.android.aeflash.reach.TRRuleDAO
    public List<TRRule> query(long j, String str) throws Throwable {
        l lVar;
        TRRuleFatigue tRRuleFatigue;
        CommandData commandData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1066154583")) {
            return (List) iSurgeon.surgeon$dispatch("-1066154583", new Object[]{this, Long.valueOf(j), str});
        }
        l lVarI = l.i(2, "SELECT * FROM trrule WHERE scene = ? AND ? BETWEEN startTime AND endTime ORDER BY priority DESC");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        lVarI.T(2, j);
        this.__db.assertNotSuspendingTransaction();
        TRRuleFatigue tRRuleFatigue2 = null;
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iB = a.b(cursorQuery, "activityId");
            int iB2 = a.b(cursorQuery, "scene");
            int iB3 = a.b(cursorQuery, TrackConst.TRACK);
            int iB4 = a.b(cursorQuery, "priority");
            int iB5 = a.b(cursorQuery, "startTime");
            int iB6 = a.b(cursorQuery, "endTime");
            int iB7 = a.b(cursorQuery, "times");
            int iB8 = a.b(cursorQuery, "interval");
            int iB9 = a.b(cursorQuery, "commandName");
            int iB10 = a.b(cursorQuery, "args");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                if (cursorQuery.isNull(iB7) && cursorQuery.isNull(iB8)) {
                    tRRuleFatigue = tRRuleFatigue2;
                } else {
                    tRRuleFatigue = new TRRuleFatigue();
                    tRRuleFatigue.times = cursorQuery.getInt(iB7);
                    tRRuleFatigue.interval = cursorQuery.getLong(iB8);
                }
                if (cursorQuery.isNull(iB9) && cursorQuery.isNull(iB10)) {
                    commandData = null;
                } else {
                    commandData = new CommandData();
                    commandData.commandName = cursorQuery.getString(iB9);
                    commandData.args = Converters.fromDataString(cursorQuery.getString(iB10));
                }
                TRRule tRRule = new TRRule();
                lVar = lVarI;
                try {
                    tRRule.activityId = cursorQuery.getString(iB);
                    tRRule.scene = cursorQuery.getString(iB2);
                    tRRule.track = cursorQuery.getString(iB3);
                    tRRule.priority = cursorQuery.getInt(iB4);
                    int i = iB2;
                    tRRule.startTime = cursorQuery.getLong(iB5);
                    tRRule.endTime = cursorQuery.getLong(iB6);
                    tRRule.fatigueRule = tRRuleFatigue;
                    tRRule.commandObj = commandData;
                    arrayList.add(tRRule);
                    iB2 = i;
                    lVarI = lVar;
                    tRRuleFatigue2 = null;
                } catch (Throwable th) {
                    th = th;
                    cursorQuery.close();
                    lVar.k();
                    throw th;
                }
            }
            cursorQuery.close();
            lVarI.k();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            lVar = lVarI;
        }
    }

    @Override // com.aliexpress.android.aeflash.reach.TRRuleDAO
    public void updateItem(List<TRRule> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "164434503")) {
            iSurgeon.surgeon$dispatch("164434503", new Object[]{this, list});
            return;
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfTRRule.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
