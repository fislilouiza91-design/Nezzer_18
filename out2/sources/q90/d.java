package q90;

import androidx.lifecycle.e0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.arch.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.home.kr.tab.n;
import io.reactivex.internal.functions.Functions;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uu1.r;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends pt.b<lt.d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.a<l> A;

    @NotNull
    public final kv1.a<l> B;

    @NotNull
    public final kv1.l<lt.d, l> C;

    @NotNull
    public final e0<List<AHETemplateItem>> D;

    @NotNull
    public final e0<HashMap<String, String>> E;

    @NotNull
    public final e0<String> F;

    @NotNull
    public String G;

    @NotNull
    public final e x;

    @NotNull
    public final io.reactivex.disposables.a y;

    @NotNull
    public final l90.b z;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull e eVar, @NotNull io.reactivex.disposables.a aVar, @NotNull l90.b bVar, @NotNull kv1.a<l> aVar2, @NotNull kv1.a<l> aVar3, @NotNull kv1.l<? super lt.d, l> lVar) {
        i.f(aVar, "disposable");
        i.f(aVar2, "loadMoreAction");
        i.f(aVar3, "onUserUsable");
        i.f(lVar, "notifyItemChanged");
        this.x = eVar;
        this.y = aVar;
        this.z = bVar;
        this.A = aVar2;
        this.B = aVar3;
        this.C = lVar;
        this.D = new e0<>();
        this.E = new e0<>();
        this.F = new e0<>();
        this.G = InitSecurityBridge.BLANK_STRING;
        y(false);
        A(false);
    }

    public static void L(d dVar, Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "759677439")) {
            iSurgeon.surgeon$dispatch("759677439", new Object[]{dVar, th});
            return;
        }
        i.f(dVar, "this$0");
        h hVar = h.d;
        dVar.E(h.a.a("something goes wrong", th));
        dVar.G = InitSecurityBridge.BLANK_STRING;
    }

    public static void M(d dVar, l90.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-280499346")) {
            iSurgeon.surgeon$dispatch("-280499346", new Object[]{dVar, cVar});
            return;
        }
        i.f(dVar, "this$0");
        i.e(cVar, "result");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2082761361")) {
            iSurgeon2.surgeon$dispatch("2082761361", new Object[]{dVar, cVar});
        } else {
            e0<List<AHETemplateItem>> e0Var = dVar.D;
            lt.c cVarC = cVar.c();
            e0Var.m(cVarC != null ? cVarC.a() : null);
            lt.c cVarC2 = cVar.c();
            dVar.z(cVarC2 != null ? cVarC2.c() : null, null, null);
            dVar.G = cVar.a();
            HashMap<String, String> mapD = cVar.d();
            if (mapD != null) {
                dVar.E.m(mapD);
            }
            String strB = cVar.b();
            if (strB != null) {
                dVar.F.m(strB);
            }
        }
        dVar.E(h.d);
        dVar.B.invoke();
    }

    public final void N(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248666565")) {
            iSurgeon.surgeon$dispatch("-248666565", new Object[]{this, jSONObject});
            return;
        }
        lt.d dVarA = this.x.a().a(jSONObject, H());
        if (dVarA != null) {
            this.C.invoke(dVarA);
        }
    }

    @NotNull
    public final e0<List<AHETemplateItem>> O() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "836930003") ? (e0) iSurgeon.surgeon$dispatch("836930003", new Object[]{this}) : this.D;
    }

    @NotNull
    public final e0<String> P() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2134551266") ? (e0) iSurgeon.surgeon$dispatch("-2134551266", new Object[]{this}) : this.F;
    }

    @NotNull
    public final e0<HashMap<String, String>> Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1179618333") ? (e0) iSurgeon.surgeon$dispatch("1179618333", new Object[]{this}) : this.E;
    }

    public final void R() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1638770328")) {
            iSurgeon.surgeon$dispatch("-1638770328", new Object[]{this});
            return;
        }
        E(h.e);
        uu1.l<l90.c> lVarB = this.x.b().b(this.z);
        r rVar = wu1.a.a;
        ar1.e.b(rVar);
        this.y.b(lVarB.g(rVar).i(new g() { // from class: q90.c
            public final void accept(Object obj) {
                d.M(this.a, (l90.c) obj);
            }
        }, new n(this), Functions.c));
    }

    public final void S(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "918549394")) {
            iSurgeon.surgeon$dispatch("918549394", new Object[]{this, str});
        } else if (this.x.c().a(this.z, this.G, str)) {
            R();
        }
    }

    @Override // pt.e, pt.g
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1842091555")) {
            iSurgeon.surgeon$dispatch("-1842091555", new Object[]{this});
        } else {
            super.a();
            this.A.invoke();
        }
    }

    @Override // pt.e
    public final void x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-735162382")) {
            iSurgeon.surgeon$dispatch("-735162382", new Object[]{this});
        } else {
            R();
        }
    }
}
