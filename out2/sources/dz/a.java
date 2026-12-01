package dz;

import com.alibaba.global.payment.cards.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map<String, String> a(@NotNull cz.a aVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-90027681") ? (Map) iSurgeon.surgeon$dispatch("-90027681", new Object[]{this, aVar, str}) : i0.m(b(str), d(aVar.f()));
    }

    public final Map<String, String> b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1721534201") ? (Map) iSurgeon.surgeon$dispatch("-1721534201", new Object[]{this, str}) : d.a("utLogMap_parent", str);
    }

    @NotNull
    public final Map<String, String> c(@NotNull cz.a aVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1903323923") ? (Map) iSurgeon.surgeon$dispatch("1903323923", new Object[]{this, aVar, str}) : i0.m(b(str), d(aVar.f()));
    }

    public final Map<String, String> d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1825189594")) {
            return (Map) iSurgeon.surgeon$dispatch("1825189594", new Object[]{this, str});
        }
        return str.length() == 0 ? i0.e() : d.a("utLogMap", str);
    }
}
