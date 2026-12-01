package q60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$1;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$2;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.g;
import y50.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final w50.e a;

    @Nullable
    public y50.e b;

    public f(@NotNull w50.e eVar) {
        this.a = eVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54844737")) {
            iSurgeon.surgeon$dispatch("-54844737", new Object[]{this});
        } else {
            this.a.g();
        }
    }

    public final void b(@NotNull i iVar, @Nullable String str, @Nullable String str2, @NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "182970818")) {
            iSurgeon.surgeon$dispatch("182970818", new Object[]{this, iVar, str, str2, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "rawParams");
        ISurgeon iSurgeon2 = $surgeonFlag;
        y50.e eVarA = InstrumentAPI.support(iSurgeon2, "-454043435") ? (y50.e) iSurgeon2.surgeon$dispatch("-454043435", new Object[]{this, iVar, str, str2}) : new c(iVar, str, str2).a();
        this.b = eVarA;
        this.a.i(eVarA, gVar);
    }

    public final void c(@NotNull i iVar, @Nullable String str, @Nullable String str2, @NotNull AIProductDetailViewModel$startRequest$1 aIProductDetailViewModel$startRequest$1, @NotNull AIProductDetailViewModel$startRequest$2 aIProductDetailViewModel$startRequest$2, @NotNull AIProductDetailViewModel$startRequest$3 aIProductDetailViewModel$startRequest$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1464243270")) {
            iSurgeon.surgeon$dispatch("-1464243270", new Object[]{this, iVar, str, str2, aIProductDetailViewModel$startRequest$1, aIProductDetailViewModel$startRequest$2, aIProductDetailViewModel$startRequest$3});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "rawParams");
        ISurgeon iSurgeon2 = $surgeonFlag;
        y50.e eVarA = InstrumentAPI.support(iSurgeon2, "-454043435") ? (y50.e) iSurgeon2.surgeon$dispatch("-454043435", new Object[]{this, iVar, str, str2}) : new c(iVar, str, str2).a();
        this.b = eVarA;
        this.a.h(eVarA, aIProductDetailViewModel$startRequest$1, aIProductDetailViewModel$startRequest$2, aIProductDetailViewModel$startRequest$3);
    }

    @Nullable
    public final y50.e d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "750283279") ? (y50.e) iSurgeon.surgeon$dispatch("750283279", new Object[]{this}) : this.b;
    }
}
