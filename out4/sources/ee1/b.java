package ee1;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.bean.SelectType;
import com.aliexpress.w.library.page.home.bean.WalletDTO;
import com.aliexpress.w.library.page.home.rep.WalletHomeRepository;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final WalletHomeRepository a;

    @NotNull
    public final e0<SelectType> b = new e0<>();

    @NotNull
    public final d0 c;

    public b(@NotNull WalletHomeRepository walletHomeRepository) {
        this.a = walletHomeRepository;
        new e0();
        e0 e0Var = new e0();
        e0Var.m(new LinkedHashMap());
        this.c = u0.c(e0Var, new h1.a() { // from class: ee1.a
            public final Object apply(Object obj) {
                return b.N0(this.a, (Map) obj);
            }
        });
    }

    public static LiveData N0(b bVar, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63582070")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-63582070", new Object[]{bVar, map});
        }
        i.f(bVar, "this$0");
        i.e(map, "it");
        return bVar.a.b(map);
    }

    @NotNull
    public final e0<SelectType> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-319763631") ? (e0) iSurgeon.surgeon$dispatch("-319763631", new Object[]{this}) : this.b;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<WalletDTO>> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "241819091") ? (LiveData) iSurgeon.surgeon$dispatch("241819091", new Object[]{this}) : this.c;
    }
}
