package x70;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    public d(String str) {
        kotlin.jvm.internal.i.f(str, "tradeOrderId");
        this.a = str;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-20444589") ? (String) iSurgeon.surgeon$dispatch("-20444589", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422420157")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-422420157", new Object[]{this, obj})).booleanValue();
        }
        return this == obj || ((obj instanceof d) && kotlin.jvm.internal.i.a(this.a, ((d) obj).a));
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "811023098") ? ((Integer) iSurgeon.surgeon$dispatch("811023098", new Object[]{this})).intValue() : this.a.hashCode() * 31;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "901553226") ? (String) iSurgeon.surgeon$dispatch("901553226", new Object[]{this}) : a0.b(new StringBuilder("OrderDetailParams(tradeOrderId="), this.a, ", shipToCountry=null)");
    }
}
