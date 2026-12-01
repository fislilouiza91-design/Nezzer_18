package androidx.p004work.impl.model;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import androidx.room.f;
import androidx.room.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class WorkTagDao_Impl implements WorkTagDao {
    private final RoomDatabase __db;
    private final f<WorkTag> __insertionAdapterOfWorkTag;

    public WorkTagDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfWorkTag = new f<WorkTag>(roomDatabase) { // from class: androidx.work.impl.model.WorkTagDao_Impl.1
            @Override // androidx.room.o
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
            }

            @Override // androidx.room.f
            public void bind(o2.f fVar, WorkTag workTag) {
                String str = workTag.tag;
                if (str == null) {
                    fVar.b0(1);
                } else {
                    fVar.M(1, str);
                }
                String str2 = workTag.workSpecId;
                if (str2 == null) {
                    fVar.b0(2);
                } else {
                    fVar.M(2, str2);
                }
            }
        };
    }

    @Override // androidx.p004work.impl.model.WorkTagDao
    public List<String> getTagsForWorkSpecId(String str) {
        l lVarI = l.i(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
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

    @Override // androidx.p004work.impl.model.WorkTagDao
    public List<String> getWorkSpecIdsWithTag(String str) {
        l lVarI = l.i(1, "SELECT work_spec_id FROM worktag WHERE tag=?");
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

    @Override // androidx.p004work.impl.model.WorkTagDao
    public void insert(WorkTag workTag) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfWorkTag.insert(workTag);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
