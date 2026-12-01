package androidx.p004work.impl.utils;

import android.os.Build;
import android.taobao.windvane.extra.uc.i;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.p004work.Constraints;
import androidx.p004work.Data;
import androidx.p004work.ExistingWorkPolicy;
import androidx.p004work.Logger;
import androidx.p004work.Operation;
import androidx.p004work.WorkInfo;
import androidx.p004work.WorkRequest;
import androidx.p004work.impl.OperationImpl;
import androidx.p004work.impl.Scheduler;
import androidx.p004work.impl.Schedulers;
import androidx.p004work.impl.WorkContinuationImpl;
import androidx.p004work.impl.WorkDatabase;
import androidx.p004work.impl.WorkManagerImpl;
import androidx.p004work.impl.background.systemalarm.RescheduleReceiver;
import androidx.p004work.impl.model.Dependency;
import androidx.p004work.impl.model.DependencyDao;
import androidx.p004work.impl.model.WorkName;
import androidx.p004work.impl.model.WorkSpec;
import androidx.p004work.impl.model.WorkSpecDao;
import androidx.p004work.impl.model.WorkTag;
import androidx.p004work.impl.workers.ConstraintTrackingWorker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class EnqueueRunnable implements Runnable {
    private static final String TAG = Logger.tagWithPrefix("EnqueueRunnable");
    private final OperationImpl mOperation = new OperationImpl();
    private final WorkContinuationImpl mWorkContinuation;

    public EnqueueRunnable(@NonNull WorkContinuationImpl workContinuationImpl) {
        this.mWorkContinuation = workContinuationImpl;
    }

    private static boolean enqueueContinuation(@NonNull WorkContinuationImpl workContinuationImpl) {
        boolean zEnqueueWorkWithPrerequisites = enqueueWorkWithPrerequisites(workContinuationImpl.getWorkManagerImpl(), workContinuationImpl.getWork(), (String[]) WorkContinuationImpl.prerequisitesFor(workContinuationImpl).toArray(new String[0]), workContinuationImpl.getName(), workContinuationImpl.getExistingWorkPolicy());
        workContinuationImpl.markEnqueued();
        return zEnqueueWorkWithPrerequisites;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0191  */
    /* JADX WARN: Code duplicated, block: B:108:0x0195  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b7 A[LOOP:4: B:118:0x01b5->B:119:0x01b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:123:0x01da A[LOOP:5: B:121:0x01d4->B:123:0x01da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:141:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0140  */
    /* JADX WARN: Instruction removed from duplicated block: B:117:0x01b3, please report this as an issue */
    private static boolean enqueueWorkWithPrerequisites(WorkManagerImpl workManagerImpl, @NonNull List<? extends WorkRequest> list, String[] strArr, String str, ExistingWorkPolicy existingWorkPolicy) {
        boolean z10;
        boolean z11;
        boolean z12;
        WorkDatabase workDatabase;
        boolean z13;
        int i10;
        Iterator<String> it;
        int i11;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabase2 = workManagerImpl.getWorkDatabase();
        boolean z14 = strArr2 != null && strArr2.length > 0;
        if (z14) {
            z10 = true;
            z11 = false;
            z12 = false;
            for (String str2 : strArr2) {
                WorkSpec workSpec = workDatabase2.workSpecDao().getWorkSpec(str2);
                if (workSpec == null) {
                    Logger.get().error(TAG, i.b("Prerequisite ", str2, " doesn't exist; not enqueuing"), new Throwable[0]);
                    return false;
                }
                WorkInfo.State state = workSpec.state;
                z10 &= state == WorkInfo.State.SUCCEEDED;
                if (state == WorkInfo.State.FAILED) {
                    z12 = true;
                } else if (state == WorkInfo.State.CANCELLED) {
                    z11 = true;
                }
            }
        } else {
            z10 = true;
            z11 = false;
            z12 = false;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z14) {
            workDatabase = workDatabase2;
            z13 = false;
        } else {
            List<WorkSpec.IdAndState> workSpecIdAndStatesForName = workDatabase2.workSpecDao().getWorkSpecIdAndStatesForName(str);
            if (workSpecIdAndStatesForName.isEmpty()) {
                workDatabase = workDatabase2;
            } else if (existingWorkPolicy == ExistingWorkPolicy.APPEND || existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE) {
                DependencyDao dependencyDao = workDatabase2.dependencyDao();
                ArrayList arrayList = new ArrayList();
                for (WorkSpec.IdAndState idAndState : workSpecIdAndStatesForName) {
                    if (!dependencyDao.hasDependents(idAndState.id)) {
                        WorkInfo.State state2 = idAndState.state;
                        boolean z15 = (state2 == WorkInfo.State.SUCCEEDED) & z10;
                        if (state2 == WorkInfo.State.FAILED) {
                            z12 = true;
                        } else if (state2 == WorkInfo.State.CANCELLED) {
                            z11 = true;
                        }
                        arrayList.add(idAndState.id);
                        z10 = z15;
                    }
                    workDatabase2 = workDatabase2;
                }
                workDatabase = workDatabase2;
                List list2 = arrayList;
                list2 = arrayList;
                if (existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE && (z11 || z12)) {
                    WorkSpecDao workSpecDao = workDatabase.workSpecDao();
                    Iterator<WorkSpec.IdAndState> it2 = workSpecDao.getWorkSpecIdAndStatesForName(str).iterator();
                    while (it2.hasNext()) {
                        workSpecDao.delete(it2.next().id);
                    }
                    z11 = false;
                    z12 = false;
                    list2 = Collections.EMPTY_LIST;
                }
                strArr2 = (String[]) list2.toArray(strArr2);
                z14 = strArr2.length > 0;
            } else {
                if (existingWorkPolicy == ExistingWorkPolicy.KEEP) {
                    Iterator<WorkSpec.IdAndState> it3 = workSpecIdAndStatesForName.iterator();
                    while (it3.hasNext()) {
                        WorkInfo.State state3 = it3.next().state;
                        if (state3 == WorkInfo.State.ENQUEUED || state3 == WorkInfo.State.RUNNING) {
                            return false;
                        }
                    }
                }
                CancelWorkRunnable.forName(str, workManagerImpl, false).run();
                WorkSpecDao workSpecDao2 = workDatabase2.workSpecDao();
                Iterator<WorkSpec.IdAndState> it4 = workSpecIdAndStatesForName.iterator();
                while (it4.hasNext()) {
                    workSpecDao2.delete(it4.next().id);
                }
                workDatabase = workDatabase2;
                z13 = true;
            }
            z13 = false;
        }
        for (WorkRequest workRequest : list) {
            WorkSpec workSpec2 = workRequest.getWorkSpec();
            if (!z14 || z10) {
                if (workSpec2.isPeriodic()) {
                    workSpec2.periodStartTime = 0L;
                } else {
                    workSpec2.periodStartTime = jCurrentTimeMillis;
                }
                i10 = Build.VERSION.SDK_INT;
                if (i10 < 23 && i10 <= 25) {
                    tryDelegateConstrainedWorkSpec(workSpec2);
                } else if (i10 <= 22 && usesScheduler(workManagerImpl, Schedulers.GCM_SCHEDULER)) {
                    tryDelegateConstrainedWorkSpec(workSpec2);
                }
                if (workSpec2.state == WorkInfo.State.ENQUEUED) {
                    z13 = true;
                } else {
                    z13 = z13;
                }
                workDatabase.workSpecDao().insertWorkSpec(workSpec2);
                if (z14) {
                    for (String str3 : strArr2) {
                        workDatabase.dependencyDao().insertDependency(new Dependency(workRequest.getStringId(), str3));
                    }
                }
                it = workRequest.getTags().iterator();
                while (it.hasNext()) {
                    workDatabase.workTagDao().insert(new WorkTag(it.next(), workRequest.getStringId()));
                }
                if (!zIsEmpty) {
                    workDatabase.workNameDao().insert(new WorkName(str, workRequest.getStringId()));
                }
                jCurrentTimeMillis = jCurrentTimeMillis;
            } else if (z12) {
                workSpec2.state = WorkInfo.State.FAILED;
            } else if (z11) {
                workSpec2.state = WorkInfo.State.CANCELLED;
            } else {
                workSpec2.state = WorkInfo.State.BLOCKED;
            }
            i10 = Build.VERSION.SDK_INT;
            if (i10 < 23) {
                if (i10 <= 22) {
                    tryDelegateConstrainedWorkSpec(workSpec2);
                }
            } else if (i10 <= 22) {
                tryDelegateConstrainedWorkSpec(workSpec2);
            }
            if (workSpec2.state == WorkInfo.State.ENQUEUED) {
                z13 = true;
            } else {
                z13 = z13;
            }
            workDatabase.workSpecDao().insertWorkSpec(workSpec2);
            if (z14) {
                while (i11 < r4) {
                    workDatabase.dependencyDao().insertDependency(new Dependency(workRequest.getStringId(), str3));
                }
            }
            it = workRequest.getTags().iterator();
            while (it.hasNext()) {
                workDatabase.workTagDao().insert(new WorkTag(it.next(), workRequest.getStringId()));
            }
            if (!zIsEmpty) {
                workDatabase.workNameDao().insert(new WorkName(str, workRequest.getStringId()));
            }
            jCurrentTimeMillis = jCurrentTimeMillis;
        }
        return z13;
    }

    private static boolean processContinuation(@NonNull WorkContinuationImpl workContinuationImpl) {
        List<WorkContinuationImpl> parents = workContinuationImpl.getParents();
        boolean z10 = false;
        if (parents != null) {
            boolean zProcessContinuation = false;
            for (WorkContinuationImpl workContinuationImpl2 : parents) {
                if (workContinuationImpl2.isEnqueued()) {
                    Logger.get().warning(TAG, i.b("Already enqueued work ids (", TextUtils.join(", ", workContinuationImpl2.getIds()), ")."), new Throwable[0]);
                } else {
                    zProcessContinuation |= processContinuation(workContinuationImpl2);
                }
            }
            z10 = zProcessContinuation;
        }
        return enqueueContinuation(workContinuationImpl) | z10;
    }

    private static void tryDelegateConstrainedWorkSpec(WorkSpec workSpec) {
        Constraints constraints = workSpec.constraints;
        String str = workSpec.workerClassName;
        if (str.equals(ConstraintTrackingWorker.class.getName())) {
            return;
        }
        if (constraints.requiresBatteryNotLow() || constraints.requiresStorageNotLow()) {
            Data.Builder builder = new Data.Builder();
            builder.putAll(workSpec.input).putString(ConstraintTrackingWorker.ARGUMENT_CLASS_NAME, str);
            workSpec.workerClassName = ConstraintTrackingWorker.class.getName();
            workSpec.input = builder.build();
        }
    }

    private static boolean usesScheduler(@NonNull WorkManagerImpl workManagerImpl, @NonNull String str) {
        try {
            Class<?> cls = Class.forName(str);
            Iterator<Scheduler> it = workManagerImpl.getSchedulers().iterator();
            while (it.hasNext()) {
                if (cls.isAssignableFrom(it.next().getClass())) {
                    return true;
                }
            }
        } catch (ClassNotFoundException unused) {
        }
        return false;
    }

    @VisibleForTesting
    public boolean addToDatabase() {
        WorkDatabase workDatabase = this.mWorkContinuation.getWorkManagerImpl().getWorkDatabase();
        workDatabase.beginTransaction();
        try {
            boolean zProcessContinuation = processContinuation(this.mWorkContinuation);
            workDatabase.setTransactionSuccessful();
            return zProcessContinuation;
        } finally {
            workDatabase.endTransaction();
        }
    }

    @NonNull
    public Operation getOperation() {
        return this.mOperation;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.mWorkContinuation.hasCycles()) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.mWorkContinuation));
            }
            if (addToDatabase()) {
                PackageManagerHelper.setComponentEnabled(this.mWorkContinuation.getWorkManagerImpl().getApplicationContext(), RescheduleReceiver.class, true);
                scheduleWorkInBackground();
            }
            this.mOperation.setState(Operation.SUCCESS);
        } catch (Throwable th2) {
            this.mOperation.setState(new Operation.State.FAILURE(th2));
        }
    }

    @VisibleForTesting
    public void scheduleWorkInBackground() {
        WorkManagerImpl workManagerImpl = this.mWorkContinuation.getWorkManagerImpl();
        Schedulers.schedule(workManagerImpl.getConfiguration(), workManagerImpl.getWorkDatabase(), workManagerImpl.getSchedulers());
    }
}
