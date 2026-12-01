package com.aliexpress.anc.core.container.vm;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class m extends v0 implements o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final nt.g a;

    @NotNull
    public final d0 b;

    @NotNull
    public final d0 c;

    @Nullable
    public com.aliexpress.anc.core.container.o d;

    @NotNull
    public final kotlin.e e;

    public final class a implements nt.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final nt.g a;
        public final /* synthetic */ m b;

        public a(@Nullable m mVar, nt.g gVar) {
            kotlin.jvm.internal.i.f(mVar, "this$0");
            this.b = mVar;
            this.a = gVar;
        }

        @Override // nt.c
        public final boolean Q1(@NotNull IAncItemModel iAncItemModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-923806864")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-923806864", new Object[]{this, iAncItemModel})).booleanValue();
            }
            kotlin.jvm.internal.i.f(iAncItemModel, "model");
            com.aliexpress.anc.core.container.o oVar = this.b.d;
            if (oVar == null) {
                return false;
            }
            return oVar.r(iAncItemModel);
        }

        @NotNull
        public final JSONArray a(@NotNull String str, int i, @NotNull List<? extends IAncItemModel> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1654283409")) {
                return (JSONArray) iSurgeon.surgeon$dispatch("1654283409", new Object[]{this, str, Integer.valueOf(i), list});
            }
            nt.g gVar = this.a;
            JSONArray jSONArrayC = gVar == null ? null : gVar.c(str, i, list);
            return jSONArrayC == null ? new JSONArray() : jSONArrayC;
        }

        public final int b(@NotNull String str, int i, @NotNull List<? extends IAncItemModel> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1640516313")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1640516313", new Object[]{this, str, Integer.valueOf(i), list})).intValue();
            }
            nt.g gVar = this.a;
            if (gVar == null) {
                return -1;
            }
            return gVar.b(str, i, list);
        }

        public final boolean c(@NotNull Context context, @NotNull String str, @NotNull List<? extends IAncItemModel> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "106477468")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("106477468", new Object[]{this, context, str, list})).booleanValue();
            }
            nt.g gVar = this.a;
            if (gVar == null) {
                return false;
            }
            return gVar.h(context, str, list);
        }

        @Override // nt.c
        public final void c1(@Nullable JSONObject jSONObject, boolean z, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-259417952")) {
                iSurgeon.surgeon$dispatch("-259417952", new Object[]{this, jSONObject, Boolean.valueOf(z), Integer.valueOf(i)});
                return;
            }
            if (!z || jSONObject == null) {
                return;
            }
            nt.g gVar = this.a;
            if (gVar != null) {
                gVar.g(i, jSONObject);
            }
            nt.e.a.j(2, String.valueOf(i));
        }

        public final void d(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1882675018")) {
                iSurgeon.surgeon$dispatch("1882675018", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            nt.g gVar = this.a;
            if (gVar == null) {
                return;
            }
            gVar.i(i);
        }

        public final boolean e(@NotNull String str, int i, @NotNull List<? extends IAncItemModel> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-928970208")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-928970208", new Object[]{this, str, Integer.valueOf(i), list})).booleanValue();
            }
            nt.g gVar = this.a;
            if (gVar == null) {
                return false;
            }
            return gVar.l(str, i, list);
        }

        @Override // nt.c
        public final boolean g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1247631729")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1247631729", new Object[]{this})).booleanValue();
            }
            com.aliexpress.anc.core.container.o oVar = this.b.d;
            if (oVar == null) {
                return false;
            }
            return oVar.q();
        }

        @Override // nt.c
        @Nullable
        public final y4.d l() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "476615862")) {
                return (y4.d) iSurgeon.surgeon$dispatch("476615862", new Object[]{this});
            }
            com.aliexpress.anc.core.container.o oVar = this.b.d;
            if (oVar == null) {
                return null;
            }
            return oVar.l();
        }

        @Override // nt.c
        @Nullable
        public final ac0.a o() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-363021586")) {
                return (ac0.a) iSurgeon.surgeon$dispatch("-363021586", new Object[]{this});
            }
            com.aliexpress.anc.core.container.o oVar = this.b.d;
            if (oVar == null) {
                return null;
            }
            return oVar.o();
        }
    }

    public m(@NotNull e0 e0Var) {
        nt.g gVarF = null;
        if (e0Var.d() instanceof nt.d) {
            Object objD = e0Var.d();
            nt.d dVar = objD instanceof nt.d ? (nt.d) objD : null;
            if (dVar != null) {
                gVarF = dVar.f(S0(), new AbstractANCViewModel$spRepository$1(this));
            }
        }
        this.a = gVarF;
        final AbstractANCViewModel$loadMoreState$1 abstractANCViewModel$loadMoreState$1 = AbstractANCViewModel$loadMoreState$1.INSTANCE;
        final int i = 0;
        this.b = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.anc.core.container.vm.k
            public final Object apply(Object obj) {
                switch (i) {
                    case 0:
                        return m.N0((AbstractANCViewModel$loadMoreState$1) abstractANCViewModel$loadMoreState$1, (pt.g) obj);
                    default:
                        return BaseFloorContainerViewModel.S0((BaseFloorContainerViewModel) abstractANCViewModel$loadMoreState$1, (lt.c) obj);
                }
            }
        });
        final AbstractANCViewModel$hasMore$1 abstractANCViewModel$hasMore$1 = AbstractANCViewModel$hasMore$1.INSTANCE;
        this.c = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.anc.core.container.vm.l
            public final Object apply(Object obj) {
                return m.O0(abstractANCViewModel$hasMore$1, (pt.g) obj);
            }
        });
        this.e = kotlin.f.b(new kv1.a<a>() { // from class: com.aliexpress.anc.core.container.vm.AbstractANCViewModel$spPresenter$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final m.a m84invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1984933604")) {
                    return (m.a) iSurgeon.surgeon$dispatch("1984933604", new Object[]{this});
                }
                m mVar = this.this$0;
                return new m.a(mVar, mVar.a);
            }
        });
    }

    public static LiveData N0(AbstractANCViewModel$loadMoreState$1 abstractANCViewModel$loadMoreState$1, pt.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "763786137")) {
            return (LiveData) iSurgeon.surgeon$dispatch("763786137", new Object[]{abstractANCViewModel$loadMoreState$1, gVar});
        }
        kotlin.jvm.internal.i.f(abstractANCViewModel$loadMoreState$1, "$tmp0");
        return (LiveData) abstractANCViewModel$loadMoreState$1.invoke(gVar);
    }

    public static LiveData O0(AbstractANCViewModel$hasMore$1 abstractANCViewModel$hasMore$1, pt.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "756069201")) {
            return (LiveData) iSurgeon.surgeon$dispatch("756069201", new Object[]{abstractANCViewModel$hasMore$1, gVar});
        }
        kotlin.jvm.internal.i.f(abstractANCViewModel$hasMore$1, "$tmp0");
        return (LiveData) abstractANCViewModel$hasMore$1.invoke(gVar);
    }

    public static final boolean P0(m mVar) {
        mVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718415727")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("718415727", new Object[]{mVar})).booleanValue();
        }
        com.aliexpress.anc.core.container.o oVar = mVar.d;
        if (oVar == null) {
            return false;
        }
        return oVar.q();
    }

    public void A(@Nullable com.aliexpress.anc.core.container.l.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "94423510")) {
            iSurgeon.surgeon$dispatch("94423510", new Object[]{this, aVar});
        }
    }

    @NotNull
    public String S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-314241000") ? (String) iSurgeon.surgeon$dispatch("-314241000", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
    }

    @NotNull
    public final nt.c T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2082757275") ? (nt.c) iSurgeon.surgeon$dispatch("2082757275", new Object[]{this}) : U0();
    }

    public final a U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-278989252") ? (a) iSurgeon.surgeon$dispatch("-278989252", new Object[]{this}) : (a) this.e.getValue();
    }

    @NotNull
    public final JSONArray V0(@NotNull String str, int i, @NotNull List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1590266139") ? (JSONArray) iSurgeon.surgeon$dispatch("1590266139", new Object[]{this, str, Integer.valueOf(i), list}) : U0().a(str, i, list);
    }

    public final int W0(@NotNull String str, int i, @NotNull List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "152487385") ? ((Integer) iSurgeon.surgeon$dispatch("152487385", new Object[]{this, str, Integer.valueOf(i), list})).intValue() : U0().b(str, i, list);
    }

    public final void X0(@NotNull x0 x0Var, @NotNull Context context, @NotNull AHETemplateItem aHETemplateItem, @NotNull JSONObject jSONObject, @NotNull AHERenderOptions aHERenderOptions) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428814675")) {
            iSurgeon.surgeon$dispatch("-1428814675", new Object[]{this, x0Var, context, aHETemplateItem, jSONObject, aHERenderOptions});
            return;
        }
        kotlin.jvm.internal.i.f(x0Var, "aheEngineRouter");
        kotlin.jvm.internal.i.f(context, "context");
        x0Var.h().N(context, aHETemplateItem, jSONObject, aHERenderOptions);
        ke.i.u("AncPreRender", i0.k(new Pair[]{new Pair("type", "startRender"), new Pair("bizType", x0Var.b()), new Pair("templateName", aHETemplateItem.name)}));
    }

    public final void Y0(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1063181606")) {
            iSurgeon.surgeon$dispatch("-1063181606", new Object[]{this, jSONObject, -1});
        } else {
            U0().c1(jSONObject, true, -1);
        }
    }

    public final boolean Z0(@NotNull Context context, @NotNull String str, @NotNull List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-337288743") ? ((Boolean) iSurgeon.surgeon$dispatch("-337288743", new Object[]{this, context, str, list})).booleanValue() : U0().c(context, str, list);
    }

    public final void a1(@NotNull com.aliexpress.anc.core.container.o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1407599636")) {
            iSurgeon.surgeon$dispatch("-1407599636", new Object[]{this, oVar});
        } else {
            this.d = oVar;
            U0().d(oVar.p());
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<Boolean> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1319406487") ? (LiveData) iSurgeon.surgeon$dispatch("-1319406487", new Object[]{this}) : this.c;
    }

    public final boolean b1(@NotNull String str, int i, @NotNull List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1764029728") ? ((Boolean) iSurgeon.surgeon$dispatch("-1764029728", new Object[]{this, str, Integer.valueOf(i), list})).booleanValue() : U0().e(str, i, list);
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<com.alibaba.arch.h> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-659952030") ? (LiveData) iSurgeon.surgeon$dispatch("-659952030", new Object[]{this}) : this.b;
    }

    public void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2021401483")) {
            iSurgeon.surgeon$dispatch("2021401483", new Object[]{this});
            return;
        }
        super.onCleared();
        nt.g gVar = this.a;
        if (gVar == null) {
            return;
        }
        gVar.f();
    }
}
