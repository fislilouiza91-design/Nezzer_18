package com.aliexpress.module.cart.biz.components.beans;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f28945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f28946d;

    public a(int i12, int i13, @NotNull String url) {
        i.f(url, "url");
        this.f28943a = i12;
        this.f28944b = i13;
        this.f28945c = 1.0f;
        this.f28946d = url;
    }

    public final float a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2054346974") ? ((Float) iSurgeon.surgeon$dispatch("-2054346974", new Object[]{this})).floatValue() : this.f28945c;
    }

    public final void b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660603273")) {
            iSurgeon.surgeon$dispatch("1660603273", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f28944b = i12;
        }
    }

    public final void c(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006194366")) {
            iSurgeon.surgeon$dispatch("-2006194366", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f28945c = f12;
        }
    }

    public final void d(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1892317888")) {
            iSurgeon.surgeon$dispatch("1892317888", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f28943a = i12;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "257593320")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("257593320", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f28943a == aVar.f28943a && this.f28944b == aVar.f28944b && Float.compare(this.f28945c, aVar.f28945c) == 0 && i.a(this.f28946d, aVar.f28946d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1720931231") ? ((Integer) iSurgeon.surgeon$dispatch("1720931231", new Object[]{this})).intValue() : this.f28946d.hashCode() + ((Float.floatToIntBits(this.f28945c) + (((this.f28943a * 31) + this.f28944b) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "507134533")) {
            return (String) iSurgeon.surgeon$dispatch("507134533", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CartImageSizeInfo(width=");
        sb2.append(this.f28943a);
        sb2.append(", height=");
        sb2.append(this.f28944b);
        sb2.append(", ratio=");
        sb2.append(this.f28945c);
        sb2.append(", url=");
        return z0.b(sb2, this.f28946d, ')');
    }
}
