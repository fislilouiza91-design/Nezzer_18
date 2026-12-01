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
import java.util.ArrayList;
import java.util.List;
import n2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class TRRuleConsumedTimeDAO_Impl implements TRRuleConsumedTimeDAO {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final RoomDatabase __db;
    private final e __deletionAdapterOfTRRuleConsumedTime;
    private final f __insertionAdapterOfTRRuleConsumedTime;
    private final o __preparedStmtOfDeleteAll;
    private final e __updateAdapterOfTRRuleConsumedTime;

    public TRRuleConsumedTimeDAO_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfTRRuleConsumedTime = new f<TRRuleConsumedTime>(roomDatabase) { // from class: com.aliexpress.android.aeflash.reach.TRRuleConsumedTimeDAO_Impl.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public String createQuery() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1043188114") ? (String) iSurgeon.surgeon$dispatch("1043188114", new Object[]{this}) : "INSERT OR REPLACE INTO `trrule_consume`(`activityId`,`consumedFreq`,`consumedTime`) VALUES (?,?,?)";
            }

            public void bind(o2.f fVar, TRRuleConsumedTime tRRuleConsumedTime) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "333071070")) {
                    iSurgeon.surgeon$dispatch("333071070", new Object[]{this, fVar, tRRuleConsumedTime});
                    return;
                }
                String str = tRRuleConsumedTime.activityId;
                if (str == null) {
                    fVar.b0(1);
                } else {
                    fVar.M(1, str);
                }
                fVar.T(2, tRRuleConsumedTime.consumedFreq);
                fVar.T(3, tRRuleConsumedTime.consumedTime);
            }
        };
        this.__deletionAdapterOfTRRuleConsumedTime = new e<TRRuleConsumedTime>(roomDatabase) { // from class: com.aliexpress.android.aeflash.reach.TRRuleConsumedTimeDAO_Impl.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public String createQuery() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2068680113") ? (String) iSurgeon.surgeon$dispatch("2068680113", new Object[]{this}) : "DELETE FROM `trrule_consume` WHERE `activityId` = ?";
            }

            public void bind(o2.f fVar, TRRuleConsumedTime tRRuleConsumedTime) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1414879357")) {
                    iSurgeon.surgeon$dispatch("1414879357", new Object[]{this, fVar, tRRuleConsumedTime});
                    return;
                }
                String str = tRRuleConsumedTime.activityId;
                if (str == null) {
                    fVar.b0(1);
                } else {
                    fVar.M(1, str);
                }
            }
        };
        this.__updateAdapterOfTRRuleConsumedTime = new e<TRRuleConsumedTime>(roomDatabase) { // from class: com.aliexpress.android.aeflash.reach.TRRuleConsumedTimeDAO_Impl.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public String createQuery() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1200795184") ? (String) iSurgeon.surgeon$dispatch("-1200795184", new Object[]{this}) : "UPDATE OR ABORT `trrule_consume` SET `activityId` = ?,`consumedFreq` = ?,`consumedTime` = ? WHERE `activityId` = ?";
            }

            public void bind(o2.f fVar, TRRuleConsumedTime tRRuleConsumedTime) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1798279652")) {
                    iSurgeon.surgeon$dispatch("-1798279652", new Object[]{this, fVar, tRRuleConsumedTime});
                    return;
                }
                String str = tRRuleConsumedTime.activityId;
                if (str == null) {
                    fVar.b0(1);
                } else {
                    fVar.M(1, str);
                }
                fVar.T(2, tRRuleConsumedTime.consumedFreq);
                fVar.T(3, tRRuleConsumedTime.consumedTime);
                String str2 = tRRuleConsumedTime.activityId;
                if (str2 == null) {
                    fVar.b0(4);
                } else {
                    fVar.M(4, str2);
                }
            }
        };
        this.__preparedStmtOfDeleteAll = new o(roomDatabase) { // from class: com.aliexpress.android.aeflash.reach.TRRuleConsumedTimeDAO_Impl.4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public String createQuery() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-175303185") ? (String) iSurgeon.surgeon$dispatch("-175303185", new Object[]{this}) : "DELETE FROM trrule_consume";
            }
        };
    }

    @Override // com.aliexpress.android.aeflash.reach.TRRuleConsumedTimeDAO
    public void addItem(TRRuleConsumedTime tRRuleConsumedTime) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2051536277")) {
            iSurgeon.surgeon$dispatch("-2051536277", new Object[]{this, tRRuleConsumedTime});
            return;
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfTRRuleConsumedTime.insert(tRRuleConsumedTime);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.aliexpress.android.aeflash.reach.TRRuleConsumedTimeDAO
    public void addItemList(List<TRRuleConsumedTime> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-850604980")) {
            iSurgeon.surgeon$dispatch("-850604980", new Object[]{this, list});
            return;
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfTRRuleConsumedTime.insert(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.aliexpress.android.aeflash.reach.TRRuleConsumedTimeDAO
    public void delete(TRRuleConsumedTime tRRuleConsumedTime) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-406054990")) {
            iSurgeon.surgeon$dispatch("-406054990", new Object[]{this, tRRuleConsumedTime});
            return;
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfTRRuleConsumedTime.handle(tRRuleConsumedTime);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.aliexpress.android.aeflash.reach.TRRuleConsumedTimeDAO
    public void deleteAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2121909513")) {
            iSurgeon.surgeon$dispatch("-2121909513", new Object[]{this});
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

    @Override // com.aliexpress.android.aeflash.reach.TRRuleConsumedTimeDAO
    public List<TRRuleConsumedTime> getAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "908784405")) {
            return (List) iSurgeon.surgeon$dispatch("908784405", new Object[]{this});
        }
        l lVarI = l.i(0, "SELECT * FROM trrule_consume");
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iB = a.b(cursorQuery, "activityId");
            int iB2 = a.b(cursorQuery, "consumedFreq");
            int iB3 = a.b(cursorQuery, "consumedTime");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new TRRuleConsumedTime(cursorQuery.getString(iB), cursorQuery.getInt(iB2), cursorQuery.getLong(iB3)));
            }
            cursorQuery.close();
            lVarI.k();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            lVarI.k();
            throw th;
        }
    }

    @Override // com.aliexpress.android.aeflash.reach.TRRuleConsumedTimeDAO
    public List<TRRuleConsumedTime> query(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "787971832")) {
            return (List) iSurgeon.surgeon$dispatch("787971832", new Object[]{this, str});
        }
        l lVarI = l.i(1, "SELECT * FROM trrule_consume WHERE activityId = ?");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iB = a.b(cursorQuery, "activityId");
            int iB2 = a.b(cursorQuery, "consumedFreq");
            int iB3 = a.b(cursorQuery, "consumedTime");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(new TRRuleConsumedTime(cursorQuery.getString(iB), cursorQuery.getInt(iB2), cursorQuery.getLong(iB3)));
            }
            cursorQuery.close();
            lVarI.k();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            lVarI.k();
            throw th;
        }
    }

    @Override // com.aliexpress.android.aeflash.reach.TRRuleConsumedTimeDAO
    public void updateItem(List<TRRuleConsumedTime> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-76772046")) {
            iSurgeon.surgeon$dispatch("-76772046", new Object[]{this, list});
            return;
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfTRRuleConsumedTime.handleMultiple(list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
