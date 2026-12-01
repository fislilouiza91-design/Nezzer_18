package com.alibaba.global.payment.sdk.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements ek.f.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11155b;

    public a(String str, String str2) {
        this.f11154a = str;
        this.f11155b = str2;
    }

    @Override // ek.f.a
    public final Object a(ek.f.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-901512533") ? (String) iSurgeon.surgeon$dispatch("-901512533", new Object[]{this, dVar}) : s.a().d(this.f11154a, this.f11155b);
    }
}
