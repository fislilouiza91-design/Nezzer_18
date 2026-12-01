package jx;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f57320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f57321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f57322c;

    public d(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this.f57320a = str;
        this.f57321b = str2;
        this.f57322c = str3;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-548190169") ? (String) iSurgeon.surgeon$dispatch("-548190169", new Object[]{this}) : this.f57320a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "915637027") ? (String) iSurgeon.surgeon$dispatch("915637027", new Object[]{this}) : this.f57322c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "217395084") ? (String) iSurgeon.surgeon$dispatch("217395084", new Object[]{this}) : this.f57321b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-613713929")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-613713929", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.f57320a, dVar.f57320a) && i.a(this.f57321b, dVar.f57321b) && i.a(this.f57322c, dVar.f57322c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "725367214") ? ((Integer) iSurgeon.surgeon$dispatch("725367214", new Object[]{this})).intValue() : this.f57322c.hashCode() + d1.a(this.f57320a.hashCode() * 31, 31, this.f57321b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-733586410")) {
            return (String) iSurgeon.surgeon$dispatch("-733586410", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AddCartOverlayTemplate(templateName=");
        sb2.append(this.f57320a);
        sb2.append(", version=");
        sb2.append(this.f57321b);
        sb2.append(", url=");
        return z0.b(sb2, this.f57322c, ')');
    }
}
