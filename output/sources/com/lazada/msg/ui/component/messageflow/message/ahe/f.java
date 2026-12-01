package com.lazada.msg.ui.component.messageflow.message.ahe;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements gn1.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final f a(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2143196358")) {
            return (f) iSurgeon.surgeon$dispatch("2143196358", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        return new f();
    }
}
