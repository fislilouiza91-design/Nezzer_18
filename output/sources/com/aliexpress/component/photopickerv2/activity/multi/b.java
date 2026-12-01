package com.aliexpress.component.photopickerv2.activity.multi;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f26705a;

    public b(a aVar) {
        this.f26705a = aVar;
    }

    public final void a(ImageSet imageSet, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947150747")) {
            iSurgeon.surgeon$dispatch("947150747", new Object[]{this, imageSet, Integer.valueOf(i12)});
        } else {
            this.f26705a.g3(i12, true);
        }
    }
}
