package yd1;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f74187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f74188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f74189c;

    public d(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this.f74187a = str;
        this.f74188b = str2;
        this.f74189c = str3;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "665733809") ? (String) iSurgeon.surgeon$dispatch("665733809", new Object[]{this}) : this.f74188b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "582788578") ? (String) iSurgeon.surgeon$dispatch("582788578", new Object[]{this}) : this.f74189c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1478156") ? (String) iSurgeon.surgeon$dispatch("-1478156", new Object[]{this}) : this.f74187a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829112729")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1829112729", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.f74187a, dVar.f74187a) && i.a(this.f74188b, dVar.f74188b) && i.a(this.f74189c, dVar.f74189c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "380737054") ? ((Integer) iSurgeon.surgeon$dispatch("380737054", new Object[]{this})).intValue() : this.f74189c.hashCode() + d1.a(this.f74187a.hashCode() * 31, 31, this.f74188b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "243756454")) {
            return (String) iSurgeon.surgeon$dispatch("243756454", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PromotionBean(promotionText=");
        sb2.append(this.f74187a);
        sb2.append(", buttonText=");
        sb2.append(this.f74188b);
        sb2.append(", promotionId=");
        return z0.b(sb2, this.f74189c, ')');
    }
}
