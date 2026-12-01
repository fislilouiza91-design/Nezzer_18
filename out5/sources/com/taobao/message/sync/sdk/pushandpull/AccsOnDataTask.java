package com.taobao.message.sync.sdk.pushandpull;

import androidx.concurrent.futures.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.monitor.utim.IMUTMonitorManager;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.sdk.model.CommandSyncModel;
import com.taobao.message.sync.sdk.worker.task.BaseSyncTask;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccsOnDataTask extends BaseSyncTask<AccsOnDataTask> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String TAG;
    private CommandSyncModel mCommandSyncModel;

    public AccsOnDataTask(int i, int i2, String str, CommandSyncModel commandSyncModel) {
        super(i, i2, str);
        this.TAG = "AccsOnDataTask";
        this.mCommandSyncModel = commandSyncModel;
    }

    private long getSyncModelSyncId(CommandSyncModel commandSyncModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2019690999")) {
            return ((Long) iSurgeon.surgeon$dispatch("-2019690999", new Object[]{this, commandSyncModel})).longValue();
        }
        if (commandSyncModel == null || commandSyncModel.getSyncBody() == null || commandSyncModel.getSyncBody().getTypeAndIdMap() == null) {
            return -1L;
        }
        return commandSyncModel.getSyncBody().getTypeAndIdMap().get("im").longValue();
    }

    private void mergeSyncIds(Map<String, Long> map, Map<String, Long> map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1770445350")) {
            iSurgeon.surgeon$dispatch("1770445350", new Object[]{this, map, map2});
            return;
        }
        for (Map.Entry<String, Long> entry : map2.entrySet()) {
            Long l = map.get(entry.getKey());
            if (l == null) {
                map.put(entry.getKey(), entry.getValue());
            } else if (entry.getValue().longValue() > l.longValue()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // com.taobao.message.sync.sdk.worker.task.BaseSyncTask
    public void execute(TaskContext taskContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "706465466")) {
            iSurgeon.surgeon$dispatch("706465466", new Object[]{this, taskContext});
            return;
        }
        long jLongValue = SyncDataSource.getInstance().getMemSyncId(this.namespace, this.accountType, this.accountId, "im").longValue();
        long syncModelSyncId = getSyncModelSyncId(this.mCommandSyncModel);
        StringBuilder sbA = a.a(jLongValue, "Accs 下发的SyncId和local的SyncId进行比较 localSyncId: ", " 下发的syncId：");
        sbA.append(syncModelSyncId);
        MessageLog.i("AccsOnDataTask", sbA.toString());
        String taskId = IMUTMonitorManager.getTaskId();
        CommandSyncModel commandSyncModel = this.mCommandSyncModel;
        if (commandSyncModel != null) {
            commandSyncModel.setFromTaskId(taskId);
            IMUTMonitorManager.getInstance().parseMonitorFromBizData(taskId, this.mCommandSyncModel.getBizDataV2(), "accsData");
        }
        if (jLongValue >= syncModelSyncId) {
            taskContext.onComplete();
            IMUTMonitorManager.getInstance().commitMonitorFail(taskId, "error-2", "localSyncId>curSyncId", "1");
        } else {
            AccsDataBlockingQueue.getInstance().init(this.namespace, this.accountType, this.accountId);
            AccsDataBlockingQueue.getInstance().put(this.mCommandSyncModel);
            taskContext.onComplete();
        }
    }

    @Override // com.taobao.message.sync.sdk.worker.task.BaseSyncTask, com.taobao.message.sync.sdk.worker.task.IMergeTaskV2
    public boolean isTaskSupportMerge() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1454122903")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1454122903", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.taobao.message.sync.sdk.worker.task.IMergeTask
    public void mergeTask(AccsOnDataTask accsOnDataTask) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1842587658")) {
            iSurgeon.surgeon$dispatch("-1842587658", new Object[]{this, accsOnDataTask});
            return;
        }
        CommandSyncModel commandSyncModel = accsOnDataTask.mCommandSyncModel;
        if (commandSyncModel != null) {
            Map<String, Long> typeAndIdMap = this.mCommandSyncModel.getSyncBody().getTypeAndIdMap();
            Map<String, Long> typeAndIdMap2 = commandSyncModel.getSyncBody().getTypeAndIdMap();
            if (typeAndIdMap == null || typeAndIdMap2 == null) {
                return;
            }
            mergeSyncIds(typeAndIdMap, typeAndIdMap2);
        }
    }
}
