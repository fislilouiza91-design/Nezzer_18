package i10;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f55540a;

    public a(@NotNull String aiQuery) {
        i.f(aiQuery, "aiQuery");
        this.f55540a = aiQuery;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1720931959") ? (String) iSurgeon.surgeon$dispatch("-1720931959", new Object[]{this}) : this.f55540a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304528190")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1304528190", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && i.a(this.f55540a, ((a) obj).f55540a);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2051814009") ? ((Integer) iSurgeon.surgeon$dispatch("2051814009", new Object[]{this})).intValue() : this.f55540a.hashCode();
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-673992021") ? (String) iSurgeon.surgeon$dispatch("-673992021", new Object[]{this}) : z0.b(new StringBuilder("AiQueryEvent(aiQuery="), this.f55540a, ')');
    }
}
