package my;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ny.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import oy.i;
import py.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final h a;

    @NotNull
    public final h b;

    @NotNull
    public final d c;

    public a(@NotNull h hVar, @NotNull h hVar2, @NotNull d dVar) {
        this.a = hVar;
        this.b = hVar2;
        this.c = dVar;
    }

    @NotNull
    public final py.b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1905651791") ? (py.b) iSurgeon.surgeon$dispatch("1905651791", new Object[]{this}) : this.a;
    }

    @NotNull
    public final py.d b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "41888655") ? (py.d) iSurgeon.surgeon$dispatch("41888655", new Object[]{this}) : this.b;
    }

    @NotNull
    public final i c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1653770381") ? (i) iSurgeon.surgeon$dispatch("1653770381", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "913037876")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("913037876", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.a.equals(aVar.a) && this.b.equals(aVar.b) && this.c.equals(aVar.c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1036339733") ? ((Integer) iSurgeon.surgeon$dispatch("-1036339733", new Object[]{this})).intValue() : this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-648920711")) {
            return (String) iSurgeon.surgeon$dispatch("-648920711", new Object[]{this});
        }
        return "CommonRecommendDependencies(loader=" + this.a + ", renderer=" + this.b + ", requestContextProvider=" + this.c + ')';
    }
}
