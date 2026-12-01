package com.alibaba.global.payment.sdk.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements ek.f.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f11163c;

    public e(String str, String str2, HashMap map) {
        this.f11161a = str;
        this.f11162b = str2;
        this.f11163c = map;
    }

    @Override // ek.f.a
    public final Object a(ek.f.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2074064977") ? (String) iSurgeon.surgeon$dispatch("-2074064977", new Object[]{this, dVar}) : s.a().e(this.f11161a, this.f11162b, this.f11163c);
    }
}
