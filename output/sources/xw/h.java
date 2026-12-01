package xw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hx.n;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final n f73449a;

    public h(@NotNull n dataPackage) {
        i.f(dataPackage, "dataPackage");
        this.f73449a = dataPackage;
    }

    @NotNull
    public final n a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1930160136") ? (n) iSurgeon.surgeon$dispatch("1930160136", new Object[]{this}) : this.f73449a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1646152160")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1646152160", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && i.a(this.f73449a, ((h) obj).f73449a);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2100952471") ? ((Integer) iSurgeon.surgeon$dispatch("2100952471", new Object[]{this})).intValue() : this.f73449a.hashCode();
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "602785613")) {
            return (String) iSurgeon.surgeon$dispatch("602785613", new Object[]{this});
        }
        return "TabsReadyEvent(dataPackage=" + this.f73449a + ')';
    }
}
