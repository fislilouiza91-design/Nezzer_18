package com.taobao.message.sync.sdk.worker;

import android.taobao.windvane.jsbridge.api.c;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.Env;
import com.taobao.message.sync.common.FinishTaskCallback;
import com.taobao.message.sync.common.SingleTaskConsumer;
import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.common.TaskProvider;
import com.taobao.message.sync.common.filter.CheckLoginStatusTaskFilter;
import com.taobao.message.sync.sdk.model.BaseSyncModel;
import com.taobao.message.sync.sdk.model.CommandSyncModel;
import com.taobao.message.sync.sdk.worker.task.BaseSyncTask;
import com.taobao.message.sync.sdk.worker.task.SessionIdCatchupTask;
import com.taobao.message.sync.sdk.worker.task.SyncCommandTask;
import com.taobao.message.sync.sdk.worker.task.SyncTaskGenerator;
import com.taobao.message.sync.util.SyncContext;
import com.taobao.message.sync.util.SyncLoadingUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import l2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncWorker implements TaskProvider<BaseSyncTask> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String accountId;
    private int accountType;
    private AtomicBoolean isFirstSync = new AtomicBoolean(true);
    private MergeTaskLinkedBlockingQueue<BaseSyncTask> mergeTaskQueue = new MergeTaskLinkedBlockingQueue<>();
    private int namespace;
    private SyncTaskGenerator syncTaskGenerator;
    private TaskConsumer taskConsumer;

    public static class TaskConsumer extends SingleTaskConsumer<BaseSyncTask> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public TaskConsumer(TaskProvider<BaseSyncTask> taskProvider) {
            super(taskProvider);
        }

        @Override // com.taobao.message.sync.common.SingleTaskConsumer
        public void consume(BaseSyncTask baseSyncTask, TaskContext taskContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-163746668")) {
                iSurgeon.surgeon$dispatch("-163746668", new Object[]{this, baseSyncTask, taskContext});
            } else {
                baseSyncTask.execute(taskContext);
            }
        }
    }

    public SyncWorker(int i, int i2, String str) {
        this.namespace = i;
        this.accountType = i2;
        this.accountId = str;
        this.syncTaskGenerator = new SyncTaskGenerator(i, i2, str);
        TaskConsumer taskConsumer = new TaskConsumer(this);
        this.taskConsumer = taskConsumer;
        taskConsumer.addTaskFilter(new CheckLoginStatusTaskFilter<BaseSyncTask>() { // from class: com.taobao.message.sync.sdk.worker.SyncWorker.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.sync.common.filter.CheckLoginStatusTaskFilter, com.taobao.message.sync.common.TaskFilter
            public boolean filter(BaseSyncTask baseSyncTask) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "620917950")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("620917950", new Object[]{this, baseSyncTask})).booleanValue();
                }
                boolean zFilter = super.filter(baseSyncTask);
                if (zFilter && (baseSyncTask instanceof SessionIdCatchupTask)) {
                    ((SessionIdCatchupTask) baseSyncTask).finish(false);
                }
                return zFilter;
            }
        });
        this.taskConsumer.start();
        this.taskConsumer.setFinishTaskCallback(new FinishTaskCallback<BaseSyncTask>() { // from class: com.taobao.message.sync.sdk.worker.SyncWorker.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.sync.common.FinishTaskCallback
            public void finishTask(BaseSyncTask baseSyncTask, boolean z) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-974289701")) {
                    iSurgeon.surgeon$dispatch("-974289701", new Object[]{this, baseSyncTask, Boolean.valueOf(z)});
                    return;
                }
                if (baseSyncTask instanceof SessionIdCatchupTask) {
                    ((SessionIdCatchupTask) baseSyncTask).finish(z);
                }
                try {
                    if (((SyncCommandTask) baseSyncTask).taskNeedBroadCast) {
                        SyncLoadingUtil.closeMessageFragmentLoadingView();
                    }
                } catch (Exception unused) {
                    SyncLoadingUtil.closeMessageFragmentLoadingView();
                }
            }
        });
    }

    private void sendMsgloadStatusBroadcast(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "646769762")) {
            iSurgeon.surgeon$dispatch("646769762", new Object[]{this, str});
        } else {
            if (Env.getApplication() == null) {
                return;
            }
            a.b(Env.getApplication()).d(c.b(str));
        }
    }

    public boolean addSessionIdCatchup(CommandSyncModel commandSyncModel, SyncContext syncContext, SessionIdCatchup.Completion completion) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "106159742")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("106159742", new Object[]{this, commandSyncModel, syncContext, completion})).booleanValue();
        }
        try {
            return this.mergeTaskQueue.offerUnmerged(this.syncTaskGenerator.generateSessionIdCatchup(commandSyncModel, syncContext, completion));
        } catch (Exception e) {
            SessionIdDiagnostics.exception("catchup_queue", e, false);
            return false;
        }
    }

    public void addTask(@NonNull BaseSyncModel baseSyncModel, @Nullable SyncContext syncContext, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "522301961")) {
            iSurgeon.surgeon$dispatch("522301961", new Object[]{this, baseSyncModel, syncContext, Boolean.valueOf(z)});
            return;
        }
        boolean andSet = this.isFirstSync.getAndSet(false);
        BaseSyncTask baseSyncTaskGenerateTask = this.syncTaskGenerator.generateTask(this.namespace, this.accountType, this.accountId, baseSyncModel, syncContext, z);
        baseSyncTaskGenerateTask.setFirstSync(andSet);
        this.mergeTaskQueue.addTask(baseSyncTaskGenerateTask);
    }

    public void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180939210")) {
            iSurgeon.surgeon$dispatch("180939210", new Object[]{this});
        } else {
            this.taskConsumer.shutDown();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.taobao.message.sync.common.TaskProvider
    public BaseSyncTask provide() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1129735348") ? (BaseSyncTask) iSurgeon.surgeon$dispatch("-1129735348", new Object[]{this}) : (BaseSyncTask) this.mergeTaskQueue.popTask();
    }
}
