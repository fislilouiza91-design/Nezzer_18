package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c2 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23389d;

    public c2(int i12, int i13, int i14, int i15) {
        this.f23386a = i12;
        this.f23387b = i13;
        this.f23388c = i14;
        this.f23389d = i15;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1927528718") ? ((Integer) iSurgeon.surgeon$dispatch("1927528718", new Object[]{this})).intValue() : this.f23387b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1047759244") ? ((Integer) iSurgeon.surgeon$dispatch("1047759244", new Object[]{this})).intValue() : this.f23388c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1939034946") ? ((Integer) iSurgeon.surgeon$dispatch("-1939034946", new Object[]{this})).intValue() : this.f23386a;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1472250255") ? ((Integer) iSurgeon.surgeon$dispatch("-1472250255", new Object[]{this})).intValue() : this.f23389d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-797548513")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-797548513", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) obj;
        return this.f23386a == c2Var.f23386a && this.f23387b == c2Var.f23387b && this.f23388c == c2Var.f23388c && this.f23389d == c2Var.f23389d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1026322902") ? ((Integer) iSurgeon.surgeon$dispatch("1026322902", new Object[]{this})).intValue() : (((((this.f23386a * 31) + this.f23387b) * 31) + this.f23388c) * 31) + this.f23389d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2137491218")) {
            return (String) iSurgeon.surgeon$dispatch("-2137491218", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AISkuQuantityRelateData(quantity=");
        sb2.append(this.f23386a);
        sb2.append(", maxBuyLimit=");
        sb2.append(this.f23387b);
        sb2.append(", minBuyCount=");
        sb2.append(this.f23388c);
        sb2.append(", stock=");
        return android.taobao.windvane.webview.c.a(sb2, this.f23389d, ')');
    }
}
