package sd1;

import ag0.i;
import androidx.credentials.d1;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.bean.BonusHistoryDTO;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.w.library.page.bonus.rep.a a;

    @NotNull
    public final LinkedHashMap b = i.d("pageSize", "20", "startNumber", "1");

    @NotNull
    public final e0<Integer> c;

    @NotNull
    public final e0<String> d;

    @NotNull
    public final LinkedHashMap e;

    @NotNull
    public final d0 f;

    @NotNull
    public final d0 g;

    public c(@NotNull com.aliexpress.w.library.page.bonus.rep.a aVar) {
        this.a = aVar;
        e0<Integer> e0Var = new e0<>();
        this.c = e0Var;
        e0<String> e0Var2 = new e0<>();
        this.d = e0Var2;
        this.e = d1.c("pageSize", "20");
        this.f = u0.c(e0Var, new h1.a() { // from class: sd1.a
            public final Object apply(Object obj) {
                return c.N0(this.a, (Integer) obj);
            }
        });
        this.g = u0.c(e0Var2, new h1.a() { // from class: sd1.b
            public final Object apply(Object obj) {
                return c.O0(this.a, (String) obj);
            }
        });
    }

    public static LiveData N0(c cVar, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "586875431")) {
            return (LiveData) iSurgeon.surgeon$dispatch("586875431", new Object[]{cVar, num});
        }
        kotlin.jvm.internal.i.f(cVar, "this$0");
        LinkedHashMap linkedHashMap = cVar.e;
        String str = (String) cVar.b.get("timePeriodKey");
        if (str != null) {
            linkedHashMap.put("timePeriodKey", str);
        }
        linkedHashMap.put("startNumber", String.valueOf(num));
        return cVar.a.b(linkedHashMap);
    }

    public static LiveData O0(c cVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1450348356")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1450348356", new Object[]{cVar, str});
        }
        kotlin.jvm.internal.i.f(cVar, "this$0");
        LinkedHashMap linkedHashMap = cVar.b;
        com.aliexpress.w.library.page.bonus.rep.a aVar = cVar.a;
        if (str == null) {
            return aVar.b(linkedHashMap);
        }
        linkedHashMap.put("timePeriodKey", str);
        return aVar.b(linkedHashMap);
    }

    @NotNull
    public final Map<String, String> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2090168682") ? (Map) iSurgeon.surgeon$dispatch("-2090168682", new Object[]{this}) : this.b;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<BonusHistoryDTO>> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "546241692") ? (LiveData) iSurgeon.surgeon$dispatch("546241692", new Object[]{this}) : this.g;
    }

    @NotNull
    public final e0<String> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1270444975") ? (e0) iSurgeon.surgeon$dispatch("1270444975", new Object[]{this}) : this.d;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<BonusHistoryDTO>> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-893406232") ? (LiveData) iSurgeon.surgeon$dispatch("-893406232", new Object[]{this}) : this.f;
    }

    @NotNull
    public final e0<Integer> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1087821721") ? (e0) iSurgeon.surgeon$dispatch("1087821721", new Object[]{this}) : this.c;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "657186200")) {
            iSurgeon.surgeon$dispatch("657186200", new Object[]{this});
        } else {
            e0<String> e0Var = this.d;
            e0Var.m(e0Var.d());
        }
    }
}
