package com.aliexpress.service.nav;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f39257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39258b;

    public b(String str, boolean z12) {
        this.f39258b = str;
        this.f39257a = z12;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1649486048") ? (String) iSurgeon.surgeon$dispatch("1649486048", new Object[]{this}) : this.f39258b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1510108492") ? ((Boolean) iSurgeon.surgeon$dispatch("1510108492", new Object[]{this})).booleanValue() : this.f39257a;
    }
}
