package com.aliexpress.module.cart.dynamic_island;

import androidx.appcompat.app.AppCompatActivity;
import androidx.p004lifecycle.e0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aehome.page.repo.w;
import com.aliexpress.module.cart.anc.engine.ANCCartEngine;
import com.aliexpress.module.cart.anc.engine.ANCCartMainViewModel;
import com.aliexpress.module.cart.engine.CartPersistenceService;
import com.aliexpress.module.cart.engine.REFRESH_TYPE;
import com.aliexpress.module.cart.engine.data.RenderData;
import io.reactivex.internal.functions.Functions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uu1.l;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/module/cart/dynamic_island/CartIslandViewModel;", "Lcom/aliexpress/module/cart/anc/engine/e;", "<init>", "()V", "module-cart_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCartIslandViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CartIslandViewModel.kt\ncom/aliexpress/module/cart/dynamic_island/CartIslandViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n766#2:97\n857#2,2:98\n*S KotlinDebug\n*F\n+ 1 CartIslandViewModel.kt\ncom/aliexpress/module/cart/dynamic_island/CartIslandViewModel\n*L\n62#1:97\n62#1:98,2\n*E\n"})
public final class CartIslandViewModel extends com.aliexpress.module.cart.anc.engine.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<wl0.c> C = new e0<>();
    public boolean D;

    public static void I1(CartIslandViewModel$refresh$1 cartIslandViewModel$refresh$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2063312903")) {
            iSurgeon.surgeon$dispatch("-2063312903", new Object[]{cartIslandViewModel$refresh$1, obj});
        } else {
            cartIslandViewModel$refresh$1.invoke(obj);
        }
    }

    public static void J1(CartIslandViewModel$refresh$2 cartIslandViewModel$refresh$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1625303400")) {
            iSurgeon.surgeon$dispatch("-1625303400", new Object[]{cartIslandViewModel$refresh$2, obj});
        } else {
            cartIslandViewModel$refresh$2.invoke(obj);
        }
    }

    public static final void K1(CartIslandViewModel cartIslandViewModel, Throwable th2) {
        cartIslandViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-111767618")) {
            iSurgeon.surgeon$dispatch("-111767618", new Object[]{cartIslandViewModel, th2});
            return;
        }
        wl0.i iVarJ1 = cartIslandViewModel.j1();
        if (iVarJ1 == null) {
            return;
        }
        ke.i.H(iVarJ1.b().getPage(), "IslandRenderFailure", "Cart", cartIslandViewModel.H1(i0.k(new Pair("errorCode", ANCCartMainViewModel.T.a(th2)))));
    }

    public static final void L1(CartIslandViewModel cartIslandViewModel, RenderData renderData) {
        cartIslandViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674205584")) {
            iSurgeon.surgeon$dispatch("-674205584", new Object[]{cartIslandViewModel, renderData});
            return;
        }
        wl0.i iVarJ1 = cartIslandViewModel.j1();
        if (iVarJ1 == null) {
            return;
        }
        ke.i.H(iVarJ1.b().getPage(), "IslandRenderSuccess", "Cart", cartIslandViewModel.s1(null));
        new HashMap().put(ManifestProperty.FetchType.CACHE, Double.valueOf(renderData.f29332c ? 1.0d : 0.0d));
    }

    @NotNull
    public final e0<wl0.c> M1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-601058434") ? (e0) iSurgeon.surgeon$dispatch("-601058434", new Object[]{this}) : this.C;
    }

    public final void Q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380838473")) {
            iSurgeon.surgeon$dispatch("380838473", new Object[]{this, Boolean.FALSE});
        } else {
            this.D = false;
        }
    }

    @Override // com.aliexpress.module.cart.anc.engine.e, com.aliexpress.anc.core.container.vm.o
    public final void l0(@Nullable ANCContainerView.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575766863")) {
            iSurgeon.surgeon$dispatch("-575766863", new Object[]{this, iVar});
        } else {
            super.l0(iVar);
            com.aliexpress.module.cart.anc.engine.e.x1(this, REFRESH_TYPE.NONE, true, null, 12);
        }
    }

    @Override // com.aliexpress.module.cart.anc.engine.e
    public final void r1(@NotNull ANCCartEngine aNCCartEngine, @NotNull AppCompatActivity context, @NotNull com.aliexpress.module.cart.engine.data.a repository) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-380881611")) {
            iSurgeon.surgeon$dispatch("-380881611", new Object[]{this, aNCCartEngine, context, repository});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(repository, "repository");
        super.r1(aNCCartEngine, context, repository);
        this.D = true;
        l0(null);
    }

    @Override // com.aliexpress.module.cart.anc.engine.e
    public final void v1(@NotNull REFRESH_TYPE refreshType, boolean z12, @Nullable Map<String, String> map, boolean z13) {
        Map<String, Object> mapC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1058131608")) {
            iSurgeon.surgeon$dispatch("-1058131608", new Object[]{this, refreshType, Boolean.valueOf(z12), map, Boolean.FALSE});
            return;
        }
        kotlin.jvm.internal.i.f(refreshType, "refreshType");
        Object obj = null;
        if (m1().j()) {
            io.reactivex.disposables.a aVarI1 = i1();
            l lVarR = m1().r(null, z12);
            r rVar = wu1.a.f72510a;
            ar1.e.b(rVar);
            aVarI1.b(lVarR.g(rVar).i(new ba0.e(new kv1.l<RenderData, kotlin.l>() { // from class: com.aliexpress.module.cart.dynamic_island.CartIslandViewModel$refresh$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(RenderData renderData) {
                    invoke2(renderData);
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(RenderData data) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-553732041")) {
                        iSurgeon2.surgeon$dispatch("-553732041", new Object[]{this, data});
                        return;
                    }
                    CartIslandViewModel cartIslandViewModel = this.this$0;
                    kotlin.jvm.internal.i.e(data, "data");
                    cartIslandViewModel.y1(data);
                    CartIslandViewModel.L1(this.this$0, data);
                }
            }), new w(new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.module.cart.dynamic_island.CartIslandViewModel$refresh$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th2) {
                    invoke2(th2);
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable it) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "155127103")) {
                        iSurgeon2.surgeon$dispatch("155127103", new Object[]{this, it});
                        return;
                    }
                    CartIslandViewModel cartIslandViewModel = this.this$0;
                    kotlin.jvm.internal.i.e(it, "it");
                    cartIslandViewModel.q1(it);
                    CartIslandViewModel.K1(this.this$0, it);
                }
            }), Functions.f56072c));
            return;
        }
        wl0.i iVarJ1 = j1();
        if (iVarJ1 != null && (mapC = iVarJ1.c()) != null) {
            obj = mapC.get("hostPage");
        }
        if (kotlin.jvm.internal.i.a(obj, "Home")) {
            return;
        }
        CartPersistenceService.f29308a.E();
    }

    @Override // com.aliexpress.module.cart.anc.engine.e
    public final void y1(@NotNull RenderData renderData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-630437981")) {
            iSurgeon.surgeon$dispatch("-630437981", new Object[]{this, renderData});
            return;
        }
        try {
            List<lt.d> listD = renderData.b().d();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listD) {
                lt.d dVar = (lt.d) obj;
                if (kotlin.jvm.internal.i.a(dVar.getData().getTag(), "cart_island") || kotlin.jvm.internal.i.a(dVar.getData().getType(), "cart_island")) {
                    arrayList.add(obj);
                }
            }
            JSONObject fields = ((lt.d) arrayList.get(0)).getData().getFields();
            kotlin.jvm.internal.i.e(fields, "it[0].data.fields");
            fields.put("isFromCache", Boolean.valueOf(this.D));
            JSONObject fields2 = ((lt.d) arrayList.get(0)).getData().getFields();
            kotlin.jvm.internal.i.e(fields2, "it[0].data.fields");
            RenderData.PageConfig pageConfigA = renderData.a();
            fields2.put("customType", pageConfigA != null ? pageConfigA.customType : null);
            e0<wl0.c> e0Var = this.C;
            Object obj2 = arrayList.get(0);
            e0Var.j(obj2 instanceof wl0.c ? (wl0.c) obj2 : null);
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }
}
