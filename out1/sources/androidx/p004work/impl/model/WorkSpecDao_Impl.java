package androidx.p004work.impl.model;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.collection.a;
import androidx.p002lifecycle.LiveData;
import androidx.p004work.Constraints;
import androidx.p004work.Data;
import androidx.p004work.WorkInfo;
import androidx.room.RoomDatabase;
import androidx.room.f;
import androidx.room.l;
import androidx.room.o;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import m0.b;
import n2.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class WorkSpecDao_Impl implements WorkSpecDao {
    private final RoomDatabase __db;
    private final f<WorkSpec> __insertionAdapterOfWorkSpec;
    private final o __preparedStmtOfDelete;
    private final o __preparedStmtOfIncrementWorkSpecRunAttemptCount;
    private final o __preparedStmtOfMarkWorkSpecScheduled;
    private final o __preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast;
    private final o __preparedStmtOfResetScheduledState;
    private final o __preparedStmtOfResetWorkSpecRunAttemptCount;
    private final o __preparedStmtOfSetOutput;
    private final o __preparedStmtOfSetPeriodStartTime;

    public WorkSpecDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfWorkSpec = new f<WorkSpec>(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.1
            @Override // androidx.room.o
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.f
            public void bind(o2.f fVar, WorkSpec workSpec) throws Throwable {
                String str = workSpec.id;
                if (str == null) {
                    fVar.b0(1);
                } else {
                    fVar.M(1, str);
                }
                fVar.T(2, WorkTypeConverters.stateToInt(workSpec.state));
                String str2 = workSpec.workerClassName;
                if (str2 == null) {
                    fVar.b0(3);
                } else {
                    fVar.M(3, str2);
                }
                String str3 = workSpec.inputMergerClassName;
                if (str3 == null) {
                    fVar.b0(4);
                } else {
                    fVar.M(4, str3);
                }
                byte[] byteArrayInternal = Data.toByteArrayInternal(workSpec.input);
                if (byteArrayInternal == null) {
                    fVar.b0(5);
                } else {
                    fVar.W(5, byteArrayInternal);
                }
                byte[] byteArrayInternal2 = Data.toByteArrayInternal(workSpec.output);
                if (byteArrayInternal2 == null) {
                    fVar.b0(6);
                } else {
                    fVar.W(6, byteArrayInternal2);
                }
                fVar.T(7, workSpec.initialDelay);
                fVar.T(8, workSpec.intervalDuration);
                fVar.T(9, workSpec.flexDuration);
                fVar.T(10, workSpec.runAttemptCount);
                fVar.T(11, WorkTypeConverters.backoffPolicyToInt(workSpec.backoffPolicy));
                fVar.T(12, workSpec.backoffDelayDuration);
                fVar.T(13, workSpec.periodStartTime);
                fVar.T(14, workSpec.minimumRetentionDuration);
                fVar.T(15, workSpec.scheduleRequestedAt);
                fVar.T(16, workSpec.expedited ? 1L : 0L);
                fVar.T(17, WorkTypeConverters.outOfQuotaPolicyToInt(workSpec.outOfQuotaPolicy));
                Constraints constraints = workSpec.constraints;
                if (constraints == null) {
                    fVar.b0(18);
                    fVar.b0(19);
                    fVar.b0(20);
                    fVar.b0(21);
                    fVar.b0(22);
                    fVar.b0(23);
                    fVar.b0(24);
                    fVar.b0(25);
                    return;
                }
                fVar.T(18, WorkTypeConverters.networkTypeToInt(constraints.getRequiredNetworkType()));
                fVar.T(19, constraints.requiresCharging() ? 1L : 0L);
                fVar.T(20, constraints.requiresDeviceIdle() ? 1L : 0L);
                fVar.T(21, constraints.requiresBatteryNotLow() ? 1L : 0L);
                fVar.T(22, constraints.requiresStorageNotLow() ? 1L : 0L);
                fVar.T(23, constraints.getTriggerContentUpdateDelay());
                fVar.T(24, constraints.getTriggerMaxContentDelay());
                byte[] bArrContentUriTriggersToByteArray = WorkTypeConverters.contentUriTriggersToByteArray(constraints.getContentUriTriggers());
                if (bArrContentUriTriggersToByteArray == null) {
                    fVar.b0(25);
                } else {
                    fVar.W(25, bArrContentUriTriggersToByteArray);
                }
            }
        };
        this.__preparedStmtOfDelete = new o(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.2
            @Override // androidx.room.o
            public String createQuery() {
                return "DELETE FROM workspec WHERE id=?";
            }
        };
        this.__preparedStmtOfSetOutput = new o(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.3
            @Override // androidx.room.o
            public String createQuery() {
                return "UPDATE workspec SET output=? WHERE id=?";
            }
        };
        this.__preparedStmtOfSetPeriodStartTime = new o(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.4
            @Override // androidx.room.o
            public String createQuery() {
                return "UPDATE workspec SET period_start_time=? WHERE id=?";
            }
        };
        this.__preparedStmtOfIncrementWorkSpecRunAttemptCount = new o(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.5
            @Override // androidx.room.o
            public String createQuery() {
                return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
            }
        };
        this.__preparedStmtOfResetWorkSpecRunAttemptCount = new o(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.6
            @Override // androidx.room.o
            public String createQuery() {
                return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
            }
        };
        this.__preparedStmtOfMarkWorkSpecScheduled = new o(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.7
            @Override // androidx.room.o
            public String createQuery() {
                return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
            }
        };
        this.__preparedStmtOfResetScheduledState = new o(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.8
            @Override // androidx.room.o
            public String createQuery() {
                return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
            }
        };
        this.__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast = new o(roomDatabase) { // from class: androidx.work.impl.model.WorkSpecDao_Impl.9
            @Override // androidx.room.o
            public String createQuery() {
                return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
            }
        };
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

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public void delete(String str) {
        this.__db.assertNotSuspendingTransaction();
        o2.f fVarAcquire = this.__preparedStmtOfDelete.acquire();
        if (str == null) {
            fVarAcquire.b0(1);
        } else {
            fVarAcquire.M(1, str);
        }
        this.__db.beginTransaction();
        try {
            fVarAcquire.o();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDelete.release(fVarAcquire);
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<WorkSpec> getAllEligibleWorkSpecsForScheduling(int i10) throws Throwable {
        l lVar;
        l lVarI = l.i(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?");
        lVarI.T(1, i10);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iB = n2.a.b(cursorQuery, "required_network_type");
            int iB2 = n2.a.b(cursorQuery, "requires_charging");
            int iB3 = n2.a.b(cursorQuery, "requires_device_idle");
            int iB4 = n2.a.b(cursorQuery, "requires_battery_not_low");
            int iB5 = n2.a.b(cursorQuery, "requires_storage_not_low");
            int iB6 = n2.a.b(cursorQuery, "trigger_content_update_delay");
            int iB7 = n2.a.b(cursorQuery, "trigger_max_content_delay");
            int iB8 = n2.a.b(cursorQuery, "content_uri_triggers");
            int iB9 = n2.a.b(cursorQuery, "id");
            int iB10 = n2.a.b(cursorQuery, "state");
            int iB11 = n2.a.b(cursorQuery, "worker_class_name");
            int iB12 = n2.a.b(cursorQuery, "input_merger_class_name");
            int iB13 = n2.a.b(cursorQuery, "input");
            int iB14 = n2.a.b(cursorQuery, "output");
            lVar = lVarI;
            try {
                int iB15 = n2.a.b(cursorQuery, "initial_delay");
                int iB16 = n2.a.b(cursorQuery, "interval_duration");
                int iB17 = n2.a.b(cursorQuery, "flex_duration");
                int iB18 = n2.a.b(cursorQuery, "run_attempt_count");
                int iB19 = n2.a.b(cursorQuery, "backoff_policy");
                int iB20 = n2.a.b(cursorQuery, "backoff_delay_duration");
                int iB21 = n2.a.b(cursorQuery, "period_start_time");
                int iB22 = n2.a.b(cursorQuery, "minimum_retention_duration");
                int iB23 = n2.a.b(cursorQuery, "schedule_requested_at");
                int iB24 = n2.a.b(cursorQuery, "run_in_foreground");
                int iB25 = n2.a.b(cursorQuery, "out_of_quota_policy");
                int i11 = iB14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(iB9);
                    int i12 = iB9;
                    String string2 = cursorQuery.getString(iB11);
                    int i13 = iB11;
                    Constraints constraints = new Constraints();
                    int i14 = iB;
                    constraints.setRequiredNetworkType(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(iB)));
                    constraints.setRequiresCharging(cursorQuery.getInt(iB2) != 0);
                    constraints.setRequiresDeviceIdle(cursorQuery.getInt(iB3) != 0);
                    constraints.setRequiresBatteryNotLow(cursorQuery.getInt(iB4) != 0);
                    constraints.setRequiresStorageNotLow(cursorQuery.getInt(iB5) != 0);
                    int i15 = iB2;
                    int i16 = iB3;
                    constraints.setTriggerContentUpdateDelay(cursorQuery.getLong(iB6));
                    constraints.setTriggerMaxContentDelay(cursorQuery.getLong(iB7));
                    constraints.setContentUriTriggers(WorkTypeConverters.byteArrayToContentUriTriggers(cursorQuery.getBlob(iB8)));
                    WorkSpec workSpec = new WorkSpec(string, string2);
                    workSpec.state = WorkTypeConverters.intToState(cursorQuery.getInt(iB10));
                    workSpec.inputMergerClassName = cursorQuery.getString(iB12);
                    workSpec.input = Data.fromByteArray(cursorQuery.getBlob(iB13));
                    int i17 = i11;
                    workSpec.output = Data.fromByteArray(cursorQuery.getBlob(i17));
                    int i18 = iB15;
                    i11 = i17;
                    workSpec.initialDelay = cursorQuery.getLong(i18);
                    int i19 = iB13;
                    int i20 = iB16;
                    workSpec.intervalDuration = cursorQuery.getLong(i20);
                    int i21 = iB4;
                    int i22 = iB17;
                    workSpec.flexDuration = cursorQuery.getLong(i22);
                    int i23 = iB18;
                    workSpec.runAttemptCount = cursorQuery.getInt(i23);
                    int i24 = iB19;
                    workSpec.backoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(i24));
                    iB17 = i22;
                    int i25 = iB20;
                    workSpec.backoffDelayDuration = cursorQuery.getLong(i25);
                    int i26 = iB21;
                    workSpec.periodStartTime = cursorQuery.getLong(i26);
                    iB21 = i26;
                    int i27 = iB22;
                    workSpec.minimumRetentionDuration = cursorQuery.getLong(i27);
                    int i28 = iB23;
                    workSpec.scheduleRequestedAt = cursorQuery.getLong(i28);
                    int i29 = iB24;
                    workSpec.expedited = cursorQuery.getInt(i29) != 0;
                    int i30 = iB25;
                    workSpec.outOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(i30));
                    workSpec.constraints = constraints;
                    arrayList.add(workSpec);
                    iB20 = i25;
                    iB4 = i21;
                    iB19 = i24;
                    iB2 = i15;
                    iB25 = i30;
                    iB13 = i19;
                    iB15 = i18;
                    iB16 = i20;
                    iB18 = i23;
                    iB23 = i28;
                    iB9 = i12;
                    iB11 = i13;
                    iB = i14;
                    iB24 = i29;
                    iB22 = i27;
                    iB3 = i16;
                }
                cursorQuery.close();
                lVar.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorQuery.close();
                lVar.k();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            lVar = lVarI;
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<String> getAllUnfinishedWork() {
        l lVarI = l.i(0, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)");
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

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<String> getAllWorkSpecIds() {
        l lVarI = l.i(0, "SELECT id FROM workspec");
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

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public LiveData<List<String>> getAllWorkSpecIdsLiveData() {
        final l lVarI = l.i(0, "SELECT id FROM workspec");
        return this.__db.getInvalidationTracker().a(new String[]{"workspec"}, true, new Callable<List<String>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.10
            public void finalize() {
                lVarI.k();
            }

            @Override // java.util.concurrent.Callable
            public List<String> call() throws Exception {
                WorkSpecDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorB = n2.b.b(WorkSpecDao_Impl.this.__db, lVarI, false);
                    try {
                        ArrayList arrayList = new ArrayList(cursorB.getCount());
                        while (cursorB.moveToNext()) {
                            arrayList.add(cursorB.getString(0));
                        }
                        WorkSpecDao_Impl.this.__db.setTransactionSuccessful();
                        cursorB.close();
                        WorkSpecDao_Impl.this.__db.endTransaction();
                        return arrayList;
                    } catch (Throwable th2) {
                        cursorB.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    WorkSpecDao_Impl.this.__db.endTransaction();
                    throw th3;
                }
            }
        });
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<WorkSpec> getEligibleWorkForScheduling(int i10) throws Throwable {
        l lVar;
        l lVarI = l.i(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))");
        lVarI.T(1, i10);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iB = n2.a.b(cursorQuery, "required_network_type");
            int iB2 = n2.a.b(cursorQuery, "requires_charging");
            int iB3 = n2.a.b(cursorQuery, "requires_device_idle");
            int iB4 = n2.a.b(cursorQuery, "requires_battery_not_low");
            int iB5 = n2.a.b(cursorQuery, "requires_storage_not_low");
            int iB6 = n2.a.b(cursorQuery, "trigger_content_update_delay");
            int iB7 = n2.a.b(cursorQuery, "trigger_max_content_delay");
            int iB8 = n2.a.b(cursorQuery, "content_uri_triggers");
            int iB9 = n2.a.b(cursorQuery, "id");
            int iB10 = n2.a.b(cursorQuery, "state");
            int iB11 = n2.a.b(cursorQuery, "worker_class_name");
            int iB12 = n2.a.b(cursorQuery, "input_merger_class_name");
            int iB13 = n2.a.b(cursorQuery, "input");
            int iB14 = n2.a.b(cursorQuery, "output");
            lVar = lVarI;
            try {
                int iB15 = n2.a.b(cursorQuery, "initial_delay");
                int iB16 = n2.a.b(cursorQuery, "interval_duration");
                int iB17 = n2.a.b(cursorQuery, "flex_duration");
                int iB18 = n2.a.b(cursorQuery, "run_attempt_count");
                int iB19 = n2.a.b(cursorQuery, "backoff_policy");
                int iB20 = n2.a.b(cursorQuery, "backoff_delay_duration");
                int iB21 = n2.a.b(cursorQuery, "period_start_time");
                int iB22 = n2.a.b(cursorQuery, "minimum_retention_duration");
                int iB23 = n2.a.b(cursorQuery, "schedule_requested_at");
                int iB24 = n2.a.b(cursorQuery, "run_in_foreground");
                int iB25 = n2.a.b(cursorQuery, "out_of_quota_policy");
                int i11 = iB14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(iB9);
                    int i12 = iB9;
                    String string2 = cursorQuery.getString(iB11);
                    int i13 = iB11;
                    Constraints constraints = new Constraints();
                    int i14 = iB;
                    constraints.setRequiredNetworkType(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(iB)));
                    constraints.setRequiresCharging(cursorQuery.getInt(iB2) != 0);
                    constraints.setRequiresDeviceIdle(cursorQuery.getInt(iB3) != 0);
                    constraints.setRequiresBatteryNotLow(cursorQuery.getInt(iB4) != 0);
                    constraints.setRequiresStorageNotLow(cursorQuery.getInt(iB5) != 0);
                    int i15 = iB2;
                    int i16 = iB3;
                    constraints.setTriggerContentUpdateDelay(cursorQuery.getLong(iB6));
                    constraints.setTriggerMaxContentDelay(cursorQuery.getLong(iB7));
                    constraints.setContentUriTriggers(WorkTypeConverters.byteArrayToContentUriTriggers(cursorQuery.getBlob(iB8)));
                    WorkSpec workSpec = new WorkSpec(string, string2);
                    workSpec.state = WorkTypeConverters.intToState(cursorQuery.getInt(iB10));
                    workSpec.inputMergerClassName = cursorQuery.getString(iB12);
                    workSpec.input = Data.fromByteArray(cursorQuery.getBlob(iB13));
                    int i17 = i11;
                    workSpec.output = Data.fromByteArray(cursorQuery.getBlob(i17));
                    int i18 = iB15;
                    i11 = i17;
                    workSpec.initialDelay = cursorQuery.getLong(i18);
                    int i19 = iB13;
                    int i20 = iB16;
                    workSpec.intervalDuration = cursorQuery.getLong(i20);
                    int i21 = iB4;
                    int i22 = iB17;
                    workSpec.flexDuration = cursorQuery.getLong(i22);
                    int i23 = iB18;
                    workSpec.runAttemptCount = cursorQuery.getInt(i23);
                    int i24 = iB19;
                    workSpec.backoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(i24));
                    iB17 = i22;
                    int i25 = iB20;
                    workSpec.backoffDelayDuration = cursorQuery.getLong(i25);
                    int i26 = iB21;
                    workSpec.periodStartTime = cursorQuery.getLong(i26);
                    iB21 = i26;
                    int i27 = iB22;
                    workSpec.minimumRetentionDuration = cursorQuery.getLong(i27);
                    int i28 = iB23;
                    workSpec.scheduleRequestedAt = cursorQuery.getLong(i28);
                    int i29 = iB24;
                    workSpec.expedited = cursorQuery.getInt(i29) != 0;
                    int i30 = iB25;
                    workSpec.outOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(i30));
                    workSpec.constraints = constraints;
                    arrayList.add(workSpec);
                    iB20 = i25;
                    iB4 = i21;
                    iB19 = i24;
                    iB2 = i15;
                    iB25 = i30;
                    iB13 = i19;
                    iB15 = i18;
                    iB16 = i20;
                    iB18 = i23;
                    iB23 = i28;
                    iB9 = i12;
                    iB11 = i13;
                    iB = i14;
                    iB24 = i29;
                    iB22 = i27;
                    iB3 = i16;
                }
                cursorQuery.close();
                lVar.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorQuery.close();
                lVar.k();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            lVar = lVarI;
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<Data> getInputsFromPrerequisites(String str) {
        l lVarI = l.i(1, "SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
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
                arrayList.add(Data.fromByteArray(cursorQuery.getBlob(0)));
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

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<WorkSpec> getRecentlyCompletedWork(long j10) throws Throwable {
        l lVar;
        l lVarI = l.i(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC");
        lVarI.T(1, j10);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iB = n2.a.b(cursorQuery, "required_network_type");
            int iB2 = n2.a.b(cursorQuery, "requires_charging");
            int iB3 = n2.a.b(cursorQuery, "requires_device_idle");
            int iB4 = n2.a.b(cursorQuery, "requires_battery_not_low");
            int iB5 = n2.a.b(cursorQuery, "requires_storage_not_low");
            int iB6 = n2.a.b(cursorQuery, "trigger_content_update_delay");
            int iB7 = n2.a.b(cursorQuery, "trigger_max_content_delay");
            int iB8 = n2.a.b(cursorQuery, "content_uri_triggers");
            int iB9 = n2.a.b(cursorQuery, "id");
            int iB10 = n2.a.b(cursorQuery, "state");
            int iB11 = n2.a.b(cursorQuery, "worker_class_name");
            int iB12 = n2.a.b(cursorQuery, "input_merger_class_name");
            int iB13 = n2.a.b(cursorQuery, "input");
            int iB14 = n2.a.b(cursorQuery, "output");
            lVar = lVarI;
            try {
                int iB15 = n2.a.b(cursorQuery, "initial_delay");
                int iB16 = n2.a.b(cursorQuery, "interval_duration");
                int iB17 = n2.a.b(cursorQuery, "flex_duration");
                int iB18 = n2.a.b(cursorQuery, "run_attempt_count");
                int iB19 = n2.a.b(cursorQuery, "backoff_policy");
                int iB20 = n2.a.b(cursorQuery, "backoff_delay_duration");
                int iB21 = n2.a.b(cursorQuery, "period_start_time");
                int iB22 = n2.a.b(cursorQuery, "minimum_retention_duration");
                int iB23 = n2.a.b(cursorQuery, "schedule_requested_at");
                int iB24 = n2.a.b(cursorQuery, "run_in_foreground");
                int iB25 = n2.a.b(cursorQuery, "out_of_quota_policy");
                int i10 = iB14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(iB9);
                    int i11 = iB9;
                    String string2 = cursorQuery.getString(iB11);
                    int i12 = iB11;
                    Constraints constraints = new Constraints();
                    int i13 = iB;
                    constraints.setRequiredNetworkType(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(iB)));
                    constraints.setRequiresCharging(cursorQuery.getInt(iB2) != 0);
                    constraints.setRequiresDeviceIdle(cursorQuery.getInt(iB3) != 0);
                    constraints.setRequiresBatteryNotLow(cursorQuery.getInt(iB4) != 0);
                    constraints.setRequiresStorageNotLow(cursorQuery.getInt(iB5) != 0);
                    int i14 = iB2;
                    int i15 = iB3;
                    constraints.setTriggerContentUpdateDelay(cursorQuery.getLong(iB6));
                    constraints.setTriggerMaxContentDelay(cursorQuery.getLong(iB7));
                    constraints.setContentUriTriggers(WorkTypeConverters.byteArrayToContentUriTriggers(cursorQuery.getBlob(iB8)));
                    WorkSpec workSpec = new WorkSpec(string, string2);
                    workSpec.state = WorkTypeConverters.intToState(cursorQuery.getInt(iB10));
                    workSpec.inputMergerClassName = cursorQuery.getString(iB12);
                    workSpec.input = Data.fromByteArray(cursorQuery.getBlob(iB13));
                    int i16 = i10;
                    workSpec.output = Data.fromByteArray(cursorQuery.getBlob(i16));
                    int i17 = iB15;
                    i10 = i16;
                    workSpec.initialDelay = cursorQuery.getLong(i17);
                    int i18 = iB16;
                    int i19 = iB13;
                    workSpec.intervalDuration = cursorQuery.getLong(i18);
                    int i20 = iB4;
                    int i21 = iB17;
                    workSpec.flexDuration = cursorQuery.getLong(i21);
                    int i22 = iB18;
                    workSpec.runAttemptCount = cursorQuery.getInt(i22);
                    int i23 = iB19;
                    workSpec.backoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(i23));
                    iB17 = i21;
                    int i24 = iB20;
                    workSpec.backoffDelayDuration = cursorQuery.getLong(i24);
                    int i25 = iB21;
                    workSpec.periodStartTime = cursorQuery.getLong(i25);
                    iB21 = i25;
                    int i26 = iB22;
                    workSpec.minimumRetentionDuration = cursorQuery.getLong(i26);
                    int i27 = iB23;
                    workSpec.scheduleRequestedAt = cursorQuery.getLong(i27);
                    int i28 = iB24;
                    workSpec.expedited = cursorQuery.getInt(i28) != 0;
                    int i29 = iB25;
                    workSpec.outOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(i29));
                    workSpec.constraints = constraints;
                    arrayList.add(workSpec);
                    iB20 = i24;
                    iB4 = i20;
                    iB19 = i23;
                    iB2 = i14;
                    iB25 = i29;
                    iB15 = i17;
                    iB23 = i27;
                    iB9 = i11;
                    iB11 = i12;
                    iB = i13;
                    iB13 = i19;
                    iB24 = i28;
                    iB16 = i18;
                    iB18 = i22;
                    iB22 = i26;
                    iB3 = i15;
                }
                cursorQuery.close();
                lVar.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorQuery.close();
                lVar.k();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            lVar = lVarI;
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<WorkSpec> getRunningWork() throws Throwable {
        l lVar;
        l lVarI = l.i(0, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1");
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iB = n2.a.b(cursorQuery, "required_network_type");
            int iB2 = n2.a.b(cursorQuery, "requires_charging");
            int iB3 = n2.a.b(cursorQuery, "requires_device_idle");
            int iB4 = n2.a.b(cursorQuery, "requires_battery_not_low");
            int iB5 = n2.a.b(cursorQuery, "requires_storage_not_low");
            int iB6 = n2.a.b(cursorQuery, "trigger_content_update_delay");
            int iB7 = n2.a.b(cursorQuery, "trigger_max_content_delay");
            int iB8 = n2.a.b(cursorQuery, "content_uri_triggers");
            int iB9 = n2.a.b(cursorQuery, "id");
            int iB10 = n2.a.b(cursorQuery, "state");
            int iB11 = n2.a.b(cursorQuery, "worker_class_name");
            int iB12 = n2.a.b(cursorQuery, "input_merger_class_name");
            int iB13 = n2.a.b(cursorQuery, "input");
            int iB14 = n2.a.b(cursorQuery, "output");
            lVar = lVarI;
            try {
                int iB15 = n2.a.b(cursorQuery, "initial_delay");
                int iB16 = n2.a.b(cursorQuery, "interval_duration");
                int iB17 = n2.a.b(cursorQuery, "flex_duration");
                int iB18 = n2.a.b(cursorQuery, "run_attempt_count");
                int iB19 = n2.a.b(cursorQuery, "backoff_policy");
                int iB20 = n2.a.b(cursorQuery, "backoff_delay_duration");
                int iB21 = n2.a.b(cursorQuery, "period_start_time");
                int iB22 = n2.a.b(cursorQuery, "minimum_retention_duration");
                int iB23 = n2.a.b(cursorQuery, "schedule_requested_at");
                int iB24 = n2.a.b(cursorQuery, "run_in_foreground");
                int iB25 = n2.a.b(cursorQuery, "out_of_quota_policy");
                int i10 = iB14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(iB9);
                    int i11 = iB9;
                    String string2 = cursorQuery.getString(iB11);
                    int i12 = iB11;
                    Constraints constraints = new Constraints();
                    int i13 = iB;
                    constraints.setRequiredNetworkType(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(iB)));
                    constraints.setRequiresCharging(cursorQuery.getInt(iB2) != 0);
                    constraints.setRequiresDeviceIdle(cursorQuery.getInt(iB3) != 0);
                    constraints.setRequiresBatteryNotLow(cursorQuery.getInt(iB4) != 0);
                    constraints.setRequiresStorageNotLow(cursorQuery.getInt(iB5) != 0);
                    int i14 = iB2;
                    int i15 = iB3;
                    constraints.setTriggerContentUpdateDelay(cursorQuery.getLong(iB6));
                    constraints.setTriggerMaxContentDelay(cursorQuery.getLong(iB7));
                    constraints.setContentUriTriggers(WorkTypeConverters.byteArrayToContentUriTriggers(cursorQuery.getBlob(iB8)));
                    WorkSpec workSpec = new WorkSpec(string, string2);
                    workSpec.state = WorkTypeConverters.intToState(cursorQuery.getInt(iB10));
                    workSpec.inputMergerClassName = cursorQuery.getString(iB12);
                    workSpec.input = Data.fromByteArray(cursorQuery.getBlob(iB13));
                    int i16 = i10;
                    workSpec.output = Data.fromByteArray(cursorQuery.getBlob(i16));
                    i10 = i16;
                    int i17 = iB15;
                    workSpec.initialDelay = cursorQuery.getLong(i17);
                    int i18 = iB13;
                    int i19 = iB16;
                    workSpec.intervalDuration = cursorQuery.getLong(i19);
                    int i20 = iB4;
                    int i21 = iB17;
                    workSpec.flexDuration = cursorQuery.getLong(i21);
                    int i22 = iB18;
                    workSpec.runAttemptCount = cursorQuery.getInt(i22);
                    int i23 = iB19;
                    workSpec.backoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(i23));
                    iB17 = i21;
                    int i24 = iB20;
                    workSpec.backoffDelayDuration = cursorQuery.getLong(i24);
                    int i25 = iB21;
                    workSpec.periodStartTime = cursorQuery.getLong(i25);
                    iB21 = i25;
                    int i26 = iB22;
                    workSpec.minimumRetentionDuration = cursorQuery.getLong(i26);
                    int i27 = iB23;
                    workSpec.scheduleRequestedAt = cursorQuery.getLong(i27);
                    int i28 = iB24;
                    workSpec.expedited = cursorQuery.getInt(i28) != 0;
                    int i29 = iB25;
                    workSpec.outOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(i29));
                    workSpec.constraints = constraints;
                    arrayList.add(workSpec);
                    iB20 = i24;
                    iB4 = i20;
                    iB19 = i23;
                    iB25 = i29;
                    iB2 = i14;
                    iB13 = i18;
                    iB15 = i17;
                    iB16 = i19;
                    iB18 = i22;
                    iB23 = i27;
                    iB9 = i11;
                    iB11 = i12;
                    iB = i13;
                    iB24 = i28;
                    iB22 = i26;
                    iB3 = i15;
                }
                cursorQuery.close();
                lVar.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorQuery.close();
                lVar.k();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            lVar = lVarI;
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public LiveData<Long> getScheduleRequestedAtLiveData(String str) {
        final l lVarI = l.i(1, "SELECT schedule_requested_at FROM workspec WHERE id=?");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        return this.__db.getInvalidationTracker().a(new String[]{"workspec"}, false, new Callable<Long>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.14
            public void finalize() {
                lVarI.k();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() throws Exception {
                Long lValueOf = null;
                Cursor cursorQuery = WorkSpecDao_Impl.this.__db.query(lVarI, (CancellationSignal) null);
                try {
                    if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                        lValueOf = Long.valueOf(cursorQuery.getLong(0));
                    }
                    return lValueOf;
                } finally {
                    cursorQuery.close();
                }
            }
        });
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<WorkSpec> getScheduledWork() throws Throwable {
        l lVar;
        l lVarI = l.i(0, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iB = n2.a.b(cursorQuery, "required_network_type");
            int iB2 = n2.a.b(cursorQuery, "requires_charging");
            int iB3 = n2.a.b(cursorQuery, "requires_device_idle");
            int iB4 = n2.a.b(cursorQuery, "requires_battery_not_low");
            int iB5 = n2.a.b(cursorQuery, "requires_storage_not_low");
            int iB6 = n2.a.b(cursorQuery, "trigger_content_update_delay");
            int iB7 = n2.a.b(cursorQuery, "trigger_max_content_delay");
            int iB8 = n2.a.b(cursorQuery, "content_uri_triggers");
            int iB9 = n2.a.b(cursorQuery, "id");
            int iB10 = n2.a.b(cursorQuery, "state");
            int iB11 = n2.a.b(cursorQuery, "worker_class_name");
            int iB12 = n2.a.b(cursorQuery, "input_merger_class_name");
            int iB13 = n2.a.b(cursorQuery, "input");
            int iB14 = n2.a.b(cursorQuery, "output");
            lVar = lVarI;
            try {
                int iB15 = n2.a.b(cursorQuery, "initial_delay");
                int iB16 = n2.a.b(cursorQuery, "interval_duration");
                int iB17 = n2.a.b(cursorQuery, "flex_duration");
                int iB18 = n2.a.b(cursorQuery, "run_attempt_count");
                int iB19 = n2.a.b(cursorQuery, "backoff_policy");
                int iB20 = n2.a.b(cursorQuery, "backoff_delay_duration");
                int iB21 = n2.a.b(cursorQuery, "period_start_time");
                int iB22 = n2.a.b(cursorQuery, "minimum_retention_duration");
                int iB23 = n2.a.b(cursorQuery, "schedule_requested_at");
                int iB24 = n2.a.b(cursorQuery, "run_in_foreground");
                int iB25 = n2.a.b(cursorQuery, "out_of_quota_policy");
                int i10 = iB14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(iB9);
                    int i11 = iB9;
                    String string2 = cursorQuery.getString(iB11);
                    int i12 = iB11;
                    Constraints constraints = new Constraints();
                    int i13 = iB;
                    constraints.setRequiredNetworkType(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(iB)));
                    constraints.setRequiresCharging(cursorQuery.getInt(iB2) != 0);
                    constraints.setRequiresDeviceIdle(cursorQuery.getInt(iB3) != 0);
                    constraints.setRequiresBatteryNotLow(cursorQuery.getInt(iB4) != 0);
                    constraints.setRequiresStorageNotLow(cursorQuery.getInt(iB5) != 0);
                    int i14 = iB2;
                    int i15 = iB3;
                    constraints.setTriggerContentUpdateDelay(cursorQuery.getLong(iB6));
                    constraints.setTriggerMaxContentDelay(cursorQuery.getLong(iB7));
                    constraints.setContentUriTriggers(WorkTypeConverters.byteArrayToContentUriTriggers(cursorQuery.getBlob(iB8)));
                    WorkSpec workSpec = new WorkSpec(string, string2);
                    workSpec.state = WorkTypeConverters.intToState(cursorQuery.getInt(iB10));
                    workSpec.inputMergerClassName = cursorQuery.getString(iB12);
                    workSpec.input = Data.fromByteArray(cursorQuery.getBlob(iB13));
                    int i16 = i10;
                    workSpec.output = Data.fromByteArray(cursorQuery.getBlob(i16));
                    i10 = i16;
                    int i17 = iB15;
                    workSpec.initialDelay = cursorQuery.getLong(i17);
                    int i18 = iB13;
                    int i19 = iB16;
                    workSpec.intervalDuration = cursorQuery.getLong(i19);
                    int i20 = iB4;
                    int i21 = iB17;
                    workSpec.flexDuration = cursorQuery.getLong(i21);
                    int i22 = iB18;
                    workSpec.runAttemptCount = cursorQuery.getInt(i22);
                    int i23 = iB19;
                    workSpec.backoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(i23));
                    iB17 = i21;
                    int i24 = iB20;
                    workSpec.backoffDelayDuration = cursorQuery.getLong(i24);
                    int i25 = iB21;
                    workSpec.periodStartTime = cursorQuery.getLong(i25);
                    iB21 = i25;
                    int i26 = iB22;
                    workSpec.minimumRetentionDuration = cursorQuery.getLong(i26);
                    int i27 = iB23;
                    workSpec.scheduleRequestedAt = cursorQuery.getLong(i27);
                    int i28 = iB24;
                    workSpec.expedited = cursorQuery.getInt(i28) != 0;
                    int i29 = iB25;
                    workSpec.outOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(i29));
                    workSpec.constraints = constraints;
                    arrayList.add(workSpec);
                    iB20 = i24;
                    iB4 = i20;
                    iB19 = i23;
                    iB25 = i29;
                    iB2 = i14;
                    iB13 = i18;
                    iB15 = i17;
                    iB16 = i19;
                    iB18 = i22;
                    iB23 = i27;
                    iB9 = i11;
                    iB11 = i12;
                    iB = i13;
                    iB24 = i28;
                    iB22 = i26;
                    iB3 = i15;
                }
                cursorQuery.close();
                lVar.k();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorQuery.close();
                lVar.k();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            lVar = lVarI;
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public WorkInfo.State getState(String str) {
        l lVarI = l.i(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            return cursorQuery.moveToFirst() ? WorkTypeConverters.intToState(cursorQuery.getInt(0)) : null;
        } finally {
            cursorQuery.close();
            lVarI.k();
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<String> getUnfinishedWorkWithName(String str) {
        l lVarI = l.i(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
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

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<String> getUnfinishedWorkWithTag(String str) {
        l lVarI = l.i(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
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

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public WorkSpec getWorkSpec(String str) throws Throwable {
        l lVar;
        WorkSpec workSpec;
        l lVarI = l.i(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iB = n2.a.b(cursorQuery, "required_network_type");
            int iB2 = n2.a.b(cursorQuery, "requires_charging");
            int iB3 = n2.a.b(cursorQuery, "requires_device_idle");
            int iB4 = n2.a.b(cursorQuery, "requires_battery_not_low");
            int iB5 = n2.a.b(cursorQuery, "requires_storage_not_low");
            int iB6 = n2.a.b(cursorQuery, "trigger_content_update_delay");
            int iB7 = n2.a.b(cursorQuery, "trigger_max_content_delay");
            int iB8 = n2.a.b(cursorQuery, "content_uri_triggers");
            int iB9 = n2.a.b(cursorQuery, "id");
            int iB10 = n2.a.b(cursorQuery, "state");
            int iB11 = n2.a.b(cursorQuery, "worker_class_name");
            int iB12 = n2.a.b(cursorQuery, "input_merger_class_name");
            int iB13 = n2.a.b(cursorQuery, "input");
            int iB14 = n2.a.b(cursorQuery, "output");
            lVar = lVarI;
            try {
                int iB15 = n2.a.b(cursorQuery, "initial_delay");
                int iB16 = n2.a.b(cursorQuery, "interval_duration");
                int iB17 = n2.a.b(cursorQuery, "flex_duration");
                int iB18 = n2.a.b(cursorQuery, "run_attempt_count");
                int iB19 = n2.a.b(cursorQuery, "backoff_policy");
                int iB20 = n2.a.b(cursorQuery, "backoff_delay_duration");
                int iB21 = n2.a.b(cursorQuery, "period_start_time");
                int iB22 = n2.a.b(cursorQuery, "minimum_retention_duration");
                int iB23 = n2.a.b(cursorQuery, "schedule_requested_at");
                int iB24 = n2.a.b(cursorQuery, "run_in_foreground");
                int iB25 = n2.a.b(cursorQuery, "out_of_quota_policy");
                if (cursorQuery.moveToFirst()) {
                    String string = cursorQuery.getString(iB9);
                    String string2 = cursorQuery.getString(iB11);
                    Constraints constraints = new Constraints();
                    constraints.setRequiredNetworkType(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(iB)));
                    constraints.setRequiresCharging(cursorQuery.getInt(iB2) != 0);
                    constraints.setRequiresDeviceIdle(cursorQuery.getInt(iB3) != 0);
                    constraints.setRequiresBatteryNotLow(cursorQuery.getInt(iB4) != 0);
                    constraints.setRequiresStorageNotLow(cursorQuery.getInt(iB5) != 0);
                    constraints.setTriggerContentUpdateDelay(cursorQuery.getLong(iB6));
                    constraints.setTriggerMaxContentDelay(cursorQuery.getLong(iB7));
                    constraints.setContentUriTriggers(WorkTypeConverters.byteArrayToContentUriTriggers(cursorQuery.getBlob(iB8)));
                    WorkSpec workSpec2 = new WorkSpec(string, string2);
                    workSpec2.state = WorkTypeConverters.intToState(cursorQuery.getInt(iB10));
                    workSpec2.inputMergerClassName = cursorQuery.getString(iB12);
                    workSpec2.input = Data.fromByteArray(cursorQuery.getBlob(iB13));
                    workSpec2.output = Data.fromByteArray(cursorQuery.getBlob(iB14));
                    workSpec2.initialDelay = cursorQuery.getLong(iB15);
                    workSpec2.intervalDuration = cursorQuery.getLong(iB16);
                    workSpec2.flexDuration = cursorQuery.getLong(iB17);
                    workSpec2.runAttemptCount = cursorQuery.getInt(iB18);
                    workSpec2.backoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(iB19));
                    workSpec2.backoffDelayDuration = cursorQuery.getLong(iB20);
                    workSpec2.periodStartTime = cursorQuery.getLong(iB21);
                    workSpec2.minimumRetentionDuration = cursorQuery.getLong(iB22);
                    workSpec2.scheduleRequestedAt = cursorQuery.getLong(iB23);
                    workSpec2.expedited = cursorQuery.getInt(iB24) != 0;
                    workSpec2.outOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(iB25));
                    workSpec2.constraints = constraints;
                    workSpec = workSpec2;
                } else {
                    workSpec = null;
                }
                cursorQuery.close();
                lVar.k();
                return workSpec;
            } catch (Throwable th2) {
                th = th2;
                cursorQuery.close();
                lVar.k();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            lVar = lVarI;
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<WorkSpec.IdAndState> getWorkSpecIdAndStatesForName(String str) {
        l lVarI = l.i(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iB = n2.a.b(cursorQuery, "id");
            int iB2 = n2.a.b(cursorQuery, "state");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                WorkSpec.IdAndState idAndState = new WorkSpec.IdAndState();
                idAndState.id = cursorQuery.getString(iB);
                idAndState.state = WorkTypeConverters.intToState(cursorQuery.getInt(iB2));
                arrayList.add(idAndState);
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

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public WorkSpec[] getWorkSpecs(List<String> list) throws Throwable {
        l lVar;
        StringBuilder sbA = b.a("SELECT * FROM workspec WHERE id IN (");
        int size = list.size();
        c.a(size, sbA);
        sbA.append(")");
        l lVarI = l.i(size, sbA.toString());
        int i10 = 1;
        for (String str : list) {
            if (str == null) {
                lVarI.b0(i10);
            } else {
                lVarI.M(i10, str);
            }
            i10++;
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            int iB = n2.a.b(cursorQuery, "required_network_type");
            int iB2 = n2.a.b(cursorQuery, "requires_charging");
            int iB3 = n2.a.b(cursorQuery, "requires_device_idle");
            int iB4 = n2.a.b(cursorQuery, "requires_battery_not_low");
            int iB5 = n2.a.b(cursorQuery, "requires_storage_not_low");
            int iB6 = n2.a.b(cursorQuery, "trigger_content_update_delay");
            int iB7 = n2.a.b(cursorQuery, "trigger_max_content_delay");
            int iB8 = n2.a.b(cursorQuery, "content_uri_triggers");
            int iB9 = n2.a.b(cursorQuery, "id");
            int iB10 = n2.a.b(cursorQuery, "state");
            int iB11 = n2.a.b(cursorQuery, "worker_class_name");
            int iB12 = n2.a.b(cursorQuery, "input_merger_class_name");
            int iB13 = n2.a.b(cursorQuery, "input");
            int iB14 = n2.a.b(cursorQuery, "output");
            lVar = lVarI;
            try {
                int iB15 = n2.a.b(cursorQuery, "initial_delay");
                int iB16 = n2.a.b(cursorQuery, "interval_duration");
                int iB17 = n2.a.b(cursorQuery, "flex_duration");
                int iB18 = n2.a.b(cursorQuery, "run_attempt_count");
                int iB19 = n2.a.b(cursorQuery, "backoff_policy");
                int iB20 = n2.a.b(cursorQuery, "backoff_delay_duration");
                int iB21 = n2.a.b(cursorQuery, "period_start_time");
                int iB22 = n2.a.b(cursorQuery, "minimum_retention_duration");
                int iB23 = n2.a.b(cursorQuery, "schedule_requested_at");
                int iB24 = n2.a.b(cursorQuery, "run_in_foreground");
                int iB25 = n2.a.b(cursorQuery, "out_of_quota_policy");
                WorkSpec[] workSpecArr = new WorkSpec[cursorQuery.getCount()];
                int i11 = 0;
                while (cursorQuery.moveToNext()) {
                    WorkSpec[] workSpecArr2 = workSpecArr;
                    String string = cursorQuery.getString(iB9);
                    int i12 = iB9;
                    String string2 = cursorQuery.getString(iB11);
                    int i13 = iB11;
                    Constraints constraints = new Constraints();
                    int i14 = iB;
                    constraints.setRequiredNetworkType(WorkTypeConverters.intToNetworkType(cursorQuery.getInt(iB)));
                    constraints.setRequiresCharging(cursorQuery.getInt(iB2) != 0);
                    constraints.setRequiresDeviceIdle(cursorQuery.getInt(iB3) != 0);
                    constraints.setRequiresBatteryNotLow(cursorQuery.getInt(iB4) != 0);
                    constraints.setRequiresStorageNotLow(cursorQuery.getInt(iB5) != 0);
                    int i15 = iB2;
                    int i16 = iB3;
                    constraints.setTriggerContentUpdateDelay(cursorQuery.getLong(iB6));
                    constraints.setTriggerMaxContentDelay(cursorQuery.getLong(iB7));
                    constraints.setContentUriTriggers(WorkTypeConverters.byteArrayToContentUriTriggers(cursorQuery.getBlob(iB8)));
                    WorkSpec workSpec = new WorkSpec(string, string2);
                    workSpec.state = WorkTypeConverters.intToState(cursorQuery.getInt(iB10));
                    workSpec.inputMergerClassName = cursorQuery.getString(iB12);
                    workSpec.input = Data.fromByteArray(cursorQuery.getBlob(iB13));
                    workSpec.output = Data.fromByteArray(cursorQuery.getBlob(iB14));
                    int i17 = iB14;
                    int i18 = iB15;
                    workSpec.initialDelay = cursorQuery.getLong(i18);
                    iB15 = i18;
                    int i19 = iB16;
                    workSpec.intervalDuration = cursorQuery.getLong(i19);
                    int i20 = iB13;
                    int i21 = iB17;
                    workSpec.flexDuration = cursorQuery.getLong(i21);
                    int i22 = iB18;
                    workSpec.runAttemptCount = cursorQuery.getInt(i22);
                    int i23 = iB19;
                    workSpec.backoffPolicy = WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(i23));
                    iB17 = i21;
                    int i24 = iB20;
                    workSpec.backoffDelayDuration = cursorQuery.getLong(i24);
                    int i25 = iB21;
                    workSpec.periodStartTime = cursorQuery.getLong(i25);
                    iB21 = i25;
                    int i26 = iB22;
                    workSpec.minimumRetentionDuration = cursorQuery.getLong(i26);
                    iB22 = i26;
                    int i27 = iB23;
                    workSpec.scheduleRequestedAt = cursorQuery.getLong(i27);
                    int i28 = iB24;
                    workSpec.expedited = cursorQuery.getInt(i28) != 0;
                    int i29 = iB25;
                    workSpec.outOfQuotaPolicy = WorkTypeConverters.intToOutOfQuotaPolicy(cursorQuery.getInt(i29));
                    workSpec.constraints = constraints;
                    workSpecArr2[i11] = workSpec;
                    i11++;
                    iB20 = i24;
                    iB13 = i20;
                    iB16 = i19;
                    iB18 = i22;
                    iB19 = i23;
                    iB25 = i29;
                    iB2 = i15;
                    iB23 = i27;
                    workSpecArr = workSpecArr2;
                    iB9 = i12;
                    iB11 = i13;
                    iB = i14;
                    iB24 = i28;
                    iB14 = i17;
                    iB3 = i16;
                }
                WorkSpec[] workSpecArr3 = workSpecArr;
                cursorQuery.close();
                lVar.k();
                return workSpecArr3;
            } catch (Throwable th2) {
                th = th2;
                cursorQuery.close();
                lVar.k();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            lVar = lVarI;
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public WorkSpec.WorkInfoPojo getWorkStatusPojoForId(String str) {
        l lVarI = l.i(1, "SELECT id, state, output, run_attempt_count FROM workspec WHERE id=?");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Cursor cursorB = n2.b.b(this.__db, lVarI, true);
            try {
                int iB = n2.a.b(cursorB, "id");
                int iB2 = n2.a.b(cursorB, "state");
                int iB3 = n2.a.b(cursorB, "output");
                int iB4 = n2.a.b(cursorB, "run_attempt_count");
                a<String, ArrayList<String>> aVar = new a<>();
                a<String, ArrayList<Data>> aVar2 = new a<>();
                while (cursorB.moveToNext()) {
                    if (!cursorB.isNull(iB)) {
                        String string = cursorB.getString(iB);
                        if (aVar.get(string) == null) {
                            aVar.put(string, new ArrayList<>());
                        }
                    }
                    if (!cursorB.isNull(iB)) {
                        String string2 = cursorB.getString(iB);
                        if (aVar2.get(string2) == null) {
                            aVar2.put(string2, new ArrayList<>());
                        }
                    }
                }
                cursorB.moveToPosition(-1);
                __fetchRelationshipWorkTagAsjavaLangString(aVar);
                __fetchRelationshipWorkProgressAsandroidxWorkData(aVar2);
                WorkSpec.WorkInfoPojo workInfoPojo = null;
                if (cursorB.moveToFirst()) {
                    ArrayList<String> arrayList = !cursorB.isNull(iB) ? aVar.get(cursorB.getString(iB)) : null;
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    ArrayList<Data> arrayList2 = cursorB.isNull(iB) ? null : aVar2.get(cursorB.getString(iB));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    WorkSpec.WorkInfoPojo workInfoPojo2 = new WorkSpec.WorkInfoPojo();
                    workInfoPojo2.id = cursorB.getString(iB);
                    workInfoPojo2.state = WorkTypeConverters.intToState(cursorB.getInt(iB2));
                    workInfoPojo2.output = Data.fromByteArray(cursorB.getBlob(iB3));
                    workInfoPojo2.runAttemptCount = cursorB.getInt(iB4);
                    workInfoPojo2.tags = arrayList;
                    workInfoPojo2.progress = arrayList2;
                    workInfoPojo = workInfoPojo2;
                }
                this.__db.setTransactionSuccessful();
                cursorB.close();
                lVarI.k();
                this.__db.endTransaction();
                return workInfoPojo;
            } catch (Throwable th2) {
                cursorB.close();
                lVarI.k();
                throw th2;
            }
        } catch (Throwable th3) {
            this.__db.endTransaction();
            throw th3;
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForIds(List<String> list) {
        StringBuilder sbA = b.a("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
        int size = list.size();
        c.a(size, sbA);
        sbA.append(")");
        l lVarI = l.i(size, sbA.toString());
        int i10 = 1;
        for (String str : list) {
            if (str == null) {
                lVarI.b0(i10);
            } else {
                lVarI.M(i10, str);
            }
            i10++;
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Cursor cursorB = n2.b.b(this.__db, lVarI, true);
            try {
                int iB = n2.a.b(cursorB, "id");
                int iB2 = n2.a.b(cursorB, "state");
                int iB3 = n2.a.b(cursorB, "output");
                int iB4 = n2.a.b(cursorB, "run_attempt_count");
                a<String, ArrayList<String>> aVar = new a<>();
                a<String, ArrayList<Data>> aVar2 = new a<>();
                while (cursorB.moveToNext()) {
                    if (!cursorB.isNull(iB)) {
                        String string = cursorB.getString(iB);
                        if (aVar.get(string) == null) {
                            aVar.put(string, new ArrayList<>());
                        }
                    }
                    if (!cursorB.isNull(iB)) {
                        String string2 = cursorB.getString(iB);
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
                    ArrayList<String> arrayList2 = !cursorB.isNull(iB) ? aVar.get(cursorB.getString(iB)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    ArrayList<Data> arrayList3 = cursorB.isNull(iB) ? null : aVar2.get(cursorB.getString(iB));
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList<>();
                    }
                    WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                    workInfoPojo.id = cursorB.getString(iB);
                    workInfoPojo.state = WorkTypeConverters.intToState(cursorB.getInt(iB2));
                    workInfoPojo.output = Data.fromByteArray(cursorB.getBlob(iB3));
                    workInfoPojo.runAttemptCount = cursorB.getInt(iB4);
                    workInfoPojo.tags = arrayList2;
                    workInfoPojo.progress = arrayList3;
                    arrayList.add(workInfoPojo);
                }
                this.__db.setTransactionSuccessful();
                cursorB.close();
                lVarI.k();
                this.__db.endTransaction();
                return arrayList;
            } catch (Throwable th2) {
                cursorB.close();
                lVarI.k();
                throw th2;
            }
        } catch (Throwable th3) {
            this.__db.endTransaction();
            throw th3;
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForName(String str) {
        l lVarI = l.i(1, "SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Cursor cursorB = n2.b.b(this.__db, lVarI, true);
            try {
                int iB = n2.a.b(cursorB, "id");
                int iB2 = n2.a.b(cursorB, "state");
                int iB3 = n2.a.b(cursorB, "output");
                int iB4 = n2.a.b(cursorB, "run_attempt_count");
                a<String, ArrayList<String>> aVar = new a<>();
                a<String, ArrayList<Data>> aVar2 = new a<>();
                while (cursorB.moveToNext()) {
                    if (!cursorB.isNull(iB)) {
                        String string = cursorB.getString(iB);
                        if (aVar.get(string) == null) {
                            aVar.put(string, new ArrayList<>());
                        }
                    }
                    if (!cursorB.isNull(iB)) {
                        String string2 = cursorB.getString(iB);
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
                    ArrayList<String> arrayList2 = !cursorB.isNull(iB) ? aVar.get(cursorB.getString(iB)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    ArrayList<Data> arrayList3 = cursorB.isNull(iB) ? null : aVar2.get(cursorB.getString(iB));
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList<>();
                    }
                    WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                    workInfoPojo.id = cursorB.getString(iB);
                    workInfoPojo.state = WorkTypeConverters.intToState(cursorB.getInt(iB2));
                    workInfoPojo.output = Data.fromByteArray(cursorB.getBlob(iB3));
                    workInfoPojo.runAttemptCount = cursorB.getInt(iB4);
                    workInfoPojo.tags = arrayList2;
                    workInfoPojo.progress = arrayList3;
                    arrayList.add(workInfoPojo);
                }
                this.__db.setTransactionSuccessful();
                cursorB.close();
                lVarI.k();
                this.__db.endTransaction();
                return arrayList;
            } catch (Throwable th2) {
                cursorB.close();
                lVarI.k();
                throw th2;
            }
        } catch (Throwable th3) {
            this.__db.endTransaction();
            throw th3;
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForTag(String str) {
        l lVarI = l.i(1, "SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Cursor cursorB = n2.b.b(this.__db, lVarI, true);
            try {
                int iB = n2.a.b(cursorB, "id");
                int iB2 = n2.a.b(cursorB, "state");
                int iB3 = n2.a.b(cursorB, "output");
                int iB4 = n2.a.b(cursorB, "run_attempt_count");
                a<String, ArrayList<String>> aVar = new a<>();
                a<String, ArrayList<Data>> aVar2 = new a<>();
                while (cursorB.moveToNext()) {
                    if (!cursorB.isNull(iB)) {
                        String string = cursorB.getString(iB);
                        if (aVar.get(string) == null) {
                            aVar.put(string, new ArrayList<>());
                        }
                    }
                    if (!cursorB.isNull(iB)) {
                        String string2 = cursorB.getString(iB);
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
                    ArrayList<String> arrayList2 = !cursorB.isNull(iB) ? aVar.get(cursorB.getString(iB)) : null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    ArrayList<Data> arrayList3 = cursorB.isNull(iB) ? null : aVar2.get(cursorB.getString(iB));
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList<>();
                    }
                    WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                    workInfoPojo.id = cursorB.getString(iB);
                    workInfoPojo.state = WorkTypeConverters.intToState(cursorB.getInt(iB2));
                    workInfoPojo.output = Data.fromByteArray(cursorB.getBlob(iB3));
                    workInfoPojo.runAttemptCount = cursorB.getInt(iB4);
                    workInfoPojo.tags = arrayList2;
                    workInfoPojo.progress = arrayList3;
                    arrayList.add(workInfoPojo);
                }
                this.__db.setTransactionSuccessful();
                cursorB.close();
                lVarI.k();
                this.__db.endTransaction();
                return arrayList;
            } catch (Throwable th2) {
                cursorB.close();
                lVarI.k();
                throw th2;
            }
        } catch (Throwable th3) {
            this.__db.endTransaction();
            throw th3;
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForIds(List<String> list) {
        StringBuilder sbA = b.a("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (");
        int size = list.size();
        c.a(size, sbA);
        sbA.append(")");
        final l lVarI = l.i(size, sbA.toString());
        int i10 = 1;
        for (String str : list) {
            if (str == null) {
                lVarI.b0(i10);
            } else {
                lVarI.M(i10, str);
            }
            i10++;
        }
        return this.__db.getInvalidationTracker().a(new String[]{"WorkTag", "WorkProgress", "workspec"}, true, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.11
            public void finalize() {
                lVarI.k();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                WorkSpecDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorB = n2.b.b(WorkSpecDao_Impl.this.__db, lVarI, true);
                    try {
                        int iB = n2.a.b(cursorB, "id");
                        int iB2 = n2.a.b(cursorB, "state");
                        int iB3 = n2.a.b(cursorB, "output");
                        int iB4 = n2.a.b(cursorB, "run_attempt_count");
                        a aVar = new a();
                        a aVar2 = new a();
                        while (cursorB.moveToNext()) {
                            if (!cursorB.isNull(iB)) {
                                String string = cursorB.getString(iB);
                                if (((ArrayList) aVar.get(string)) == null) {
                                    aVar.put(string, new ArrayList());
                                }
                            }
                            if (!cursorB.isNull(iB)) {
                                String string2 = cursorB.getString(iB);
                                if (((ArrayList) aVar2.get(string2)) == null) {
                                    aVar2.put(string2, new ArrayList());
                                }
                            }
                        }
                        cursorB.moveToPosition(-1);
                        WorkSpecDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(aVar);
                        WorkSpecDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(aVar2);
                        ArrayList arrayList = new ArrayList(cursorB.getCount());
                        while (cursorB.moveToNext()) {
                            ArrayList arrayList2 = !cursorB.isNull(iB) ? (ArrayList) aVar.get(cursorB.getString(iB)) : null;
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList3 = cursorB.isNull(iB) ? null : (ArrayList) aVar2.get(cursorB.getString(iB));
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                            workInfoPojo.id = cursorB.getString(iB);
                            workInfoPojo.state = WorkTypeConverters.intToState(cursorB.getInt(iB2));
                            workInfoPojo.output = Data.fromByteArray(cursorB.getBlob(iB3));
                            workInfoPojo.runAttemptCount = cursorB.getInt(iB4);
                            workInfoPojo.tags = arrayList2;
                            workInfoPojo.progress = arrayList3;
                            arrayList.add(workInfoPojo);
                        }
                        WorkSpecDao_Impl.this.__db.setTransactionSuccessful();
                        cursorB.close();
                        WorkSpecDao_Impl.this.__db.endTransaction();
                        return arrayList;
                    } catch (Throwable th2) {
                        cursorB.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    WorkSpecDao_Impl.this.__db.endTransaction();
                    throw th3;
                }
            }
        });
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForName(String str) {
        final l lVarI = l.i(1, "SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        return this.__db.getInvalidationTracker().a(new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, true, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.13
            public void finalize() {
                lVarI.k();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                WorkSpecDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorB = n2.b.b(WorkSpecDao_Impl.this.__db, lVarI, true);
                    try {
                        int iB = n2.a.b(cursorB, "id");
                        int iB2 = n2.a.b(cursorB, "state");
                        int iB3 = n2.a.b(cursorB, "output");
                        int iB4 = n2.a.b(cursorB, "run_attempt_count");
                        a aVar = new a();
                        a aVar2 = new a();
                        while (cursorB.moveToNext()) {
                            if (!cursorB.isNull(iB)) {
                                String string = cursorB.getString(iB);
                                if (((ArrayList) aVar.get(string)) == null) {
                                    aVar.put(string, new ArrayList());
                                }
                            }
                            if (!cursorB.isNull(iB)) {
                                String string2 = cursorB.getString(iB);
                                if (((ArrayList) aVar2.get(string2)) == null) {
                                    aVar2.put(string2, new ArrayList());
                                }
                            }
                        }
                        cursorB.moveToPosition(-1);
                        WorkSpecDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(aVar);
                        WorkSpecDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(aVar2);
                        ArrayList arrayList = new ArrayList(cursorB.getCount());
                        while (cursorB.moveToNext()) {
                            ArrayList arrayList2 = !cursorB.isNull(iB) ? (ArrayList) aVar.get(cursorB.getString(iB)) : null;
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList3 = cursorB.isNull(iB) ? null : (ArrayList) aVar2.get(cursorB.getString(iB));
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                            workInfoPojo.id = cursorB.getString(iB);
                            workInfoPojo.state = WorkTypeConverters.intToState(cursorB.getInt(iB2));
                            workInfoPojo.output = Data.fromByteArray(cursorB.getBlob(iB3));
                            workInfoPojo.runAttemptCount = cursorB.getInt(iB4);
                            workInfoPojo.tags = arrayList2;
                            workInfoPojo.progress = arrayList3;
                            arrayList.add(workInfoPojo);
                        }
                        WorkSpecDao_Impl.this.__db.setTransactionSuccessful();
                        cursorB.close();
                        WorkSpecDao_Impl.this.__db.endTransaction();
                        return arrayList;
                    } catch (Throwable th2) {
                        cursorB.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    WorkSpecDao_Impl.this.__db.endTransaction();
                    throw th3;
                }
            }
        });
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForTag(String str) {
        final l lVarI = l.i(1, "SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
        if (str == null) {
            lVarI.b0(1);
        } else {
            lVarI.M(1, str);
        }
        return this.__db.getInvalidationTracker().a(new String[]{"WorkTag", "WorkProgress", "workspec", "worktag"}, true, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.WorkSpecDao_Impl.12
            public void finalize() {
                lVarI.k();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                WorkSpecDao_Impl.this.__db.beginTransaction();
                try {
                    Cursor cursorB = n2.b.b(WorkSpecDao_Impl.this.__db, lVarI, true);
                    try {
                        int iB = n2.a.b(cursorB, "id");
                        int iB2 = n2.a.b(cursorB, "state");
                        int iB3 = n2.a.b(cursorB, "output");
                        int iB4 = n2.a.b(cursorB, "run_attempt_count");
                        a aVar = new a();
                        a aVar2 = new a();
                        while (cursorB.moveToNext()) {
                            if (!cursorB.isNull(iB)) {
                                String string = cursorB.getString(iB);
                                if (((ArrayList) aVar.get(string)) == null) {
                                    aVar.put(string, new ArrayList());
                                }
                            }
                            if (!cursorB.isNull(iB)) {
                                String string2 = cursorB.getString(iB);
                                if (((ArrayList) aVar2.get(string2)) == null) {
                                    aVar2.put(string2, new ArrayList());
                                }
                            }
                        }
                        cursorB.moveToPosition(-1);
                        WorkSpecDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(aVar);
                        WorkSpecDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(aVar2);
                        ArrayList arrayList = new ArrayList(cursorB.getCount());
                        while (cursorB.moveToNext()) {
                            ArrayList arrayList2 = !cursorB.isNull(iB) ? (ArrayList) aVar.get(cursorB.getString(iB)) : null;
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList3 = cursorB.isNull(iB) ? null : (ArrayList) aVar2.get(cursorB.getString(iB));
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            WorkSpec.WorkInfoPojo workInfoPojo = new WorkSpec.WorkInfoPojo();
                            workInfoPojo.id = cursorB.getString(iB);
                            workInfoPojo.state = WorkTypeConverters.intToState(cursorB.getInt(iB2));
                            workInfoPojo.output = Data.fromByteArray(cursorB.getBlob(iB3));
                            workInfoPojo.runAttemptCount = cursorB.getInt(iB4);
                            workInfoPojo.tags = arrayList2;
                            workInfoPojo.progress = arrayList3;
                            arrayList.add(workInfoPojo);
                        }
                        WorkSpecDao_Impl.this.__db.setTransactionSuccessful();
                        cursorB.close();
                        WorkSpecDao_Impl.this.__db.endTransaction();
                        return arrayList;
                    } catch (Throwable th2) {
                        cursorB.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    WorkSpecDao_Impl.this.__db.endTransaction();
                    throw th3;
                }
            }
        });
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public boolean hasUnfinishedWork() {
        boolean z10 = false;
        l lVarI = l.i(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = this.__db.query(lVarI, (CancellationSignal) null);
        try {
            if (cursorQuery.moveToFirst() && cursorQuery.getInt(0) != 0) {
                z10 = true;
            }
            return z10;
        } finally {
            cursorQuery.close();
            lVarI.k();
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public int incrementWorkSpecRunAttemptCount(String str) {
        this.__db.assertNotSuspendingTransaction();
        o2.f fVarAcquire = this.__preparedStmtOfIncrementWorkSpecRunAttemptCount.acquire();
        if (str == null) {
            fVarAcquire.b0(1);
        } else {
            fVarAcquire.M(1, str);
        }
        this.__db.beginTransaction();
        try {
            int iO = fVarAcquire.o();
            this.__db.setTransactionSuccessful();
            return iO;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfIncrementWorkSpecRunAttemptCount.release(fVarAcquire);
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public void insertWorkSpec(WorkSpec workSpec) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfWorkSpec.insert(workSpec);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public int markWorkSpecScheduled(String str, long j10) {
        this.__db.assertNotSuspendingTransaction();
        o2.f fVarAcquire = this.__preparedStmtOfMarkWorkSpecScheduled.acquire();
        fVarAcquire.T(1, j10);
        if (str == null) {
            fVarAcquire.b0(2);
        } else {
            fVarAcquire.M(2, str);
        }
        this.__db.beginTransaction();
        try {
            int iO = fVarAcquire.o();
            this.__db.setTransactionSuccessful();
            return iO;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfMarkWorkSpecScheduled.release(fVarAcquire);
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast() {
        this.__db.assertNotSuspendingTransaction();
        o2.f fVarAcquire = this.__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast.acquire();
        this.__db.beginTransaction();
        try {
            fVarAcquire.o();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfPruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast.release(fVarAcquire);
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public int resetScheduledState() {
        this.__db.assertNotSuspendingTransaction();
        o2.f fVarAcquire = this.__preparedStmtOfResetScheduledState.acquire();
        this.__db.beginTransaction();
        try {
            int iO = fVarAcquire.o();
            this.__db.setTransactionSuccessful();
            return iO;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfResetScheduledState.release(fVarAcquire);
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public int resetWorkSpecRunAttemptCount(String str) {
        this.__db.assertNotSuspendingTransaction();
        o2.f fVarAcquire = this.__preparedStmtOfResetWorkSpecRunAttemptCount.acquire();
        if (str == null) {
            fVarAcquire.b0(1);
        } else {
            fVarAcquire.M(1, str);
        }
        this.__db.beginTransaction();
        try {
            int iO = fVarAcquire.o();
            this.__db.setTransactionSuccessful();
            return iO;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfResetWorkSpecRunAttemptCount.release(fVarAcquire);
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public void setOutput(String str, Data data) throws Throwable {
        this.__db.assertNotSuspendingTransaction();
        o2.f fVarAcquire = this.__preparedStmtOfSetOutput.acquire();
        byte[] byteArrayInternal = Data.toByteArrayInternal(data);
        if (byteArrayInternal == null) {
            fVarAcquire.b0(1);
        } else {
            fVarAcquire.W(1, byteArrayInternal);
        }
        if (str == null) {
            fVarAcquire.b0(2);
        } else {
            fVarAcquire.M(2, str);
        }
        this.__db.beginTransaction();
        try {
            fVarAcquire.o();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfSetOutput.release(fVarAcquire);
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public void setPeriodStartTime(String str, long j10) {
        this.__db.assertNotSuspendingTransaction();
        o2.f fVarAcquire = this.__preparedStmtOfSetPeriodStartTime.acquire();
        fVarAcquire.T(1, j10);
        if (str == null) {
            fVarAcquire.b0(2);
        } else {
            fVarAcquire.M(2, str);
        }
        this.__db.beginTransaction();
        try {
            fVarAcquire.o();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfSetPeriodStartTime.release(fVarAcquire);
        }
    }

    @Override // androidx.p004work.impl.model.WorkSpecDao
    public int setState(WorkInfo.State state, String... strArr) {
        this.__db.assertNotSuspendingTransaction();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UPDATE workspec SET state=? WHERE id IN (");
        c.a(strArr.length, sb2);
        sb2.append(")");
        o2.f fVarCompileStatement = this.__db.compileStatement(sb2.toString());
        fVarCompileStatement.T(1, WorkTypeConverters.stateToInt(state));
        int i10 = 2;
        for (String str : strArr) {
            if (str == null) {
                fVarCompileStatement.b0(i10);
            } else {
                fVarCompileStatement.M(i10, str);
            }
            i10++;
        }
        this.__db.beginTransaction();
        try {
            int iO = fVarCompileStatement.o();
            this.__db.setTransactionSuccessful();
            return iO;
        } finally {
            this.__db.endTransaction();
        }
    }
}
