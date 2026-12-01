package com.ahe.android.hybridengine.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5743a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5744b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5745c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5746d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5747e = -1;

    public final e a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588566589")) {
            return (e) iSurgeon.surgeon$dispatch("1588566589", new Object[]{this, Boolean.TRUE});
        }
        e eVar = new e();
        eVar.f5743a = this.f5743a;
        eVar.f5744b = this.f5744b;
        eVar.f5745c = this.f5745c;
        eVar.f5746d = this.f5746d;
        eVar.f5747e = this.f5747e;
        return eVar;
    }
}
