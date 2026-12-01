package com.taobao.message.ripple.sync.task;

import androidx.collection.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageSyncTaskMapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private i<Class<? extends BaseMessageSyncTask>> typeToTaskMap = new i<>();

    public Class<? extends BaseMessageSyncTask> getTaskClassByType(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1747141732") ? (Class) iSurgeon.surgeon$dispatch("-1747141732", new Object[]{this, num}) : (Class) this.typeToTaskMap.e(num.intValue(), (Integer) null);
    }

    public void registerMap(Integer num, Class<? extends BaseMessageSyncTask> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1474862529")) {
            iSurgeon.surgeon$dispatch("1474862529", new Object[]{this, num, cls});
        } else {
            this.typeToTaskMap.g(num.intValue(), cls);
        }
    }
}
