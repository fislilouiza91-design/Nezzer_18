package ub;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public String f16475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public String f16476b;

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2035147076") ? (String) iSurgeon.surgeon$dispatch("-2035147076", new Object[]{this}) : this.f16475a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-954066866") ? (String) iSurgeon.surgeon$dispatch("-954066866", new Object[]{this}) : this.f16476b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1458188910")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1458188910", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.f16475a, bVar.f16475a) && i.a(this.f16476b, bVar.f16476b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "433373733") ? ((Integer) iSurgeon.surgeon$dispatch("433373733", new Object[]{this})).intValue() : this.f16476b.hashCode() + (this.f16475a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929107841")) {
            return (String) iSurgeon.surgeon$dispatch("-929107841", new Object[]{this});
        }
        return this.f16475a + '=' + this.f16476b;
    }
}
