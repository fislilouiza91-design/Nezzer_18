package com.ahe.android.hybridengine.widget;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7846a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7847b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7848c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7849d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7850e = -1;

    public final e a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588566589")) {
            return (e) iSurgeon.surgeon$dispatch("1588566589", new Object[]{this, Boolean.TRUE});
        }
        e eVar = new e();
        eVar.f7846a = this.f7846a;
        eVar.f7847b = this.f7847b;
        eVar.f7848c = this.f7848c;
        eVar.f7849d = this.f7849d;
        eVar.f7850e = this.f7850e;
        return eVar;
    }
}
