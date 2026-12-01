package com.taobao.message.sync.sdk.pushandpullv2;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.sdk.model.CommandSyncModel;
import com.taobao.message.sync.sdk.worker.task.BaseSyncTask;
import com.taobao.message.sync.util.SyncContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccsDataDirectTask extends BaseSyncTask<AccsDataDirectTask> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String TAG;

    @NonNull
    private CommandSyncModel mCommandSyncModel;

    @NonNull
    private AccsQueueHandler mHandler;

    @Nullable
    private SyncContext mSyncContext;

    public AccsDataDirectTask(int i, int i2, String str, @NonNull CommandSyncModel commandSyncModel, @Nullable SyncContext syncContext, AccsQueueHandler accsQueueHandler) {
        super(i, i2, str);
        this.TAG = "AccsPushDirectTask";
        this.mCommandSyncModel = commandSyncModel;
        this.mSyncContext = syncContext;
        this.mHandler = accsQueueHandler;
    }

    @Override // com.taobao.message.sync.sdk.worker.task.BaseSyncTask
    public void execute(TaskContext taskContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "778936712")) {
            iSurgeon.surgeon$dispatch("778936712", new Object[]{this, taskContext});
        } else {
            this.mHandler.insertMsg(this.mCommandSyncModel, this.mSyncContext);
            taskContext.onComplete();
        }
    }

    @Override // com.taobao.message.sync.sdk.worker.task.IMergeTask
    public void mergeTask(AccsDataDirectTask accsDataDirectTask) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140588726")) {
            iSurgeon.surgeon$dispatch("2140588726", new Object[]{this, accsDataDirectTask});
        }
    }
}
