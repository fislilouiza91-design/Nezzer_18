package com.ahe.android.hybridengine.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7897a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7898b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7899c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7900d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7901e = 0;

    public final h a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1140603691")) {
            return (h) iSurgeon.surgeon$dispatch("1140603691", new Object[]{this, Boolean.TRUE});
        }
        h hVar = new h();
        hVar.f7897a = this.f7897a;
        hVar.f7898b = this.f7898b;
        hVar.f7899c = this.f7899c;
        hVar.f7900d = this.f7900d;
        hVar.f7901e = this.f7901e;
        return hVar;
    }
}
