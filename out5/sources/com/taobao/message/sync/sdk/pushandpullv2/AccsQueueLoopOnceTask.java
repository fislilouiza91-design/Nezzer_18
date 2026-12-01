package com.taobao.message.sync.sdk.pushandpullv2;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.sdk.model.CommandSyncModel;
import com.taobao.message.sync.sdk.worker.task.BaseSyncTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccsQueueLoopOnceTask extends BaseSyncTask<AccsQueueLoopOnceTask> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String TAG;

    @NonNull
    private AccsQueueHandler mHandler;

    public AccsQueueLoopOnceTask(int i, int i2, String str, CommandSyncModel commandSyncModel, AccsQueueHandler accsQueueHandler) {
        super(i, i2, str);
        this.TAG = "AccsQueueLoopOnceTask";
        this.mHandler = accsQueueHandler;
    }

    @Override // com.taobao.message.sync.sdk.worker.task.BaseSyncTask
    public void execute(TaskContext taskContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1585562573")) {
            iSurgeon.surgeon$dispatch("1585562573", new Object[]{this, taskContext});
        } else {
            this.mHandler.loopOnce();
            taskContext.onComplete();
        }
    }

    @Override // com.taobao.message.sync.sdk.worker.task.BaseSyncTask, com.taobao.message.sync.sdk.worker.task.IMergeTaskV2
    public boolean isTaskSupportMerge() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1402521564")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1402521564", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.taobao.message.sync.sdk.worker.task.IMergeTask
    public void mergeTask(AccsQueueLoopOnceTask accsQueueLoopOnceTask) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1555797534")) {
            iSurgeon.surgeon$dispatch("-1555797534", new Object[]{this, accsQueueLoopOnceTask});
        }
    }
}
