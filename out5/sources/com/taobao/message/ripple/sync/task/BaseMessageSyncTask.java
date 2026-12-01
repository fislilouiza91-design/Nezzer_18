package com.taobao.message.ripple.sync.task;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.procotol.ProtocolInfo;
import com.taobao.message.sync.executor.inter.BaseTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseMessageSyncTask extends BaseTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    protected ProtocolInfo data;

    public void setData(ProtocolInfo protocolInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-99075748")) {
            iSurgeon.surgeon$dispatch("-99075748", new Object[]{this, protocolInfo});
        } else {
            this.data = protocolInfo;
        }
    }
}
