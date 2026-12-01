package com.aliexpress.module.shippingmethod.v2.data;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f37067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f37068d;

    public a(int i12, int i13, @NotNull String url) {
        kotlin.jvm.internal.i.f(url, "url");
        this.f37065a = i12;
        this.f37066b = i13;
        this.f37067c = 1.0f;
        this.f37068d = url;
    }

    public final float a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1919653581") ? ((Float) iSurgeon.surgeon$dispatch("-1919653581", new Object[]{this})).floatValue() : this.f37067c;
    }

    public final void b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2043032230")) {
            iSurgeon.surgeon$dispatch("-2043032230", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f37066b = i12;
        }
    }

    public final void c(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2125666479")) {
            iSurgeon.surgeon$dispatch("-2125666479", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f37067c = f12;
        }
    }

    public final void d(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1772845775")) {
            iSurgeon.surgeon$dispatch("1772845775", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f37065a = i12;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340444665")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1340444665", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f37065a == aVar.f37065a && this.f37066b == aVar.f37066b && Float.compare(this.f37067c, aVar.f37067c) == 0 && kotlin.jvm.internal.i.a(this.f37068d, aVar.f37068d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1855624624") ? ((Integer) iSurgeon.surgeon$dispatch("1855624624", new Object[]{this})).intValue() : this.f37068d.hashCode() + ((Float.floatToIntBits(this.f37067c) + (((this.f37065a * 31) + this.f37066b) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-284212140")) {
            return (String) iSurgeon.surgeon$dispatch("-284212140", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ImageSizeInfo(width=");
        sb2.append(this.f37065a);
        sb2.append(", height=");
        sb2.append(this.f37066b);
        sb2.append(", ratio=");
        sb2.append(this.f37067c);
        sb2.append(", url=");
        return z0.b(sb2, this.f37068d, ')');
    }
}
