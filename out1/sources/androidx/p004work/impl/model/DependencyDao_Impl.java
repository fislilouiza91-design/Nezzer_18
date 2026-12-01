package androidx.p004work.impl.model;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import androidx.room.f;
import androidx.room.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class DependencyDao_Impl implements DependencyDao {
    private final RoomDatabase __db;
    private final f<Dependency> __insertionAdapterOfDependency;

    public DependencyDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfDependency = new f<Dependency>(roomDatabase) { // from class: androidx.work.impl.model.DependencyDao_Impl.1
            @Override // androidx.room.o
            public String createQuery() {
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            }

            @Override // androidx.room.f
            public void bind(o2.f fVar, Dependency dependency) {
                String str = dependency.workSpecId;
                if (str == null) {
                    fVar.b0(1);
                } else {
                    fVar.M(1, str);
                }
                String str2 = dependency.prerequisiteId;
                if (str2 == null) {
                    fVar.b0(2);
                } else {
                    fVar.M(2, str2);
                }
            }
        };
    }

    @Override // androidx.p004work.impl.model.DependencyDao
    public List<String> getDependentWorkIds(String str) {
        l lVarI = l.i(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            cursorQuery.close();
            lVarI.k();
            return arrayList;
        } catch (Throwable th2) {
            cursorQuery.close();
            lVarI.k();
            throw th2;
        }
    }

    @Override // androidx.p004work.impl.model.DependencyDao
    public List<String> getPrerequisites(String str) {
        l lVarI = l.i(1, "SELECT prerequisite_id FROM dependency WHERE work_spec_id=?");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            cursorQuery.close();
            lVarI.k();
            return arrayList;
        } catch (Throwable th2) {
            cursorQuery.close();
            lVarI.k();
            throw th2;
        }
    }

    @Override // androidx.p004work.impl.model.DependencyDao
    public boolean hasCompletedAllPrerequisites(String str) {
        l lVarI = l.i(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            boolean z10 = false;
            if (cursorQuery.moveToFirst()) {
                z10 = cursorQuery.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorQuery.close();
            lVarI.k();
        }
    }

    @Override // androidx.p004work.impl.model.DependencyDao
    public boolean hasDependents(String str) {
        l lVarI = l.i(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            boolean z10 = false;
            if (cursorQuery.moveToFirst()) {
                z10 = cursorQuery.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorQuery.close();
            lVarI.k();
        }
    }

    @Override // androidx.p004work.impl.model.DependencyDao
    public void insertDependency(Dependency dependency) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfDependency.insert(dependency);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
