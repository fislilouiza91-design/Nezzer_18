package com.taobao.message.ripple.sync.task;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UpdateSendMessageReadStatusTask extends UpdateReceiveMessageReadStatusTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.ripple.sync.task.UpdateReceiveMessageReadStatusTask
    public String getOffsetKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "468534171") ? (String) iSurgeon.surgeon$dispatch("468534171", new Object[]{this}) : "sendOffset";
    }
}
