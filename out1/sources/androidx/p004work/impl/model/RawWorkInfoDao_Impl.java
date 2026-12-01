package androidx.p004work.impl.model;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.collection.a;
import androidx.p002lifecycle.LiveData;
import androidx.p004work.Data;
import androidx.room.RoomDatabase;
import androidx.room.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import m0.b;
import n2.c;
import o2.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {
    private final RoomDatabase __db;

    public RawWorkInfoDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkProgressAsandroidxWorkData(a<String, ArrayList<Data>> aVar) {
        ArrayList<Data> arrayList;
        int i10;
        Set<String> setKeySet = aVar.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (aVar.size() > 999) {
            a<String, ArrayList<Data>> aVar2 = new a<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            int size = aVar.size();
            int i11 = 0;
            loop0: while (true) {
                i10 = 0;
                do {
                    if (i11 >= size) {
                        break loop0;
                    }
                    aVar2.put(aVar.keyAt(i11), aVar.valueAt(i11));
                    i11++;
                    i10++;
                } while (i10 != 999);
                __fetchRelationshipWorkProgressAsandroidxWorkData(aVar2);
                aVar2 = new a<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            }
            if (i10 > 0) {
                __fetchRelationshipWorkProgressAsandroidxWorkData(aVar2);
                return;
            }
            return;
        }
        StringBuilder sbA = b.a("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size2 = setKeySet.size();
        c.a(size2, sbA);
        sbA.append(")");
        l lVarI = l.i(size2, sbA.toString());
        int i12 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                lVarI.b0(i12);
            } else {
                lVarI.M(i12, str);
            }
            i12++;
        }
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iA = n2.a.a(cursorQuery, "work_spec_id");
            if (iA == -1) {
                cursorQuery.close();
                return;
            }
            while (cursorQuery.moveToNext()) {
                if (!cursorQuery.isNull(iA) && (arrayList = aVar.get(cursorQuery.getString(iA))) != null) {
                    arrayList.add(Data.fromByteArray(cursorQuery.getBlob(0)));
                }
            }
            cursorQuery.close();
        } catch (Throwable th2) {
            cursorQuery.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkTagAsjavaLangString(a<String, ArrayList<String>> aVar) {
        ArrayList<String> arrayList;
        int i10;
        Set<String> setKeySet = aVar.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (aVar.size() > 999) {
            a<String, ArrayList<String>> aVar2 = new a<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            int size = aVar.size();
            int i11 = 0;
            loop0: while (true) {
                i10 = 0;
                do {
                    if (i11 >= size) {
                        break loop0;
                    }
                    aVar2.put(aVar.keyAt(i11), aVar.valueAt(i11));
                    i11++;
                    i10++;
                } while (i10 != 999);
                __fetchRelationshipWorkTagAsjavaLangString(aVar2);
                aVar2 = new a<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            }
            if (i10 > 0) {
                __fetchRelationshipWorkTagAsjavaLangString(aVar2);
                return;
            }
            return;
        }
        StringBuilder sbA = b.a("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size2 = setKeySet.size();
        c.a(size2, sbA);
        sbA.append(")");
        l lVarI = l.i(size2, sbA.toString());
        int i12 = 1;
        for (String str : setKeySet) {
            if (str == null) {
                lVarI.b0(i12);
            } else {
                lVarI.M(i12, str);
            }
            i12++;
        }
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iA = n2.a.a(cursorQuery, "work_spec_id");
            if (iA == -1) {
                cursorQuery.close();
                return;
            }
            while (cursorQuery.moveToNext()) {
                if (!cursorQuery.isNull(iA) && (arrayList = aVar.get(cursorQuery.getString(iA))) != null) {
                    arrayList.add(cursorQuery.getString(0));
                }
            }
            cursorQuery.close();
        } catch (Throwable th2) {
            cursorQuery.close();
            throw th2;
        }
    }

    @Override // androidx.p004work.impl.model.RawWorkInfoDao
    public List<WorkSpec.WorkInfoPojo> getWorkInfoPojos(e eVar) {
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorB = n2.b.b(this.__db, eVar, true);
        try {
            int iA = n2.a.a(cursorB, "id");
            int iA2 = n2.a.a(cursorB, "state");
            int iA3 = n2.a.a(cursorB, "output");
            int iA4 = n2.a.a(cursorB, "run_attempt_count");
            a<String, ArrayList<String>> aVar = new a<>();
            a<String, ArrayList<Data>> aVar2 = new a<>();
            while (cursorB.moveToNext()) {
                if (!cursorB.isNull(iA)) {
                    String string = cursorB.getString(iA);
                    if (aVar.get(string) == null) {
                        aVar.put(string, new ArrayList<>());
                    }
                }
                if (!cursorB.isNull(iA)) {
                    String string2 = cursorB.getString(iA);
                    if (aVar2.get(string2) == null) {
                        aVar2.put(string2, new ArrayList<>());
                    }
                }
            }
            cursorB.moveToPosition(-1);
            __fetchRelationshipWorkTagAsjavaLangString(aVar);
            __fetchRelationshipWorkProgressAsandroidxWorkData(aVar2);
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                ArrayList<String> arrayList2 = !cursorB.isNull(iA) ? aVar.get(cursorB.getString(iA)) : null;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                ArrayList<Data> arrayList3 = cursorB.isNull(iA) ? null : aVar2.get(cursorB.getString(iA));
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                if (iA != -1) {
                    workInfoPojo.id = cursorB.getString(iA);
                }
                if (iA2 != -1) {
                    workInfoPojo.state = WorkTypeConverters.intToState(cursorB.getInt(iA2));
                }
                if (iA3 != -1) {
                    workInfoPojo.output = Data.fromByteArray(cursorB.getBlob(iA3));
                }
                if (iA4 != -1) {
                    workInfoPojo.runAttemptCount = cursorB.getInt(iA4);
                }
                workInfoPojo.tags = arrayList2;
                workInfoPojo.progress = arrayList3;
                arrayList.add(workInfoPojo);
            }
            return arrayList;
        } finally {
            cursorB.close();
        }
    }

    @Override // androidx.p004work.impl.model.RawWorkInfoDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosLiveData(final e eVar) {
        return this.__db.getInvalidationTracker().a(new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, false, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                Cursor cursorB = n2.b.b(RawWorkInfoDao_Impl.this.__db, eVar, true);
                try {
                    int iA = n2.a.a(cursorB, "id");
                    int iA2 = n2.a.a(cursorB, "state");
                    int iA3 = n2.a.a(cursorB, "output");
                    int iA4 = n2.a.a(cursorB, "run_attempt_count");
                    a aVar = new a();
                    a aVar2 = new a();
                    while (cursorB.moveToNext()) {
                        if (!cursorB.isNull(iA)) {
                            String string = cursorB.getString(iA);
                            if (((ArrayList) aVar.get(string)) == null) {
                                aVar.put(string, new ArrayList());
                            }
                        }
                        if (!cursorB.isNull(iA)) {
                            String string2 = cursorB.getString(iA);
                            if (((ArrayList) aVar2.get(string2)) == null) {
                                aVar2.put(string2, new ArrayList());
                            }
                        }
                    }
                    cursorB.moveToPosition(-1);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(aVar);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(aVar2);
                    ArrayList arrayList = new ArrayList(cursorB.getCount());
                    while (cursorB.moveToNext()) {
                        ArrayList arrayList2 = !cursorB.isNull(iA) ? (ArrayList) aVar.get(cursorB.getString(iA)) : null;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = cursorB.isNull(iA) ? null : (ArrayList) aVar2.get(cursorB.getString(iA));
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                        if (iA != -1) {
                            workInfoPojo.id = cursorB.getString(iA);
                        }
                        if (iA2 != -1) {
                            workInfoPojo.state = WorkTypeConverters.intToState(cursorB.getInt(iA2));
                        }
                        if (iA3 != -1) {
                            workInfoPojo.output = Data.fromByteArray(cursorB.getBlob(iA3));
                        }
                        if (iA4 != -1) {
                            workInfoPojo.runAttemptCount = cursorB.getInt(iA4);
                        }
                        workInfoPojo.tags = arrayList2;
                        workInfoPojo.progress = arrayList3;
                        arrayList.add(workInfoPojo);
                    }
                    return arrayList;
                } finally {
                    cursorB.close();
                }
            }
        });
    }
}
