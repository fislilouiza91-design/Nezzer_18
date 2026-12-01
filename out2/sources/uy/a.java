package uy;

import com.alibaba.global.payment.cards.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.types.TabSelectSource;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kz.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Map<String, String> a(@NotNull b bVar, @NotNull TabSelectSource tabSelectSource, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642812810")) {
            return (Map) iSurgeon.surgeon$dispatch("1642812810", new Object[]{this, bVar, tabSelectSource, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        i.f(tabSelectSource, "source");
        return i0.m(i0.m(i0.m(d.a("tab_select_source", tabSelectSource.getValue()), e(bVar.g())), c(z)), d(z2));
    }

    @NotNull
    public final Map<String, String> b(@NotNull b bVar, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1862652136") ? (Map) iSurgeon.surgeon$dispatch("1862652136", new Object[]{this, bVar, Boolean.valueOf(z), Boolean.valueOf(z2)}) : i0.m(i0.m(e(bVar.g()), c(z)), d(z2));
    }

    public final Map<String, String> c(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1713325936") ? (Map) iSurgeon.surgeon$dispatch("-1713325936", new Object[]{this, Boolean.valueOf(z)}) : d.a("isCache", String.valueOf(z));
    }

    public final Map<String, String> d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-560568478") ? (Map) iSurgeon.surgeon$dispatch("-560568478", new Object[]{this, Boolean.valueOf(z)}) : d.a("isFromSnapShot", String.valueOf(z));
    }

    public final Map<String, String> e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1292311163")) {
            return (Map) iSurgeon.surgeon$dispatch("-1292311163", new Object[]{this, str});
        }
        return str.length() == 0 ? i0.e() : d.a("utLogMap", str);
    }
}
