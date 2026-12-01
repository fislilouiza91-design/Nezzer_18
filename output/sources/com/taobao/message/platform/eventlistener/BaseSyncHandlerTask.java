package com.taobao.message.platform.eventlistener;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.sdk.worker.task.IMergeTask;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseSyncHandlerTask<T> implements IMergeTask<BaseSyncHandlerTask> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    protected static final String TAG = "BaseSyncHandlerTask";
    protected List<T> mergedData = new ArrayList();

    public BaseSyncHandlerTask(Event<?> event) {
        List<T> data = getData(event);
        if (data != null) {
            this.mergedData.addAll(data);
        }
    }

    public abstract void execute(TaskContext taskContext);

    public abstract List<T> getData(Event<?> event);

    @Override // com.taobao.message.sync.sdk.worker.task.IMergeTask
    public void mergeTask(BaseSyncHandlerTask baseSyncHandlerTask) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-348100491")) {
            iSurgeon.surgeon$dispatch("-348100491", new Object[]{this, baseSyncHandlerTask});
        } else {
            if (baseSyncHandlerTask == null || baseSyncHandlerTask.mergedData.isEmpty()) {
                return;
            }
            this.mergedData.addAll(baseSyncHandlerTask.mergedData);
        }
    }
}
