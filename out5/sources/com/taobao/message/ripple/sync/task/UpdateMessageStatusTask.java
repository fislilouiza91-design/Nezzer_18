package com.taobao.message.ripple.sync.task;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.sync.common.TaskContext;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UpdateMessageStatusTask extends BaseMessageSyncTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private void updateMessage(@NonNull Map<String, Object> map, @NonNull Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1082634504")) {
            iSurgeon.surgeon$dispatch("-1082634504", new Object[]{this, map, message});
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (TextUtils.equals(entry.getKey(), "status")) {
                message.setStatus(((Integer) entry.getValue()).intValue());
            }
        }
    }

    @Override // com.taobao.message.sync.executor.inter.BaseTask
    public void execute(TaskContext taskContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1813256612")) {
            iSurgeon.surgeon$dispatch("-1813256612", new Object[]{this, taskContext});
        }
    }
}
