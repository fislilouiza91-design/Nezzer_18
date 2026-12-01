package com.aliexpress.android.globalhouyiadapter.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements d5.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PopLayerAHEView a;

    public e(PopLayerAHEView popLayerAHEView) {
        this.a = popLayerAHEView;
    }

    public final void onNotificationListener(d5.c cVar) {
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "975731547")) {
            iSurgeon.surgeon$dispatch("975731547", new Object[]{this, cVar});
            return;
        }
        PopLayerAHEView popLayerAHEView = this.a;
        if (popLayerAHEView.v == null || (arrayList = cVar.a) == null) {
            return;
        }
        popLayerAHEView.v.a(arrayList);
    }
}
