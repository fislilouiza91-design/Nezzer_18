package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c2 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public c2(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1927528718") ? ((Integer) iSurgeon.surgeon$dispatch("1927528718", new Object[]{this})).intValue() : this.b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1047759244") ? ((Integer) iSurgeon.surgeon$dispatch("1047759244", new Object[]{this})).intValue() : this.c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1939034946") ? ((Integer) iSurgeon.surgeon$dispatch("-1939034946", new Object[]{this})).intValue() : this.a;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1472250255") ? ((Integer) iSurgeon.surgeon$dispatch("-1472250255", new Object[]{this})).intValue() : this.d;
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
        return this.a == c2Var.a && this.b == c2Var.b && this.c == c2Var.c && this.d == c2Var.d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1026322902") ? ((Integer) iSurgeon.surgeon$dispatch("1026322902", new Object[]{this})).intValue() : (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2137491218")) {
            return (String) iSurgeon.surgeon$dispatch("-2137491218", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AISkuQuantityRelateData(quantity=");
        sb.append(this.a);
        sb.append(", maxBuyLimit=");
        sb.append(this.b);
        sb.append(", minBuyCount=");
        sb.append(this.c);
        sb.append(", stock=");
        return android.taobao.windvane.webview.c.a(sb, this.d, ')');
    }
}
