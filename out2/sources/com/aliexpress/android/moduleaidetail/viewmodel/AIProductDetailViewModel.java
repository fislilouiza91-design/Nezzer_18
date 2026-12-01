package com.aliexpress.android.moduleaidetail.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.v0;
import com.alibaba.aliexpresshd.home.ui.t;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.moduleaidetail.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.types.sku.AdjustTriggerType;
import com.aliexpress.android.moduleaidetail.viewmodel.bottombar.BuyNowExecutor;
import com.aliexpress.android.moduleaidetail.viewmodel.sku.SkuStateManager;
import com.aliexpress.android.moduleaisku.data.model.AISkuBackPdpSkuData;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.repo.AISkuLinkParamsStub;
import com.aliexpress.android.moduleaisku.util.findsimilar.FindSimilarUnavailableParser;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.component.marketing.pojo.GetShareCouponResult;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.framework.inject.cart.IShoppingCartDIService;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.module.product.service.pojo.ProductShippingInfoVO;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;
import com.aliexpress.service.nav.Nav;
import com.taobao.orange.OrangeConfig;
import java.io.Serializable;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.o;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.l;
import kotlin.text.s;
import kotlin.text.w;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AIProductDetailViewModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final List<String> d2 = r.g(new String[]{"570", "571", "572", "573", "574"});

    @Nullable
    public String A;

    @NotNull
    public final e0 A1;
    public long B;

    @NotNull
    public final e0<Boolean> B1;
    public long C;
    public boolean C0;

    @Nullable
    public com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d C1;

    @NotNull
    public final e0<k> D;

    @NotNull
    public final com.alibaba.global.payment.ui.fragments.b D1;

    @NotNull
    public final e0<y50.a> E;

    @NotNull
    public final d0 E1;

    @NotNull
    public final e0<JSONObject> F;

    @NotNull
    public final e0<Long> F1;

    @NotNull
    public final e0<Boolean> G;

    @NotNull
    public final e0 G1;

    @NotNull
    public final e0<a60.d> H;

    @NotNull
    public final e0<Boolean> H1;

    @Nullable
    public String I;

    @NotNull
    public final e0 I1;

    @Nullable
    public SelectedShippingInfo J;

    @NotNull
    public final e0<Pair<Object, String>> J1;

    @Nullable
    public List<SelectedShippingInfo> K;

    @NotNull
    public final e0 K1;

    @Nullable
    public JSONObject L;

    @NotNull
    public final e0<Boolean> L1;

    @Nullable
    public String M;

    @NotNull
    public final e0 M1;

    @Nullable
    public String N;

    @NotNull
    public final e0<Integer> N1;

    @Nullable
    public LinkedHashMap O;

    @NotNull
    public final e0 O1;
    public int P;

    @NotNull
    public final e0<JSONObject> P1;
    public int Q;

    @NotNull
    public final e0 Q1;

    @Nullable
    public JSONArray R;

    @NotNull
    public final e0<Boolean> R0;

    @NotNull
    public final e0 R1;

    @Nullable
    public LinkedHashMap S;

    @NotNull
    public final e0<l> S0;
    public int S1;

    @Nullable
    public AISkuLinkParamsStub T;

    @NotNull
    public final e0<HashMap<String, String>> T0;
    public boolean T1;

    @NotNull
    public final e0<HashMap<String, String>> U0;

    @NotNull
    public final e0<GetShareCouponResult> U1;

    @NotNull
    public String V;

    @NotNull
    public final e0<String> V0;
    public boolean V1;

    @NotNull
    public String W;

    @NotNull
    public final e0<String> W0;
    public boolean W1;

    @Nullable
    public String X;

    @NotNull
    public final e0<String> X0;
    public boolean X1;

    @Nullable
    public String Y;

    @NotNull
    public final e0<List<j>> Y0;
    public boolean Y1;

    @Nullable
    public String Z;

    @NotNull
    public final e0<JSONObject> Z0;
    public int Z1;

    @NotNull
    public final q60.f a;

    @NotNull
    public final e0<Long> a1;

    @NotNull
    public final d0<com.alibaba.arch.i<JSONObject>> a2;

    @NotNull
    public final q60.b b;

    @NotNull
    public final e0 b1;

    @NotNull
    public final d0 b2;

    @NotNull
    public final q60.a c;
    public boolean c0;

    @NotNull
    public final e0<Long> c1;

    @NotNull
    public final e0<String> c2;

    @NotNull
    public final SkuStateManager d;

    @NotNull
    public final e0 d1;

    @NotNull
    public final com.aliexpress.android.moduleaidetail.usecase.sku.c e;

    @NotNull
    public final e0<Long> e1;

    @NotNull
    public final w60.d f;

    @NotNull
    public final e0 f1;

    @NotNull
    public final u60.b g;

    @NotNull
    public final e0<Boolean> g1;

    @Nullable
    public final c70.b h;

    @NotNull
    public final e0 h1;

    @NotNull
    public final c70.a i;
    public boolean i1;

    @NotNull
    public final BuyNowExecutor j;
    public boolean j1;

    @NotNull
    public final com.aliexpress.android.moduleaidetail.viewmodel.bottombar.c k;

    @NotNull
    public final e0<a60.e> k1;

    @NotNull
    public final t50.b l;

    @NotNull
    public final e0 l1;

    @NotNull
    public final t60.f m;

    @NotNull
    public final e0<a60.f> m1;

    @NotNull
    public final t60.c n;

    @NotNull
    public final e0 n1;

    @NotNull
    public final e o;

    @Nullable
    public String o1;

    @NotNull
    public final CacheDataManager p;
    public boolean p1;

    @NotNull
    public final LinkedHashSet q;

    @Nullable
    public String q1;

    @NotNull
    public final e0<y50.j.a> r;
    public boolean r1;

    @NotNull
    public final e0<y50.j.b> s;

    @Nullable
    public JSONObject s1;

    @NotNull
    public final e0<Boolean> t;

    @Nullable
    public JSONObject t1;

    @NotNull
    public final e0<Boolean> u;

    @Nullable
    public y50.i u1;
    public boolean v;

    @NotNull
    public final LinkedHashMap v1;

    @NotNull
    public final e0<l> w;

    @NotNull
    public final LinkedHashMap w1;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<l>> x;
    public boolean x1;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<Set<String>>> y;

    @NotNull
    public Object y1;

    @NotNull
    public final LinkedHashSet<String> z;

    @NotNull
    public final e0<com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d> z1;

    public static final class a implements y50.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // y50.g
        public final void a(@NotNull String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1387848030")) {
                iSurgeon.surgeon$dispatch("1387848030", new Object[]{this, str, str2});
                return;
            }
            kotlin.jvm.internal.i.f(str, "rawData");
            AIProductDetailViewModel aIProductDetailViewModel = AIProductDetailViewModel.this;
            aIProductDetailViewModel.Y = str;
            aIProductDetailViewModel.c0 = false;
        }

        @Override // y50.g
        public final void b(@NotNull y50.j.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "355040568")) {
                iSurgeon.surgeon$dispatch("355040568", new Object[]{this, bVar});
            } else {
                AIProductDetailViewModel.this.c0 = false;
            }
        }
    }

    public static final class b implements y50.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // y50.g
        public final void a(@NotNull String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1480362433")) {
                iSurgeon.surgeon$dispatch("1480362433", new Object[]{this, str, str2});
                return;
            }
            kotlin.jvm.internal.i.f(str, "rawData");
            AIProductDetailViewModel aIProductDetailViewModel = AIProductDetailViewModel.this;
            if (aIProductDetailViewModel.C > 0) {
                aIProductDetailViewModel.B = System.currentTimeMillis() - aIProductDetailViewModel.C;
            }
            if (aIProductDetailViewModel.B2() == null && str2 != null) {
                aIProductDetailViewModel.A = str2;
                AIProductDetailViewModel.Z0(aIProductDetailViewModel, str2);
            }
            aIProductDetailViewModel.N3(str, null, null);
            aIProductDetailViewModel.R1().m(l.a);
        }

        @Override // y50.g
        public final void b(@NotNull y50.j.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "57847541")) {
                iSurgeon.surgeon$dispatch("57847541", new Object[]{this, bVar});
            } else {
                AIProductDetailViewModel.this.k2().m(bVar);
            }
        }
    }

    public AIProductDetailViewModel(q60.f fVar, q60.b bVar, q60.a aVar, SkuStateManager skuStateManager, com.aliexpress.android.moduleaidetail.usecase.sku.c cVar, c70.b bVar2, BuyNowExecutor buyNowExecutor, com.aliexpress.android.moduleaidetail.viewmodel.bottombar.c cVar2, t50.b bVar3, t60.f fVar2, t60.c cVar3) {
        w60.d dVar = new w60.d(0);
        u60.b bVar4 = new u60.b();
        c70.a aVar2 = new c70.a(null);
        kotlin.jvm.internal.i.f(bVar, "chunkTypeRouter");
        kotlin.jvm.internal.i.f(aVar, "bizContextExtractor");
        kotlin.jvm.internal.i.f(skuStateManager, "skuStateManager");
        kotlin.jvm.internal.i.f(cVar, "skuAdjustUseCase");
        kotlin.jvm.internal.i.f(buyNowExecutor, "buyNowExecutor");
        kotlin.jvm.internal.i.f(cVar2, "addToCartExecutor");
        kotlin.jvm.internal.i.f(bVar3, "autoGetCouponsUseCase");
        kotlin.jvm.internal.i.f(fVar2, "queryCartUseCase");
        kotlin.jvm.internal.i.f(cVar3, "asyncCartUseCase");
        this.a = fVar;
        this.b = bVar;
        this.c = aVar;
        this.d = skuStateManager;
        this.e = cVar;
        this.f = dVar;
        this.g = bVar4;
        this.h = bVar2;
        this.i = aVar2;
        this.j = buyNowExecutor;
        this.k = cVar2;
        this.l = bVar3;
        this.m = fVar2;
        this.n = cVar3;
        this.o = new e();
        this.p = new CacheDataManager(0);
        this.q = new LinkedHashSet();
        this.r = new e0<>();
        this.s = new e0<>();
        this.t = new e0<>();
        this.u = new e0<>();
        this.w = new e0<>();
        this.x = new e0<>();
        this.y = new e0<>();
        this.z = new LinkedHashSet<>();
        this.D = new e0<>();
        this.E = new e0<>();
        e0<JSONObject> e0Var = new e0<>();
        this.F = e0Var;
        this.G = new e0<>();
        this.H = new e0<>();
        this.V = InitSecurityBridge.BLANK_STRING;
        this.W = InitSecurityBridge.BLANK_STRING;
        Boolean bool = Boolean.FALSE;
        e0<Boolean> e0Var2 = new e0<>(bool);
        this.R0 = e0Var2;
        this.S0 = new e0<>();
        buyNowExecutor.d(e0Var2);
        this.T0 = new e0<>();
        this.U0 = new e0<>();
        this.V0 = new e0<>();
        this.W0 = new e0<>();
        this.X0 = new e0<>();
        this.Y0 = new e0<>();
        this.Z0 = new e0<>();
        e0<Long> e0Var3 = new e0<>();
        this.a1 = e0Var3;
        this.b1 = e0Var3;
        e0<Long> e0Var4 = new e0<>();
        this.c1 = e0Var4;
        this.d1 = e0Var4;
        e0<Long> e0Var5 = new e0<>();
        this.e1 = e0Var5;
        this.f1 = e0Var5;
        e0<Boolean> e0Var6 = new e0<>(Boolean.TRUE);
        this.g1 = e0Var6;
        this.h1 = e0Var6;
        e0<a60.e> e0Var7 = new e0<>();
        this.k1 = e0Var7;
        this.l1 = e0Var7;
        e0<a60.f> e0Var8 = new e0<>();
        this.m1 = e0Var8;
        this.n1 = e0Var8;
        this.v1 = new LinkedHashMap();
        this.w1 = new LinkedHashMap();
        this.y1 = EmptyList.INSTANCE;
        e0<com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d> e0Var9 = new e0<>((Object) null);
        this.z1 = e0Var9;
        this.A1 = e0Var9;
        e0<Boolean> e0Var10 = new e0<>(bool);
        this.B1 = e0Var10;
        this.D1 = new com.alibaba.global.payment.ui.fragments.b(this, 2);
        final d0 d0Var = new d0();
        kv1.a<l> aVar3 = new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$findSimilarChipVisible$1$recompute$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m773invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m773invoke() {
                boolean z = false;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1198683947")) {
                    iSurgeon.surgeon$dispatch("1198683947", new Object[]{this});
                    return;
                }
                boolean zA = t70.f.a.a((JSONObject) this.this$0.r2().d());
                Object objD = this.this$0.B1.d();
                Boolean bool2 = Boolean.TRUE;
                boolean zA2 = kotlin.jvm.internal.i.a(objD, bool2);
                boolean zA3 = kotlin.jvm.internal.i.a(this.this$0.X2().o().d(), bool2);
                boolean zA4 = kotlin.jvm.internal.i.a(this.this$0.g1.d(), bool2);
                if (zA && zA2 && zA3 && !zA4) {
                    z = true;
                }
                if (kotlin.jvm.internal.i.a(d0Var.d(), Boolean.valueOf(z))) {
                    return;
                }
                d0Var.m(Boolean.valueOf(z));
            }
        };
        d0Var.n(e0Var10, new com.alibaba.global.payment.ui.fragments.c(aVar3, 1));
        d0Var.n(skuStateManager.o(), new com.alibaba.global.payment.ui.fragments.d(aVar3, 1));
        d0Var.n(e0Var6, new com.alibaba.global.payment.ui.fragments.e(aVar3, 2));
        d0Var.n(e0Var, new t(aVar3, 3));
        this.E1 = d0Var;
        e0<Long> e0Var11 = new e0<>();
        this.F1 = e0Var11;
        this.G1 = e0Var11;
        e0<Boolean> e0Var12 = new e0<>();
        this.H1 = e0Var12;
        this.I1 = e0Var12;
        e0<Pair<Object, String>> e0Var13 = new e0<>();
        this.J1 = e0Var13;
        this.K1 = e0Var13;
        e0<Boolean> e0Var14 = new e0<>();
        this.L1 = e0Var14;
        this.M1 = e0Var14;
        e0<Integer> e0Var15 = new e0<>();
        this.N1 = e0Var15;
        this.O1 = e0Var15;
        e0<JSONObject> e0Var16 = new e0<>();
        this.P1 = e0Var16;
        this.Q1 = e0Var16;
        this.R1 = new e0();
        this.U1 = new e0<>();
        d0<com.alibaba.arch.i<JSONObject>> d0Var2 = new d0<>();
        this.a2 = d0Var2;
        this.b2 = d0Var2;
        this.c2 = new e0<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$fireAdjust$1] */
    /* JADX WARN: Type inference failed for: r10v4, types: [com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$fireAdjust$2] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void G1(final AIProductDetailViewModel aIProductDetailViewModel, com.aliexpress.android.moduleaidetail.usecase.sku.b bVar, final String str, int i) {
        final boolean z = (i & 4) != 0;
        final boolean z2 = (i & 8) == 0;
        aIProductDetailViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1171064098")) {
            iSurgeon.surgeon$dispatch("1171064098", new Object[]{aIProductDetailViewModel, bVar, str, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        Map<String, Object> mapZ3 = aIProductDetailViewModel.Z3();
        if (!mapZ3.isEmpty()) {
            bVar = com.aliexpress.android.moduleaidetail.usecase.sku.b.a(bVar, mapZ3);
        }
        aIProductDetailViewModel.e.b(bVar, new p<JSONObject, String, l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$fireAdjust$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((JSONObject) obj, (String) obj2);
                return l.a;
            }

            public final void invoke(@NotNull JSONObject jSONObject, @NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "369633171")) {
                    iSurgeon2.surgeon$dispatch("369633171", new Object[]{this, jSONObject, str2});
                    return;
                }
                kotlin.jvm.internal.i.f(jSONObject, "resultJson");
                kotlin.jvm.internal.i.f(str2, "rawJson");
                AIProductDetailViewModel.W0(this.this$0, jSONObject, str2, z2);
            }
        }, new kv1.l<String, l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$fireAdjust$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return l.a;
            }

            public final void invoke(@NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1645980816")) {
                    iSurgeon2.surgeon$dispatch("-1645980816", new Object[]{this, str2});
                    return;
                }
                kotlin.jvm.internal.i.f(str2, "errorMsg");
                if (z) {
                    aIProductDetailViewModel.X2().E().m(2131889824);
                }
            }
        });
    }

    public static void N0(AIProductDetailViewModel$findSimilarChipVisible$1$recompute$1 aIProductDetailViewModel$findSimilarChipVisible$1$recompute$1, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1380094473")) {
            iSurgeon.surgeon$dispatch("-1380094473", new Object[]{aIProductDetailViewModel$findSimilarChipVisible$1$recompute$1, jSONObject});
        } else {
            aIProductDetailViewModel$findSimilarChipVisible$1$recompute$1.invoke();
        }
    }

    public static void O0(AIProductDetailViewModel aIProductDetailViewModel, z50.d dVar) {
        z50.a aVarG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068195678")) {
            iSurgeon.surgeon$dispatch("2068195678", new Object[]{aIProductDetailViewModel, dVar});
            return;
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "this$0");
        boolean zQ = (dVar == null || (aVarG = dVar.g()) == null) ? false : aVarG.q();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "36143997")) {
            iSurgeon2.surgeon$dispatch("36143997", new Object[]{aIProductDetailViewModel, Boolean.valueOf(zQ)});
        } else {
            aIProductDetailViewModel.B1.m(Boolean.valueOf(zQ));
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ad  */
    public static void P0(AIProductDetailViewModel aIProductDetailViewModel, LiveData liveData, com.alibaba.arch.i iVar) {
        String string;
        JSONObject jSONObject;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1923224823")) {
            iSurgeon.surgeon$dispatch("1923224823", new Object[]{aIProductDetailViewModel, liveData, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "this$0");
        kotlin.jvm.internal.i.f(liveData, "$source");
        d0<com.alibaba.arch.i<JSONObject>> d0Var = aIProductDetailViewModel.a2;
        d0Var.m(iVar);
        d0Var.o(liveData);
        if (kotlin.jvm.internal.i.a(iVar.a, com.alibaba.arch.h.d)) {
            JSONObject jSONObject2 = (JSONObject) iVar.b;
            String string3 = null;
            JSONArray jSONArray = jSONObject2 != null ? jSONObject2.getJSONArray("assignSuccessList") : null;
            e0<String> e0Var = aIProductDetailViewModel.c2;
            if (jSONArray != null && !jSONArray.isEmpty()) {
                String string4 = jSONObject2.getString("tips");
                if (string4 != null && string4.length() != 0) {
                    e0Var.m(string4);
                }
                aIProductDetailViewModel.g4();
                m1(aIProductDetailViewModel);
                return;
            }
            JSONArray jSONArray2 = jSONObject2 != null ? jSONObject2.getJSONArray("assignFailList") : null;
            if (jSONObject2 == null || (string2 = jSONObject2.getString("tips")) == null) {
                if (jSONArray2 == null) {
                    string = null;
                } else {
                    if (jSONArray2.isEmpty()) {
                        jSONArray2 = null;
                    }
                    if (jSONArray2 != null) {
                        Object obj = jSONArray2.get(0);
                        JSONObject jSONObject3 = obj instanceof JSONObject ? (JSONObject) obj : null;
                        if (jSONObject3 == null || (jSONObject = jSONObject3.getJSONObject("failDetail")) == null) {
                            string = null;
                        } else {
                            string = jSONObject.getString("resultMSG");
                        }
                    } else {
                        string = null;
                    }
                }
                if (string != null) {
                    string3 = string;
                } else if (jSONObject2 != null) {
                    string3 = jSONObject2.getString("resultMSG");
                }
            } else {
                string3 = string2;
            }
            if (string3 == null || string3.length() == 0) {
                return;
            }
            e0Var.m(string3);
        }
    }

    public static void S0(AIProductDetailViewModel$findSimilarChipVisible$1$recompute$1 aIProductDetailViewModel$findSimilarChipVisible$1$recompute$1, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848639279")) {
            iSurgeon.surgeon$dispatch("-848639279", new Object[]{aIProductDetailViewModel$findSimilarChipVisible$1$recompute$1, bool});
        } else {
            aIProductDetailViewModel$findSimilarChipVisible$1$recompute$1.invoke();
        }
    }

    public static void T0(AIProductDetailViewModel$findSimilarChipVisible$1$recompute$1 aIProductDetailViewModel$findSimilarChipVisible$1$recompute$1, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-155246574")) {
            iSurgeon.surgeon$dispatch("-155246574", new Object[]{aIProductDetailViewModel$findSimilarChipVisible$1$recompute$1, bool});
        } else {
            aIProductDetailViewModel$findSimilarChipVisible$1$recompute$1.invoke();
        }
    }

    public static void U0(AIProductDetailViewModel aIProductDetailViewModel, LiveData liveData, AIProductDetailViewModel$executeAddCart$1 aIProductDetailViewModel$executeAddCart$1, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129670198")) {
            iSurgeon.surgeon$dispatch("129670198", new Object[]{aIProductDetailViewModel, liveData, aIProductDetailViewModel$executeAddCart$1, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "this$0");
        kotlin.jvm.internal.i.f(liveData, "$source");
        aIProductDetailViewModel.R0.m(Boolean.FALSE);
        d0<com.alibaba.arch.i<JSONObject>> d0Var = aIProductDetailViewModel.a2;
        d0Var.m(iVar);
        d0Var.o(liveData);
        try {
            Result.constructor-impl(aIProductDetailViewModel$executeAddCart$1.invoke());
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void V0(AIProductDetailViewModel$findSimilarChipVisible$1$recompute$1 aIProductDetailViewModel$findSimilarChipVisible$1$recompute$1, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "538146131")) {
            iSurgeon.surgeon$dispatch("538146131", new Object[]{aIProductDetailViewModel$findSimilarChipVisible$1$recompute$1, bool});
        } else {
            aIProductDetailViewModel$findSimilarChipVisible$1$recompute$1.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00f6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void W0(AIProductDetailViewModel aIProductDetailViewModel, JSONObject jSONObject, String str, boolean z) {
        JSONObject jSONObject2;
        Object obj;
        String string;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String string2;
        String string3;
        JSONObject jSONObject5;
        aIProductDetailViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1725590155")) {
            iSurgeon.surgeon$dispatch("-1725590155", new Object[]{aIProductDetailViewModel, jSONObject, str, Boolean.valueOf(z)});
            return;
        }
        JSONObject jSONObject6 = jSONObject.getJSONObject("global");
        JSONObject jSONObject7 = jSONObject6 != null ? jSONObject6.getJSONObject("bizContext") : null;
        String string4 = jSONObject7 != null ? jSONObject7.getString("currentTab") : null;
        if (string4 == null || string4.length() == 0 || aIProductDetailViewModel.W.length() <= 0 || string4.equals(aIProductDetailViewModel.W)) {
            if (z) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1915937538") ? ((Boolean) iSurgeon2.surgeon$dispatch("1915937538", new Object[]{aIProductDetailViewModel, jSONObject})).booleanValue() : FindSimilarUnavailableParser.a.b(jSONObject)) {
                    aIProductDetailViewModel.F1.m(Long.valueOf(System.nanoTime()));
                }
            }
            JSONObject jSONObject8 = jSONObject7 != null ? jSONObject7.getJSONObject("localSyncInfo") : null;
            String string5 = jSONObject7 != null ? jSONObject7.getString("selectedSkuId") : null;
            y50.c cVar = y50.c.a;
            JSONArray jSONArrayB = cVar.b(jSONObject, aIProductDetailViewModel.y1);
            JSONObject jSONObjectA = cVar.a(jSONObject, aIProductDetailViewModel.y1);
            if (jSONObjectA != null && (jSONObject5 = jSONObjectA.getJSONObject("navigateInfo")) != null) {
                aIProductDetailViewModel.s1 = jSONObject5;
            }
            aIProductDetailViewModel.d.I(jSONObject8, string5, jSONArrayB);
            if (jSONObject8 != null && (string3 = jSONObject8.getString("pdp2pdpParam")) != null) {
                if (!(string3.length() > 0)) {
                    string3 = null;
                }
                if (string3 != null) {
                    aIProductDetailViewModel.q1 = string3;
                }
            }
            if (jSONObject8 != null) {
                try {
                    JSONObject jSONObject9 = jSONObject8.getJSONObject("eventInfo");
                    if (jSONObject9 != null) {
                        jSONObject2 = jSONObject9.getJSONObject("clcEvent");
                    } else {
                        jSONObject2 = null;
                    }
                    obj = Result.constructor-impl(jSONObject2);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
            } else {
                jSONObject2 = null;
                obj = Result.constructor-impl(jSONObject2);
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject10 = (JSONObject) obj;
            if (jSONObject10 != null) {
                aIProductDetailViewModel.t1 = jSONObject10;
            }
            JSONObject jSONObject11 = (JSONObject) aIProductDetailViewModel.F.d();
            com.aliexpress.android.moduleaidetail.usecase.sku.a.a.a(jSONObject11, jSONObject7);
            if (jSONObject7 != null && (string2 = jSONObject7.getString("bottomBarType")) != null) {
                if (!(string2.length() > 0)) {
                    string2 = null;
                }
                if (string2 != null && jSONObject11 != null) {
                    jSONObject11.put("bottomBarType", string2);
                }
            }
            if (jSONObject11 != null) {
                jSONObject11.put("footRibbonInfo", jSONObject7 != null ? jSONObject7.getString("footRibbonInfo") : null);
            }
            if (string5 != null) {
                if (!(string5.length() > 0)) {
                    string5 = null;
                }
                if (string5 != null && jSONObject11 != null) {
                    jSONObject11.put("selectedSkuId", string5);
                }
            }
            String string6 = (jSONObject7 == null || (jSONObject4 = jSONObject7.getJSONObject("bottomBarExtraInfo")) == null) ? null : jSONObject4.getString("cartLayer");
            if (jSONObject11 != null && (jSONObject3 = jSONObject11.getJSONObject("bottomBarExtraInfo")) != null) {
                jSONObject3.put("cartLayer", string6);
            }
            aIProductDetailViewModel.i1(jSONObject7);
            if (jSONObject7 != null && (string = jSONObject7.getString("bottomBarType")) != null) {
                if (!(string.length() > 0)) {
                    string = null;
                }
                if (string != null) {
                    aIProductDetailViewModel.V0.m(string);
                }
            }
            aIProductDetailViewModel.W0.m(jSONObject7 != null ? jSONObject7.getString("footRibbonInfo") : null);
            aIProductDetailViewModel.X0.m(string6);
            aIProductDetailViewModel.Z0.m(jSONObject);
        }
    }

    public static final void X0(AIProductDetailViewModel aIProductDetailViewModel) {
        aIProductDetailViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1320519116")) {
            iSurgeon.surgeon$dispatch("-1320519116", new Object[]{aIProductDetailViewModel});
            return;
        }
        if (aIProductDetailViewModel.r1) {
            aIProductDetailViewModel.s.m(new y50.j.b("Stream downgrade already attempted", null));
            return;
        }
        aIProductDetailViewModel.r1 = true;
        aIProductDetailViewModel.A = null;
        y50.i iVar = aIProductDetailViewModel.u1;
        if (iVar == null) {
            return;
        }
        aIProductDetailViewModel.R3(iVar);
    }

    public static final void Y0(AIProductDetailViewModel aIProductDetailViewModel, boolean z) {
        aIProductDetailViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2043377554")) {
            iSurgeon.surgeon$dispatch("-2043377554", new Object[]{aIProductDetailViewModel, Boolean.valueOf(z)});
            return;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("productId", aIProductDetailViewModel.F2());
            ke.i.F("Page_Detail", z ? "AddWishList" : "DetailDeleteWishlist", linkedHashMap);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static final void Z0(AIProductDetailViewModel aIProductDetailViewModel, String str) {
        aIProductDetailViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1782669815")) {
            iSurgeon.surgeon$dispatch("-1782669815", new Object[]{aIProductDetailViewModel, str});
            return;
        }
        if (str == null) {
            return;
        }
        HashMap mapG = i0.g(new Pair[]{new Pair("traceId", str)});
        e0<HashMap<String, String>> e0Var = aIProductDetailViewModel.T0;
        HashMap map = (HashMap) e0Var.d();
        if (map == null) {
            map = new HashMap();
        }
        map.putAll(mapG);
        e0Var.m(map);
        e0<HashMap<String, String>> e0Var2 = aIProductDetailViewModel.U0;
        HashMap map2 = (HashMap) e0Var2.d();
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.putAll(mapG);
        e0Var2.m(map2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    public static void m1(AIProductDetailViewModel aIProductDetailViewModel) {
        String strF;
        JSONObject jSONObject;
        AdjustTriggerType adjustTriggerType = AdjustTriggerType.ChangeSku;
        aIProductDetailViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "32477327")) {
            iSurgeon.surgeon$dispatch("32477327", new Object[]{aIProductDetailViewModel, adjustTriggerType});
            return;
        }
        kotlin.jvm.internal.i.f(adjustTriggerType, "triggerType");
        y50.e eVarD = aIProductDetailViewModel.a.d();
        if (eVarD == null) {
            return;
        }
        SkuStateManager skuStateManager = aIProductDetailViewModel.d;
        String strN = skuStateManager.n();
        String strL = eVarD.l();
        if (strN != null) {
            JSONObject jSONObject2 = (JSONObject) aIProductDetailViewModel.F.d();
            strF = skuStateManager.f((jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("localSyncInfo")) == null) ? null : jSONObject.getJSONArray("skuPathList"));
            if (strF == null) {
                strF = strN;
            } else {
                if (strF.length() <= 0) {
                    strF = null;
                }
                if (strF == null) {
                    strF = strN;
                }
            }
        } else {
            strF = null;
        }
        y50.i iVar = aIProductDetailViewModel.u1;
        String strM = iVar != null ? iVar.m() : null;
        y50.i iVar2 = aIProductDetailViewModel.u1;
        String strF0 = iVar2 != null ? iVar2.f0() : null;
        y50.i iVar3 = aIProductDetailViewModel.u1;
        String strB0 = iVar3 != null ? iVar3.b0() : null;
        String str = aIProductDetailViewModel.I;
        Integer num = (Integer) skuStateManager.s().d();
        if (num == null) {
            num = 1;
        }
        G1(aIProductDetailViewModel, new com.aliexpress.android.moduleaidetail.usecase.sku.b(strL, eVarD, adjustTriggerType, strN, strF, strM, strF0, strB0, null, str, num.intValue(), aIProductDetailViewModel.o1, aIProductDetailViewModel.q1, aIProductDetailViewModel.m3()), "asyncUpdate", 8);
    }

    public static com.aliexpress.android.moduleaidetail.viewmodel.bottombar.h p1(AIProductDetailViewModel aIProductDetailViewModel, String str, String str2, int i) {
        String str3;
        String strG;
        String strS;
        String strP = null;
        String strF = (i & 1) != 0 ? null : str;
        String strValueOf = (i & 2) != 0 ? null : str2;
        boolean z = (i & 4) != 0;
        boolean z2 = (i & 8) == 0;
        aIProductDetailViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-185991986")) {
            return (com.aliexpress.android.moduleaidetail.viewmodel.bottombar.h) iSurgeon.surgeon$dispatch("-185991986", new Object[]{aIProductDetailViewModel, strF, strValueOf, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        SkuStateManager skuStateManager = aIProductDetailViewModel.d;
        c60.c cVar = (c60.c) skuStateManager.v().d();
        y50.i iVar = aIProductDetailViewModel.u1;
        String str4 = (iVar == null || (strS = iVar.s()) == null || strS.length() <= 0 || (z && !z.a.a())) ? null : strS;
        String strF2 = aIProductDetailViewModel.F2();
        if (strF != null) {
            str3 = strF;
        } else if (cVar != null) {
            strF = cVar.f();
            str3 = strF;
        } else {
            str3 = null;
        }
        if (strValueOf == null) {
            Integer num = (Integer) skuStateManager.s().d();
            if (num == null) {
                num = 1;
            }
            strValueOf = String.valueOf(num.intValue());
        }
        String str5 = strValueOf;
        if (iVar == null || (strG = iVar.g()) == null) {
            strG = InitSecurityBridge.BLANK_STRING;
        }
        String str6 = strG;
        boolean zD = com.aliexpress.android.moduleaidetail.ui.bottombar.p.a.d((JSONObject) aIProductDetailViewModel.F.d());
        if (z2 && iVar != null) {
            strP = iVar.p();
        }
        return new com.aliexpress.android.moduleaidetail.viewmodel.bottombar.h(strF2, str3, str5, str6, str4, strP, zD);
    }

    @NotNull
    public final Bundle A1(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "317639164")) {
            return (Bundle) iSurgeon.surgeon$dispatch("317639164", new Object[]{this, str, str2});
        }
        JSONObject jSONObject = (JSONObject) this.F.d();
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("packageDTO") : null;
        SkuStateManager skuStateManager = this.d;
        c60.c cVar = (c60.c) skuStateManager.v().d();
        Integer num = (Integer) skuStateManager.s().d();
        if (num == null) {
            num = 1;
        }
        int iIntValue = num.intValue();
        int iH = cVar != null ? cVar.h() : 0;
        Integer num2 = (Integer) skuStateManager.q().d();
        if (num2 == null) {
            num2 = -1;
        }
        int iIntValue2 = num2.intValue();
        String strF2 = F2();
        Serializable productShippingInfoVO = new ProductShippingInfoVO();
        ((ProductShippingInfoVO) productShippingInfoVO).productId = strF2;
        ((ProductShippingInfoVO) productShippingInfoVO).processingTime = jSONObject2 != null ? jSONObject2.getString("processingTime") : null;
        ((ProductShippingInfoVO) productShippingInfoVO).buyingUnit = jSONObject2 != null ? kotlin.jvm.internal.i.a(jSONObject2.getBoolean("sellByLot"), Boolean.TRUE) : false ? "lot" : InitSecurityBridge.BLANK_STRING;
        ProductDetail.PackageInfo packageInfo = new ProductDetail.PackageInfo();
        Integer integer = jSONObject2 != null ? jSONObject2.getInteger("height") : null;
        packageInfo.height = integer == null ? 0 : integer.intValue();
        Integer integer2 = jSONObject2 != null ? jSONObject2.getInteger("length") : null;
        packageInfo.length = integer2 == null ? 0 : integer2.intValue();
        Integer integer3 = jSONObject2 != null ? jSONObject2.getInteger("width") : null;
        packageInfo.width = integer3 == null ? 0 : integer3.intValue();
        Float f = jSONObject2 != null ? jSONObject2.getFloat("weight") : null;
        packageInfo.weight = f == null ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : f.floatValue();
        ((ProductShippingInfoVO) productShippingInfoVO).packageInfo = packageInfo;
        AEApp aEApp = com.aidc.immortal.a.a;
        SharedPreferences sharedPreferences = aEApp != null ? aEApp.getSharedPreferences("detail_working_day", 0) : null;
        int i = sharedPreferences != null ? sharedPreferences.getInt("workingDayViewCount", 0) : 0;
        Bundle bundle = new Bundle();
        bundle.putString("carrierId", str2);
        bundle.putInt("quantity", iIntValue);
        bundle.putInt("maxLimit", iH);
        bundle.putInt("quantityMax", iIntValue2);
        bundle.putInt("fromPageId", 1);
        bundle.putString(LoginRefererHolder.EXT_PARAM, str);
        bundle.putBoolean("isAEPlus", true);
        bundle.putBoolean("usingNewDXShipping", true);
        bundle.putSerializable("extra_shipping_info", productShippingInfoVO);
        bundle.putBoolean("useNewRenderApi", false);
        bundle.putInt("workingDayViewCount", i);
        return bundle;
    }

    public final long A2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1694211860") ? ((Long) iSurgeon.surgeon$dispatch("1694211860", new Object[]{this})).longValue() : this.B;
    }

    public final void A3(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-121636557")) {
            iSurgeon.surgeon$dispatch("-121636557", new Object[]{this, Integer.valueOf(i)});
        } else {
            if (i < 0) {
                return;
            }
            this.H.m(new a60.d(i, System.nanoTime(), false));
        }
    }

    public final void A4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "239620464")) {
            iSurgeon.surgeon$dispatch("239620464", new Object[]{this});
        } else {
            this.a1.m(Long.valueOf(System.nanoTime()));
        }
    }

    @NotNull
    public final Bundle B1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "4878333") ? (Bundle) iSurgeon.surgeon$dispatch("4878333", new Object[]{this, str}) : A1(str, null);
    }

    @Nullable
    public final String B2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1427999127") ? (String) iSurgeon.surgeon$dispatch("-1427999127", new Object[]{this}) : this.A;
    }

    public final void B3(@Nullable JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2115470337")) {
            iSurgeon.surgeon$dispatch("-2115470337", new Object[]{this, str, jSONObject});
            return;
        }
        c70.b bVar = this.h;
        if (bVar != null) {
            y50.i iVar = this.u1;
            bVar.d(jSONObject, iVar != null ? iVar.e0() : null);
        }
    }

    public final void B4(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "759170533")) {
            iSurgeon.surgeon$dispatch("759170533", new Object[]{this, "marketingInfo.availableDiscount", jSONObject});
            return;
        }
        JSONObject jSONObject2 = (JSONObject) this.F.d();
        if (jSONObject2 == null) {
            return;
        }
        List listM = w.M("marketingInfo.availableDiscount", new String[]{"."}, 0, 6);
        int size = listM.size() - 1;
        for (int i = 0; i < size; i++) {
            jSONObject2 = jSONObject2.getJSONObject((String) listM.get(i));
            if (jSONObject2 == null) {
                return;
            }
        }
        jSONObject2.put(y.P(listM), jSONObject);
        A4();
    }

    public final boolean C1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "685643847")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("685643847", new Object[]{this})).booleanValue();
        }
        SkuStateManager skuStateManager = this.d;
        c60.c cVar = (c60.c) skuStateManager.v().d();
        if (cVar == null) {
            return false;
        }
        Integer num = (Integer) skuStateManager.s().d();
        if (num == null) {
            num = 1;
        }
        return num.intValue() <= cVar.h();
    }

    @NotNull
    public final LiveData<Integer> C2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1423241280") ? (LiveData) iSurgeon.surgeon$dispatch("-1423241280", new Object[]{this}) : this.d.q();
    }

    public final void C3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "410221119")) {
            iSurgeon.surgeon$dispatch("410221119", new Object[]{this});
            return;
        }
        c70.b bVar = this.h;
        if (bVar != null) {
            bVar.f();
        }
    }

    public final void C4(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1926745493")) {
            iSurgeon.surgeon$dispatch("1926745493", new Object[]{this, str});
        } else {
            this.o1 = str;
        }
    }

    public final void D1(@NotNull String str, @NotNull AISkuLinkParamsStub aISkuLinkParamsStub) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150644654")) {
            iSurgeon.surgeon$dispatch("150644654", new Object[]{this, str, aISkuLinkParamsStub});
            return;
        }
        if (w.E(str)) {
            return;
        }
        this.T = aISkuLinkParamsStub;
        W3();
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("productId", str), new Pair("spm-cnt", "a1z65.detail.0.0"), new Pair("spm-url", this.N), new Pair("spm-pre", this.M), new Pair("page", "Page_Detail")});
        this.S = linkedHashMapK;
        LinkedHashMap linkedHashMap = this.O;
        if (linkedHashMap != null) {
            linkedHashMapK.putAll(linkedHashMap);
        }
        y50.i iVar = this.u1;
        if (iVar == null) {
            iVar = new y50.i((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -1, 33554431);
        }
        String sourceType = aISkuLinkParamsStub.getSourceType();
        if (sourceType == null) {
            sourceType = iVar.W();
        }
        String pdp_ext_f = aISkuLinkParamsStub.getPdp_ext_f();
        if (pdp_ext_f == null) {
            pdp_ext_f = iVar.C();
        }
        String str2 = pdp_ext_f;
        Map<String, String> levelOneExtF = aISkuLinkParamsStub.getLevelOneExtF();
        if (levelOneExtF.isEmpty()) {
            levelOneExtF = null;
        }
        y50.i iVarA = y50.i.a(iVar, str, sourceType, null, null, null, str2, null, levelOneExtF, -8388619, 16777215);
        this.u1 = iVarA;
        R3(iVarA);
    }

    @NotNull
    public final e0<l> D2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1930552755") ? (e0) iSurgeon.surgeon$dispatch("-1930552755", new Object[]{this}) : this.S0;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    public final void D3(@Nullable String str) {
        y50.e eVarD;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1279174971")) {
            iSurgeon.surgeon$dispatch("1279174971", new Object[]{this, str});
            return;
        }
        this.I = str;
        SkuStateManager skuStateManager = this.d;
        String strN = skuStateManager.n();
        if (strN == null || (eVarD = this.a.d()) == null) {
            return;
        }
        String strL = eVarD.l();
        AdjustTriggerType adjustTriggerType = AdjustTriggerType.SwitchShippingMethod;
        JSONObject jSONObject2 = (JSONObject) this.F.d();
        String strF = skuStateManager.f((jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("localSyncInfo")) == null) ? null : jSONObject.getJSONArray("skuPathList"));
        if (strF == null) {
            strF = strN;
        } else {
            if (strF.length() <= 0) {
                strF = null;
            }
            if (strF == null) {
                strF = strN;
            }
        }
        y50.i iVar = this.u1;
        String strM = iVar != null ? iVar.m() : null;
        y50.i iVar2 = this.u1;
        String strF0 = iVar2 != null ? iVar2.f0() : null;
        y50.i iVar3 = this.u1;
        String strB0 = iVar3 != null ? iVar3.b0() : null;
        Integer num = (Integer) skuStateManager.s().d();
        if (num == null) {
            num = 1;
        }
        G1(this, new com.aliexpress.android.moduleaidetail.usecase.sku.b(strL, eVarD, adjustTriggerType, strN, strF, strM, strF0, strB0, null, str, num.intValue(), this.o1, this.q1, m3()), "onShippingMethodChanged", 12);
    }

    public final void E1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-34398799")) {
            iSurgeon.surgeon$dispatch("-34398799", new Object[]{this});
            return;
        }
        c70.b bVar = this.h;
        if (bVar != null) {
            bVar.b();
        }
    }

    public final boolean E2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-128269295") ? ((Boolean) iSurgeon.surgeon$dispatch("-128269295", new Object[]{this})).booleanValue() : this.X1;
    }

    public final void E3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-222662860")) {
            iSurgeon.surgeon$dispatch("-222662860", new Object[]{this});
            return;
        }
        this.i1 = true;
        f4(true);
        this.j1 = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2090943113")) {
            iSurgeon2.surgeon$dispatch("-2090943113", new Object[]{this});
        } else {
            this.e1.m(Long.valueOf(System.nanoTime()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0197  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:116:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01da  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:134:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:137:0x0204  */
    /* JADX WARN: Code duplicated, block: B:140:0x020f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0213  */
    /* JADX WARN: Code duplicated, block: B:143:0x021d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0221  */
    /* JADX WARN: Code duplicated, block: B:146:0x022b  */
    /* JADX WARN: Code duplicated, block: B:148:0x022f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0239  */
    /* JADX WARN: Code duplicated, block: B:152:0x0241  */
    /* JADX WARN: Code duplicated, block: B:155:0x0251  */
    /* JADX WARN: Code duplicated, block: B:158:0x0262  */
    /* JADX WARN: Code duplicated, block: B:159:0x026b  */
    /* JADX WARN: Code duplicated, block: B:162:0x027b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0289 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x0295  */
    /* JADX WARN: Code duplicated, block: B:173:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:180:0x02d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:190:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:191:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:194:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:203:0x028b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x02bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x02d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:66:0x010a A[Catch: all -> 0x010f, TryCatch #4 {all -> 0x010f, blocks: (B:64:0x00fa, B:66:0x010a, B:70:0x0113, B:72:0x011b, B:74:0x0121, B:76:0x0129, B:78:0x012f, B:81:0x0137, B:83:0x013d, B:86:0x0145, B:88:0x014e, B:90:0x0154, B:92:0x0169, B:94:0x016f, B:99:0x0179, B:100:0x017f), top: B:211:0x00fa }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0112  */
    /* JADX WARN: Code duplicated, block: B:72:0x011b A[Catch: all -> 0x010f, TryCatch #4 {all -> 0x010f, blocks: (B:64:0x00fa, B:66:0x010a, B:70:0x0113, B:72:0x011b, B:74:0x0121, B:76:0x0129, B:78:0x012f, B:81:0x0137, B:83:0x013d, B:86:0x0145, B:88:0x014e, B:90:0x0154, B:92:0x0169, B:94:0x016f, B:99:0x0179, B:100:0x017f), top: B:211:0x00fa }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0120  */
    /* JADX WARN: Code duplicated, block: B:76:0x0129 A[Catch: all -> 0x010f, TryCatch #4 {all -> 0x010f, blocks: (B:64:0x00fa, B:66:0x010a, B:70:0x0113, B:72:0x011b, B:74:0x0121, B:76:0x0129, B:78:0x012f, B:81:0x0137, B:83:0x013d, B:86:0x0145, B:88:0x014e, B:90:0x0154, B:92:0x0169, B:94:0x016f, B:99:0x0179, B:100:0x017f), top: B:211:0x00fa }] */
    /* JADX WARN: Code duplicated, block: B:77:0x012e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0137 A[Catch: all -> 0x010f, TRY_ENTER, TryCatch #4 {all -> 0x010f, blocks: (B:64:0x00fa, B:66:0x010a, B:70:0x0113, B:72:0x011b, B:74:0x0121, B:76:0x0129, B:78:0x012f, B:81:0x0137, B:83:0x013d, B:86:0x0145, B:88:0x014e, B:90:0x0154, B:92:0x0169, B:94:0x016f, B:99:0x0179, B:100:0x017f), top: B:211:0x00fa }] */
    /* JADX WARN: Code duplicated, block: B:82:0x013c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0145 A[Catch: all -> 0x010f, TRY_ENTER, TryCatch #4 {all -> 0x010f, blocks: (B:64:0x00fa, B:66:0x010a, B:70:0x0113, B:72:0x011b, B:74:0x0121, B:76:0x0129, B:78:0x012f, B:81:0x0137, B:83:0x013d, B:86:0x0145, B:88:0x014e, B:90:0x0154, B:92:0x0169, B:94:0x016f, B:99:0x0179, B:100:0x017f), top: B:211:0x00fa }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0153  */
    /* JADX WARN: Code duplicated, block: B:92:0x0169 A[Catch: all -> 0x010f, TryCatch #4 {all -> 0x010f, blocks: (B:64:0x00fa, B:66:0x010a, B:70:0x0113, B:72:0x011b, B:74:0x0121, B:76:0x0129, B:78:0x012f, B:81:0x0137, B:83:0x013d, B:86:0x0145, B:88:0x014e, B:90:0x0154, B:92:0x0169, B:94:0x016f, B:99:0x0179, B:100:0x017f), top: B:211:0x00fa }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0175  */
    /* JADX WARN: Code duplicated, block: B:97:0x0176  */
    /* JADX WARN: Code duplicated, block: B:99:0x0179 A[Catch: all -> 0x010f, TryCatch #4 {all -> 0x010f, blocks: (B:64:0x00fa, B:66:0x010a, B:70:0x0113, B:72:0x011b, B:74:0x0121, B:76:0x0129, B:78:0x012f, B:81:0x0137, B:83:0x013d, B:86:0x0145, B:88:0x014e, B:90:0x0154, B:92:0x0169, B:94:0x016f, B:99:0x0179, B:100:0x017f), top: B:211:0x00fa }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$executeAddCart$1, kv1.a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void F1(z50.a aVar, Integer num, final FragmentActivity fragmentActivity) {
        int i;
        int iIntValue;
        JSONObject jSONObject;
        y50.i iVar;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        c60.c cVar;
        String string;
        Object obj;
        SelectedShippingInfo selectedShippingInfo;
        String selectedShippingCode;
        String string2;
        z zVar;
        String strG;
        SelectedShippingInfo selectedShippingInfo2;
        String str;
        String strW;
        String strI;
        boolean z;
        String string3;
        String string4;
        String string5;
        boolean z2;
        JSONObject jSONObject5;
        final ?? r4;
        ISurgeon iSurgeon;
        String string6;
        Object obj2;
        Boolean bool;
        String string7;
        Object obj3;
        Object obj4;
        String str2;
        String string8;
        String selectedShippingCode2;
        LinkedHashMap linkedHashMap;
        String strF;
        String strW2;
        String strI2;
        String string9;
        String string10;
        String strD0;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        String strF2;
        Long lI;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "978769924")) {
            iSurgeon2.surgeon$dispatch("978769924", new Object[]{this, aVar, num, fragmentActivity});
            return;
        }
        String strF3 = F2();
        if (strF3 != null && C1()) {
            SkuStateManager skuStateManager = this.d;
            c60.c cVar2 = (c60.c) skuStateManager.v().d();
            long jLongValue = (cVar2 == null || (strF2 = cVar2.f()) == null || (lI = s.i(strF2)) == null) ? 0L : lI.longValue();
            String strD = cVar2 != null ? cVar2.d() : null;
            int iH = cVar2 != null ? cVar2.h() : 0;
            boolean zC = cVar2 != null ? cVar2.c() : true;
            try {
                if (num == null) {
                    Integer num2 = (Integer) skuStateManager.s().d();
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        i = 1;
                    }
                    Integer num3 = (Integer) skuStateManager.q().d();
                    jSONObject = (JSONObject) this.F.d();
                    iVar = this.u1;
                    if (jSONObject != null) {
                        jSONObject2 = jSONObject.getJSONObject("bottomBarExtraInfo");
                    } else {
                        jSONObject2 = null;
                    }
                    if (jSONObject != null) {
                        jSONObject3 = jSONObject.getJSONObject("i18n");
                    } else {
                        jSONObject3 = null;
                    }
                    if (jSONObject != null) {
                        jSONObject4 = jSONObject.getJSONObject("pdpCartParams");
                    } else {
                        jSONObject4 = null;
                    }
                    if (jSONObject == null && (jSONObject7 = jSONObject.getJSONObject("pdpCartSkuParams")) != null) {
                        cVar = cVar2;
                        JSONObject jSONObject8 = jSONObject7.getJSONObject(String.valueOf(jLongValue));
                        string = jSONObject8 != null ? jSONObject8.getString("customizeInfoId") : null;
                        if (string != null && string.length() != 0 && jSONObject4 != null) {
                            jSONObject4.put("customizeInfoId", string);
                        }
                        linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("productid", strF3);
                        if (cVar != null) {
                            strF = cVar.f();
                        } else {
                            strF = null;
                        }
                        linkedHashMap.put("skuid", strF);
                        if (iVar != null) {
                            strW2 = iVar.W();
                        } else {
                            strW2 = null;
                        }
                        linkedHashMap.put("sourceType", strW2);
                        if (iVar != null) {
                            strI2 = iVar.i();
                        } else {
                            strI2 = null;
                        }
                        linkedHashMap.put("sourceChannel", strI2);
                        if (jSONObject != null) {
                            string9 = jSONObject.getString("buriedData");
                        } else {
                            string9 = null;
                        }
                        linkedHashMap.put("buriedData", string9);
                        if (jSONObject != null || (jSONObject6 = jSONObject.getJSONObject("itemInfo")) == null) {
                            string10 = null;
                        } else {
                            string10 = jSONObject6.getString("topCategoryId");
                        }
                        linkedHashMap.put("topCategoryId", string10);
                        linkedHashMap.put("spm-pre", this.M);
                        linkedHashMap.put("spm-url", this.N);
                        if (iVar != null && (strD0 = iVar.d0()) != null) {
                            if (strD0.length() <= 0) {
                                strD0 = null;
                            }
                            if (strD0 != null) {
                                linkedHashMap.put("trackParams", strD0);
                            }
                        }
                        obj = Result.constructor-impl(new org.json.JSONObject(linkedHashMap));
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        org.json.JSONObject jSONObject9 = (org.json.JSONObject) obj;
                        selectedShippingInfo = this.J;
                        if (selectedShippingInfo != null || (selectedShippingCode = selectedShippingInfo.getSelectedShippingCode()) == null) {
                            selectedShippingCode = InitSecurityBridge.BLANK_STRING;
                        }
                        if (jSONObject != null) {
                            string2 = jSONObject.getString("customScene");
                        } else {
                            string2 = null;
                        }
                        zVar = z.a;
                        String strQ = zVar.Q(jSONObject);
                        if (iVar != null || (strG = iVar.g()) == null) {
                            strG = InitSecurityBridge.BLANK_STRING;
                        }
                        String str3 = selectedShippingCode;
                        selectedShippingInfo2 = this.J;
                        if (selectedShippingInfo2 != null || (selectedShippingCode2 = selectedShippingInfo2.getSelectedShippingCode()) == null) {
                            str = InitSecurityBridge.BLANK_STRING;
                        } else {
                            str = selectedShippingCode2;
                        }
                        String str4 = (String) skuStateManager.p().d();
                        if (iVar != null) {
                            strW = iVar.W();
                        } else {
                            strW = null;
                        }
                        if (iVar != null) {
                            strI = iVar.i();
                        } else {
                            strI = null;
                        }
                        if (zVar.e1() || com.aliexpress.android.moduleaidetail.ui.bottombar.p.a.b(jSONObject)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (jSONObject3 != null) {
                            string3 = jSONObject3.getString("sku_out_of_stock");
                        } else {
                            string3 = null;
                        }
                        if (jSONObject3 != null) {
                            string4 = jSONObject3.getString("detail_sku_stock_hint");
                        } else {
                            string4 = null;
                        }
                        if (jSONObject3 != null) {
                            string5 = jSONObject3.getString("sku_limit_per_id_toast");
                        } else {
                            string5 = null;
                        }
                        String str5 = this.M;
                        String str6 = this.N;
                        if (jSONObject4 != null || (string8 = jSONObject4.getString("addCartMutely")) == null) {
                            z2 = false;
                        } else {
                            z2 = Boolean.parseBoolean(string8);
                        }
                        final com.aliexpress.android.moduleaidetail.viewmodel.bottombar.a aVar2 = new com.aliexpress.android.moduleaidetail.viewmodel.bottombar.a(strF3, jLongValue, strD, i, str3, string2, strQ, strG, str, jSONObject4, str4, strW, strI, z, str5, str6, z2, jSONObject9, iH, zC, num3, string3, string4, string5);
                        if (jSONObject2 != null) {
                            jSONObject5 = jSONObject2.getJSONObject("assignCouponInfo");
                        } else {
                            jSONObject5 = null;
                        }
                        r4 = new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$executeAddCart$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m772invoke();
                                return l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m772invoke() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-349882912")) {
                                    iSurgeon3.surgeon$dispatch("-349882912", new Object[]{this});
                                } else {
                                    this.this$0.K1().b(aVar2, fragmentActivity);
                                }
                            }
                        };
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "2061508528")) {
                            iSurgeon.surgeon$dispatch("2061508528", new Object[]{this, jSONObject5, r4});
                            return;
                        }
                        if (jSONObject5 != null) {
                            try {
                                string6 = jSONObject5.getString("needAssignCoupon");
                            } catch (Throwable th) {
                                obj2 = Result.constructor-impl(kotlin.g.a(th));
                            }
                        } else {
                            string6 = null;
                        }
                        obj2 = Result.constructor-impl(Boolean.valueOf(kotlin.jvm.internal.i.a(string6, "true")));
                        bool = Boolean.FALSE;
                        if (Result.isFailure-impl(obj2)) {
                            obj2 = bool;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            try {
                                Result.constructor-impl(r4.invoke());
                                return;
                            } catch (Throwable th2) {
                                Result.constructor-impl(kotlin.g.a(th2));
                                return;
                            }
                        }
                        if (jSONObject5 != null) {
                            try {
                                string7 = jSONObject5.getString("bizExtension");
                            } catch (Throwable th3) {
                                obj3 = Result.constructor-impl(kotlin.g.a(th3));
                            }
                        } else {
                            string7 = null;
                        }
                        obj3 = Result.constructor-impl(string7);
                        if (Result.isFailure-impl(obj3)) {
                            obj4 = null;
                        } else {
                            obj4 = obj3;
                        }
                        str2 = (String) obj4;
                        if (str2 == null && !w.E(str2)) {
                            this.R0.m(Boolean.TRUE);
                            final LiveData<com.alibaba.arch.i<JSONObject>> liveDataA = this.l.a(str2);
                            this.a2.n(liveDataA, new f0() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.a
                                public final void onChanged(Object obj5) {
                                    AIProductDetailViewModel.U0(this.a, liveDataA, r4, (com.alibaba.arch.i) obj5);
                                }
                            });
                            return;
                        } else {
                            try {
                                Result.constructor-impl(r4.invoke());
                            } catch (Throwable th4) {
                                Result.constructor-impl(kotlin.g.a(th4));
                                return;
                            }
                        }
                    }
                    cVar = cVar2;
                    if (string != null) {
                        jSONObject4.put("customizeInfoId", string);
                    }
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("productid", strF3);
                    if (cVar != null) {
                        strF = cVar.f();
                    } else {
                        strF = null;
                    }
                    linkedHashMap.put("skuid", strF);
                    if (iVar != null) {
                        strW2 = iVar.W();
                    } else {
                        strW2 = null;
                    }
                    linkedHashMap.put("sourceType", strW2);
                    if (iVar != null) {
                        strI2 = iVar.i();
                    } else {
                        strI2 = null;
                    }
                    linkedHashMap.put("sourceChannel", strI2);
                    if (jSONObject != null) {
                        string9 = jSONObject.getString("buriedData");
                    } else {
                        string9 = null;
                    }
                    linkedHashMap.put("buriedData", string9);
                    if (jSONObject != null) {
                        string10 = null;
                    } else {
                        string10 = null;
                    }
                    linkedHashMap.put("topCategoryId", string10);
                    linkedHashMap.put("spm-pre", this.M);
                    linkedHashMap.put("spm-url", this.N);
                    if (iVar != null) {
                        if (strD0.length() <= 0) {
                            strD0 = null;
                        }
                        if (strD0 != null) {
                            linkedHashMap.put("trackParams", strD0);
                        }
                    }
                    obj = Result.constructor-impl(new org.json.JSONObject(linkedHashMap));
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    org.json.JSONObject jSONObject10 = (org.json.JSONObject) obj;
                    selectedShippingInfo = this.J;
                    if (selectedShippingInfo != null) {
                        selectedShippingCode = InitSecurityBridge.BLANK_STRING;
                    } else {
                        selectedShippingCode = InitSecurityBridge.BLANK_STRING;
                    }
                    if (jSONObject != null) {
                        string2 = jSONObject.getString("customScene");
                    } else {
                        string2 = null;
                    }
                    zVar = z.a;
                    String strQ2 = zVar.Q(jSONObject);
                    if (iVar != null) {
                        strG = InitSecurityBridge.BLANK_STRING;
                    } else {
                        strG = InitSecurityBridge.BLANK_STRING;
                    }
                    String str7 = selectedShippingCode;
                    selectedShippingInfo2 = this.J;
                    if (selectedShippingInfo2 != null) {
                        str = InitSecurityBridge.BLANK_STRING;
                    } else {
                        str = InitSecurityBridge.BLANK_STRING;
                    }
                    String str8 = (String) skuStateManager.p().d();
                    if (iVar != null) {
                        strW = iVar.W();
                    } else {
                        strW = null;
                    }
                    if (iVar != null) {
                        strI = iVar.i();
                    } else {
                        strI = null;
                    }
                    if (zVar.e1()) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (jSONObject3 != null) {
                        string3 = jSONObject3.getString("sku_out_of_stock");
                    } else {
                        string3 = null;
                    }
                    if (jSONObject3 != null) {
                        string4 = jSONObject3.getString("detail_sku_stock_hint");
                    } else {
                        string4 = null;
                    }
                    if (jSONObject3 != null) {
                        string5 = jSONObject3.getString("sku_limit_per_id_toast");
                    } else {
                        string5 = null;
                    }
                    String str9 = this.M;
                    String str10 = this.N;
                    if (jSONObject4 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    final com.aliexpress.android.moduleaidetail.viewmodel.bottombar.a aVar3 = new com.aliexpress.android.moduleaidetail.viewmodel.bottombar.a(strF3, jLongValue, strD, i, str7, string2, strQ2, strG, str, jSONObject4, str8, strW, strI, z, str9, str10, z2, jSONObject10, iH, zC, num3, string3, string4, string5);
                    if (jSONObject2 != null) {
                        jSONObject5 = jSONObject2.getJSONObject("assignCouponInfo");
                    } else {
                        jSONObject5 = null;
                    }
                    r4 = new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$executeAddCart$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m772invoke();
                            return l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m772invoke() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-349882912")) {
                                iSurgeon3.surgeon$dispatch("-349882912", new Object[]{this});
                            } else {
                                this.this$0.K1().b(aVar3, fragmentActivity);
                            }
                        }
                    };
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "2061508528")) {
                        iSurgeon.surgeon$dispatch("2061508528", new Object[]{this, jSONObject5, r4});
                        return;
                    }
                    if (jSONObject5 != null) {
                        string6 = jSONObject5.getString("needAssignCoupon");
                    } else {
                        string6 = null;
                    }
                    obj2 = Result.constructor-impl(Boolean.valueOf(kotlin.jvm.internal.i.a(string6, "true")));
                    bool = Boolean.FALSE;
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = bool;
                    }
                    if (!((Boolean) obj2).booleanValue()) {
                        Result.constructor-impl(r4.invoke());
                        return;
                    }
                    if (jSONObject5 != null) {
                        string7 = jSONObject5.getString("bizExtension");
                    } else {
                        string7 = null;
                    }
                    obj3 = Result.constructor-impl(string7);
                    if (Result.isFailure-impl(obj3)) {
                        obj4 = null;
                    } else {
                        obj4 = obj3;
                    }
                    str2 = (String) obj4;
                    if (str2 == null) {
                    }
                    Result.constructor-impl(r4.invoke());
                }
                iIntValue = num.intValue();
                linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("productid", strF3);
                if (cVar != null) {
                    strF = cVar.f();
                } else {
                    strF = null;
                }
                linkedHashMap.put("skuid", strF);
                if (iVar != null) {
                    strW2 = iVar.W();
                } else {
                    strW2 = null;
                }
                linkedHashMap.put("sourceType", strW2);
                if (iVar != null) {
                    strI2 = iVar.i();
                } else {
                    strI2 = null;
                }
                linkedHashMap.put("sourceChannel", strI2);
                if (jSONObject != null) {
                    string9 = jSONObject.getString("buriedData");
                } else {
                    string9 = null;
                }
                linkedHashMap.put("buriedData", string9);
                if (jSONObject != null) {
                    string10 = null;
                } else {
                    string10 = null;
                }
                linkedHashMap.put("topCategoryId", string10);
                linkedHashMap.put("spm-pre", this.M);
                linkedHashMap.put("spm-url", this.N);
                if (iVar != null) {
                    if (strD0.length() <= 0) {
                        strD0 = null;
                    }
                    if (strD0 != null) {
                        linkedHashMap.put("trackParams", strD0);
                    }
                }
                obj = Result.constructor-impl(new org.json.JSONObject(linkedHashMap));
            } catch (Throwable th5) {
                obj = Result.constructor-impl(kotlin.g.a(th5));
            }
            i = iIntValue;
            Integer num4 = (Integer) skuStateManager.q().d();
            jSONObject = (JSONObject) this.F.d();
            iVar = this.u1;
            if (jSONObject != null) {
                jSONObject2 = jSONObject.getJSONObject("bottomBarExtraInfo");
            } else {
                jSONObject2 = null;
            }
            if (jSONObject != null) {
                jSONObject3 = jSONObject.getJSONObject("i18n");
            } else {
                jSONObject3 = null;
            }
            if (jSONObject != null) {
                jSONObject4 = jSONObject.getJSONObject("pdpCartParams");
            } else {
                jSONObject4 = null;
            }
            if (jSONObject == null) {
                cVar = cVar2;
            } else {
                cVar = cVar2;
            }
            if (string != null) {
                jSONObject4.put("customizeInfoId", string);
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            org.json.JSONObject jSONObject11 = (org.json.JSONObject) obj;
            selectedShippingInfo = this.J;
            if (selectedShippingInfo != null) {
                selectedShippingCode = InitSecurityBridge.BLANK_STRING;
            } else {
                selectedShippingCode = InitSecurityBridge.BLANK_STRING;
            }
            if (jSONObject != null) {
                string2 = jSONObject.getString("customScene");
            } else {
                string2 = null;
            }
            zVar = z.a;
            String strQ3 = zVar.Q(jSONObject);
            if (iVar != null) {
                strG = InitSecurityBridge.BLANK_STRING;
            } else {
                strG = InitSecurityBridge.BLANK_STRING;
            }
            String str11 = selectedShippingCode;
            selectedShippingInfo2 = this.J;
            if (selectedShippingInfo2 != null) {
                str = InitSecurityBridge.BLANK_STRING;
            } else {
                str = InitSecurityBridge.BLANK_STRING;
            }
            String str12 = (String) skuStateManager.p().d();
            if (iVar != null) {
                strW = iVar.W();
            } else {
                strW = null;
            }
            if (iVar != null) {
                strI = iVar.i();
            } else {
                strI = null;
            }
            if (zVar.e1()) {
                z = false;
            } else {
                z = false;
            }
            if (jSONObject3 != null) {
                string3 = jSONObject3.getString("sku_out_of_stock");
            } else {
                string3 = null;
            }
            if (jSONObject3 != null) {
                string4 = jSONObject3.getString("detail_sku_stock_hint");
            } else {
                string4 = null;
            }
            if (jSONObject3 != null) {
                string5 = jSONObject3.getString("sku_limit_per_id_toast");
            } else {
                string5 = null;
            }
            String str13 = this.M;
            String str14 = this.N;
            if (jSONObject4 != null) {
                z2 = false;
            } else {
                z2 = false;
            }
            final com.aliexpress.android.moduleaidetail.viewmodel.bottombar.a aVar4 = new com.aliexpress.android.moduleaidetail.viewmodel.bottombar.a(strF3, jLongValue, strD, i, str11, string2, strQ3, strG, str, jSONObject4, str12, strW, strI, z, str13, str14, z2, jSONObject11, iH, zC, num4, string3, string4, string5);
            if (jSONObject2 != null) {
                jSONObject5 = jSONObject2.getJSONObject("assignCouponInfo");
            } else {
                jSONObject5 = null;
            }
            r4 = new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$executeAddCart$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m772invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m772invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-349882912")) {
                        iSurgeon3.surgeon$dispatch("-349882912", new Object[]{this});
                    } else {
                        this.this$0.K1().b(aVar4, fragmentActivity);
                    }
                }
            };
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2061508528")) {
                iSurgeon.surgeon$dispatch("2061508528", new Object[]{this, jSONObject5, r4});
                return;
            }
            if (jSONObject5 != null) {
                string6 = jSONObject5.getString("needAssignCoupon");
            } else {
                string6 = null;
            }
            obj2 = Result.constructor-impl(Boolean.valueOf(kotlin.jvm.internal.i.a(string6, "true")));
            bool = Boolean.FALSE;
            if (Result.isFailure-impl(obj2)) {
                obj2 = bool;
            }
            if (!((Boolean) obj2).booleanValue()) {
                Result.constructor-impl(r4.invoke());
                return;
            }
            if (jSONObject5 != null) {
                string7 = jSONObject5.getString("bizExtension");
            } else {
                string7 = null;
            }
            obj3 = Result.constructor-impl(string7);
            if (Result.isFailure-impl(obj3)) {
                obj4 = null;
            } else {
                obj4 = obj3;
            }
            str2 = (String) obj4;
            if (str2 == null) {
            }
            Result.constructor-impl(r4.invoke());
        }
    }

    @Nullable
    public final String F2() {
        String strJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1143345377")) {
            return (String) iSurgeon.surgeon$dispatch("1143345377", new Object[]{this});
        }
        y50.i iVar = this.u1;
        if (iVar == null || (strJ = iVar.J()) == null || strJ.length() <= 0) {
            return null;
        }
        return strJ;
    }

    public final void F3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "42408029")) {
            iSurgeon.surgeon$dispatch("42408029", new Object[]{this});
        } else {
            z4();
        }
    }

    @NotNull
    public final LiveData<Integer> G2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "545456048") ? (LiveData) iSurgeon.surgeon$dispatch("545456048", new Object[]{this}) : this.d.s();
    }

    public final void G3(@Nullable String str, @Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49678498")) {
            iSurgeon.surgeon$dispatch("-49678498", new Object[]{this, str, bool});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        this.d.i(str);
        f4(false);
        if (bool != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "36143997")) {
                iSurgeon2.surgeon$dispatch("36143997", new Object[]{this, bool});
            } else {
                this.B1.m(bool);
            }
        }
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<AddToShopcartResult>> H1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1568266309") ? (LiveData) iSurgeon.surgeon$dispatch("-1568266309", new Object[]{this}) : this.k.g();
    }

    @Nullable
    public final c70.b H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1258979681") ? (c70.b) iSurgeon.surgeon$dispatch("-1258979681", new Object[]{this}) : this.h;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    public final void H3(@NotNull String str, @NotNull String str2, @NotNull AdjustTriggerType adjustTriggerType) {
        c60.e eVar;
        c60.f fVar;
        y50.e eVarD;
        JSONObject jSONObject;
        List<c60.f> listF;
        Object next;
        Object next2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1703934711")) {
            iSurgeon.surgeon$dispatch("1703934711", new Object[]{this, str, str2, adjustTriggerType});
            return;
        }
        kotlin.jvm.internal.i.f(adjustTriggerType, "triggerType");
        SkuStateManager skuStateManager = this.d;
        List list = (List) skuStateManager.C().d();
        if (list != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!kotlin.jvm.internal.i.a(((c60.e) next2).j(), str));
            eVar = (c60.e) next2;
        } else {
            eVar = null;
        }
        if (eVar == null || (listF = eVar.f()) == null) {
            fVar = null;
        } else {
            Iterator<T> it2 = listF.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!kotlin.jvm.internal.i.a(((c60.f) next).k(), str2));
            fVar = (c60.f) next;
        }
        boolean zD = eVar != null ? eVar.d() : false;
        boolean z = this.j1;
        this.j1 = false;
        if (fVar == null || !fVar.o() || !zD || fVar.d() || z) {
            skuStateManager.W(str, str2, zD, z);
            z4();
            String strN = skuStateManager.n();
            if (strN == null || (eVarD = this.a.d()) == null) {
                return;
            }
            String strL = eVarD.l();
            JSONObject jSONObject2 = (JSONObject) this.F.d();
            String strF = skuStateManager.f((jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("localSyncInfo")) == null) ? null : jSONObject.getJSONArray("skuPathList"));
            if (strF == null) {
                strF = strN;
            } else {
                if (strF.length() <= 0) {
                    strF = null;
                }
                if (strF == null) {
                    strF = strN;
                }
            }
            y50.i iVar = this.u1;
            String strM = iVar != null ? iVar.m() : null;
            y50.i iVar2 = this.u1;
            String strF0 = iVar2 != null ? iVar2.f0() : null;
            y50.i iVar3 = this.u1;
            String strB0 = iVar3 != null ? iVar3.b0() : null;
            String str3 = strF;
            String str4 = strF0;
            String str5 = this.I;
            Integer num = (Integer) skuStateManager.s().d();
            if (num == null) {
                num = 1;
            }
            G1(this, new com.aliexpress.android.moduleaidetail.usecase.sku.b(strL, eVarD, adjustTriggerType, strN, str3, strM, str4, strB0, null, str5, num.intValue(), this.o1, this.q1, m3()), "onSkuPropertyToggled", 4);
        }
    }

    @NotNull
    public final LiveData<String> I1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1413147586") ? (LiveData) iSurgeon.surgeon$dispatch("-1413147586", new Object[]{this}) : this.k.h();
    }

    @NotNull
    public final LiveData<Long> I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "863815988") ? (LiveData) iSurgeon.surgeon$dispatch("863815988", new Object[]{this}) : this.b1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a7  */
    public final void I3(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        String strF0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-365445974")) {
            iSurgeon.surgeon$dispatch("-365445974", new Object[]{this, str, str2, str3});
            return;
        }
        e60.a.d.c();
        y50.i iVar = this.u1;
        y50.i iVar2 = iVar == null ? new y50.i((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -1, 33554431) : iVar;
        if (str2 == null) {
            strF0 = iVar2.f0();
        } else {
            strF0 = str2.length() > 0 ? str2 : null;
            if (strF0 == null) {
                strF0 = iVar2.f0();
            }
        }
        this.u1 = y50.i.a(iVar2, null, null, str, strF0, str3 == null ? iVar2.b0() : str3, null, null, null, -114689, 33554431);
        LinkedHashMap linkedHashMap = this.v1;
        linkedHashMap.remove("currentVehicleId");
        linkedHashMap.remove("treeKey");
        linkedHashMap.remove("tdIdentity");
        m1(this);
    }

    public final int J1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "679924257") ? ((Integer) iSurgeon.surgeon$dispatch("679924257", new Object[]{this})).intValue() : this.S1;
    }

    public final boolean J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1200623397") ? ((Boolean) iSurgeon.surgeon$dispatch("1200623397", new Object[]{this})).booleanValue() : this.p1;
    }

    public final void J3(@NotNull z50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-494930137")) {
            iSurgeon.surgeon$dispatch("-494930137", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "item");
        JSONObject jSONObjectL = aVar.l("remindMeInfo");
        this.L1.m(Boolean.valueOf(!kotlin.jvm.internal.i.a(jSONObjectL != null ? jSONObjectL.getString("remindMe") : null, "true")));
        this.p1 = true;
    }

    @NotNull
    public final com.aliexpress.android.moduleaidetail.viewmodel.bottombar.c K1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1215559671") ? (com.aliexpress.android.moduleaidetail.viewmodel.bottombar.c) iSurgeon.surgeon$dispatch("-1215559671", new Object[]{this}) : this.k;
    }

    @NotNull
    public final LiveData<Boolean> K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-44778193") ? (LiveData) iSurgeon.surgeon$dispatch("-44778193", new Object[]{this}) : this.M1;
    }

    public final void K3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340286320")) {
            iSurgeon.surgeon$dispatch("-1340286320", new Object[]{this});
        }
    }

    @NotNull
    public final e0<JSONObject> L1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-376733521") ? (e0) iSurgeon.surgeon$dispatch("-376733521", new Object[]{this}) : this.Z0;
    }

    @NotNull
    public final e0<k> L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1759946165") ? (e0) iSurgeon.surgeon$dispatch("-1759946165", new Object[]{this}) : this.D;
    }

    public final void L3(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-27426679")) {
            iSurgeon.surgeon$dispatch("-27426679", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "productId");
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "preRequestAnotherTab", "true");
        if (config != null ? Boolean.parseBoolean(config) : true) {
            JSONObject jSONObject = (JSONObject) this.F.d();
            if ((jSONObject != null ? kotlin.jvm.internal.i.a(jSONObject.getBoolean("preLoadTab"), Boolean.TRUE) : false) && !this.c0 && this.Y == null && !this.C0) {
                this.c0 = true;
                y50.i iVar = this.u1;
                String strW = iVar != null ? iVar.W() : null;
                y50.i iVar2 = this.u1;
                this.a.b(o1(str, str2, strW, iVar2 != null ? iVar2.d() : null), this.o1, this.q1, new a());
            }
        }
    }

    public final boolean M1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543588471")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("543588471", new Object[]{this})).booleanValue();
        }
        boolean z = this.Y1;
        this.Y1 = false;
        return z;
    }

    public final int M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "362488344") ? ((Integer) iSurgeon.surgeon$dispatch("362488344", new Object[]{this})).intValue() : this.Q;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0168  */
    /* JADX WARN: Code duplicated, block: B:26:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:27:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:30:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x01c8  */
    public final void M3(@NotNull Intent intent, @NotNull String str) {
        String str2;
        String queryParameter;
        String str3;
        String strE3;
        String strE4;
        boolean z;
        String strE5;
        boolean z2;
        y50.i iVar;
        String str4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-213304718")) {
            iSurgeon.surgeon$dispatch("-213304718", new Object[]{this, str, intent});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-58864009")) {
            iVar = (y50.i) iSurgeon2.surgeon$dispatch("-58864009", new Object[]{this, str, intent});
            str4 = null;
        } else {
            Uri uri = Uri.parse(str);
            String strC = y50.f.a.c(str, z.a.J0());
            if (strC == null) {
                kotlin.jvm.internal.i.e(uri, "uri");
                strC = e3(uri, intent, "productId", InitSecurityBridge.BLANK_STRING);
            }
            kotlin.jvm.internal.i.e(uri, "uri");
            String strE6 = e3(uri, intent, "source", InitSecurityBridge.BLANK_STRING);
            String strE7 = e3(uri, intent, "sourceType", InitSecurityBridge.BLANK_STRING);
            String strE8 = e3(uri, intent, "spm", InitSecurityBridge.BLANK_STRING);
            String strE9 = e3(uri, intent, "channel", InitSecurityBridge.BLANK_STRING);
            String strE10 = e3(uri, intent, "promotionId", InitSecurityBridge.BLANK_STRING);
            String strE11 = e3(uri, intent, "compareFields", InitSecurityBridge.BLANK_STRING);
            String strE12 = e3(uri, intent, "extRequestParams", InitSecurityBridge.BLANK_STRING);
            String strE13 = e3(uri, intent, "preselectSkuId", InitSecurityBridge.BLANK_STRING);
            String strE14 = e3(uri, intent, "preselectLogisticsCompany", InitSecurityBridge.BLANK_STRING);
            String strE15 = e3(uri, intent, "preselectLogisticsGroup", InitSecurityBridge.BLANK_STRING);
            String strE16 = e3(uri, intent, "sourcePageFrom", null);
            String strE17 = e3(uri, intent, "channelLinkTag", null);
            String strE18 = e3(uri, intent, "currentVehicleId", null);
            String strE19 = e3(uri, intent, "AEGarageReqKey", null);
            String strE20 = e3(uri, intent, "aff_fsk", null);
            String strE21 = e3(uri, intent, "aff_fcid", null);
            String strE22 = e3(uri, intent, "af", null);
            String strE23 = e3(uri, intent, "aff_short_key", null);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-576463843")) {
                str2 = strE13;
                queryParameter = (String) iSurgeon3.surgeon$dispatch("-576463843", new Object[]{this, uri});
            } else {
                str2 = strE13;
                queryParameter = uri.getQueryParameter("pdp_npi");
                if (queryParameter == null) {
                    str3 = null;
                } else {
                    try {
                        queryParameter = URLDecoder.decode(queryParameter, "UTF-8");
                    } catch (Exception unused) {
                    }
                }
                String stringExtra = intent.getStringExtra("pdp_npi");
                String strE24 = e3(uri, intent, "pdp_ext_f", InitSecurityBridge.BLANK_STRING);
                String strE25 = e3(uri, intent, "targetPage", null);
                String str5 = str3;
                String strE26 = e3(uri, intent, "miniEntryPool", null);
                String strE27 = e3(uri, intent, "invitationCode", null);
                String strE28 = e3(uri, intent, "promotionType", InitSecurityBridge.BLANK_STRING);
                String strE29 = e3(uri, intent, "actId", InitSecurityBridge.BLANK_STRING);
                strE3 = e3(uri, intent, "requestId", InitSecurityBridge.BLANK_STRING);
                if (strE3 == null) {
                    strE3 = "N/A";
                }
                String str6 = strE3;
                String strE30 = e3(uri, intent, "quantity", null);
                String strE31 = e3(uri, intent, "selectedPropValueIds", null);
                String strE32 = e3(uri, intent, "eventId", null);
                String strE33 = e3(uri, intent, "fromPageHash", null);
                String strE34 = e3(uri, intent, "business", null);
                strE4 = e3(uri, intent, "hideQuantity", null);
                if (strE4 != null) {
                    z = Boolean.parseBoolean(strE4);
                } else {
                    z = false;
                }
                strE5 = e3(uri, intent, "hideShipping", null);
                if (strE5 != null) {
                    z2 = Boolean.parseBoolean(strE5);
                } else {
                    z2 = false;
                }
                String strE35 = e3(uri, intent, "disableAddWhenInvalid", null);
                str4 = null;
                iVar = new y50.i(str, strC, strE6, strE7, strE8, strE9, strE10, strE11, strE12, str2, strE14, strE15, strE16, strE17, strE18, strE19, strE20, strE21, strE22, strE23, str5, stringExtra, strE24, strE25, strE26, strE27, strE28, strE29, str6, strE30, strE31, strE33, strE34, strE32, z, z2, strE35 != null ? Boolean.parseBoolean(strE35) : false, e3(uri, intent, "pvid", null), e3(uri, intent, "scm-cnt", null), e3(uri, intent, "scm-url", null), e3(uri, intent, "focusType", null), e3(uri, intent, "pageFrom", null), e3(uri, intent, "md", null), e3(uri, intent, InitSecurityBridge.ARGS_TID, null), e3(uri, intent, "srcSns", null), e3(uri, intent, "_t", null), e3(uri, intent, "businessType", null), e3(uri, intent, "spreadType", null), e3(uri, intent, "customShareIcon", null), e3(uri, intent, "trackParams", null), e3(uri, intent, "pdp_cdi", null), e3(uri, intent, "combineBizType", null), e3(uri, intent, "_launchTID", null), e3(uri, intent, "src", null), (String) null, 65536, 25165824);
            }
            str3 = queryParameter;
            String stringExtra2 = intent.getStringExtra("pdp_npi");
            String strE210 = e3(uri, intent, "pdp_ext_f", InitSecurityBridge.BLANK_STRING);
            String strE211 = e3(uri, intent, "targetPage", null);
            String str7 = str3;
            String strE212 = e3(uri, intent, "miniEntryPool", null);
            String strE213 = e3(uri, intent, "invitationCode", null);
            String strE214 = e3(uri, intent, "promotionType", InitSecurityBridge.BLANK_STRING);
            String strE215 = e3(uri, intent, "actId", InitSecurityBridge.BLANK_STRING);
            strE3 = e3(uri, intent, "requestId", InitSecurityBridge.BLANK_STRING);
            if (strE3 == null) {
                strE3 = "N/A";
            }
            String str8 = strE3;
            String strE36 = e3(uri, intent, "quantity", null);
            String strE37 = e3(uri, intent, "selectedPropValueIds", null);
            String strE38 = e3(uri, intent, "eventId", null);
            String strE39 = e3(uri, intent, "fromPageHash", null);
            String strE310 = e3(uri, intent, "business", null);
            strE4 = e3(uri, intent, "hideQuantity", null);
            if (strE4 != null) {
                z = Boolean.parseBoolean(strE4);
            } else {
                z = false;
            }
            strE5 = e3(uri, intent, "hideShipping", null);
            if (strE5 != null) {
                z2 = Boolean.parseBoolean(strE5);
            } else {
                z2 = false;
            }
            String strE311 = e3(uri, intent, "disableAddWhenInvalid", null);
            if (strE311 != null) {
            }
            str4 = null;
            iVar = new y50.i(str, strC, strE6, strE7, strE8, strE9, strE10, strE11, strE12, str2, strE14, strE15, strE16, strE17, strE18, strE19, strE20, strE21, strE22, strE23, str7, stringExtra2, strE210, strE211, strE212, strE213, strE214, strE215, str8, strE36, strE37, strE39, strE310, strE38, z, z2, strE311 != null ? Boolean.parseBoolean(strE311) : false, e3(uri, intent, "pvid", null), e3(uri, intent, "scm-cnt", null), e3(uri, intent, "scm-url", null), e3(uri, intent, "focusType", null), e3(uri, intent, "pageFrom", null), e3(uri, intent, "md", null), e3(uri, intent, InitSecurityBridge.ARGS_TID, null), e3(uri, intent, "srcSns", null), e3(uri, intent, "_t", null), e3(uri, intent, "businessType", null), e3(uri, intent, "spreadType", null), e3(uri, intent, "customShareIcon", null), e3(uri, intent, "trackParams", null), e3(uri, intent, "pdp_cdi", null), e3(uri, intent, "combineBizType", null), e3(uri, intent, "_launchTID", null), e3(uri, intent, "src", null), (String) null, 65536, 25165824);
        }
        this.u1 = iVar;
        String strI = iVar.I();
        if (strI == null || strI.length() <= 0) {
            strI = str4;
        }
        SkuStateManager skuStateManager = this.d;
        skuStateManager.T(strI);
        String strT = iVar.T();
        if (strT == null || strT.length() <= 0) {
            strT = str4;
        }
        skuStateManager.U(strT);
        skuStateManager.G(iVar.N());
    }

    @Nullable
    public final y50.i N2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1120629779") ? (y50.i) iSurgeon.surgeon$dispatch("1120629779", new Object[]{this}) : this.u1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void N3(@NotNull String str, @Nullable String str2, @Nullable RenderDataType renderDataType) {
        char c;
        Object obj;
        char c2;
        RenderDataType renderDataType2;
        JSONObject jSONObject;
        String string;
        JSONObject jSONObject2;
        String string2;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039670765")) {
            iSurgeon.surgeon$dispatch("1039670765", new Object[]{this, str, str2, renderDataType});
            return;
        }
        kotlin.jvm.internal.i.f(str, "rawJson");
        y50.c cVar = y50.c.a;
        y50.h hVarC = cVar.c(str, str2);
        if (hVarC == null) {
            return;
        }
        y50.b bVarB = this.b.b(hVarC);
        if (bVarB instanceof y50.b.a) {
            return;
        }
        JSONArray jSONArrayB = cVar.b(hVarC.d(), this.y1);
        JSONObject jSONObjectA = cVar.a(hVarC.d(), this.y1);
        if (jSONObjectA != null && (jSONObject3 = jSONObjectA.getJSONObject("navigateInfo")) != null) {
            this.s1 = jSONObject3;
        }
        y50.a aVarA = this.c.a(hVarC.c());
        this.E.m(aVarA);
        JSONObject jSONObjectA2 = hVarC.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "828570540")) {
            iSurgeon2.surgeon$dispatch("828570540", new Object[]{this, jSONObjectA2, str});
        } else {
            String string3 = jSONObjectA2 != null ? jSONObjectA2.getString("currentTab") : null;
            if (string3 != null) {
                if (this.V.length() == 0) {
                    this.V = string3;
                    y50.i iVar = this.u1;
                    this.Z = iVar != null ? iVar.J() : null;
                }
                if (string3.equals(this.V)) {
                    this.X = str;
                } else {
                    this.Y = str;
                }
            }
        }
        boolean z = bVarB instanceof y50.b.C0233b;
        if (z) {
            this.F.m(hVarC.a());
            this.R0.m(Boolean.FALSE);
            JSONObject jSONObjectA3 = hVarC.a();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1376760591")) {
                c = 3;
                iSurgeon3.surgeon$dispatch("-1376760591", new Object[]{this, jSONObjectA3});
            } else {
                c = 3;
                LinkedHashMap linkedHashMap = this.S;
                if (linkedHashMap != null) {
                    this.S = null;
                    if (jSONObjectA3 != null) {
                        try {
                            string2 = jSONObjectA3.getString("buriedData");
                        } catch (Throwable th) {
                            Result.constructor-impl(kotlin.g.a(th));
                        }
                    } else {
                        string2 = null;
                    }
                    linkedHashMap.put("buriedData", string2);
                    ke.i.t("Page_Detail", "detail_superlink_exposure", linkedHashMap);
                    Result.constructor-impl(l.a);
                }
            }
        } else {
            c = 3;
        }
        boolean zS1 = z.a.s1(hVarC.a());
        SkuStateManager skuStateManager = this.d;
        skuStateManager.V(zS1);
        String strB = aVarA.b();
        skuStateManager.Q(kotlin.jvm.internal.i.a(strB, "true") || !kotlin.jvm.internal.i.a(strB, "false"));
        JSONObject jSONObjectA4 = hVarC.a();
        if (jSONObjectA4 != null && (jSONObject2 = jSONObjectA4.getJSONObject("i18n")) != null) {
            skuStateManager.R(jSONObject2.getString("sku_hot_image"));
        }
        skuStateManager.P(aVarA.a());
        JSONObject jSONObjectC = aVarA.c();
        if (jSONObjectC != null && (string = jSONObjectC.getString("pdp2pdpParam")) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                this.q1 = string;
            }
        }
        try {
            JSONObject jSONObjectC2 = aVarA.c();
            obj = Result.constructor-impl((jSONObjectC2 == null || (jSONObject = jSONObjectC2.getJSONObject("eventInfo")) == null) ? null : jSONObject.getJSONObject("clcEvent"));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject4 = (JSONObject) obj;
        if (jSONObject4 != null) {
            this.t1 = jSONObject4;
        }
        JSONObject jSONObjectC3 = hVarC.c();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-797353323")) {
            c2 = 1;
            iSurgeon4.surgeon$dispatch("-797353323", new Object[]{this, jSONObjectC3});
        } else {
            c2 = 1;
            if (!this.T1) {
                JSONObject jSONObject5 = jSONObjectC3 != null ? jSONObjectC3.getJSONObject("bizContext") : null;
                Boolean boolQ3 = Q3(jSONObject5 != null ? jSONObject5.getJSONObject("bottomBarExtraInfo") : null, "wishState");
                if (boolQ3 == null) {
                    Boolean boolQ4 = Q3(jSONObject5 != null ? jSONObject5.getJSONObject("statisticInfo") : null, "itemWished");
                    if (boolQ4 == null) {
                        boolQ3 = Q3(jSONObjectC3 != null ? jSONObjectC3.getJSONObject("statisticInfo") : null, "itemWished");
                    } else {
                        boolQ3 = boolQ4;
                    }
                }
                if (boolQ3 != null) {
                    this.H1.m(boolQ3);
                }
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1308145280")) {
            Object[] objArr = new Object[4];
            objArr[0] = this;
            objArr[c2] = bVarB;
            objArr[2] = aVarA;
            objArr[c] = jSONArrayB;
            iSurgeon5.surgeon$dispatch("-1308145280", objArr);
        } else if (z) {
            skuStateManager.F(aVarA.c(), aVarA.e(), jSONArrayB, aVarA.d());
        } else if (bVarB instanceof y50.b.d) {
            skuStateManager.J(aVarA.c(), jSONArrayB);
        }
        i1(hVarC.a());
        if (z) {
            if (renderDataType == null) {
                renderDataType2 = y50.d.a.a(hVarC.b()) instanceof y50.d.b ? RenderDataType.SERVER_CACHE : RenderDataType.REAL_DATA;
            } else {
                renderDataType2 = renderDataType;
            }
            if (this.o.a(renderDataType2)) {
                if (renderDataType2.isRealData() || !e50.c.a.b(hVarC.a())) {
                    JSONObject jSONObjectD = hVarC.d();
                    kotlin.jvm.internal.i.c(jSONObjectD);
                    this.D.m(new k(jSONObjectD, renderDataType2));
                    if (renderDataType2 == RenderDataType.REAL_DATA) {
                        y50.i iVar2 = this.u1;
                        this.p.f(jSONObjectD, str, iVar2 != null ? iVar2.i() : null);
                    }
                }
            }
        }
    }

    @NotNull
    public final LiveData<a60.e> O2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-389420707") ? (LiveData) iSurgeon.surgeon$dispatch("-389420707", new Object[]{this}) : this.l1;
    }

    public final void O3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1098107845")) {
            iSurgeon.surgeon$dispatch("1098107845", new Object[]{this});
        } else {
            P3(null);
        }
    }

    @NotNull
    public final LiveData<a60.f> P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "584537494") ? (LiveData) iSurgeon.surgeon$dispatch("584537494", new Object[]{this}) : this.n1;
    }

    public final void P3(@Nullable String str) {
        String strF;
        Long lI;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853971377")) {
            iSurgeon.surgeon$dispatch("-853971377", new Object[]{this, str});
            return;
        }
        String strF2 = F2();
        SkuStateManager skuStateManager = this.d;
        c60.c cVar = (c60.c) skuStateManager.v().d();
        long jLongValue = (cVar == null || (strF = cVar.f()) == null || (lI = s.i(strF)) == null) ? 0L : lI.longValue();
        c60.c cVar2 = (c60.c) skuStateManager.v().d();
        String strD = cVar2 != null ? cVar2.d() : null;
        Integer num = (Integer) skuStateManager.s().d();
        if (num == null) {
            num = 1;
        }
        int iIntValue = num.intValue();
        String str2 = this.I;
        String str3 = (String) skuStateManager.p().d();
        JSONObject jSONObject = (JSONObject) this.F.d();
        String c = tg0.e.q().u().getC();
        kotlin.jvm.internal.i.e(c, "getInstance().userCountry.getC()");
        this.P1.m(this.m.a(new t60.e(strF2, jLongValue, strD, iIntValue, str2, str3, jSONObject, c, str)));
        IShoppingCartDIService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShoppingCartDIService.class);
        int shopCartCache = serviceInstance != null ? serviceInstance.getShopCartCache() : 0;
        if (shopCartCache > 99) {
            i = 99;
        } else if (shopCartCache > 0) {
            i = shopCartCache;
        }
        this.N1.m(Integer.valueOf(i));
    }

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<Set<String>>> Q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1491497622") ? (e0) iSurgeon.surgeon$dispatch("1491497622", new Object[]{this}) : this.y;
    }

    @NotNull
    public final LiveData<z50.h> Q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "362261204") ? (LiveData) iSurgeon.surgeon$dispatch("362261204", new Object[]{this}) : this.R1;
    }

    public final Boolean Q3(JSONObject jSONObject, String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-303063948")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-303063948", new Object[]{this, jSONObject, str});
        }
        if (jSONObject == null || !jSONObject.containsKey(str)) {
            return null;
        }
        try {
            obj = Result.constructor-impl(jSONObject.getBoolean(str));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (Boolean) (Result.isFailure-impl(obj) ? null : obj);
    }

    @NotNull
    public final e0<l> R1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1686723447") ? (e0) iSurgeon.surgeon$dispatch("1686723447", new Object[]{this}) : this.w;
    }

    @Nullable
    public final JSONObject R2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-272167333") ? (JSONObject) iSurgeon.surgeon$dispatch("-272167333", new Object[]{this}) : this.L;
    }

    public final void R3(y50.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-911234419")) {
            iSurgeon.surgeon$dispatch("-911234419", new Object[]{this, iVar});
        } else {
            this.a.b(iVar, this.o1, this.q1, new b());
        }
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<JSONObject>> S1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2066725521") ? (LiveData) iSurgeon.surgeon$dispatch("-2066725521", new Object[]{this}) : this.b2;
    }

    @NotNull
    public final LiveData<GetShareCouponResult> S2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2063977379") ? (LiveData) iSurgeon.surgeon$dispatch("2063977379", new Object[]{this}) : this.U1;
    }

    public final void S3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-597534328")) {
            iSurgeon.surgeon$dispatch("-597534328", new Object[]{this, "galaxy_item_desc"});
        } else {
            this.k1.m(new a60.e(System.nanoTime()));
        }
    }

    @Nullable
    public final List<SelectedShippingInfo> T2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "135211452") ? (List) iSurgeon.surgeon$dispatch("135211452", new Object[]{this}) : this.K;
    }

    public final void T3(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "277771515")) {
            iSurgeon.surgeon$dispatch("277771515", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.m1.m(new a60.f(System.nanoTime(), z));
        }
    }

    @NotNull
    public final e0<y50.a> U1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "730328505") ? (e0) iSurgeon.surgeon$dispatch("730328505", new Object[]{this}) : this.E;
    }

    @NotNull
    public final e0<Boolean> U2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "89277842") ? (e0) iSurgeon.surgeon$dispatch("89277842", new Object[]{this}) : this.R0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$requestShareBackCoupon$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void U3(@Nullable String str) {
        String strV;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-875453216")) {
            iSurgeon.surgeon$dispatch("-875453216", new Object[]{this, str});
            return;
        }
        String str2 = null;
        if (str == null || str.length() <= 0) {
            str = null;
        }
        y50.i iVar = this.u1;
        if (iVar != null && (strV = iVar.v()) != null && strV.length() > 0) {
            str2 = strV;
        }
        if (this.V1 || str == null || str2 == null) {
            return;
        }
        this.V1 = true;
        this.g.b(str, str2, F2(), new kv1.l<GetShareCouponResult, l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$requestShareBackCoupon$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GetShareCouponResult) obj);
                return l.a;
            }

            public final void invoke(@NotNull GetShareCouponResult getShareCouponResult) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "265195473")) {
                    iSurgeon2.surgeon$dispatch("265195473", new Object[]{this, getShareCouponResult});
                } else {
                    kotlin.jvm.internal.i.f(getShareCouponResult, "result");
                    this.this$0.U1.m(getShareCouponResult);
                }
            }
        });
    }

    @NotNull
    public final LiveData<com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d> V1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "327319673") ? (LiveData) iSurgeon.surgeon$dispatch("327319673", new Object[]{this}) : this.A1;
    }

    @Nullable
    public final String V2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-838723508") ? (String) iSurgeon.surgeon$dispatch("-838723508", new Object[]{this}) : this.o1;
    }

    public final void V3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1585460888")) {
            iSurgeon.surgeon$dispatch("1585460888", new Object[]{this});
            return;
        }
        String str = this.Z;
        if (str == null) {
            return;
        }
        y50.i iVar = this.u1;
        this.u1 = y50.i.a(iVar == null ? new y50.i((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -1, 33554431) : iVar, str, null, null, null, null, null, null, null, -3, 33554431);
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<JSONObject>> W1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1758278911") ? (LiveData) iSurgeon.surgeon$dispatch("1758278911", new Object[]{this}) : this.j.h();
    }

    @Nullable
    public final JSONObject W2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1253173395") ? (JSONObject) iSurgeon.surgeon$dispatch("-1253173395", new Object[]{this}) : this.s1;
    }

    public final void W3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1158517428")) {
            iSurgeon.surgeon$dispatch("1158517428", new Object[]{this});
            return;
        }
        this.a.a();
        this.q.clear();
        this.b.a();
        this.o.e();
        this.p.g();
        this.F.m((Object) null);
        this.D.m((Object) null);
        this.E.m((Object) null);
        this.J = null;
        this.L = null;
        this.t1 = null;
        this.S = null;
        this.d.N();
        this.e.a();
        this.S0.m(l.a);
    }

    @NotNull
    public final BuyNowExecutor X1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1476703127") ? (BuyNowExecutor) iSurgeon.surgeon$dispatch("1476703127", new Object[]{this}) : this.j;
    }

    @NotNull
    public final SkuStateManager X2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1906568320") ? (SkuStateManager) iSurgeon.surgeon$dispatch("-1906568320", new Object[]{this}) : this.d;
    }

    public final void X3(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264074744")) {
            iSurgeon.surgeon$dispatch("-264074744", new Object[]{this, jSONObject});
        } else {
            if (jSONObject == null || jSONObject.isEmpty()) {
                return;
            }
            this.w1.putAll(jSONObject);
        }
    }

    @NotNull
    public final LiveData<String> Y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "876930421") ? (LiveData) iSurgeon.surgeon$dispatch("876930421", new Object[]{this}) : this.j.j();
    }

    @NotNull
    public final LiveData<Long> Y2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-658229349") ? (LiveData) iSurgeon.surgeon$dispatch("-658229349", new Object[]{this}) : this.G1;
    }

    public final void Y3(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1349416261")) {
            iSurgeon.surgeon$dispatch("-1349416261", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null || jSONObject.isEmpty()) {
            return;
        }
        this.v1.putAll(jSONObject);
        Set<String> setKeySet = jSONObject.keySet();
        kotlin.jvm.internal.i.e(setKeySet, "params.keys");
        for (String str : setKeySet) {
            y50.i iVar = this.u1;
            if (iVar != null && str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1748667570) {
                    if (iHashCode != -1063672351) {
                        if (iHashCode == -845285394 && str.equals("currentVehicleId")) {
                            this.u1 = y50.i.a(iVar, null, null, null, null, null, null, null, null, -16385, 33554431);
                        }
                    } else if (str.equals("treeKey")) {
                        this.u1 = y50.i.a(iVar, null, null, null, null, null, null, null, null, -32769, 33554431);
                    }
                } else if (str.equals("tdIdentity")) {
                    this.u1 = y50.i.a(iVar, null, null, null, null, null, null, null, null, -65537, 33554431);
                }
            }
        }
    }

    @Nullable
    public final JSONArray Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "465600390") ? (JSONArray) iSurgeon.surgeon$dispatch("465600390", new Object[]{this}) : this.R;
    }

    public final Map<String, Object> Z3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1379862807") ? (Map) iSurgeon.surgeon$dispatch("-1379862807", new Object[]{this}) : i0.m(this.v1, this.w1);
    }

    public final void a1(@Nullable FragmentActivity fragmentActivity, @NotNull z50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076512488")) {
            iSurgeon.surgeon$dispatch("2076512488", new Object[]{this, aVar, fragmentActivity});
        } else {
            kotlin.jvm.internal.i.f(aVar, "item");
            F1(aVar, null, fragmentActivity);
        }
    }

    @NotNull
    public final CacheDataManager a2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-987013282") ? (CacheDataManager) iSurgeon.surgeon$dispatch("-987013282", new Object[]{this}) : this.p;
    }

    @Nullable
    public final String a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-102627598") ? (String) iSurgeon.surgeon$dispatch("-102627598", new Object[]{this}) : this.M;
    }

    public final void a4() {
        String strS;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824725098")) {
            iSurgeon.surgeon$dispatch("-824725098", new Object[]{this});
            return;
        }
        try {
            y50.i iVar = this.u1;
            if (iVar == null) {
                return;
            }
            if (y.A(d2, iVar.W()) && ((strS = iVar.s()) == null || strS.length() == 0)) {
                ke.i.u("Page_Detail_NNChannelUTInput", i0.e());
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void b1(@NotNull z50.a aVar, int i, @Nullable FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "198971199")) {
            iSurgeon.surgeon$dispatch("198971199", new Object[]{this, aVar, Integer.valueOf(i), fragmentActivity});
        } else {
            kotlin.jvm.internal.i.f(aVar, "item");
            F1(aVar, Integer.valueOf(i), fragmentActivity);
        }
    }

    @Nullable
    public final String b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-989283394") ? (String) iSurgeon.surgeon$dispatch("-989283394", new Object[]{this}) : this.N;
    }

    public final void b4(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "415424604")) {
            iSurgeon.surgeon$dispatch("415424604", new Object[]{this, str});
            return;
        }
        try {
            y50.i iVar = this.u1;
            if (iVar == null) {
                return;
            }
            if (y.A(d2, iVar.W()) && (str == null || str.length() == 0)) {
                ke.i.u("Page_Detail_NNChannelUTOutput", i0.e());
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1392371824")) {
            iSurgeon.surgeon$dispatch("-1392371824", new Object[]{this});
            return;
        }
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.h hVarP1 = p1(this, null, null, 15);
        this.k.c(hVarP1);
        b4(hVarP1.c());
    }

    @NotNull
    public final e0<Boolean> c2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "865954670") ? (e0) iSurgeon.surgeon$dispatch("865954670", new Object[]{this}) : this.u;
    }

    @NotNull
    public final c70.a c3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-835213779") ? (c70.a) iSurgeon.surgeon$dispatch("-835213779", new Object[]{this}) : this.i;
    }

    public final void c4(@NotNull com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar) {
        LiveData<z50.d> liveDataC1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2026652537")) {
            iSurgeon.surgeon$dispatch("2026652537", new Object[]{this, dVar});
            return;
        }
        this.z1.m(dVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "581682067")) {
            iSurgeon2.surgeon$dispatch("581682067", new Object[]{this, dVar});
            return;
        }
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar2 = this.C1;
        if (dVar2 == dVar) {
            return;
        }
        com.alibaba.global.payment.ui.fragments.b bVar = this.D1;
        if (dVar2 != null && (liveDataC1 = dVar2.c1()) != null) {
            liveDataC1.k(bVar);
        }
        this.C1 = dVar;
        dVar.c1().g(bVar);
    }

    public final void d1(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1187824804")) {
            iSurgeon.surgeon$dispatch("1187824804", new Object[]{this, str, str2});
            return;
        }
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.h hVarP1 = p1(this, str, str2, 4);
        this.k.c(hVarP1);
        b4(hVarP1.c());
    }

    @NotNull
    public final LiveData<JSONObject> d2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1434961807") ? (LiveData) iSurgeon.surgeon$dispatch("-1434961807", new Object[]{this}) : this.Q1;
    }

    @NotNull
    public final Set<y50.d> d3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1304098356") ? (Set) iSurgeon.surgeon$dispatch("1304098356", new Object[]{this}) : this.q;
    }

    public final void d4(@Nullable SelectedShippingInfo selectedShippingInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "734331709")) {
            iSurgeon.surgeon$dispatch("734331709", new Object[]{this, selectedShippingInfo});
        } else {
            this.J = selectedShippingInfo;
        }
    }

    public final void e1(@NotNull FragmentActivity fragmentActivity, @NotNull z50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980569417")) {
            iSurgeon.surgeon$dispatch("1980569417", new Object[]{this, fragmentActivity, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(fragmentActivity, "context");
        kotlin.jvm.internal.i.f(aVar, "item");
        SkuStateManager skuStateManager = this.d;
        c60.c cVar = (c60.c) skuStateManager.v().d();
        String strF2 = F2();
        String strF = cVar != null ? cVar.f() : null;
        Integer num = (Integer) skuStateManager.s().d();
        if (num == null) {
            num = 1;
        }
        int iIntValue = num.intValue();
        boolean zD = com.aliexpress.android.moduleaidetail.ui.bottombar.p.a.d((JSONObject) this.F.d());
        y50.i iVar = this.u1;
        this.k.d(aVar.b(), strF2, strF, iIntValue, zD, iVar != null ? iVar.g() : null, fragmentActivity);
    }

    @NotNull
    public final LiveData<Integer> e2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-501222713") ? (LiveData) iSurgeon.surgeon$dispatch("-501222713", new Object[]{this}) : this.O1;
    }

    public final String e3(Uri uri, Intent intent, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "879062520")) {
            return (String) iSurgeon.surgeon$dispatch("879062520", new Object[]{this, uri, intent, str, str2});
        }
        String queryParameter = uri.getQueryParameter(str);
        if (queryParameter != null) {
            if (queryParameter.length() <= 0) {
                queryParameter = null;
            }
            if (queryParameter != null) {
                return queryParameter;
            }
        }
        String stringExtra = intent.getStringExtra(str);
        return stringExtra == null ? str2 : stringExtra;
    }

    public final void e4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-742384499")) {
            iSurgeon.surgeon$dispatch("-742384499", new Object[]{this, Boolean.TRUE});
        } else {
            this.x1 = true;
        }
    }

    public final void f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145206213")) {
            iSurgeon.surgeon$dispatch("1145206213", new Object[]{this});
            return;
        }
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.h hVarP1 = p1(this, null, null, 11);
        this.k.e(hVarP1);
        b4(hVarP1.c());
    }

    @NotNull
    public final e0<y50.j.a> f2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1393399902") ? (e0) iSurgeon.surgeon$dispatch("-1393399902", new Object[]{this}) : this.r;
    }

    public final boolean f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "647421887") ? ((Boolean) iSurgeon.surgeon$dispatch("647421887", new Object[]{this})).booleanValue() : this.i1;
    }

    public final void f4(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1730944132")) {
            iSurgeon.surgeon$dispatch("-1730944132", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (!z) {
            this.i1 = false;
        }
        e0<Boolean> e0Var = this.g1;
        if (kotlin.jvm.internal.i.a(e0Var.d(), Boolean.valueOf(z))) {
            return;
        }
        e0Var.m(Boolean.valueOf(z));
    }

    public final void g1(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277549991")) {
            iSurgeon.surgeon$dispatch("-277549991", new Object[]{this, str, str2});
            return;
        }
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.h hVarP1 = p1(this, str, str2, 8);
        this.k.e(hVarP1);
        b4(hVarP1.c());
    }

    @NotNull
    public final e0<String> g2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1001102311") ? (e0) iSurgeon.surgeon$dispatch("-1001102311", new Object[]{this}) : this.c2;
    }

    public final int g3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "282063787") ? ((Integer) iSurgeon.surgeon$dispatch("282063787", new Object[]{this})).intValue() : this.P;
    }

    public final void g4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662214551")) {
            iSurgeon.surgeon$dispatch("662214551", new Object[]{this, Boolean.TRUE});
        } else {
            this.Y1 = true;
        }
    }

    @Nullable
    public final String h1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1063446142")) {
            return (String) iSurgeon.surgeon$dispatch("-1063446142", new Object[]{this, str});
        }
        Map<String, Object> mapZ3 = Z3();
        return mapZ3.isEmpty() ? str : j70.a.c(j70.a.a, str, null, null, null, mapZ3, 14);
    }

    @NotNull
    public final e h2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "310509997") ? (e) iSurgeon.surgeon$dispatch("310509997", new Object[]{this}) : this.o;
    }

    @NotNull
    public final LiveData<Pair<Object, String>> h3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1473655372") ? (LiveData) iSurgeon.surgeon$dispatch("1473655372", new Object[]{this}) : this.K1;
    }

    public final void h4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45950579")) {
            iSurgeon.surgeon$dispatch("45950579", new Object[]{this, Boolean.TRUE});
        } else {
            this.X1 = true;
        }
    }

    public final void i1(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "298574336")) {
            iSurgeon.surgeon$dispatch("298574336", new Object[]{this, jSONObject});
            return;
        }
        Integer numA = e50.f.a.a(jSONObject);
        if (numA != null) {
            this.d.Y(numA.intValue());
        }
    }

    @NotNull
    public final LiveData<Long> i2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1475358604") ? (LiveData) iSurgeon.surgeon$dispatch("1475358604", new Object[]{this}) : this.d1;
    }

    @NotNull
    public final LiveData<Boolean> i3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "107783001") ? (LiveData) iSurgeon.surgeon$dispatch("107783001", new Object[]{this}) : this.I1;
    }

    public final void i4(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-881236555")) {
            iSurgeon.surgeon$dispatch("-881236555", new Object[]{this, str});
        } else {
            y50.i iVar = this.u1;
            this.u1 = y50.i.a(iVar == null ? new y50.i((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -1, 33554431) : iVar, str, null, null, null, null, null, null, null, -3, 33554431);
        }
    }

    public final void j1(int i) {
        String strF;
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "628689352")) {
            iSurgeon.surgeon$dispatch("628689352", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.S1++;
        SkuStateManager skuStateManager = this.d;
        c60.c cVar = (c60.c) skuStateManager.v().d();
        e0<JSONObject> e0Var = this.F;
        JSONObject jSONObject = (JSONObject) e0Var.d();
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("pdpCartParams") : null;
        String strF2 = F2();
        long jLongValue = (cVar == null || (strF = cVar.f()) == null || (lI = s.i(strF)) == null) ? 0L : lI.longValue();
        String strD = cVar != null ? cVar.d() : null;
        String str = this.I;
        String str2 = (String) skuStateManager.p().d();
        JSONObject jSONObject3 = (JSONObject) e0Var.d();
        String c = tg0.e.q().u().getC();
        kotlin.jvm.internal.i.e(c, "getInstance().userCountry.getC()");
        this.n.a(new t60.b(strF2, jLongValue, strD, i, str, str2, jSONObject2, jSONObject3, c, this.S1));
    }

    @Nullable
    public final SelectedShippingInfo j2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1922734699") ? (SelectedShippingInfo) iSurgeon.surgeon$dispatch("-1922734699", new Object[]{this}) : this.J;
    }

    public final void j3(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-767084282")) {
            iSurgeon.surgeon$dispatch("-767084282", new Object[]{this, str, Integer.valueOf(i)});
        } else {
            this.d.K(i, str, null, null);
        }
    }

    public final void j4(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-917067495")) {
            iSurgeon.surgeon$dispatch("-917067495", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.d.s().m(Integer.valueOf(i));
        }
    }

    @NotNull
    public final e0<y50.j.b> k2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "241591677") ? (e0) iSurgeon.surgeon$dispatch("241591677", new Object[]{this}) : this.s;
    }

    public final void k3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1097794054")) {
            iSurgeon.surgeon$dispatch("-1097794054", new Object[]{this, str});
        } else {
            this.d.K(1, "from_detail", str, "review_gallery_channel");
        }
    }

    public final void k4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2036310514")) {
            iSurgeon.surgeon$dispatch("2036310514", new Object[]{this, 1});
        } else {
            this.Q = 1;
        }
    }

    public final boolean l2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "487880991") ? ((Boolean) iSurgeon.surgeon$dispatch("487880991", new Object[]{this})).booleanValue() : this.x1;
    }

    public final void l3(@NotNull z50.a aVar, @NotNull String str, @Nullable String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380139310")) {
            iSurgeon.surgeon$dispatch("380139310", new Object[]{this, aVar, str, str2, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "item");
        this.W1 = true;
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g gVarN1 = n1(aVar);
        if (gVarN1 == null) {
            return;
        }
        this.j.g(gVarN1, z, str2);
    }

    public final void l4(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335900279")) {
            iSurgeon.surgeon$dispatch("-1335900279", new Object[]{this, jSONObject});
        } else {
            this.L = jSONObject;
        }
    }

    @NotNull
    public final LiveData<Boolean> m2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1614257283") ? (LiveData) iSurgeon.surgeon$dispatch("-1614257283", new Object[]{this}) : this.E1;
    }

    public final boolean m3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-992431408")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-992431408", new Object[]{this})).booleanValue();
        }
        return this.W.length() > 0 && this.V.length() > 0 && !kotlin.jvm.internal.i.a(this.W, this.V);
    }

    public final void m4(@Nullable List<SelectedShippingInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1685027728")) {
            iSurgeon.surgeon$dispatch("1685027728", new Object[]{this, list});
        } else {
            this.K = list;
        }
    }

    /* JADX WARN: Code duplicated, block: B:93:0x019d  */
    public final com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g n1(z50.a aVar) {
        y50.i iVar;
        String appCurrencyCode;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String strF;
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2106632215")) {
            return (com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g) iSurgeon.surgeon$dispatch("-2106632215", new Object[]{this, aVar});
        }
        String strF2 = F2();
        if (strF2 == null || (iVar = this.u1) == null) {
            return null;
        }
        JSONObject jSONObject4 = (JSONObject) this.F.d();
        SkuStateManager skuStateManager = this.d;
        c60.c cVar = (c60.c) skuStateManager.v().d();
        Integer num = (Integer) skuStateManager.s().d();
        if (num == null) {
            num = 1;
        }
        int iIntValue = num.intValue();
        JSONObject jSONObject5 = jSONObject4 != null ? jSONObject4.getJSONObject("bottomBarExtraInfo") : null;
        boolean zA = kotlin.jvm.internal.i.a(jSONObject4 != null ? jSONObject4.getString("isVirtualProduct") : null, "true");
        if (cVar != null) {
            cVar.f();
        }
        String strW = iVar.W();
        JSONObject jSONObject6 = jSONObject5;
        q50.a aVar2 = new q50.a("detail", strF2, strW, iVar.K(), iVar.L(), iVar.b(), iVar.i());
        int iH = cVar != null ? cVar.h() : 0;
        boolean zC = cVar != null ? cVar.c() : true;
        Integer num2 = (Integer) skuStateManager.q().d();
        JSONObject jSONObject7 = jSONObject4 != null ? jSONObject4.getJSONObject("i18n") : null;
        String string = jSONObject7 != null ? jSONObject7.getString("sku_out_of_stock") : null;
        String string2 = jSONObject7 != null ? jSONObject7.getString("detail_sku_stock_hint") : null;
        String string3 = jSONObject7 != null ? jSONObject7.getString("sku_limit_per_id_toast") : null;
        long jLongValue = (cVar == null || (strF = cVar.f()) == null || (lI = s.i(strF)) == null) ? 0L : lI.longValue();
        JSONObject jSONObject8 = jSONObject4 != null ? jSONObject4.getJSONObject("pdpBuyParams") : null;
        String string4 = (jSONObject4 == null || (jSONObject2 = jSONObject4.getJSONObject("pdpBuySkuParams")) == null || (jSONObject3 = jSONObject2.getJSONObject(String.valueOf(jLongValue))) == null) ? null : jSONObject3.getString("customizeInfoId");
        if (string4 != null && string4.length() != 0 && jSONObject8 != null) {
            jSONObject8.put("customizeInfoId", string4);
        }
        String strD = cVar != null ? cVar.d() : null;
        SelectedShippingInfo selectedShippingInfo = this.J;
        String selectedShippingCode = selectedShippingInfo != null ? selectedShippingInfo.getSelectedShippingCode() : null;
        String strValueOf = String.valueOf(hashCode());
        boolean z = this.W1;
        y50.i iVar2 = this.u1;
        JSONObject jSONObject9 = jSONObject8;
        boolean zL = this.j.l(iVar2 != null ? iVar2.W() : null, z);
        JSONObject jSONObjectB = skuStateManager.B();
        if (jSONObjectB == null) {
            appCurrencyCode = CurrencyUtil.getAppCurrencyCode();
        } else {
            JSONObject jSONObject10 = jSONObjectB.getJSONObject(cVar != null ? cVar.f() : null);
            if (jSONObject10 == null || (jSONObject = jSONObject10.getJSONObject("skuAmount")) == null || (appCurrencyCode = jSONObject.getString("currencyCode")) == null) {
                appCurrencyCode = CurrencyUtil.getAppCurrencyCode();
            }
        }
        HashMap map = (HashMap) this.T0.d();
        if (map == null) {
            map = new HashMap();
        }
        HashMap map2 = (HashMap) this.U0.d();
        if (map2 == null) {
            map2 = new HashMap();
        }
        return new com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g(strF2, zA, strD, jLongValue, iIntValue, selectedShippingCode, aVar2, strValueOf, zL, appCurrencyCode, this.M, this.N, (String) skuStateManager.p().d(), jSONObject9, jSONObject6, jSONObject4, map, map2, this.J, jSONObject6 != null ? jSONObject6.getJSONObject("assignCouponInfo") : null, aVar != null ? aVar.l("followStoreInfo") : null, jSONObject7 != null ? jSONObject7.getString("follow_success_tips") : null, jSONObject6 != null ? jSONObject6.getString("shareGroup") : null, jSONObject6 != null ? jSONObject6.getString("shareGroupCode") : null, iH, zC, num2, string, string2, string3);
    }

    @NotNull
    public final e0<Boolean> n2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "841792112") ? (e0) iSurgeon.surgeon$dispatch("841792112", new Object[]{this}) : this.t;
    }

    public final boolean n3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1152278753")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1152278753", new Object[]{this})).booleanValue();
        }
        JSONObject jSONObject = (JSONObject) this.F.d();
        String string = jSONObject != null ? jSONObject.getString("customScene") : null;
        return kotlin.jvm.internal.i.a(string, "nnChannel") || kotlin.jvm.internal.i.a(string, "fullDiscount") || kotlin.jvm.internal.i.a(string, "AEMart");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    public final void n4(@NotNull String str) {
        y50.e eVarD;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898457530")) {
            iSurgeon.surgeon$dispatch("-898457530", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "country");
        this.o1 = str;
        SkuStateManager skuStateManager = this.d;
        String strN = skuStateManager.n();
        if (strN == null || (eVarD = this.a.d()) == null) {
            return;
        }
        String strL = eVarD.l();
        AdjustTriggerType adjustTriggerType = AdjustTriggerType.ChangeCountry;
        JSONObject jSONObject2 = (JSONObject) this.F.d();
        String strF = skuStateManager.f((jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("localSyncInfo")) == null) ? null : jSONObject.getJSONArray("skuPathList"));
        if (strF == null) {
            strF = strN;
        } else {
            if (strF.length() <= 0) {
                strF = null;
            }
            if (strF == null) {
                strF = strN;
            }
        }
        y50.i iVar = this.u1;
        String strM = iVar != null ? iVar.m() : null;
        y50.i iVar2 = this.u1;
        String strF0 = iVar2 != null ? iVar2.f0() : null;
        y50.i iVar3 = this.u1;
        String strB0 = iVar3 != null ? iVar3.b0() : null;
        String str2 = this.I;
        Integer num = (Integer) skuStateManager.s().d();
        if (num == null) {
            num = 1;
        }
        G1(this, new com.aliexpress.android.moduleaidetail.usecase.sku.b(strL, eVarD, adjustTriggerType, strN, strF, strM, strF0, strB0, null, str2, num.intValue(), str, this.q1, m3()), "changeCountry", 12);
    }

    public final y50.i o1(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "998771427") ? (y50.i) iSurgeon.surgeon$dispatch("998771427", new Object[]{this, str, str2, str3, str4}) : new y50.i((String) null, str, (String) null, str3, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, str4, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, str2, -262155, 25165823);
    }

    @NotNull
    public final e0<HashMap<String, String>> o2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "948154212") ? (e0) iSurgeon.surgeon$dispatch("948154212", new Object[]{this}) : this.T0;
    }

    public final boolean o3() {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1506894551")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1506894551", new Object[]{this})).booleanValue();
        }
        JSONObject jSONObject2 = (JSONObject) this.F.d();
        return kotlin.jvm.internal.i.a((jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("itemTagInfo")) == null) ? null : jSONObject.getString("choiceProduct"), "true");
    }

    public final void o4(@NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2126466006")) {
            iSurgeon.surgeon$dispatch("-2126466006", new Object[]{this, arrayList});
        } else {
            this.y1 = arrayList;
        }
    }

    public final void onCleared() {
        LiveData<z50.d> liveDataC1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180629526")) {
            iSurgeon.surgeon$dispatch("-1180629526", new Object[]{this});
            return;
        }
        super.onCleared();
        s1();
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar = this.C1;
        if (dVar != null && (liveDataC1 = dVar.c1()) != null) {
            liveDataC1.k(this.D1);
        }
        this.C1 = null;
    }

    @NotNull
    public final e0<HashMap<String, String>> p2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1023784531") ? (e0) iSurgeon.surgeon$dispatch("-1023784531", new Object[]{this}) : this.U0;
    }

    @NotNull
    public final e0<Boolean> p3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-825989113") ? (e0) iSurgeon.surgeon$dispatch("-825989113", new Object[]{this}) : this.G;
    }

    public final void p4(@Nullable JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "622430444")) {
            iSurgeon.surgeon$dispatch("622430444", new Object[]{this, jSONArray});
        } else {
            this.R = jSONArray;
        }
    }

    @Nullable
    public final com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2084684384") ? (com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g) iSurgeon.surgeon$dispatch("-2084684384", new Object[]{this}) : n1(null);
    }

    public final int q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "535619586")) {
            return ((Integer) iSurgeon.surgeon$dispatch("535619586", new Object[]{this})).intValue();
        }
        int i = this.Z1;
        this.Z1 = 1 + i;
        return i;
    }

    public final boolean q3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1324042309")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1324042309", new Object[]{this})).booleanValue();
        }
        y50.i iVar = this.u1;
        String strA0 = iVar != null ? iVar.a0() : null;
        return kotlin.jvm.internal.i.a(strA0, "mini_ppc") || kotlin.jvm.internal.i.a(strA0, "mid_ppc") || kotlin.jvm.internal.i.a(strA0, "mini_rec") || kotlin.jvm.internal.i.a(strA0, "mid_rec");
    }

    public final void q4(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-281580244")) {
            iSurgeon.surgeon$dispatch("-281580244", new Object[]{this, str});
        } else {
            this.M = str;
        }
    }

    public final void r1(@Nullable Context context) {
        Object obj;
        String jSONString;
        Object obj2;
        Map innerMap;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1787860613")) {
            iSurgeon.surgeon$dispatch("-1787860613", new Object[]{this, context, "item_discount_panel_click"});
            return;
        }
        if (context == null) {
            return;
        }
        e0<JSONObject> e0Var = this.F;
        JSONObject jSONObject2 = (JSONObject) e0Var.d();
        if (kotlin.jvm.internal.i.a((jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("appSwitchInfo")) == null) ? null : jSONObject.getString("callHouyiClient"), "true")) {
            JSONObject jSONObject3 = (JSONObject) e0Var.d();
            JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject("sellerInfo") : null;
            String string = jSONObject4 != null ? jSONObject4.getString("storeId") : null;
            String string2 = jSONObject4 != null ? jSONObject4.getString("storeName") : null;
            try {
                obj = Result.constructor-impl(Uri.encode(string2));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String str = (String) obj;
            if (str != null) {
                string2 = str;
            }
            String string3 = jSONObject4 != null ? jSONObject4.getString("sellerId") : null;
            JSONObject jSONObject5 = this.t1;
            if (jSONObject5 == null || (innerMap = jSONObject5.getInnerMap()) == null) {
                jSONString = null;
            } else {
                HashMap map = new HashMap(innerMap);
                map.put("triggerEventTag", "item_discount_panel_click");
                jSONString = JSON.toJSONString(map);
            }
            try {
                obj2 = Result.constructor-impl(Uri.encode(jSONString));
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(kotlin.g.a(th2));
            }
            String str2 = (String) (Result.isFailure-impl(obj2) ? null : obj2);
            if (str2 != null) {
                jSONString = str2;
            }
            StringBuilder sb = new StringBuilder("aecmd://app/poplist/updaterequest?bizCode=detail&itemId=");
            sb.append(F2());
            sb.append("&storeId=");
            sb.append(string);
            sb.append("&storeName=");
            com.lazada.msg.ui.component.translationpanel.i.b(sb, string2, "&positionSign=appDetailPoplayerRealTime&sellerId=", string3, "&extParams=");
            sb.append(jSONString);
            Nav.d(context).z(sb.toString());
        }
    }

    @NotNull
    public final e0<JSONObject> r2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "735993216") ? (e0) iSurgeon.surgeon$dispatch("735993216", new Object[]{this}) : this.F;
    }

    public final boolean r3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1210006336")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1210006336", new Object[]{this})).booleanValue();
        }
        y50.i iVar = this.u1;
        String strA0 = iVar != null ? iVar.a0() : null;
        return kotlin.jvm.internal.i.a(strA0, "mini_ppc") || kotlin.jvm.internal.i.a(strA0, "mini_rec");
    }

    public final void r4(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1998106144")) {
            iSurgeon.surgeon$dispatch("-1998106144", new Object[]{this, str});
        } else {
            this.N = str;
        }
    }

    public final void s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866664962")) {
            iSurgeon.surgeon$dispatch("866664962", new Object[]{this});
        } else {
            this.a.a();
            this.e.a();
        }
    }

    public final boolean s2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1676245710") ? ((Boolean) iSurgeon.surgeon$dispatch("1676245710", new Object[]{this})).booleanValue() : this.W1;
    }

    public final boolean s3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "809917346")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("809917346", new Object[]{this})).booleanValue();
        }
        e0<JSONObject> e0Var = this.F;
        JSONObject jSONObject = (JSONObject) e0Var.d();
        if (kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("customScene") : null, "nnChannel")) {
            JSONObject jSONObject2 = (JSONObject) e0Var.d();
            if (kotlin.jvm.internal.i.a(jSONObject2 != null ? jSONObject2.getString("subScene") : null, "freeGift")) {
                return true;
            }
        }
        return false;
    }

    public final void s4(@Nullable LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-293401282")) {
            iSurgeon.surgeon$dispatch("-293401282", new Object[]{this, linkedHashMap});
        } else {
            this.O = linkedHashMap;
        }
    }

    public final void t1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-531041549")) {
            iSurgeon.surgeon$dispatch("-531041549", new Object[]{this, str});
            return;
        }
        W3();
        this.W = this.V;
        String str2 = this.Z;
        if (str2 == null) {
            return;
        }
        y50.i iVar = this.u1;
        if (iVar == null) {
            iVar = new y50.i((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -1, 33554431);
        }
        this.u1 = y50.i.a(iVar, str2, null, null, null, null, null, str, null, -3, 25165823);
        j4(1);
        y50.i iVarO1 = o1(str2, str, iVar.W(), iVar.d());
        String str3 = this.X;
        if (str3 != null) {
            N3(str3, null, null);
            this.w.m(l.a);
            R3(iVarO1);
        } else {
            if (str == null) {
                return;
            }
            this.R0.m(Boolean.TRUE);
            R3(iVarO1);
        }
    }

    @NotNull
    public final LiveData<Long> t2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1410135267") ? (LiveData) iSurgeon.surgeon$dispatch("1410135267", new Object[]{this}) : this.f1;
    }

    public final boolean t3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1554654489")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1554654489", new Object[]{this})).booleanValue();
        }
        e0<JSONObject> e0Var = this.F;
        JSONObject jSONObject = (JSONObject) e0Var.d();
        if (kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("customScene") : null, "nnChannel")) {
            JSONObject jSONObject2 = (JSONObject) e0Var.d();
            if (kotlin.jvm.internal.i.a(jSONObject2 != null ? jSONObject2.getString("customScene") : null, "nnGlobal")) {
                return true;
            }
        }
        return false;
    }

    public final void t4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2088622761")) {
            iSurgeon.surgeon$dispatch("-2088622761", new Object[]{this, 1});
        } else {
            this.P = 1;
        }
    }

    public final void u1(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-262992374")) {
            iSurgeon.surgeon$dispatch("-262992374", new Object[]{this, str, str2});
            return;
        }
        if (w.E(str)) {
            return;
        }
        W3();
        this.W = kotlin.jvm.internal.i.a(this.V, "1") ? "2" : "1";
        y50.i iVar = this.u1;
        if (iVar == null) {
            iVar = new y50.i((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -1, 33554431);
        }
        this.u1 = y50.i.a(iVar, str, null, null, null, null, null, str2, null, -3, 25165823);
        j4(1);
        y50.i iVarO1 = o1(str, str2, iVar.W(), iVar.d());
        String str3 = this.Y;
        if (str3 == null) {
            this.R0.m(Boolean.TRUE);
            R3(iVarO1);
        } else {
            N3(str3, null, null);
            this.w.m(l.a);
            R3(iVarO1);
        }
    }

    @NotNull
    public final e0<a60.d> u2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "56422452") ? (e0) iSurgeon.surgeon$dispatch("56422452", new Object[]{this}) : this.H;
    }

    public final void u3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1825647873")) {
            iSurgeon.surgeon$dispatch("-1825647873", new Object[]{this});
        } else {
            if (this.v) {
                return;
            }
            this.v = true;
            this.u.m(Boolean.TRUE);
        }
    }

    public final boolean u4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1333512886")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1333512886", new Object[]{this})).booleanValue();
        }
        if (z.a.r1()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-927577024") ? ((Boolean) iSurgeon2.surgeon$dispatch("-927577024", new Object[]{this})).booleanValue() : this.Y1) {
                return true;
            }
        }
        return false;
    }

    public final void v1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-104052382")) {
            iSurgeon.surgeon$dispatch("-104052382", new Object[]{this});
        } else {
            if (this.Y == null && this.X == null) {
                return;
            }
            this.X = null;
            this.Y = null;
            this.C0 = true;
        }
    }

    public final void v3(@NotNull Set set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1400967686")) {
            iSurgeon.surgeon$dispatch("-1400967686", new Object[]{this, set});
            return;
        }
        kotlin.jvm.internal.i.f(set, "componentIds");
        LinkedHashSet<String> linkedHashSet = this.z;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (!w.E((String) obj)) {
                arrayList.add(obj);
            }
        }
        linkedHashSet.addAll(arrayList);
        if (linkedHashSet.isEmpty()) {
            return;
        }
        this.y.m(new com.alibaba.arch.lifecycle.b(y.m0(linkedHashSet)));
    }

    @Nullable
    public final AISkuLinkParamsStub v4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1632478961")) {
            return (AISkuLinkParamsStub) iSurgeon.surgeon$dispatch("-1632478961", new Object[]{this});
        }
        AISkuLinkParamsStub aISkuLinkParamsStub = this.T;
        if (aISkuLinkParamsStub == null) {
            return null;
        }
        if (Z3().isEmpty()) {
            return aISkuLinkParamsStub;
        }
        String pdp_ext_f = aISkuLinkParamsStub.getLevelOneExtF().get("pdp_ext_f");
        if (pdp_ext_f == null) {
            pdp_ext_f = aISkuLinkParamsStub.getPdp_ext_f();
        }
        String strH1 = h1(pdp_ext_f);
        AISkuLinkParamsStub aISkuLinkParamsStub2 = new AISkuLinkParamsStub();
        aISkuLinkParamsStub2.setProductId(aISkuLinkParamsStub.getProductId());
        aISkuLinkParamsStub2.setSourceType(aISkuLinkParamsStub.getSourceType());
        aISkuLinkParamsStub2.setPdp_ext_f(strH1);
        LinkedHashMap linkedHashMapS = i0.s(aISkuLinkParamsStub.getLevelOneExtF());
        if (linkedHashMapS.containsKey("pdp_ext_f")) {
            linkedHashMapS.put("pdp_ext_f", strH1);
        }
        aISkuLinkParamsStub2.setLevelOneExtF(linkedHashMapS);
        return aISkuLinkParamsStub2;
    }

    @NotNull
    public final String w2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-715427236") ? (String) iSurgeon.surgeon$dispatch("-715427236", new Object[]{this}) : this.V;
    }

    public final void w3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-708384089")) {
            iSurgeon.surgeon$dispatch("-708384089", new Object[]{this});
        } else {
            this.x.m(new com.alibaba.arch.lifecycle.b(l.a));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$3] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$2] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void w4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1564747494")) {
            iSurgeon.surgeon$dispatch("1564747494", new Object[]{this});
            return;
        }
        y50.i iVar = this.u1;
        if (iVar == null) {
            return;
        }
        this.r1 = false;
        this.A = null;
        this.C = System.currentTimeMillis();
        this.a.c(iVar, this.o1, this.q1, new kv1.l<y50.j.a, l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((y50.j.a) obj);
                return l.a;
            }

            public final void invoke(@NotNull y50.j.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-46093129")) {
                    iSurgeon2.surgeon$dispatch("-46093129", new Object[]{this, aVar});
                    return;
                }
                kotlin.jvm.internal.i.f(aVar, "chunk");
                if (this.this$0.B2() == null && aVar.d() != null) {
                    this.this$0.A = aVar.d();
                    AIProductDetailViewModel.Z0(this.this$0, aVar.d());
                }
                this.this$0.d3().add(aVar.a());
                this.this$0.f2().m(aVar);
            }
        }, new kv1.l<y50.j.b, l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((y50.j.b) obj);
                return l.a;
            }

            public final void invoke(@NotNull y50.j.b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "453722267")) {
                    iSurgeon2.surgeon$dispatch("453722267", new Object[]{this, bVar});
                } else {
                    kotlin.jvm.internal.i.f(bVar, "<anonymous parameter 0>");
                    AIProductDetailViewModel.X0(this.this$0);
                }
            }
        }, new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m774invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m774invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-50856995")) {
                    iSurgeon2.surgeon$dispatch("-50856995", new Object[]{this});
                    return;
                }
                AIProductDetailViewModel aIProductDetailViewModel = this.this$0;
                if (aIProductDetailViewModel.C > 0) {
                    aIProductDetailViewModel.B = System.currentTimeMillis() - this.this$0.C;
                }
                this.this$0.n2().m(Boolean.TRUE);
                this.this$0.R1().m(l.a);
            }
        });
    }

    public final void x1(@Nullable String str) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1640631567")) {
            iSurgeon.surgeon$dispatch("-1640631567", new Object[]{this, str});
        } else {
            final LiveData<com.alibaba.arch.i<JSONObject>> liveDataB = this.l.b(str);
            this.a2.n(liveDataB, new f0() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.b
                public final void onChanged(Object obj) {
                    switch (i) {
                        case 0:
                            AIProductDetailViewModel.P0((AIProductDetailViewModel) this, (LiveData) liveDataB, (com.alibaba.arch.i) obj);
                            break;
                        default:
                            kq0.b.c((FragmentActivity) this, (kq0.b) liveDataB, (xp0.j) obj);
                            break;
                    }
                }
            });
        }
    }

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<l>> x2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1946580158") ? (e0) iSurgeon.surgeon$dispatch("-1946580158", new Object[]{this}) : this.x;
    }

    public final void x3(@Nullable Object obj) {
        Object obj2;
        Long lValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1057023656")) {
            iSurgeon.surgeon$dispatch("1057023656", new Object[]{this, obj});
            return;
        }
        try {
            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject == null) {
                return;
            }
            try {
                obj2 = Result.constructor-impl(Integer.valueOf(jSONObject.getIntValue("index")));
            } catch (Throwable th) {
                obj2 = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            Integer num = (Integer) obj2;
            int iIntValue = num != null ? num.intValue() : -1;
            boolean zA = kotlin.jvm.internal.i.a(jSONObject.getBoolean("isSkuImage"), Boolean.TRUE);
            if (iIntValue > -1) {
                this.H.m(new a60.d(iIntValue, System.nanoTime(), zA));
            }
            Object obj3 = jSONObject.get("skuPv");
            if (obj3 instanceof GalaxyProductDetail.GalaxySkuPropertyValue) {
                lValueOf = Long.valueOf(((GalaxyProductDetail.GalaxySkuPropertyValue) obj3).getPropertyValueId());
            } else {
                lValueOf = obj3 instanceof ProductDetail.SkuPropertyValue ? Long.valueOf(((ProductDetail.SkuPropertyValue) obj3).getPropertyValueId()) : null;
            }
            Result.constructor-impl(lValueOf != null ? this.d.O(String.valueOf(lValueOf.longValue())) : null);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$toggleWishState$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void x4(@Nullable final kv1.l<? super kv1.a<l>, l> lVar) {
        String strJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-928463065")) {
            iSurgeon.surgeon$dispatch("-928463065", new Object[]{this, lVar});
            return;
        }
        if (!this.T1) {
            e0<Boolean> e0Var = this.H1;
            Boolean bool = (Boolean) e0Var.d();
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            final boolean zBooleanValue = bool.booleanValue();
            final boolean z = !zBooleanValue;
            y50.i iVar = this.u1;
            if (iVar != null && (strJ = iVar.J()) != null) {
                final String str = strJ.length() > 0 ? strJ : null;
                if (str != null) {
                    e0Var.m(Boolean.valueOf(z));
                    this.T1 = true;
                    String strN = this.d.n();
                    JSONObject jSONObject = (JSONObject) this.F.d();
                    this.f.c(z, str, strN, jSONObject != null ? jSONObject.getString("wishlistParams") : null, new kv1.l<w60.a, l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$toggleWishState$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((w60.a) obj);
                            return l.a;
                        }

                        public final void invoke(@NotNull w60.a aVar) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1587733100")) {
                                iSurgeon2.surgeon$dispatch("1587733100", new Object[]{this, aVar});
                                return;
                            }
                            kotlin.jvm.internal.i.f(aVar, "result");
                            AIProductDetailViewModel aIProductDetailViewModel = this.this$0;
                            aIProductDetailViewModel.T1 = false;
                            if (aVar instanceof w60.a.d) {
                                Object objA = ((w60.a.d) aVar).a();
                                if (z && objA != null) {
                                    this.this$0.J1.m(new Pair(objA, str));
                                }
                                AIProductDetailViewModel.Y0(this.this$0, z);
                                return;
                            }
                            boolean z2 = aVar instanceof w60.a.b;
                            e0<Boolean> e0Var2 = aIProductDetailViewModel.H1;
                            if (!z2) {
                                e0Var2.m(Boolean.valueOf(zBooleanValue));
                                return;
                            }
                            e0Var2.m(Boolean.valueOf(zBooleanValue));
                            final kv1.l<kv1.a<l>, l> lVar2 = lVar;
                            if (lVar2 != null) {
                                final AIProductDetailViewModel aIProductDetailViewModel2 = this.this$0;
                                lVar2.invoke(new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$toggleWishState$1.1
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m775invoke();
                                        return l.a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m775invoke() {
                                        ISurgeon iSurgeon3 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon3, "371162223")) {
                                            iSurgeon3.surgeon$dispatch("371162223", new Object[]{this});
                                        } else {
                                            aIProductDetailViewModel2.x4(lVar2);
                                        }
                                    }
                                });
                            }
                        }
                    });
                }
            }
        }
    }

    public final void y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1436990550")) {
            iSurgeon.surgeon$dispatch("1436990550", new Object[]{this});
        } else {
            this.J1.m((Object) null);
        }
    }

    @NotNull
    public final e0<List<j>> y2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "183483905") ? (e0) iSurgeon.surgeon$dispatch("183483905", new Object[]{this}) : this.Y0;
    }

    public final void y3(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360330901")) {
            iSurgeon.surgeon$dispatch("-1360330901", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "propertyValueId");
        f4(false);
        SkuStateManager skuStateManager = this.d;
        c60.c cVarO = skuStateManager.O(str);
        if (cVarO == null) {
            return;
        }
        z4();
        y50.e eVarD = this.a.d();
        if (eVarD == null) {
            return;
        }
        String strL = eVarD.l();
        AdjustTriggerType adjustTriggerType = AdjustTriggerType.ChangeSku;
        String strF = cVarO.f();
        String strF2 = cVarO.f();
        y50.i iVar = this.u1;
        String strM = iVar != null ? iVar.m() : null;
        y50.i iVar2 = this.u1;
        String strF0 = iVar2 != null ? iVar2.f0() : null;
        y50.i iVar3 = this.u1;
        String strB0 = iVar3 != null ? iVar3.b0() : null;
        String str2 = this.I;
        Integer num = (Integer) skuStateManager.s().d();
        if (num == null) {
            num = 1;
        }
        G1(this, new com.aliexpress.android.moduleaidetail.usecase.sku.b(strL, eVarD, adjustTriggerType, strF, strF2, strM, strF0, strB0, null, str2, num.intValue(), this.o1, this.q1, m3()), "onSkuPanelApply", 4);
    }

    public final void y4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "222821652")) {
            iSurgeon.surgeon$dispatch("222821652", new Object[]{this});
        } else {
            this.c1.m(Long.valueOf(System.nanoTime()));
        }
    }

    @NotNull
    public final Bundle z1(boolean z) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "731516544")) {
            return (Bundle) iSurgeon.surgeon$dispatch("731516544", new Object[]{this, Boolean.valueOf(z)});
        }
        JSONObject jSONObject2 = (JSONObject) this.F.d();
        String strF2 = F2();
        String str = InitSecurityBridge.BLANK_STRING;
        if (strF2 == null) {
            strF2 = InitSecurityBridge.BLANK_STRING;
        }
        StringBuilder sbA = androidx.appcompat.view.a.a("https://m.aliexpress.com/item/appdesc.html?productId=", strF2, "&_currency=");
        sbA.append(CurrencyUtil.getAppCurrencyCode());
        sbA.append("&sellerAdminSeq=");
        String string = (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("sellerInfo")) == null) ? null : jSONObject.getString("sellerId");
        if (string != null) {
            str = string;
        }
        sbA.append(str);
        sbA.append("&_lang=");
        sbA.append(LanguageUtil.getAppLanguage());
        sbA.append("&hideSpec=");
        sbA.append(z);
        String string2 = sbA.toString();
        kotlin.jvm.internal.i.e(string2, "StringBuilder(\"https://m…)\n            .toString()");
        Bundle bundle = new Bundle();
        bundle.putString(DialogData.ActionBtn.ACTION_URL, string2);
        bundle.putBoolean("needTrack", true);
        bundle.putBoolean("isSupportZoom", true);
        bundle.putBoolean("withCloseIcon", true);
        bundle.putBoolean("isShowMenu", false);
        bundle.putBoolean("showBuiltInZoomControls", true);
        bundle.putString("title", com.aidc.immortal.a.a.getString(2131891306));
        bundle.putString("page", "ProductDesc");
        return bundle;
    }

    @NotNull
    public final LiveData<Boolean> z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1572927568") ? (LiveData) iSurgeon.surgeon$dispatch("1572927568", new Object[]{this}) : this.h1;
    }

    public final void z3(@Nullable Object obj) {
        String strF2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1611486675")) {
            iSurgeon.surgeon$dispatch("1611486675", new Object[]{this, obj});
            return;
        }
        try {
            l lVar = null;
            AISkuBackPdpSkuData aISkuBackPdpSkuData = obj instanceof AISkuBackPdpSkuData ? (AISkuBackPdpSkuData) obj : null;
            if (aISkuBackPdpSkuData != null && (strF2 = F2()) != null) {
                GalaxySKUPrice skuPrice = aISkuBackPdpSkuData.getSkuPrice();
                if (!strF2.equals(skuPrice != null ? Long.valueOf(skuPrice.itemId).toString() : null)) {
                    return;
                }
                GalaxySKUPropertyValue[] selectedSkuArray = aISkuBackPdpSkuData.getSelectedSkuArray();
                if (selectedSkuArray != null) {
                    ArrayList<GalaxySKUPropertyValue> arrayListL = o.l(selectedSkuArray);
                    int iA = h0.a(kotlin.collections.s.m(arrayListL));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    for (GalaxySKUPropertyValue galaxySKUPropertyValue : arrayListL) {
                        Pair pair = new Pair(galaxySKUPropertyValue.getParentId(), galaxySKUPropertyValue.getPropertyValueId());
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    this.d.X(linkedHashMap);
                    lVar = l.a;
                }
                Result.constructor-impl(lVar);
                z4();
            }
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void z4() {
        JSONObject jSONObjectB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903499663")) {
            iSurgeon.surgeon$dispatch("903499663", new Object[]{this});
            return;
        }
        SkuStateManager skuStateManager = this.d;
        String strN = skuStateManager.n();
        JSONObject jSONObjectW = skuStateManager.w();
        JSONObject jSONObject = null;
        if (strN != null && strN.length() != 0 && (jSONObjectB = skuStateManager.B()) != null) {
            jSONObject = jSONObjectB.getJSONObject(strN);
        }
        JSONObject jSONObject2 = (JSONObject) this.F.d();
        if (jSONObject2 != null) {
            jSONObject2.put("selectSKUPriceInfo", jSONObjectW);
        }
        if (jSONObject2 != null) {
            jSONObject2.put("selectSkuPriceCo", jSONObject);
        }
        this.Y0.m(r.g(new j[]{new j("selectSKUPriceInfo", jSONObjectW), new j("selectSkuPriceCo", jSONObject)}));
    }
}
