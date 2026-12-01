package ne1;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f62869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f62870b;

    public e(@NotNull String str, @NotNull String str2) {
        this.f62869a = str;
        this.f62870b = str2;
    }

    @Override // ne1.h, oe1.b
    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-166821771")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-166821771", new Object[]{this})).intValue();
        }
        return 1;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "408242775") ? (String) iSurgeon.surgeon$dispatch("408242775", new Object[]{this}) : this.f62870b;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2136606705") ? (String) iSurgeon.surgeon$dispatch("-2136606705", new Object[]{this}) : this.f62869a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826359596")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1826359596", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.i.a(this.f62869a, eVar.f62869a) && kotlin.jvm.internal.i.a(this.f62870b, eVar.f62870b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-754969973") ? ((Integer) iSurgeon.surgeon$dispatch("-754969973", new Object[]{this})).intValue() : this.f62870b.hashCode() + (this.f62869a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "329103577")) {
            return (String) iSurgeon.surgeon$dispatch("329103577", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CardTopData(title=");
        sb2.append(this.f62869a);
        sb2.append(", subTitle=");
        return z0.b(sb2, this.f62870b, ')');
    }
}
