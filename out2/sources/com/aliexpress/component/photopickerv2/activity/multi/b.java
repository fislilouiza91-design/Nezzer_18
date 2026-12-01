package com.aliexpress.component.photopickerv2.activity.multi;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ a a;

    public b(a aVar) {
        this.a = aVar;
    }

    public final void a(ImageSet imageSet, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947150747")) {
            iSurgeon.surgeon$dispatch("947150747", new Object[]{this, imageSet, Integer.valueOf(i)});
        } else {
            this.a.g3(i, true);
        }
    }
}
