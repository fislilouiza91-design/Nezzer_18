package com.ahe.android.hybridengine.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5794a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5795b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5796c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5797d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5798e = 0;

    public final h a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1140603691")) {
            return (h) iSurgeon.surgeon$dispatch("1140603691", new Object[]{this, Boolean.TRUE});
        }
        h hVar = new h();
        hVar.f5794a = this.f5794a;
        hVar.f5795b = this.f5795b;
        hVar.f5796c = this.f5796c;
        hVar.f5797d = this.f5797d;
        hVar.f5798e = this.f5798e;
        return hVar;
    }
}
