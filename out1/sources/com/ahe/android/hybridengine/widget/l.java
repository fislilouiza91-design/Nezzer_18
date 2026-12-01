package com.ahe.android.hybridengine.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5830d;

    public final l a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648154553")) {
            return (l) iSurgeon.surgeon$dispatch("648154553", new Object[]{this, Boolean.TRUE});
        }
        l lVar = new l();
        lVar.f5827a = this.f5827a;
        lVar.f5828b = this.f5828b;
        lVar.f5829c = this.f5829c;
        lVar.f5830d = this.f5830d;
        return lVar;
    }
}
