package com.lazada.msg.ui.quickandautoreply.mtop;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.quickandautoreply.beans.AutoReplyInfo;
import com.taobao.message.kit.network.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class GetAutoReplyResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private AutoReplyInfo data;

    public void setData(AutoReplyInfo autoReplyInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1728248797")) {
            iSurgeon.surgeon$dispatch("-1728248797", new Object[]{this, autoReplyInfo});
        } else {
            this.data = autoReplyInfo;
        }
    }

    /* JADX INFO: renamed from: getData, reason: merged with bridge method [inline-methods] */
    public AutoReplyInfo m104getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-826945241") ? (AutoReplyInfo) iSurgeon.surgeon$dispatch("-826945241", new Object[]{this}) : this.data;
    }
}
