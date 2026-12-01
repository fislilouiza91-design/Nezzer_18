package com.aliexpress.module.cart.anc.biz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ANCCartFragment f28830a;

    public p(ANCCartFragment aNCCartFragment) {
        this.f28830a = aNCCartFragment;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1800027231")) {
            iSurgeon.surgeon$dispatch("-1800027231", new Object[]{this});
        } else {
            this.f28830a.f28552r = null;
        }
    }

    public final void b(int i12, @Nullable km0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2078218640")) {
            iSurgeon.surgeon$dispatch("-2078218640", new Object[]{this, Integer.valueOf(i12), cVar});
        }
    }
}
