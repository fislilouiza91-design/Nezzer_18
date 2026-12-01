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
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BonusListRepository a;

    @NotNull
    public final LinkedHashMap b;

    @NotNull
    public final e0<String> c;

    @NotNull
    public final d0 d;

    @NotNull
    public final e0<md1.a> e;

    public d(@NotNull BonusListRepository bonusListRepository) {
        i.f(bonusListRepository, "rep");
        this.a = bonusListRepository;
        this.b = ag0.i.d("pageSize", "20", "startNumber", "1");
        e0<String> e0Var = new e0<>();
        this.c = e0Var;
        this.d = u0.c(e0Var, new com.aliexpress.android.home.base.lawfulpermission.ru.d(this, 1));
        this.e = new e0<>();
    }

    public static LiveData N0(d dVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1954958744")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1954958744", new Object[]{dVar, str});
        }
        i.f(dVar, "this$0");
        LinkedHashMap linkedHashMap = dVar.b;
        i.e(str, "type");
        linkedHashMap.put("type", str);
        return dVar.a.b(linkedHashMap);
    }

    @NotNull
    public final e0<md1.a> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1289608970") ? (e0) iSurgeon.surgeon$dispatch("-1289608970", new Object[]{this}) : this.e;
    }

    @NotNull
    public final Map<String, String> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1070678299") ? (Map) iSurgeon.surgeon$dispatch("1070678299", new Object[]{this}) : this.b;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<BonusListDTO>> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "747334135") ? (LiveData) iSurgeon.surgeon$dispatch("747334135", new Object[]{this}) : this.d;
    }

    @NotNull
    public final e0<String> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1346157190") ? (e0) iSurgeon.surgeon$dispatch("-1346157190", new Object[]{this}) : this.c;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1661117325")) {
            iSurgeon.surgeon$dispatch("-1661117325", new Object[]{this});
        } else {
            e0<String> e0Var = this.c;
            e0Var.m(e0Var.d());
        }
    }
}
