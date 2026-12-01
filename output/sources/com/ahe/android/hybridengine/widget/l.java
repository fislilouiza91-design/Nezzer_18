package com.ahe.android.hybridengine.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7933d;

    public final l a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648154553")) {
            return (l) iSurgeon.surgeon$dispatch("648154553", new Object[]{this, Boolean.TRUE});
        }
        l lVar = new l();
        lVar.f7930a = this.f7930a;
        lVar.f7931b = this.f7931b;
        lVar.f7932c = this.f7932c;
        lVar.f7933d = this.f7933d;
        return lVar;
    }
}
