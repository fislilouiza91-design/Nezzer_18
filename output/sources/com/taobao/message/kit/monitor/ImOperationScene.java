package com.taobao.message.kit.monitor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ImOperationScene {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String name;

    public ImOperationScene(String str) {
        this.name = str;
    }

    public String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1710966772") ? (String) iSurgeon.surgeon$dispatch("-1710966772", new Object[]{this}) : this.name;
    }
}
