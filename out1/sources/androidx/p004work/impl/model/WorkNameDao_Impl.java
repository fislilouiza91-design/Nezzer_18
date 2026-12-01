package androidx.p004work.impl.model;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import androidx.room.f;
import androidx.room.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class WorkNameDao_Impl implements WorkNameDao {
    private final RoomDatabase __db;
    private final f<WorkName> __insertionAdapterOfWorkName;

    public WorkNameDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfWorkName = new f<WorkName>(roomDatabase) { // from class: androidx.work.impl.model.WorkNameDao_Impl.1
            @Override // androidx.room.o
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            }

            @Override // androidx.room.f
            public void bind(o2.f fVar, WorkName workName) {
                String str = workName.name;
                if (str == null) {
                    fVar.b0(1);
                } else {
                    fVar.M(1, str);
                }
                String str2 = workName.workSpecId;
                if (str2 == null) {
                    fVar.b0(2);
                } else {
                    fVar.M(2, str2);
                }
            }
        };
    }

    @Override // androidx.p004work.impl.model.WorkNameDao
    public List<String> getNamesForWorkSpecId(String str) {
        l lVarI = l.i(1, "SELECT name FROM workname WHERE work_spec_id=?");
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

    @Override // androidx.p004work.impl.model.WorkNameDao
    public List<String> getWorkSpecIdsWithName(String str) {
        l lVarI = l.i(1, "SELECT work_spec_id FROM workname WHERE name=?");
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

    @Override // androidx.p004work.impl.model.WorkNameDao
    public void insert(WorkName workName) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfWorkName.insert(workName);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
