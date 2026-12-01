package com.aliexpress.module.imsdk.connection;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MsgMonitor;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "598747175")) {
            iSurgeon.surgeon$dispatch("598747175", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("apiName");
        arrayList.add("apiVersion");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("size");
        arrayList2.add("timeCost");
        MsgMonitor.register("im", "mtop_request_cost", arrayList, arrayList2);
    }
}
