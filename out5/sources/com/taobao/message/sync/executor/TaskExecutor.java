package com.taobao.message.sync.executor;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.sync.common.FinishTaskCallback;
import com.taobao.message.sync.common.SingleTaskConsumer;
import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.common.TaskProvider;
import com.taobao.message.sync.common.filter.CheckLoginStatusTaskFilter;
import com.taobao.message.sync.common.filter.InitTaskFilter;
import com.taobao.message.sync.constant.SyncConstants;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.executor.inter.BaseTask;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import com.taobao.message.sync.sdk.SyncSdkFacade;
import com.taobao.message.sync.util.SyncContext;
import com.taobao.message.sync.util.SyncLoadingUtil;
import com.taobao.message.sync.util.SyncReqScene;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TaskExecutor implements TaskProvider<BaseTask>, FinishTaskCallback<BaseTask> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "TaskExecutor";
    private String accountId;
    private int accountType;
    private int namespace;
    private String syncDataType;
    private LinkedBlockingQueue<BaseTask> taskBlockingQueue = new LinkedBlockingQueue<>();
    private TaskConsumer taskConsumer;
    private TaskFactoryPluginManager taskFactoryPluginManager;

    public static class TaskConsumer extends SingleTaskConsumer<BaseTask> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public TaskConsumer(TaskProvider<BaseTask> taskProvider) {
            super(taskProvider);
        }

        @Override // com.taobao.message.sync.common.SingleTaskConsumer
        public void consume(BaseTask baseTask, TaskContext taskContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1430115606")) {
                iSurgeon.surgeon$dispatch("1430115606", new Object[]{this, baseTask, taskContext});
            } else {
                baseTask.execute(taskContext);
            }
        }
    }

    public TaskExecutor(int i, int i2, String str, String str2, TaskFactoryPluginManager taskFactoryPluginManager) {
        this.namespace = i;
        this.accountType = i2;
        this.accountId = str;
        this.syncDataType = str2;
        this.taskFactoryPluginManager = taskFactoryPluginManager;
        TaskConsumer taskConsumer = new TaskConsumer(this);
        this.taskConsumer = taskConsumer;
        taskConsumer.addTaskFilter(new CheckLoginStatusTaskFilter());
        this.taskConsumer.addTaskFilter(new InitTaskFilter(i, i2, str, str2));
        this.taskConsumer.setFinishTaskCallback(this);
        this.taskConsumer.start();
    }

    public void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-545272504")) {
            iSurgeon.surgeon$dispatch("-545272504", new Object[]{this});
        } else {
            this.taskConsumer.shutDown();
        }
    }

    @Deprecated
    public void execute(List<BizModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1529919196")) {
            iSurgeon.surgeon$dispatch("1529919196", new Object[]{this, list});
        } else {
            execute(list, false, "", SyncReqScene.UNKNOWN, null);
        }
    }

    public void execute(List<BizModel> list, boolean z, String str, SyncReqScene syncReqScene, @Nullable SyncContext syncContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634087921")) {
            iSurgeon.surgeon$dispatch("1634087921", new Object[]{this, list, Boolean.valueOf(z), str, syncReqScene, syncContext});
            return;
        }
        MessageLog.d(SyncConstants.SYNC_TAG, "TaskExecutor.execute(" + list + ")");
        if (list == null || list.isEmpty()) {
            return;
        }
        List<BaseTask> tasks = this.taskFactoryPluginManager.getTasks(this.namespace, this.accountType, this.accountId, this.syncDataType, list, syncContext);
        MessageLog.d(SyncConstants.SYNC_TAG, "TaskExecutor.tasks = " + tasks);
        if (tasks == null || tasks.isEmpty()) {
            return;
        }
        for (BaseTask baseTask : tasks) {
            try {
                baseTask.setNeedBroadcast(z);
                baseTask.setTaskId(str);
                baseTask.setReqScene(syncReqScene);
                this.taskBlockingQueue.put(baseTask);
            } catch (InterruptedException e) {
                if (Env.isDebug()) {
                    throw new RuntimeException(e);
                }
                MessageLog.e(TAG, e, new Object[0]);
            }
        }
    }

    @Override // com.taobao.message.sync.common.FinishTaskCallback
    public void finishTask(BaseTask baseTask, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1163975311")) {
            iSurgeon.surgeon$dispatch("-1163975311", new Object[]{this, baseTask, Boolean.valueOf(z)});
            return;
        }
        if (!z && SessionIdSwitch.isEnabled() && SessionIdSyncDataFilter.isManaged(baseTask.getNamespace(), baseTask.getAccountType(), baseTask.getAccountId())) {
            try {
                SyncSdkFacade.getInstance().requestSessionIdCatchup(baseTask.getNamespace(), baseTask.getAccountType(), baseTask.getAccountId());
                return;
            } catch (Exception e) {
                SessionIdDiagnostics.exception("consume_retry", e, false);
                return;
            }
        }
        if (Env.isDebug() && !z) {
            throw new IllegalStateException("syncId = " + baseTask.getSyncIds() + " execute failed, Please check!!!!");
        }
        MessageLog.d(SyncConstants.SYNC_TAG, "finishTask syncId = " + baseTask.getSyncIds() + ", isSuccess = " + z);
        if (baseTask.isNeedBroadcast()) {
            SyncLoadingUtil.closeMessageFragmentLoadingView();
        }
        if (z) {
            long maxSyncId = baseTask.getMaxSyncId();
            if (maxSyncId != -1) {
                SyncDataSource.getInstance().saveLocalSyncId(baseTask.getNamespace(), baseTask.getAccountType(), baseTask.getAccountId(), baseTask.getSyncDataType(), maxSyncId);
            } else if (Env.isDebug()) {
                throw new IllegalStateException("syncId = -1, data = " + baseTask);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.taobao.message.sync.common.TaskProvider
    public BaseTask provide() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "459143684")) {
            return (BaseTask) iSurgeon.surgeon$dispatch("459143684", new Object[]{this});
        }
        try {
            return this.taskBlockingQueue.take();
        } catch (InterruptedException e) {
            if (Env.isDebug()) {
                throw new RuntimeException(e);
            }
            MessageLog.e(TAG, e, new Object[0]);
            return null;
        }
    }
}
