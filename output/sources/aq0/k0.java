package aq0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class k0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public dq0.b f5087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final androidx.p004lifecycle.e0<Object> f5088b = new androidx.p004lifecycle.e0<>();

    @NotNull
    public final androidx.p004lifecycle.e0<Object> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1502325545") ? (androidx.p004lifecycle.e0) iSurgeon.surgeon$dispatch("1502325545", new Object[]{this}) : this.f5088b;
    }

    @Nullable
    public final dq0.b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1178636376") ? (dq0.b) iSurgeon.surgeon$dispatch("1178636376", new Object[]{this}) : this.f5087a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1965530962")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1965530962", new Object[]{this})).booleanValue();
        }
        return this.f5087a == null;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1346290968")) {
            iSurgeon.surgeon$dispatch("1346290968", new Object[]{this});
        } else {
            this.f5087a = null;
        }
    }

    public final void e(@Nullable dq0.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160171238")) {
            iSurgeon.surgeon$dispatch("160171238", new Object[]{this, bVar});
        } else {
            this.f5087a = bVar;
        }
    }
}
