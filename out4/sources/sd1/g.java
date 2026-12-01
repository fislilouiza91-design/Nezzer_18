package sd1;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.bean.BonusListDTO;
import com.aliexpress.w.library.page.bonus.rep.BonusListRepository;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BonusListRepository a;

    @NotNull
    public final LinkedHashMap b;

    @NotNull
    public final e0<Map<String, String>> c;

    @NotNull
    public final LinkedHashMap d;

    @NotNull
    public final e0<Integer> e;

    @NotNull
    public final d0 f;

    @NotNull
    public final d0 g;

    public g(@NotNull String str, @NotNull BonusListRepository bonusListRepository) {
        i.f(str, "type");
        i.f(bonusListRepository, "rep");
        this.a = bonusListRepository;
        this.b = i0.k(new Pair[]{new Pair("startNumber", "1"), new Pair("type", str), new Pair("pageSize", "20")});
        e0<Map<String, String>> e0Var = new e0<>();
        this.c = e0Var;
        this.d = ag0.i.d("type", str, "pageSize", "20");
        e0<Integer> e0Var2 = new e0<>();
        this.e = e0Var2;
        this.f = u0.c(e0Var2, new h1.a() { // from class: sd1.e
            public final Object apply(Object obj) {
                return g.N0(this.a, (Integer) obj);
            }
        });
        this.g = u0.c(e0Var, new h1.a() { // from class: sd1.f
            public final Object apply(Object obj) {
                return g.O0(this.a, (Map) obj);
            }
        });
    }

    public static LiveData N0(g gVar, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-799843532")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-799843532", new Object[]{gVar, num});
        }
        i.f(gVar, "this$0");
        LinkedHashMap linkedHashMap = gVar.d;
        linkedHashMap.putAll(gVar.b);
        linkedHashMap.put("startNumber", String.valueOf(num));
        return gVar.a.b(linkedHashMap);
    }

    public static LiveData O0(g gVar, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "268393604")) {
            return (LiveData) iSurgeon.surgeon$dispatch("268393604", new Object[]{gVar, map});
        }
        i.f(gVar, "this$0");
        i.e(map, "map");
        return gVar.a.b(map);
    }

    @NotNull
    public final Map<String, String> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1523306246") ? (Map) iSurgeon.surgeon$dispatch("-1523306246", new Object[]{this}) : this.b;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<BonusListDTO>> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1794779208") ? (LiveData) iSurgeon.surgeon$dispatch("-1794779208", new Object[]{this}) : this.g;
    }

    @NotNull
    public final e0<Integer> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1028919883") ? (e0) iSurgeon.surgeon$dispatch("-1028919883", new Object[]{this}) : this.e;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<BonusListDTO>> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1609904261") ? (LiveData) iSurgeon.surgeon$dispatch("-1609904261", new Object[]{this}) : this.f;
    }

    public final void V0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557361312")) {
            iSurgeon.surgeon$dispatch("1557361312", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        LinkedHashMap linkedHashMap = this.b;
        e0<Map<String, String>> e0Var = this.c;
        if (!z) {
            if (e0Var.d() == null) {
                e0Var.m(linkedHashMap);
            }
        } else if (e0Var.d() == null) {
            e0Var.m(linkedHashMap);
        } else {
            e0Var.m(e0Var.d());
        }
    }
}
