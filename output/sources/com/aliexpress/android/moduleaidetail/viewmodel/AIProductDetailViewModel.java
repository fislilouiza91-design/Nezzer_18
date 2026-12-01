package com.aliexpress.android.moduleaidetail.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.d0;
import androidx.p004lifecycle.e0;
import androidx.p004lifecycle.f0;
import androidx.p004lifecycle.v0;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.aliexpresshd.home.ui.t;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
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
import com.aliexpress.app.AEApp;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.component.marketing.pojo.GetShareCouponResult;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.framework.inject.cart.IShoppingCartDIService;
import com.aliexpress.module.module_store.SellerStoreActivity;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.module.product.service.pojo.ProductShippingInfoVO;
import com.aliexpress.module.shopcart.service.constants.CartConst;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;
import com.aliexpress.module.widget.service.constant.WidgetConstant;
import com.aliexpress.module.windvane.plugin.AEPop;
import com.aliexpress.service.nav.Nav;
import com.etao.feimagesearch.model.ModelConstant;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.analysis.fulltrace.NWFullTracePlugin;
import com.taobao.analysis.v3.FalcoSpanLayer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.ju.track.constants.Constants;
import com.taobao.ju.track.impl.TrackImpl;
import com.taobao.ju.track.server.JTrackParams;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.taobao.zcache.global.ZCacheGlobal;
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

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    @NotNull
    public static final List<String> f22055d2 = r.g("570", "571", "572", "573", "574");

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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final q60.f f22056a;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    @NotNull
    public final e0<Long> f22057a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    @NotNull
    public final d0<com.alibaba.arch.i<JSONObject>> f22058a2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final q60.b f22059b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NotNull
    public final e0 f22060b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @NotNull
    public final d0 f22061b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final q60.a f22062c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f22063c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    @NotNull
    public final e0<Long> f22064c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    @NotNull
    public final e0<String> f22065c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final SkuStateManager f22066d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    @NotNull
    public final e0 f22067d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final com.aliexpress.android.moduleaidetail.usecase.sku.c f22068e;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    @NotNull
    public final e0<Long> f22069e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final w60.d f22070f;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    @NotNull
    public final e0 f22071f1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final u60.b f22072g;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    @NotNull
    public final e0<Boolean> f22073g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final c70.b f22074h;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    @NotNull
    public final e0 f22075h1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final c70.a f22076i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f22077i1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final BuyNowExecutor f22078j;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public boolean f22079j1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final com.aliexpress.android.moduleaidetail.viewmodel.bottombar.c f22080k;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    @NotNull
    public final e0<a60.e> f22081k1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final t50.b f22082l;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    @NotNull
    public final e0 f22083l1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final t60.f f22084m;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    @NotNull
    public final e0<a60.f> f22085m1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final t60.c f22086n;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    @NotNull
    public final e0 f22087n1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final e f22088o;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    @Nullable
    public String f22089o1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final CacheDataManager f22090p;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public boolean f22091p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f22092q;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    @Nullable
    public String f22093q1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final e0<y50.j.a> f22094r;
    public boolean r1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final e0<y50.j.b> f22095s;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    @Nullable
    public JSONObject f22096s1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final e0<Boolean> f22097t;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    @Nullable
    public JSONObject f22098t1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final e0<Boolean> f22099u;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    @Nullable
    public y50.i f22100u1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f22101v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f22102v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final e0<l> f22103w;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f22104w1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<l>> f22105x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public boolean f22106x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<Set<String>>> f22107y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @NotNull
    public Object f22108y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet<String> f22109z;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    @NotNull
    public final e0<com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d> f22110z1;

    public static final class a implements y50.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // y50.g
        public final void a(@NotNull String rawData, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1387848030")) {
                iSurgeon.surgeon$dispatch("1387848030", new Object[]{this, rawData, str});
                return;
            }
            kotlin.jvm.internal.i.f(rawData, "rawData");
            AIProductDetailViewModel aIProductDetailViewModel = AIProductDetailViewModel.this;
            aIProductDetailViewModel.Y = rawData;
            aIProductDetailViewModel.f22063c0 = false;
        }

        @Override // y50.g
        public final void b(@NotNull y50.j.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "355040568")) {
                iSurgeon.surgeon$dispatch("355040568", new Object[]{this, bVar});
            } else {
                AIProductDetailViewModel.this.f22063c0 = false;
            }
        }
    }

    public static final class b implements y50.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // y50.g
        public final void a(@NotNull String rawData, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1480362433")) {
                iSurgeon.surgeon$dispatch("1480362433", new Object[]{this, rawData, str});
                return;
            }
            kotlin.jvm.internal.i.f(rawData, "rawData");
            AIProductDetailViewModel aIProductDetailViewModel = AIProductDetailViewModel.this;
            if (aIProductDetailViewModel.C > 0) {
                aIProductDetailViewModel.B = System.currentTimeMillis() - aIProductDetailViewModel.C;
            }
            if (aIProductDetailViewModel.B2() == null && str != null) {
                aIProductDetailViewModel.A = str;
                AIProductDetailViewModel.Z0(aIProductDetailViewModel, str);
            }
            aIProductDetailViewModel.N3(rawData, null, null);
            aIProductDetailViewModel.R1().m(l.f58020a);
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

    public AIProductDetailViewModel(q60.f fVar, q60.b chunkTypeRouter, q60.a bizContextExtractor, SkuStateManager skuStateManager, com.aliexpress.android.moduleaidetail.usecase.sku.c skuAdjustUseCase, c70.b bVar, BuyNowExecutor buyNowExecutor, com.aliexpress.android.moduleaidetail.viewmodel.bottombar.c addToCartExecutor, t50.b autoGetCouponsUseCase, t60.f queryCartUseCase, t60.c asyncCartUseCase) {
        w60.d dVar = new w60.d(0);
        u60.b bVar2 = new u60.b();
        c70.a aVar = new c70.a(null);
        kotlin.jvm.internal.i.f(chunkTypeRouter, "chunkTypeRouter");
        kotlin.jvm.internal.i.f(bizContextExtractor, "bizContextExtractor");
        kotlin.jvm.internal.i.f(skuStateManager, "skuStateManager");
        kotlin.jvm.internal.i.f(skuAdjustUseCase, "skuAdjustUseCase");
        kotlin.jvm.internal.i.f(buyNowExecutor, "buyNowExecutor");
        kotlin.jvm.internal.i.f(addToCartExecutor, "addToCartExecutor");
        kotlin.jvm.internal.i.f(autoGetCouponsUseCase, "autoGetCouponsUseCase");
        kotlin.jvm.internal.i.f(queryCartUseCase, "queryCartUseCase");
        kotlin.jvm.internal.i.f(asyncCartUseCase, "asyncCartUseCase");
        this.f22056a = fVar;
        this.f22059b = chunkTypeRouter;
        this.f22062c = bizContextExtractor;
        this.f22066d = skuStateManager;
        this.f22068e = skuAdjustUseCase;
        this.f22070f = dVar;
        this.f22072g = bVar2;
        this.f22074h = bVar;
        this.f22076i = aVar;
        this.f22078j = buyNowExecutor;
        this.f22080k = addToCartExecutor;
        this.f22082l = autoGetCouponsUseCase;
        this.f22084m = queryCartUseCase;
        this.f22086n = asyncCartUseCase;
        this.f22088o = new e();
        this.f22090p = new CacheDataManager(0);
        this.f22092q = new LinkedHashSet();
        this.f22094r = new e0<>();
        this.f22095s = new e0<>();
        this.f22097t = new e0<>();
        this.f22099u = new e0<>();
        this.f22103w = new e0<>();
        this.f22105x = new e0<>();
        this.f22107y = new e0<>();
        this.f22109z = new LinkedHashSet<>();
        this.D = new e0<>();
        this.E = new e0<>();
        e0<JSONObject> e0Var = new e0<>();
        this.F = e0Var;
        this.G = new e0<>();
        this.H = new e0<>();
        this.V = "";
        this.W = "";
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
        this.f22057a1 = e0Var3;
        this.f22060b1 = e0Var3;
        e0<Long> e0Var4 = new e0<>();
        this.f22064c1 = e0Var4;
        this.f22067d1 = e0Var4;
        e0<Long> e0Var5 = new e0<>();
        this.f22069e1 = e0Var5;
        this.f22071f1 = e0Var5;
        e0<Boolean> e0Var6 = new e0<>(Boolean.TRUE);
        this.f22073g1 = e0Var6;
        this.f22075h1 = e0Var6;
        e0<a60.e> e0Var7 = new e0<>();
        this.f22081k1 = e0Var7;
        this.f22083l1 = e0Var7;
        e0<a60.f> e0Var8 = new e0<>();
        this.f22085m1 = e0Var8;
        this.f22087n1 = e0Var8;
        this.f22102v1 = new LinkedHashMap();
        this.f22104w1 = new LinkedHashMap();
        this.f22108y1 = EmptyList.INSTANCE;
        e0<com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d> e0Var9 = new e0<>(null);
        this.f22110z1 = e0Var9;
        this.A1 = e0Var9;
        e0<Boolean> e0Var10 = new e0<>(bool);
        this.B1 = e0Var10;
        this.D1 = new com.alibaba.global.payment.ui.fragments.b(this, 2);
        final d0 d0Var = new d0();
        kv1.a<l> aVar2 = new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$findSimilarChipVisible$1$recompute$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            public /* bridge */ /* synthetic */ l invoke() {
                invoke2();
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                boolean z12 = false;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1198683947")) {
                    iSurgeon.surgeon$dispatch("1198683947", new Object[]{this});
                    return;
                }
                boolean zA = t70.f.f69016a.a(this.this$0.r2().d());
                Boolean boolD = this.this$0.B1.d();
                Boolean bool2 = Boolean.TRUE;
                boolean zA2 = kotlin.jvm.internal.i.a(boolD, bool2);
                boolean zA3 = kotlin.jvm.internal.i.a(this.this$0.X2().o().d(), bool2);
                boolean zA4 = kotlin.jvm.internal.i.a(this.this$0.f22073g1.d(), bool2);
                if (zA && zA2 && zA3 && !zA4) {
                    z12 = true;
                }
                if (kotlin.jvm.internal.i.a(d0Var.d(), Boolean.valueOf(z12))) {
                    return;
                }
                d0Var.m(Boolean.valueOf(z12));
            }
        };
        d0Var.n(e0Var10, new com.alibaba.global.payment.ui.fragments.c(aVar2, 1));
        d0Var.n(skuStateManager.o(), new com.alibaba.global.payment.ui.fragments.d(aVar2, 1));
        d0Var.n(e0Var6, new com.alibaba.global.payment.ui.fragments.e(aVar2, 2));
        d0Var.n(e0Var, new t(aVar2, 3));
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
        this.f22058a2 = d0Var2;
        this.f22061b2 = d0Var2;
        this.f22065c2 = new e0<>();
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
    public static void G1(final AIProductDetailViewModel aIProductDetailViewModel, com.aliexpress.android.moduleaidetail.usecase.sku.b bVar, final String str, int i12) {
        final boolean z12 = (i12 & 4) != 0;
        final boolean z13 = (i12 & 8) == 0;
        aIProductDetailViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1171064098")) {
            iSurgeon.surgeon$dispatch("1171064098", new Object[]{aIProductDetailViewModel, bVar, str, Boolean.valueOf(z12), Boolean.valueOf(z13)});
            return;
        }
        Map<String, Object> mapZ3 = aIProductDetailViewModel.Z3();
        if (!mapZ3.isEmpty()) {
            bVar = com.aliexpress.android.moduleaidetail.usecase.sku.b.a(bVar, mapZ3);
        }
        aIProductDetailViewModel.f22068e.b(bVar, new p<JSONObject, String, l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$fireAdjust$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kv1.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ l mo0invoke(JSONObject jSONObject, String str2) {
                invoke2(jSONObject, str2);
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull JSONObject resultJson, @NotNull String rawJson) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "369633171")) {
                    iSurgeon2.surgeon$dispatch("369633171", new Object[]{this, resultJson, rawJson});
                    return;
                }
                kotlin.jvm.internal.i.f(resultJson, "resultJson");
                kotlin.jvm.internal.i.f(rawJson, "rawJson");
                AIProductDetailViewModel.W0(this.this$0, resultJson, rawJson, z13);
            }
        }, new kv1.l<String, l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$fireAdjust$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ l invoke(String str2) {
                invoke2(str2);
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String errorMsg) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1645980816")) {
                    iSurgeon2.surgeon$dispatch("-1645980816", new Object[]{this, errorMsg});
                    return;
                }
                kotlin.jvm.internal.i.f(errorMsg, "errorMsg");
                if (z12) {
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

    public static void O0(AIProductDetailViewModel this$0, z50.d dVar) {
        z50.a aVarG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068195678")) {
            iSurgeon.surgeon$dispatch("2068195678", new Object[]{this$0, dVar});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        boolean zQ = (dVar == null || (aVarG = dVar.g()) == null) ? false : aVarG.q();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "36143997")) {
            iSurgeon2.surgeon$dispatch("36143997", new Object[]{this$0, Boolean.valueOf(zQ)});
        } else {
            this$0.B1.m(Boolean.valueOf(zQ));
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ad  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void P0(AIProductDetailViewModel this$0, LiveData source, com.alibaba.arch.i iVar) {
        String string;
        JSONObject jSONObject;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1923224823")) {
            iSurgeon.surgeon$dispatch("1923224823", new Object[]{this$0, source, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        kotlin.jvm.internal.i.f(source, "$source");
        d0<com.alibaba.arch.i<JSONObject>> d0Var = this$0.f22058a2;
        d0Var.m(iVar);
        d0Var.o(source);
        if (kotlin.jvm.internal.i.a(iVar.f11436a, com.alibaba.arch.h.f11431d)) {
            JSONObject jSONObject2 = (JSONObject) iVar.f11437b;
            String string3 = null;
            JSONArray jSONArray = jSONObject2 != null ? jSONObject2.getJSONArray("assignSuccessList") : null;
            e0<String> e0Var = this$0.f22065c2;
            if (jSONArray != null && !jSONArray.isEmpty()) {
                String string4 = jSONObject2.getString(ModelConstant.KEY_TIPS);
                if (string4 != null && string4.length() != 0) {
                    e0Var.m(string4);
                }
                this$0.g4();
                m1(this$0);
                return;
            }
            JSONArray jSONArray2 = jSONObject2 != null ? jSONObject2.getJSONArray("assignFailList") : null;
            if (jSONObject2 == null || (string2 = jSONObject2.getString(ModelConstant.KEY_TIPS)) == null) {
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

    public static void U0(AIProductDetailViewModel this$0, LiveData source, AIProductDetailViewModel$executeAddCart$1 aIProductDetailViewModel$executeAddCart$1, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129670198")) {
            iSurgeon.surgeon$dispatch("129670198", new Object[]{this$0, source, aIProductDetailViewModel$executeAddCart$1, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        kotlin.jvm.internal.i.f(source, "$source");
        this$0.R0.m(Boolean.FALSE);
        d0<com.alibaba.arch.i<JSONObject>> d0Var = this$0.f22058a2;
        d0Var.m(iVar);
        d0Var.o(source);
        try {
            Result.m197constructorimpl(aIProductDetailViewModel$executeAddCart$1.invoke());
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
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
    public static final void W0(AIProductDetailViewModel aIProductDetailViewModel, JSONObject jSONObject, String str, boolean z12) {
        JSONObject jSONObject2;
        Object objM197constructorimpl;
        String string;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String string2;
        String string3;
        JSONObject jSONObject5;
        aIProductDetailViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1725590155")) {
            iSurgeon.surgeon$dispatch("-1725590155", new Object[]{aIProductDetailViewModel, jSONObject, str, Boolean.valueOf(z12)});
            return;
        }
        JSONObject jSONObject6 = jSONObject.getJSONObject(ProtocolConst.KEY_GLOBAL);
        JSONObject jSONObject7 = jSONObject6 != null ? jSONObject6.getJSONObject("bizContext") : null;
        String string4 = jSONObject7 != null ? jSONObject7.getString("currentTab") : null;
        if (string4 == null || string4.length() == 0 || aIProductDetailViewModel.W.length() <= 0 || string4.equals(aIProductDetailViewModel.W)) {
            if (z12) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1915937538") ? ((Boolean) iSurgeon2.surgeon$dispatch("1915937538", new Object[]{aIProductDetailViewModel, jSONObject})).booleanValue() : FindSimilarUnavailableParser.f23169a.b(jSONObject)) {
                    aIProductDetailViewModel.F1.m(Long.valueOf(System.nanoTime()));
                }
            }
            JSONObject jSONObject8 = jSONObject7 != null ? jSONObject7.getJSONObject("localSyncInfo") : null;
            String string5 = jSONObject7 != null ? jSONObject7.getString("selectedSkuId") : null;
            y50.c cVar = y50.c.f73822a;
            JSONArray jSONArrayB = cVar.b(jSONObject, aIProductDetailViewModel.f22108y1);
            JSONObject jSONObjectA = cVar.a(jSONObject, aIProductDetailViewModel.f22108y1);
            if (jSONObjectA != null && (jSONObject5 = jSONObjectA.getJSONObject("navigateInfo")) != null) {
                aIProductDetailViewModel.f22096s1 = jSONObject5;
            }
            aIProductDetailViewModel.f22066d.I(jSONObject8, string5, jSONArrayB);
            if (jSONObject8 != null && (string3 = jSONObject8.getString("pdp2pdpParam")) != null) {
                if (!(string3.length() > 0)) {
                    string3 = null;
                }
                if (string3 != null) {
                    aIProductDetailViewModel.f22093q1 = string3;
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
                    objM197constructorimpl = Result.m197constructorimpl(jSONObject2);
                } catch (Throwable th2) {
                    objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
                }
            } else {
                jSONObject2 = null;
                objM197constructorimpl = Result.m197constructorimpl(jSONObject2);
            }
            if (Result.m203isFailureimpl(objM197constructorimpl)) {
                objM197constructorimpl = null;
            }
            JSONObject jSONObject10 = (JSONObject) objM197constructorimpl;
            if (jSONObject10 != null) {
                aIProductDetailViewModel.f22098t1 = jSONObject10;
            }
            JSONObject jSONObjectD = aIProductDetailViewModel.F.d();
            com.aliexpress.android.moduleaidetail.usecase.sku.a.f22039a.a(jSONObjectD, jSONObject7);
            if (jSONObject7 != null && (string2 = jSONObject7.getString("bottomBarType")) != null) {
                if (!(string2.length() > 0)) {
                    string2 = null;
                }
                if (string2 != null && jSONObjectD != null) {
                    jSONObjectD.put("bottomBarType", (Object) string2);
                }
            }
            if (jSONObjectD != null) {
                jSONObjectD.put("footRibbonInfo", (Object) (jSONObject7 != null ? jSONObject7.getString("footRibbonInfo") : null));
            }
            if (string5 != null) {
                if (!(string5.length() > 0)) {
                    string5 = null;
                }
                if (string5 != null && jSONObjectD != null) {
                    jSONObjectD.put("selectedSkuId", (Object) string5);
                }
            }
            String string6 = (jSONObject7 == null || (jSONObject4 = jSONObject7.getJSONObject("bottomBarExtraInfo")) == null) ? null : jSONObject4.getString("cartLayer");
            if (jSONObjectD != null && (jSONObject3 = jSONObjectD.getJSONObject("bottomBarExtraInfo")) != null) {
                jSONObject3.put("cartLayer", (Object) string6);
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
            aIProductDetailViewModel.f22095s.m(new y50.j.b("Stream downgrade already attempted", null));
            return;
        }
        aIProductDetailViewModel.r1 = true;
        aIProductDetailViewModel.A = null;
        y50.i iVar = aIProductDetailViewModel.f22100u1;
        if (iVar == null) {
            return;
        }
        aIProductDetailViewModel.R3(iVar);
    }

    public static final void Y0(AIProductDetailViewModel aIProductDetailViewModel, boolean z12) {
        aIProductDetailViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2043377554")) {
            iSurgeon.surgeon$dispatch("-2043377554", new Object[]{aIProductDetailViewModel, Boolean.valueOf(z12)});
            return;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("productId", aIProductDetailViewModel.F2());
            ke.i.F("Page_Detail", z12 ? "AddWishList" : "DetailDeleteWishlist", linkedHashMap);
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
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
        HashMap mapG = i0.g(new Pair(NWFullTracePlugin.FullTraceJSParam.TRACE_ID, str));
        e0<HashMap<String, String>> e0Var = aIProductDetailViewModel.T0;
        HashMap<String, String> mapD = e0Var.d();
        if (mapD == null) {
            mapD = new HashMap<>();
        }
        mapD.putAll(mapG);
        e0Var.m(mapD);
        e0<HashMap<String, String>> e0Var2 = aIProductDetailViewModel.U0;
        HashMap<String, String> mapD2 = e0Var2.d();
        if (mapD2 == null) {
            mapD2 = new HashMap<>();
        }
        mapD2.putAll(mapG);
        e0Var2.m(mapD2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    public static void m1(AIProductDetailViewModel aIProductDetailViewModel) {
        String strF;
        JSONObject jSONObject;
        AdjustTriggerType triggerType = AdjustTriggerType.ChangeSku;
        aIProductDetailViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "32477327")) {
            iSurgeon.surgeon$dispatch("32477327", new Object[]{aIProductDetailViewModel, triggerType});
            return;
        }
        kotlin.jvm.internal.i.f(triggerType, "triggerType");
        y50.e eVarD = aIProductDetailViewModel.f22056a.d();
        if (eVarD == null) {
            return;
        }
        SkuStateManager skuStateManager = aIProductDetailViewModel.f22066d;
        String strN = skuStateManager.n();
        String strL = eVarD.l();
        if (strN != null) {
            JSONObject jSONObjectD = aIProductDetailViewModel.F.d();
            strF = skuStateManager.f((jSONObjectD == null || (jSONObject = jSONObjectD.getJSONObject("localSyncInfo")) == null) ? null : jSONObject.getJSONArray("skuPathList"));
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
        y50.i iVar = aIProductDetailViewModel.f22100u1;
        String strM = iVar != null ? iVar.m() : null;
        y50.i iVar2 = aIProductDetailViewModel.f22100u1;
        String strF0 = iVar2 != null ? iVar2.f0() : null;
        y50.i iVar3 = aIProductDetailViewModel.f22100u1;
        String strB0 = iVar3 != null ? iVar3.b0() : null;
        String str = aIProductDetailViewModel.I;
        Integer numD = skuStateManager.s().d();
        if (numD == null) {
            numD = 1;
        }
        G1(aIProductDetailViewModel, new com.aliexpress.android.moduleaidetail.usecase.sku.b(strL, eVarD, triggerType, strN, strF, strM, strF0, strB0, null, str, numD.intValue(), aIProductDetailViewModel.f22089o1, aIProductDetailViewModel.f22093q1, aIProductDetailViewModel.m3()), "asyncUpdate", 8);
    }

    public static com.aliexpress.android.moduleaidetail.viewmodel.bottombar.h p1(AIProductDetailViewModel aIProductDetailViewModel, String str, String str2, int i12) {
        String str3;
        String strG;
        String strS;
        String strP = null;
        String strF = (i12 & 1) != 0 ? null : str;
        String strValueOf = (i12 & 2) != 0 ? null : str2;
        boolean z12 = (i12 & 4) != 0;
        boolean z13 = (i12 & 8) == 0;
        aIProductDetailViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-185991986")) {
            return (com.aliexpress.android.moduleaidetail.viewmodel.bottombar.h) iSurgeon.surgeon$dispatch("-185991986", new Object[]{aIProductDetailViewModel, strF, strValueOf, Boolean.valueOf(z12), Boolean.valueOf(z13)});
        }
        SkuStateManager skuStateManager = aIProductDetailViewModel.f22066d;
        c60.c cVarD = skuStateManager.v().d();
        y50.i iVar = aIProductDetailViewModel.f22100u1;
        String str4 = (iVar == null || (strS = iVar.s()) == null || strS.length() <= 0 || (z12 && !z.f23194a.a())) ? null : strS;
        String strF2 = aIProductDetailViewModel.F2();
        if (strF != null) {
            str3 = strF;
        } else if (cVarD != null) {
            strF = cVarD.f();
            str3 = strF;
        } else {
            str3 = null;
        }
        if (strValueOf == null) {
            Integer numD = skuStateManager.s().d();
            if (numD == null) {
                numD = 1;
            }
            strValueOf = String.valueOf(numD.intValue());
        }
        String str5 = strValueOf;
        if (iVar == null || (strG = iVar.g()) == null) {
            strG = "";
        }
        String str6 = strG;
        boolean zD = com.aliexpress.android.moduleaidetail.ui.bottombar.p.f21181a.d(aIProductDetailViewModel.F.d());
        if (z13 && iVar != null) {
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
        JSONObject jSONObjectD = this.F.d();
        JSONObject jSONObject = jSONObjectD != null ? jSONObjectD.getJSONObject("packageDTO") : null;
        SkuStateManager skuStateManager = this.f22066d;
        c60.c cVarD = skuStateManager.v().d();
        Integer numD = skuStateManager.s().d();
        if (numD == null) {
            numD = 1;
        }
        int iIntValue = numD.intValue();
        int iH = cVarD != null ? cVarD.h() : 0;
        Integer numD2 = skuStateManager.q().d();
        if (numD2 == null) {
            numD2 = -1;
        }
        int iIntValue2 = numD2.intValue();
        String strF2 = F2();
        ProductShippingInfoVO productShippingInfoVO = new ProductShippingInfoVO();
        productShippingInfoVO.productId = strF2;
        productShippingInfoVO.processingTime = jSONObject != null ? jSONObject.getString("processingTime") : null;
        productShippingInfoVO.buyingUnit = jSONObject != null ? kotlin.jvm.internal.i.a(jSONObject.getBoolean(kg0.a.PARA_FROM_SELLBYLOT), Boolean.TRUE) : false ? "lot" : "";
        ProductDetail.PackageInfo packageInfo = new ProductDetail.PackageInfo();
        Integer integer = jSONObject != null ? jSONObject.getInteger("height") : null;
        packageInfo.height = integer == null ? 0 : integer.intValue();
        Integer integer2 = jSONObject != null ? jSONObject.getInteger("length") : null;
        packageInfo.length = integer2 == null ? 0 : integer2.intValue();
        Integer integer3 = jSONObject != null ? jSONObject.getInteger("width") : null;
        packageInfo.width = integer3 == null ? 0 : integer3.intValue();
        Float f12 = jSONObject != null ? jSONObject.getFloat("weight") : null;
        packageInfo.weight = f12 == null ? 0.0f : f12.floatValue();
        productShippingInfoVO.packageInfo = packageInfo;
        AEApp aEApp = com.aidc.immortal.a.f8351a;
        SharedPreferences sharedPreferences = aEApp != null ? aEApp.getSharedPreferences("detail_working_day", 0) : null;
        int i12 = sharedPreferences != null ? sharedPreferences.getInt("workingDayViewCount", 0) : 0;
        Bundle bundle = new Bundle();
        bundle.putString(CommonConstant.KEY_CARRIER_ID, str2);
        bundle.putInt("quantity", iIntValue);
        bundle.putInt("maxLimit", iH);
        bundle.putInt("quantityMax", iIntValue2);
        bundle.putInt("fromPageId", 1);
        bundle.putString("ext", str);
        bundle.putBoolean("isAEPlus", true);
        bundle.putBoolean("usingNewDXShipping", true);
        bundle.putSerializable("extra_shipping_info", productShippingInfoVO);
        bundle.putBoolean("useNewRenderApi", false);
        bundle.putInt("workingDayViewCount", i12);
        return bundle;
    }

    public final long A2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1694211860") ? ((Long) iSurgeon.surgeon$dispatch("1694211860", new Object[]{this})).longValue() : this.B;
    }

    public final void A3(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-121636557")) {
            iSurgeon.surgeon$dispatch("-121636557", new Object[]{this, Integer.valueOf(i12)});
        } else {
            if (i12 < 0) {
                return;
            }
            this.H.m(new a60.d(i12, System.nanoTime(), false));
        }
    }

    public final void A4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "239620464")) {
            iSurgeon.surgeon$dispatch("239620464", new Object[]{this});
        } else {
            this.f22057a1.m(Long.valueOf(System.nanoTime()));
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
        c70.b bVar = this.f22074h;
        if (bVar != null) {
            y50.i iVar = this.f22100u1;
            bVar.d(jSONObject, iVar != null ? iVar.e0() : null);
        }
    }

    public final void B4(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "759170533")) {
            iSurgeon.surgeon$dispatch("759170533", new Object[]{this, "marketingInfo.availableDiscount", jSONObject});
            return;
        }
        JSONObject jSONObjectD = this.F.d();
        if (jSONObjectD == null) {
            return;
        }
        List listM = w.M("marketingInfo.availableDiscount", new String[]{TrackImpl.PARAM_INTERNAL_SPM_SPLIT}, 0, 6);
        int size = listM.size() - 1;
        for (int i12 = 0; i12 < size; i12++) {
            jSONObjectD = jSONObjectD.getJSONObject((String) listM.get(i12));
            if (jSONObjectD == null) {
                return;
            }
        }
        jSONObjectD.put(y.P(listM), jSONObject);
        A4();
    }

    public final boolean C1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "685643847")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("685643847", new Object[]{this})).booleanValue();
        }
        SkuStateManager skuStateManager = this.f22066d;
        c60.c cVarD = skuStateManager.v().d();
        if (cVarD == null) {
            return false;
        }
        Integer numD = skuStateManager.s().d();
        if (numD == null) {
            numD = 1;
        }
        return numD.intValue() <= cVarD.h();
    }

    @NotNull
    public final LiveData<Integer> C2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1423241280") ? (LiveData) iSurgeon.surgeon$dispatch("-1423241280", new Object[]{this}) : this.f22066d.q();
    }

    public final void C3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "410221119")) {
            iSurgeon.surgeon$dispatch("410221119", new Object[]{this});
            return;
        }
        c70.b bVar = this.f22074h;
        if (bVar != null) {
            bVar.f();
        }
    }

    public final void C4(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1926745493")) {
            iSurgeon.surgeon$dispatch("1926745493", new Object[]{this, str});
        } else {
            this.f22089o1 = str;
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
        LinkedHashMap linkedHashMapK = i0.k(new Pair("productId", str), new Pair(Constants.PARAM_OUTER_SPM_CNT, "a1z65.detail.0.0"), new Pair(Constants.PARAM_OUTER_SPM_URL, this.N), new Pair("spm-pre", this.M), new Pair("page", "Page_Detail"));
        this.S = linkedHashMapK;
        LinkedHashMap linkedHashMap = this.O;
        if (linkedHashMap != null) {
            linkedHashMapK.putAll(linkedHashMap);
        }
        y50.i iVar = this.f22100u1;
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
        y50.i iVarA = y50.i.a(iVar, str, sourceType, null, null, null, str2, null, levelOneExtF, -8388619, AHEWidgetNode.MEASURED_SIZE_MASK);
        this.f22100u1 = iVarA;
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
        SkuStateManager skuStateManager = this.f22066d;
        String strN = skuStateManager.n();
        if (strN == null || (eVarD = this.f22056a.d()) == null) {
            return;
        }
        String strL = eVarD.l();
        AdjustTriggerType adjustTriggerType = AdjustTriggerType.SwitchShippingMethod;
        JSONObject jSONObjectD = this.F.d();
        String strF = skuStateManager.f((jSONObjectD == null || (jSONObject = jSONObjectD.getJSONObject("localSyncInfo")) == null) ? null : jSONObject.getJSONArray("skuPathList"));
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
        y50.i iVar = this.f22100u1;
        String strM = iVar != null ? iVar.m() : null;
        y50.i iVar2 = this.f22100u1;
        String strF0 = iVar2 != null ? iVar2.f0() : null;
        y50.i iVar3 = this.f22100u1;
        String strB0 = iVar3 != null ? iVar3.b0() : null;
        Integer numD = skuStateManager.s().d();
        if (numD == null) {
            numD = 1;
        }
        G1(this, new com.aliexpress.android.moduleaidetail.usecase.sku.b(strL, eVarD, adjustTriggerType, strN, strF, strM, strF0, strB0, null, str, numD.intValue(), this.f22089o1, this.f22093q1, m3()), "onShippingMethodChanged", 12);
    }

    public final void E1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-34398799")) {
            iSurgeon.surgeon$dispatch("-34398799", new Object[]{this});
            return;
        }
        c70.b bVar = this.f22074h;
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
        this.f22077i1 = true;
        f4(true);
        this.f22079j1 = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2090943113")) {
            iSurgeon2.surgeon$dispatch("-2090943113", new Object[]{this});
        } else {
            this.f22069e1.m(Long.valueOf(System.nanoTime()));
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
        int i12;
        int iIntValue;
        JSONObject jSONObjectD;
        y50.i iVar;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        c60.c cVar;
        String string;
        Object objM197constructorimpl;
        SelectedShippingInfo selectedShippingInfo;
        String selectedShippingCode;
        String string2;
        z zVar;
        String strG;
        SelectedShippingInfo selectedShippingInfo2;
        String str;
        String strW;
        String strI;
        boolean z12;
        String string3;
        String string4;
        String string5;
        boolean z13;
        JSONObject jSONObject4;
        final ?? r6;
        ISurgeon iSurgeon;
        String string6;
        Object objM197constructorimpl2;
        Boolean bool;
        String string7;
        Object objM197constructorimpl3;
        Object obj;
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
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        String strF2;
        Long lI;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "978769924")) {
            iSurgeon2.surgeon$dispatch("978769924", new Object[]{this, aVar, num, fragmentActivity});
            return;
        }
        String strF3 = F2();
        if (strF3 != null && C1()) {
            SkuStateManager skuStateManager = this.f22066d;
            c60.c cVarD = skuStateManager.v().d();
            long jLongValue = (cVarD == null || (strF2 = cVarD.f()) == null || (lI = s.i(strF2)) == null) ? 0L : lI.longValue();
            String strD = cVarD != null ? cVarD.d() : null;
            int iH = cVarD != null ? cVarD.h() : 0;
            boolean zC = cVarD != null ? cVarD.c() : true;
            try {
                if (num == null) {
                    Integer numD = skuStateManager.s().d();
                    if (numD != null) {
                        iIntValue = numD.intValue();
                    } else {
                        i12 = 1;
                    }
                    Integer numD2 = skuStateManager.q().d();
                    jSONObjectD = this.F.d();
                    iVar = this.f22100u1;
                    if (jSONObjectD != null) {
                        jSONObject = jSONObjectD.getJSONObject("bottomBarExtraInfo");
                    } else {
                        jSONObject = null;
                    }
                    if (jSONObjectD != null) {
                        jSONObject2 = jSONObjectD.getJSONObject("i18n");
                    } else {
                        jSONObject2 = null;
                    }
                    if (jSONObjectD != null) {
                        jSONObject3 = jSONObjectD.getJSONObject("pdpCartParams");
                    } else {
                        jSONObject3 = null;
                    }
                    if (jSONObjectD == null && (jSONObject6 = jSONObjectD.getJSONObject("pdpCartSkuParams")) != null) {
                        cVar = cVarD;
                        JSONObject jSONObject7 = jSONObject6.getJSONObject(String.valueOf(jLongValue));
                        string = jSONObject7 != null ? jSONObject7.getString("customizeInfoId") : null;
                        if (string != null && string.length() != 0 && jSONObject3 != null) {
                            jSONObject3.put("customizeInfoId", (Object) string);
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
                        if (jSONObjectD != null) {
                            string9 = jSONObjectD.getString("buriedData");
                        } else {
                            string9 = null;
                        }
                        linkedHashMap.put("buriedData", string9);
                        if (jSONObjectD != null || (jSONObject5 = jSONObjectD.getJSONObject("itemInfo")) == null) {
                            string10 = null;
                        } else {
                            string10 = jSONObject5.getString("topCategoryId");
                        }
                        linkedHashMap.put("topCategoryId", string10);
                        linkedHashMap.put("spm-pre", this.M);
                        linkedHashMap.put(Constants.PARAM_OUTER_SPM_URL, this.N);
                        if (iVar != null && (strD0 = iVar.d0()) != null) {
                            if (strD0.length() <= 0) {
                                strD0 = null;
                            }
                            if (strD0 != null) {
                                linkedHashMap.put(JTrackParams.TRACK_PARAMS, strD0);
                            }
                        }
                        objM197constructorimpl = Result.m197constructorimpl(new org.json.JSONObject(linkedHashMap));
                        if (Result.m203isFailureimpl(objM197constructorimpl)) {
                            objM197constructorimpl = null;
                        }
                        org.json.JSONObject jSONObject8 = (org.json.JSONObject) objM197constructorimpl;
                        selectedShippingInfo = this.J;
                        if (selectedShippingInfo != null || (selectedShippingCode = selectedShippingInfo.getSelectedShippingCode()) == null) {
                            selectedShippingCode = "";
                        }
                        if (jSONObjectD != null) {
                            string2 = jSONObjectD.getString("customScene");
                        } else {
                            string2 = null;
                        }
                        zVar = z.f23194a;
                        String strQ = zVar.Q(jSONObjectD);
                        if (iVar != null || (strG = iVar.g()) == null) {
                            strG = "";
                        }
                        String str3 = selectedShippingCode;
                        selectedShippingInfo2 = this.J;
                        if (selectedShippingInfo2 != null || (selectedShippingCode2 = selectedShippingInfo2.getSelectedShippingCode()) == null) {
                            str = "";
                        } else {
                            str = selectedShippingCode2;
                        }
                        String strD2 = skuStateManager.p().d();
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
                        if (zVar.e1() || com.aliexpress.android.moduleaidetail.ui.bottombar.p.f21181a.b(jSONObjectD)) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (jSONObject2 != null) {
                            string3 = jSONObject2.getString("sku_out_of_stock");
                        } else {
                            string3 = null;
                        }
                        if (jSONObject2 != null) {
                            string4 = jSONObject2.getString("detail_sku_stock_hint");
                        } else {
                            string4 = null;
                        }
                        if (jSONObject2 != null) {
                            string5 = jSONObject2.getString("sku_limit_per_id_toast");
                        } else {
                            string5 = null;
                        }
                        String str4 = this.M;
                        String str5 = this.N;
                        if (jSONObject3 != null || (string8 = jSONObject3.getString("addCartMutely")) == null) {
                            z13 = false;
                        } else {
                            z13 = Boolean.parseBoolean(string8);
                        }
                        final com.aliexpress.android.moduleaidetail.viewmodel.bottombar.a aVar2 = new com.aliexpress.android.moduleaidetail.viewmodel.bottombar.a(strF3, jLongValue, strD, i12, str3, string2, strQ, strG, str, jSONObject3, strD2, strW, strI, z12, str4, str5, z13, jSONObject8, iH, zC, numD2, string3, string4, string5);
                        if (jSONObject != null) {
                            jSONObject4 = jSONObject.getJSONObject("assignCouponInfo");
                        } else {
                            jSONObject4 = null;
                        }
                        r6 = new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$executeAddCart$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kv1.a
                            public /* bridge */ /* synthetic */ l invoke() {
                                invoke2();
                                return l.f58020a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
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
                            iSurgeon.surgeon$dispatch("2061508528", new Object[]{this, jSONObject4, r6});
                            return;
                        }
                        if (jSONObject4 != null) {
                            try {
                                string6 = jSONObject4.getString("needAssignCoupon");
                            } catch (Throwable th2) {
                                objM197constructorimpl2 = Result.m197constructorimpl(kotlin.g.a(th2));
                            }
                        } else {
                            string6 = null;
                        }
                        objM197constructorimpl2 = Result.m197constructorimpl(Boolean.valueOf(kotlin.jvm.internal.i.a(string6, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)));
                        bool = Boolean.FALSE;
                        if (Result.m203isFailureimpl(objM197constructorimpl2)) {
                            objM197constructorimpl2 = bool;
                        }
                        if (!((Boolean) objM197constructorimpl2).booleanValue()) {
                            try {
                                Result.m197constructorimpl(r6.invoke());
                                return;
                            } catch (Throwable th3) {
                                Result.m197constructorimpl(kotlin.g.a(th3));
                                return;
                            }
                        }
                        if (jSONObject4 != null) {
                            try {
                                string7 = jSONObject4.getString("bizExtension");
                            } catch (Throwable th4) {
                                objM197constructorimpl3 = Result.m197constructorimpl(kotlin.g.a(th4));
                            }
                        } else {
                            string7 = null;
                        }
                        objM197constructorimpl3 = Result.m197constructorimpl(string7);
                        if (Result.m203isFailureimpl(objM197constructorimpl3)) {
                            obj = null;
                        } else {
                            obj = objM197constructorimpl3;
                        }
                        str2 = (String) obj;
                        if (str2 == null && !w.E(str2)) {
                            this.R0.m(Boolean.TRUE);
                            final LiveData<com.alibaba.arch.i<JSONObject>> liveDataA = this.f22082l.a(str2);
                            this.f22058a2.n(liveDataA, new f0() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.a
                                @Override // androidx.p004lifecycle.f0
                                public final void onChanged(Object obj2) {
                                    AIProductDetailViewModel.U0(this.f22126a, liveDataA, r6, (com.alibaba.arch.i) obj2);
                                }
                            });
                            return;
                        } else {
                            try {
                                Result.m197constructorimpl(r6.invoke());
                            } catch (Throwable th5) {
                                Result.m197constructorimpl(kotlin.g.a(th5));
                                return;
                            }
                        }
                    }
                    cVar = cVarD;
                    if (string != null) {
                        jSONObject3.put("customizeInfoId", (Object) string);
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
                    if (jSONObjectD != null) {
                        string9 = jSONObjectD.getString("buriedData");
                    } else {
                        string9 = null;
                    }
                    linkedHashMap.put("buriedData", string9);
                    if (jSONObjectD != null) {
                        string10 = null;
                    } else {
                        string10 = null;
                    }
                    linkedHashMap.put("topCategoryId", string10);
                    linkedHashMap.put("spm-pre", this.M);
                    linkedHashMap.put(Constants.PARAM_OUTER_SPM_URL, this.N);
                    if (iVar != null) {
                        if (strD0.length() <= 0) {
                            strD0 = null;
                        }
                        if (strD0 != null) {
                            linkedHashMap.put(JTrackParams.TRACK_PARAMS, strD0);
                        }
                    }
                    objM197constructorimpl = Result.m197constructorimpl(new org.json.JSONObject(linkedHashMap));
                    if (Result.m203isFailureimpl(objM197constructorimpl)) {
                        objM197constructorimpl = null;
                    }
                    org.json.JSONObject jSONObject9 = (org.json.JSONObject) objM197constructorimpl;
                    selectedShippingInfo = this.J;
                    if (selectedShippingInfo != null) {
                        selectedShippingCode = "";
                    } else {
                        selectedShippingCode = "";
                    }
                    if (jSONObjectD != null) {
                        string2 = jSONObjectD.getString("customScene");
                    } else {
                        string2 = null;
                    }
                    zVar = z.f23194a;
                    String strQ2 = zVar.Q(jSONObjectD);
                    if (iVar != null) {
                        strG = "";
                    } else {
                        strG = "";
                    }
                    String str6 = selectedShippingCode;
                    selectedShippingInfo2 = this.J;
                    if (selectedShippingInfo2 != null) {
                        str = "";
                    } else {
                        str = "";
                    }
                    String strD3 = skuStateManager.p().d();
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
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    if (jSONObject2 != null) {
                        string3 = jSONObject2.getString("sku_out_of_stock");
                    } else {
                        string3 = null;
                    }
                    if (jSONObject2 != null) {
                        string4 = jSONObject2.getString("detail_sku_stock_hint");
                    } else {
                        string4 = null;
                    }
                    if (jSONObject2 != null) {
                        string5 = jSONObject2.getString("sku_limit_per_id_toast");
                    } else {
                        string5 = null;
                    }
                    String str7 = this.M;
                    String str8 = this.N;
                    if (jSONObject3 != null) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    final com.aliexpress.android.moduleaidetail.viewmodel.bottombar.a aVar3 = new com.aliexpress.android.moduleaidetail.viewmodel.bottombar.a(strF3, jLongValue, strD, i12, str6, string2, strQ2, strG, str, jSONObject3, strD3, strW, strI, z12, str7, str8, z13, jSONObject9, iH, zC, numD2, string3, string4, string5);
                    if (jSONObject != null) {
                        jSONObject4 = jSONObject.getJSONObject("assignCouponInfo");
                    } else {
                        jSONObject4 = null;
                    }
                    r6 = new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$executeAddCart$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kv1.a
                        public /* bridge */ /* synthetic */ l invoke() {
                            invoke2();
                            return l.f58020a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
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
                        iSurgeon.surgeon$dispatch("2061508528", new Object[]{this, jSONObject4, r6});
                        return;
                    }
                    if (jSONObject4 != null) {
                        string6 = jSONObject4.getString("needAssignCoupon");
                    } else {
                        string6 = null;
                    }
                    objM197constructorimpl2 = Result.m197constructorimpl(Boolean.valueOf(kotlin.jvm.internal.i.a(string6, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)));
                    bool = Boolean.FALSE;
                    if (Result.m203isFailureimpl(objM197constructorimpl2)) {
                        objM197constructorimpl2 = bool;
                    }
                    if (!((Boolean) objM197constructorimpl2).booleanValue()) {
                        Result.m197constructorimpl(r6.invoke());
                        return;
                    }
                    if (jSONObject4 != null) {
                        string7 = jSONObject4.getString("bizExtension");
                    } else {
                        string7 = null;
                    }
                    objM197constructorimpl3 = Result.m197constructorimpl(string7);
                    if (Result.m203isFailureimpl(objM197constructorimpl3)) {
                        obj = null;
                    } else {
                        obj = objM197constructorimpl3;
                    }
                    str2 = (String) obj;
                    if (str2 == null) {
                    }
                    Result.m197constructorimpl(r6.invoke());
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
                if (jSONObjectD != null) {
                    string9 = jSONObjectD.getString("buriedData");
                } else {
                    string9 = null;
                }
                linkedHashMap.put("buriedData", string9);
                if (jSONObjectD != null) {
                    string10 = null;
                } else {
                    string10 = null;
                }
                linkedHashMap.put("topCategoryId", string10);
                linkedHashMap.put("spm-pre", this.M);
                linkedHashMap.put(Constants.PARAM_OUTER_SPM_URL, this.N);
                if (iVar != null) {
                    if (strD0.length() <= 0) {
                        strD0 = null;
                    }
                    if (strD0 != null) {
                        linkedHashMap.put(JTrackParams.TRACK_PARAMS, strD0);
                    }
                }
                objM197constructorimpl = Result.m197constructorimpl(new org.json.JSONObject(linkedHashMap));
            } catch (Throwable th6) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th6));
            }
            i12 = iIntValue;
            Integer numD3 = skuStateManager.q().d();
            jSONObjectD = this.F.d();
            iVar = this.f22100u1;
            if (jSONObjectD != null) {
                jSONObject = jSONObjectD.getJSONObject("bottomBarExtraInfo");
            } else {
                jSONObject = null;
            }
            if (jSONObjectD != null) {
                jSONObject2 = jSONObjectD.getJSONObject("i18n");
            } else {
                jSONObject2 = null;
            }
            if (jSONObjectD != null) {
                jSONObject3 = jSONObjectD.getJSONObject("pdpCartParams");
            } else {
                jSONObject3 = null;
            }
            if (jSONObjectD == null) {
                cVar = cVarD;
            } else {
                cVar = cVarD;
            }
            if (string != null) {
                jSONObject3.put("customizeInfoId", (Object) string);
            }
            if (Result.m203isFailureimpl(objM197constructorimpl)) {
                objM197constructorimpl = null;
            }
            org.json.JSONObject jSONObject10 = (org.json.JSONObject) objM197constructorimpl;
            selectedShippingInfo = this.J;
            if (selectedShippingInfo != null) {
                selectedShippingCode = "";
            } else {
                selectedShippingCode = "";
            }
            if (jSONObjectD != null) {
                string2 = jSONObjectD.getString("customScene");
            } else {
                string2 = null;
            }
            zVar = z.f23194a;
            String strQ3 = zVar.Q(jSONObjectD);
            if (iVar != null) {
                strG = "";
            } else {
                strG = "";
            }
            String str9 = selectedShippingCode;
            selectedShippingInfo2 = this.J;
            if (selectedShippingInfo2 != null) {
                str = "";
            } else {
                str = "";
            }
            String strD4 = skuStateManager.p().d();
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
                z12 = false;
            } else {
                z12 = false;
            }
            if (jSONObject2 != null) {
                string3 = jSONObject2.getString("sku_out_of_stock");
            } else {
                string3 = null;
            }
            if (jSONObject2 != null) {
                string4 = jSONObject2.getString("detail_sku_stock_hint");
            } else {
                string4 = null;
            }
            if (jSONObject2 != null) {
                string5 = jSONObject2.getString("sku_limit_per_id_toast");
            } else {
                string5 = null;
            }
            String str10 = this.M;
            String str11 = this.N;
            if (jSONObject3 != null) {
                z13 = false;
            } else {
                z13 = false;
            }
            final com.aliexpress.android.moduleaidetail.viewmodel.bottombar.a aVar4 = new com.aliexpress.android.moduleaidetail.viewmodel.bottombar.a(strF3, jLongValue, strD, i12, str9, string2, strQ3, strG, str, jSONObject3, strD4, strW, strI, z12, str10, str11, z13, jSONObject10, iH, zC, numD3, string3, string4, string5);
            if (jSONObject != null) {
                jSONObject4 = jSONObject.getJSONObject("assignCouponInfo");
            } else {
                jSONObject4 = null;
            }
            r6 = new kv1.a<l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$executeAddCart$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kv1.a
                public /* bridge */ /* synthetic */ l invoke() {
                    invoke2();
                    return l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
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
                iSurgeon.surgeon$dispatch("2061508528", new Object[]{this, jSONObject4, r6});
                return;
            }
            if (jSONObject4 != null) {
                string6 = jSONObject4.getString("needAssignCoupon");
            } else {
                string6 = null;
            }
            objM197constructorimpl2 = Result.m197constructorimpl(Boolean.valueOf(kotlin.jvm.internal.i.a(string6, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)));
            bool = Boolean.FALSE;
            if (Result.m203isFailureimpl(objM197constructorimpl2)) {
                objM197constructorimpl2 = bool;
            }
            if (!((Boolean) objM197constructorimpl2).booleanValue()) {
                Result.m197constructorimpl(r6.invoke());
                return;
            }
            if (jSONObject4 != null) {
                string7 = jSONObject4.getString("bizExtension");
            } else {
                string7 = null;
            }
            objM197constructorimpl3 = Result.m197constructorimpl(string7);
            if (Result.m203isFailureimpl(objM197constructorimpl3)) {
                obj = null;
            } else {
                obj = objM197constructorimpl3;
            }
            str2 = (String) obj;
            if (str2 == null) {
            }
            Result.m197constructorimpl(r6.invoke());
        }
    }

    @Nullable
    public final String F2() {
        String strJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1143345377")) {
            return (String) iSurgeon.surgeon$dispatch("1143345377", new Object[]{this});
        }
        y50.i iVar = this.f22100u1;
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
        return InstrumentAPI.support(iSurgeon, "545456048") ? (LiveData) iSurgeon.surgeon$dispatch("545456048", new Object[]{this}) : this.f22066d.s();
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
        this.f22066d.i(str);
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
        return InstrumentAPI.support(iSurgeon, "-1568266309") ? (LiveData) iSurgeon.surgeon$dispatch("-1568266309", new Object[]{this}) : this.f22080k.g();
    }

    @Nullable
    public final c70.b H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1258979681") ? (c70.b) iSurgeon.surgeon$dispatch("-1258979681", new Object[]{this}) : this.f22074h;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    public final void H3(@NotNull String str, @NotNull String str2, @NotNull AdjustTriggerType triggerType) {
        c60.e eVar;
        c60.f fVar;
        y50.e eVarD;
        JSONObject jSONObject;
        List<c60.f> listF;
        Object next;
        Object next2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1703934711")) {
            iSurgeon.surgeon$dispatch("1703934711", new Object[]{this, str, str2, triggerType});
            return;
        }
        kotlin.jvm.internal.i.f(triggerType, "triggerType");
        SkuStateManager skuStateManager = this.f22066d;
        List<c60.e> listD = skuStateManager.C().d();
        if (listD != null) {
            Iterator<T> it = listD.iterator();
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
        boolean z12 = this.f22079j1;
        this.f22079j1 = false;
        if (fVar == null || !fVar.o() || !zD || fVar.d() || z12) {
            skuStateManager.W(str, str2, zD, z12);
            z4();
            String strN = skuStateManager.n();
            if (strN == null || (eVarD = this.f22056a.d()) == null) {
                return;
            }
            String strL = eVarD.l();
            JSONObject jSONObjectD = this.F.d();
            String strF = skuStateManager.f((jSONObjectD == null || (jSONObject = jSONObjectD.getJSONObject("localSyncInfo")) == null) ? null : jSONObject.getJSONArray("skuPathList"));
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
            y50.i iVar = this.f22100u1;
            String strM = iVar != null ? iVar.m() : null;
            y50.i iVar2 = this.f22100u1;
            String strF0 = iVar2 != null ? iVar2.f0() : null;
            y50.i iVar3 = this.f22100u1;
            String strB0 = iVar3 != null ? iVar3.b0() : null;
            String str3 = strF;
            String str4 = strF0;
            String str5 = this.I;
            Integer numD = skuStateManager.s().d();
            if (numD == null) {
                numD = 1;
            }
            G1(this, new com.aliexpress.android.moduleaidetail.usecase.sku.b(strL, eVarD, triggerType, strN, str3, strM, str4, strB0, null, str5, numD.intValue(), this.f22089o1, this.f22093q1, m3()), "onSkuPropertyToggled", 4);
        }
    }

    @NotNull
    public final LiveData<String> I1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1413147586") ? (LiveData) iSurgeon.surgeon$dispatch("-1413147586", new Object[]{this}) : this.f22080k.h();
    }

    @NotNull
    public final LiveData<Long> I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "863815988") ? (LiveData) iSurgeon.surgeon$dispatch("863815988", new Object[]{this}) : this.f22060b1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a7  */
    public final void I3(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        String strF0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-365445974")) {
            iSurgeon.surgeon$dispatch("-365445974", new Object[]{this, str, str2, str3});
            return;
        }
        e60.a.f51931d.c();
        y50.i iVar = this.f22100u1;
        y50.i iVar2 = iVar == null ? new y50.i((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -1, 33554431) : iVar;
        if (str2 == null) {
            strF0 = iVar2.f0();
        } else {
            strF0 = str2.length() > 0 ? str2 : null;
            if (strF0 == null) {
                strF0 = iVar2.f0();
            }
        }
        this.f22100u1 = y50.i.a(iVar2, null, null, str, strF0, str3 == null ? iVar2.b0() : str3, null, null, null, -114689, 33554431);
        LinkedHashMap linkedHashMap = this.f22102v1;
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
        return InstrumentAPI.support(iSurgeon, "1200623397") ? ((Boolean) iSurgeon.surgeon$dispatch("1200623397", new Object[]{this})).booleanValue() : this.f22091p1;
    }

    public final void J3(@NotNull z50.a item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-494930137")) {
            iSurgeon.surgeon$dispatch("-494930137", new Object[]{this, item});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        JSONObject jSONObjectL = item.l("remindMeInfo");
        this.L1.m(Boolean.valueOf(!kotlin.jvm.internal.i.a(jSONObjectL != null ? jSONObjectL.getString("remindMe") : null, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)));
        this.f22091p1 = true;
    }

    @NotNull
    public final com.aliexpress.android.moduleaidetail.viewmodel.bottombar.c K1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1215559671") ? (com.aliexpress.android.moduleaidetail.viewmodel.bottombar.c) iSurgeon.surgeon$dispatch("-1215559671", new Object[]{this}) : this.f22080k;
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

    public final void L3(@NotNull String productId, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-27426679")) {
            iSurgeon.surgeon$dispatch("-27426679", new Object[]{this, productId, str});
            return;
        }
        kotlin.jvm.internal.i.f(productId, "productId");
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "preRequestAnotherTab", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        if (config != null ? Boolean.parseBoolean(config) : true) {
            JSONObject jSONObjectD = this.F.d();
            if ((jSONObjectD != null ? kotlin.jvm.internal.i.a(jSONObjectD.getBoolean("preLoadTab"), Boolean.TRUE) : false) && !this.f22063c0 && this.Y == null && !this.C0) {
                this.f22063c0 = true;
                y50.i iVar = this.f22100u1;
                String strW = iVar != null ? iVar.W() : null;
                y50.i iVar2 = this.f22100u1;
                this.f22056a.b(o1(productId, str, strW, iVar2 != null ? iVar2.d() : null), this.f22089o1, this.f22093q1, new a());
            }
        }
    }

    public final boolean M1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543588471")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("543588471", new Object[]{this})).booleanValue();
        }
        boolean z12 = this.Y1;
        this.Y1 = false;
        return z12;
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
        boolean z12;
        String strE5;
        boolean z13;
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
            String strC = y50.f.f73848a.c(str, z.f23194a.J0());
            if (strC == null) {
                kotlin.jvm.internal.i.e(uri, "uri");
                strC = e3(uri, intent, "productId", "");
            }
            kotlin.jvm.internal.i.e(uri, "uri");
            String strE6 = e3(uri, intent, "source", "");
            String strE7 = e3(uri, intent, "sourceType", "");
            String strE8 = e3(uri, intent, ModelConstant.SPM, "");
            String strE9 = e3(uri, intent, WidgetConstant.CHANNEL, "");
            String strE10 = e3(uri, intent, kg0.a.PARA_FROM_PROMOTION_ID, "");
            String strE11 = e3(uri, intent, "compareFields", "");
            String strE12 = e3(uri, intent, "extRequestParams", "");
            String strE13 = e3(uri, intent, "preselectSkuId", "");
            String strE14 = e3(uri, intent, "preselectLogisticsCompany", "");
            String strE15 = e3(uri, intent, "preselectLogisticsGroup", "");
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
                String strE24 = e3(uri, intent, "pdp_ext_f", "");
                String strE25 = e3(uri, intent, "targetPage", null);
                String str5 = str3;
                String strE26 = e3(uri, intent, "miniEntryPool", null);
                String strE27 = e3(uri, intent, SellerStoreActivity.INVITATION_CODE, null);
                String strE28 = e3(uri, intent, "promotionType", "");
                String strE29 = e3(uri, intent, "actId", "");
                strE3 = e3(uri, intent, "requestId", "");
                if (strE3 == null) {
                    strE3 = "N/A";
                }
                String str6 = strE3;
                String strE30 = e3(uri, intent, "quantity", null);
                String strE31 = e3(uri, intent, "selectedPropValueIds", null);
                String strE32 = e3(uri, intent, AEPop.POP_BROADCAST_EVENT_ID, null);
                String strE33 = e3(uri, intent, "fromPageHash", null);
                String strE34 = e3(uri, intent, FalcoSpanLayer.BUSINESS, null);
                strE4 = e3(uri, intent, "hideQuantity", null);
                if (strE4 != null) {
                    z12 = Boolean.parseBoolean(strE4);
                } else {
                    z12 = false;
                }
                strE5 = e3(uri, intent, "hideShipping", null);
                if (strE5 != null) {
                    z13 = Boolean.parseBoolean(strE5);
                } else {
                    z13 = false;
                }
                String strE35 = e3(uri, intent, "disableAddWhenInvalid", null);
                str4 = null;
                iVar = new y50.i(str, strC, strE6, strE7, strE8, strE9, strE10, strE11, strE12, str2, strE14, strE15, strE16, strE17, strE18, strE19, strE20, strE21, strE22, strE23, str5, stringExtra, strE24, strE25, strE26, strE27, strE28, strE29, str6, strE30, strE31, strE33, strE34, strE32, z12, z13, strE35 != null ? Boolean.parseBoolean(strE35) : false, e3(uri, intent, "pvid", null), e3(uri, intent, "scm-cnt", null), e3(uri, intent, "scm-url", null), e3(uri, intent, SellerStoreActivity.FOCUS_TYPE, null), e3(uri, intent, CartConst.PAGE_FROM, null), e3(uri, intent, "md", null), e3(uri, intent, "tid", null), e3(uri, intent, SellerStoreActivity.SRC_SNS, null), e3(uri, intent, "_t", null), e3(uri, intent, SellerStoreActivity.BUSINESS_TYPE, null), e3(uri, intent, SellerStoreActivity.SPREAD_TYPE, null), e3(uri, intent, "customShareIcon", null), e3(uri, intent, JTrackParams.TRACK_PARAMS, null), e3(uri, intent, "pdp_cdi", null), e3(uri, intent, "combineBizType", null), e3(uri, intent, "_launchTID", null), e3(uri, intent, "src", null), (String) null, ZCacheGlobal.ZCacheFeatureDisableIncrement, 25165824);
            }
            str3 = queryParameter;
            String stringExtra2 = intent.getStringExtra("pdp_npi");
            String strE210 = e3(uri, intent, "pdp_ext_f", "");
            String strE211 = e3(uri, intent, "targetPage", null);
            String str7 = str3;
            String strE212 = e3(uri, intent, "miniEntryPool", null);
            String strE213 = e3(uri, intent, SellerStoreActivity.INVITATION_CODE, null);
            String strE214 = e3(uri, intent, "promotionType", "");
            String strE215 = e3(uri, intent, "actId", "");
            strE3 = e3(uri, intent, "requestId", "");
            if (strE3 == null) {
                strE3 = "N/A";
            }
            String str8 = strE3;
            String strE36 = e3(uri, intent, "quantity", null);
            String strE37 = e3(uri, intent, "selectedPropValueIds", null);
            String strE38 = e3(uri, intent, AEPop.POP_BROADCAST_EVENT_ID, null);
            String strE39 = e3(uri, intent, "fromPageHash", null);
            String strE310 = e3(uri, intent, FalcoSpanLayer.BUSINESS, null);
            strE4 = e3(uri, intent, "hideQuantity", null);
            if (strE4 != null) {
                z12 = Boolean.parseBoolean(strE4);
            } else {
                z12 = false;
            }
            strE5 = e3(uri, intent, "hideShipping", null);
            if (strE5 != null) {
                z13 = Boolean.parseBoolean(strE5);
            } else {
                z13 = false;
            }
            String strE311 = e3(uri, intent, "disableAddWhenInvalid", null);
            if (strE311 != null) {
            }
            str4 = null;
            iVar = new y50.i(str, strC, strE6, strE7, strE8, strE9, strE10, strE11, strE12, str2, strE14, strE15, strE16, strE17, strE18, strE19, strE20, strE21, strE22, strE23, str7, stringExtra2, strE210, strE211, strE212, strE213, strE214, strE215, str8, strE36, strE37, strE39, strE310, strE38, z12, z13, strE311 != null ? Boolean.parseBoolean(strE311) : false, e3(uri, intent, "pvid", null), e3(uri, intent, "scm-cnt", null), e3(uri, intent, "scm-url", null), e3(uri, intent, SellerStoreActivity.FOCUS_TYPE, null), e3(uri, intent, CartConst.PAGE_FROM, null), e3(uri, intent, "md", null), e3(uri, intent, "tid", null), e3(uri, intent, SellerStoreActivity.SRC_SNS, null), e3(uri, intent, "_t", null), e3(uri, intent, SellerStoreActivity.BUSINESS_TYPE, null), e3(uri, intent, SellerStoreActivity.SPREAD_TYPE, null), e3(uri, intent, "customShareIcon", null), e3(uri, intent, JTrackParams.TRACK_PARAMS, null), e3(uri, intent, "pdp_cdi", null), e3(uri, intent, "combineBizType", null), e3(uri, intent, "_launchTID", null), e3(uri, intent, "src", null), (String) null, ZCacheGlobal.ZCacheFeatureDisableIncrement, 25165824);
        }
        this.f22100u1 = iVar;
        String strI = iVar.I();
        if (strI == null || strI.length() <= 0) {
            strI = str4;
        }
        SkuStateManager skuStateManager = this.f22066d;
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
        return InstrumentAPI.support(iSurgeon, "1120629779") ? (y50.i) iSurgeon.surgeon$dispatch("1120629779", new Object[]{this}) : this.f22100u1;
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
    public final void N3(@NotNull String rawJson, @Nullable String str, @Nullable RenderDataType renderDataType) {
        char c12;
        Object objM197constructorimpl;
        char c13;
        RenderDataType renderDataType2;
        JSONObject jSONObject;
        String string;
        JSONObject jSONObject2;
        String string2;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039670765")) {
            iSurgeon.surgeon$dispatch("1039670765", new Object[]{this, rawJson, str, renderDataType});
            return;
        }
        kotlin.jvm.internal.i.f(rawJson, "rawJson");
        y50.c cVar = y50.c.f73822a;
        y50.h hVarC = cVar.c(rawJson, str);
        if (hVarC == null) {
            return;
        }
        y50.b bVarB = this.f22059b.b(hVarC);
        if (bVarB instanceof y50.b.a) {
            return;
        }
        JSONArray jSONArrayB = cVar.b(hVarC.d(), this.f22108y1);
        JSONObject jSONObjectA = cVar.a(hVarC.d(), this.f22108y1);
        if (jSONObjectA != null && (jSONObject3 = jSONObjectA.getJSONObject("navigateInfo")) != null) {
            this.f22096s1 = jSONObject3;
        }
        y50.a aVarA = this.f22062c.a(hVarC.c());
        this.E.m(aVarA);
        JSONObject jSONObjectA2 = hVarC.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "828570540")) {
            iSurgeon2.surgeon$dispatch("828570540", new Object[]{this, jSONObjectA2, rawJson});
        } else {
            String string3 = jSONObjectA2 != null ? jSONObjectA2.getString("currentTab") : null;
            if (string3 != null) {
                if (this.V.length() == 0) {
                    this.V = string3;
                    y50.i iVar = this.f22100u1;
                    this.Z = iVar != null ? iVar.J() : null;
                }
                if (string3.equals(this.V)) {
                    this.X = rawJson;
                } else {
                    this.Y = rawJson;
                }
            }
        }
        boolean z12 = bVarB instanceof y50.b.C1079b;
        if (z12) {
            this.F.m(hVarC.a());
            this.R0.m(Boolean.FALSE);
            JSONObject jSONObjectA3 = hVarC.a();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1376760591")) {
                c12 = 3;
                iSurgeon3.surgeon$dispatch("-1376760591", new Object[]{this, jSONObjectA3});
            } else {
                c12 = 3;
                LinkedHashMap linkedHashMap = this.S;
                if (linkedHashMap != null) {
                    this.S = null;
                    if (jSONObjectA3 != null) {
                        try {
                            string2 = jSONObjectA3.getString("buriedData");
                        } catch (Throwable th2) {
                            Result.m197constructorimpl(kotlin.g.a(th2));
                        }
                    } else {
                        string2 = null;
                    }
                    linkedHashMap.put("buriedData", string2);
                    ke.i.t("Page_Detail", "detail_superlink_exposure", linkedHashMap);
                    Result.m197constructorimpl(l.f58020a);
                }
            }
        } else {
            c12 = 3;
        }
        boolean zS1 = z.f23194a.s1(hVarC.a());
        SkuStateManager skuStateManager = this.f22066d;
        skuStateManager.V(zS1);
        String strB = aVarA.b();
        skuStateManager.Q(kotlin.jvm.internal.i.a(strB, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES) || !kotlin.jvm.internal.i.a(strB, "false"));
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
                this.f22093q1 = string;
            }
        }
        try {
            JSONObject jSONObjectC2 = aVarA.c();
            objM197constructorimpl = Result.m197constructorimpl((jSONObjectC2 == null || (jSONObject = jSONObjectC2.getJSONObject("eventInfo")) == null) ? null : jSONObject.getJSONObject("clcEvent"));
        } catch (Throwable th3) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th3));
        }
        if (Result.m203isFailureimpl(objM197constructorimpl)) {
            objM197constructorimpl = null;
        }
        JSONObject jSONObject4 = (JSONObject) objM197constructorimpl;
        if (jSONObject4 != null) {
            this.f22098t1 = jSONObject4;
        }
        JSONObject jSONObjectC3 = hVarC.c();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-797353323")) {
            c13 = 1;
            iSurgeon4.surgeon$dispatch("-797353323", new Object[]{this, jSONObjectC3});
        } else {
            c13 = 1;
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
            objArr[c13] = bVarB;
            objArr[2] = aVarA;
            objArr[c12] = jSONArrayB;
            iSurgeon5.surgeon$dispatch("-1308145280", objArr);
        } else if (z12) {
            skuStateManager.F(aVarA.c(), aVarA.e(), jSONArrayB, aVarA.d());
        } else if (bVarB instanceof y50.b.d) {
            skuStateManager.J(aVarA.c(), jSONArrayB);
        }
        i1(hVarC.a());
        if (z12) {
            if (renderDataType == null) {
                renderDataType2 = y50.d.f73823a.a(hVarC.b()) instanceof y50.d.b ? RenderDataType.SERVER_CACHE : RenderDataType.REAL_DATA;
            } else {
                renderDataType2 = renderDataType;
            }
            if (this.f22088o.a(renderDataType2)) {
                if (renderDataType2.isRealData() || !e50.c.f51924a.b(hVarC.a())) {
                    JSONObject jSONObjectD = hVarC.d();
                    kotlin.jvm.internal.i.c(jSONObjectD);
                    this.D.m(new k(jSONObjectD, renderDataType2));
                    if (renderDataType2 == RenderDataType.REAL_DATA) {
                        y50.i iVar2 = this.f22100u1;
                        this.f22090p.f(jSONObjectD, rawJson, iVar2 != null ? iVar2.i() : null);
                    }
                }
            }
        }
    }

    @NotNull
    public final LiveData<a60.e> O2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-389420707") ? (LiveData) iSurgeon.surgeon$dispatch("-389420707", new Object[]{this}) : this.f22083l1;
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
        return InstrumentAPI.support(iSurgeon, "584537494") ? (LiveData) iSurgeon.surgeon$dispatch("584537494", new Object[]{this}) : this.f22087n1;
    }

    public final void P3(@Nullable String str) {
        String strF;
        Long lI;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853971377")) {
            iSurgeon.surgeon$dispatch("-853971377", new Object[]{this, str});
            return;
        }
        String strF2 = F2();
        SkuStateManager skuStateManager = this.f22066d;
        c60.c cVarD = skuStateManager.v().d();
        long jLongValue = (cVarD == null || (strF = cVarD.f()) == null || (lI = s.i(strF)) == null) ? 0L : lI.longValue();
        c60.c cVarD2 = skuStateManager.v().d();
        String strD = cVarD2 != null ? cVarD2.d() : null;
        Integer numD = skuStateManager.s().d();
        if (numD == null) {
            numD = 1;
        }
        int iIntValue = numD.intValue();
        String str2 = this.I;
        String strD2 = skuStateManager.p().d();
        JSONObject jSONObjectD = this.F.d();
        String c12 = tg0.e.q().u().getC();
        kotlin.jvm.internal.i.e(c12, "getInstance().userCountry.getC()");
        this.P1.m(this.f22084m.a(new t60.e(strF2, jLongValue, strD, iIntValue, str2, strD2, jSONObjectD, c12, str)));
        IShoppingCartDIService iShoppingCartDIService = (IShoppingCartDIService) com.alibaba.droid.ripper.c.getServiceInstance(IShoppingCartDIService.class);
        int shopCartCache = iShoppingCartDIService != null ? iShoppingCartDIService.getShopCartCache() : 0;
        if (shopCartCache > 99) {
            i12 = 99;
        } else if (shopCartCache > 0) {
            i12 = shopCartCache;
        }
        this.N1.m(Integer.valueOf(i12));
    }

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<Set<String>>> Q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1491497622") ? (e0) iSurgeon.surgeon$dispatch("1491497622", new Object[]{this}) : this.f22107y;
    }

    @NotNull
    public final LiveData<z50.h> Q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "362261204") ? (LiveData) iSurgeon.surgeon$dispatch("362261204", new Object[]{this}) : this.R1;
    }

    public final Boolean Q3(JSONObject jSONObject, String str) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-303063948")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-303063948", new Object[]{this, jSONObject, str});
        }
        if (jSONObject == null || !jSONObject.containsKey(str)) {
            return null;
        }
        try {
            objM197constructorimpl = Result.m197constructorimpl(jSONObject.getBoolean(str));
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        return (Boolean) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
    }

    @NotNull
    public final e0<l> R1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1686723447") ? (e0) iSurgeon.surgeon$dispatch("1686723447", new Object[]{this}) : this.f22103w;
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
            this.f22056a.b(iVar, this.f22089o1, this.f22093q1, new b());
        }
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<JSONObject>> S1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2066725521") ? (LiveData) iSurgeon.surgeon$dispatch("-2066725521", new Object[]{this}) : this.f22061b2;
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
            this.f22081k1.m(new a60.e(System.nanoTime()));
        }
    }

    @Nullable
    public final List<SelectedShippingInfo> T2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "135211452") ? (List) iSurgeon.surgeon$dispatch("135211452", new Object[]{this}) : this.K;
    }

    public final void T3(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "277771515")) {
            iSurgeon.surgeon$dispatch("277771515", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f22085m1.m(new a60.f(System.nanoTime(), z12));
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
        y50.i iVar = this.f22100u1;
        if (iVar != null && (strV = iVar.v()) != null && strV.length() > 0) {
            str2 = strV;
        }
        if (this.V1 || str == null || str2 == null) {
            return;
        }
        this.V1 = true;
        this.f22072g.b(str, str2, F2(), new kv1.l<GetShareCouponResult, l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$requestShareBackCoupon$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ l invoke(GetShareCouponResult getShareCouponResult) {
                invoke2(getShareCouponResult);
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull GetShareCouponResult result) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "265195473")) {
                    iSurgeon2.surgeon$dispatch("265195473", new Object[]{this, result});
                } else {
                    kotlin.jvm.internal.i.f(result, "result");
                    this.this$0.U1.m(result);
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
        return InstrumentAPI.support(iSurgeon, "-838723508") ? (String) iSurgeon.surgeon$dispatch("-838723508", new Object[]{this}) : this.f22089o1;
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
        y50.i iVar = this.f22100u1;
        this.f22100u1 = y50.i.a(iVar == null ? new y50.i((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -1, 33554431) : iVar, str, null, null, null, null, null, null, null, -3, 33554431);
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<JSONObject>> W1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1758278911") ? (LiveData) iSurgeon.surgeon$dispatch("1758278911", new Object[]{this}) : this.f22078j.h();
    }

    @Nullable
    public final JSONObject W2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1253173395") ? (JSONObject) iSurgeon.surgeon$dispatch("-1253173395", new Object[]{this}) : this.f22096s1;
    }

    public final void W3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1158517428")) {
            iSurgeon.surgeon$dispatch("1158517428", new Object[]{this});
            return;
        }
        this.f22056a.a();
        this.f22092q.clear();
        this.f22059b.a();
        this.f22088o.e();
        this.f22090p.g();
        this.F.m(null);
        this.D.m(null);
        this.E.m(null);
        this.J = null;
        this.L = null;
        this.f22098t1 = null;
        this.S = null;
        this.f22066d.N();
        this.f22068e.a();
        this.S0.m(l.f58020a);
    }

    @NotNull
    public final BuyNowExecutor X1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1476703127") ? (BuyNowExecutor) iSurgeon.surgeon$dispatch("1476703127", new Object[]{this}) : this.f22078j;
    }

    @NotNull
    public final SkuStateManager X2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1906568320") ? (SkuStateManager) iSurgeon.surgeon$dispatch("-1906568320", new Object[]{this}) : this.f22066d;
    }

    public final void X3(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264074744")) {
            iSurgeon.surgeon$dispatch("-264074744", new Object[]{this, jSONObject});
        } else {
            if (jSONObject == null || jSONObject.isEmpty()) {
                return;
            }
            this.f22104w1.putAll(jSONObject);
        }
    }

    @NotNull
    public final LiveData<String> Y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "876930421") ? (LiveData) iSurgeon.surgeon$dispatch("876930421", new Object[]{this}) : this.f22078j.j();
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
        this.f22102v1.putAll(jSONObject);
        Set<String> setKeySet = jSONObject.keySet();
        kotlin.jvm.internal.i.e(setKeySet, "params.keys");
        for (String str : setKeySet) {
            y50.i iVar = this.f22100u1;
            if (iVar != null && str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1748667570) {
                    if (iHashCode != -1063672351) {
                        if (iHashCode == -845285394 && str.equals("currentVehicleId")) {
                            this.f22100u1 = y50.i.a(iVar, null, null, null, null, null, null, null, null, -16385, 33554431);
                        }
                    } else if (str.equals("treeKey")) {
                        this.f22100u1 = y50.i.a(iVar, null, null, null, null, null, null, null, null, -32769, 33554431);
                    }
                } else if (str.equals("tdIdentity")) {
                    this.f22100u1 = y50.i.a(iVar, null, null, null, null, null, null, null, null, -65537, 33554431);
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
        return InstrumentAPI.support(iSurgeon, "-1379862807") ? (Map) iSurgeon.surgeon$dispatch("-1379862807", new Object[]{this}) : i0.m(this.f22102v1, this.f22104w1);
    }

    public final void a1(@Nullable FragmentActivity fragmentActivity, @NotNull z50.a item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076512488")) {
            iSurgeon.surgeon$dispatch("2076512488", new Object[]{this, item, fragmentActivity});
        } else {
            kotlin.jvm.internal.i.f(item, "item");
            F1(item, null, fragmentActivity);
        }
    }

    @NotNull
    public final CacheDataManager a2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-987013282") ? (CacheDataManager) iSurgeon.surgeon$dispatch("-987013282", new Object[]{this}) : this.f22090p;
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
            y50.i iVar = this.f22100u1;
            if (iVar == null) {
                return;
            }
            if (y.A(f22055d2, iVar.W()) && ((strS = iVar.s()) == null || strS.length() == 0)) {
                ke.i.u("Page_Detail_NNChannelUTInput", i0.e());
            }
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final void b1(@NotNull z50.a item, int i12, @Nullable FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "198971199")) {
            iSurgeon.surgeon$dispatch("198971199", new Object[]{this, item, Integer.valueOf(i12), fragmentActivity});
        } else {
            kotlin.jvm.internal.i.f(item, "item");
            F1(item, Integer.valueOf(i12), fragmentActivity);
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
            y50.i iVar = this.f22100u1;
            if (iVar == null) {
                return;
            }
            if (y.A(f22055d2, iVar.W()) && (str == null || str.length() == 0)) {
                ke.i.u("Page_Detail_NNChannelUTOutput", i0.e());
            }
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final void c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1392371824")) {
            iSurgeon.surgeon$dispatch("-1392371824", new Object[]{this});
            return;
        }
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.h hVarP1 = p1(this, null, null, 15);
        this.f22080k.c(hVarP1);
        b4(hVarP1.c());
    }

    @NotNull
    public final e0<Boolean> c2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "865954670") ? (e0) iSurgeon.surgeon$dispatch("865954670", new Object[]{this}) : this.f22099u;
    }

    @NotNull
    public final c70.a c3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-835213779") ? (c70.a) iSurgeon.surgeon$dispatch("-835213779", new Object[]{this}) : this.f22076i;
    }

    public final void c4(@NotNull com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar) {
        LiveData<z50.d> liveDataC1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2026652537")) {
            iSurgeon.surgeon$dispatch("2026652537", new Object[]{this, dVar});
            return;
        }
        this.f22110z1.m(dVar);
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
        this.f22080k.c(hVarP1);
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
        return InstrumentAPI.support(iSurgeon, "1304098356") ? (Set) iSurgeon.surgeon$dispatch("1304098356", new Object[]{this}) : this.f22092q;
    }

    public final void d4(@Nullable SelectedShippingInfo selectedShippingInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "734331709")) {
            iSurgeon.surgeon$dispatch("734331709", new Object[]{this, selectedShippingInfo});
        } else {
            this.J = selectedShippingInfo;
        }
    }

    public final void e1(@NotNull FragmentActivity context, @NotNull z50.a item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980569417")) {
            iSurgeon.surgeon$dispatch("1980569417", new Object[]{this, context, item});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(item, "item");
        SkuStateManager skuStateManager = this.f22066d;
        c60.c cVarD = skuStateManager.v().d();
        String strF2 = F2();
        String strF = cVarD != null ? cVarD.f() : null;
        Integer numD = skuStateManager.s().d();
        if (numD == null) {
            numD = 1;
        }
        int iIntValue = numD.intValue();
        boolean zD = com.aliexpress.android.moduleaidetail.ui.bottombar.p.f21181a.d(this.F.d());
        y50.i iVar = this.f22100u1;
        this.f22080k.d(item.b(), strF2, strF, iIntValue, zD, iVar != null ? iVar.g() : null, context);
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
            this.f22106x1 = true;
        }
    }

    public final void f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145206213")) {
            iSurgeon.surgeon$dispatch("1145206213", new Object[]{this});
            return;
        }
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.h hVarP1 = p1(this, null, null, 11);
        this.f22080k.e(hVarP1);
        b4(hVarP1.c());
    }

    @NotNull
    public final e0<y50.j.a> f2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1393399902") ? (e0) iSurgeon.surgeon$dispatch("-1393399902", new Object[]{this}) : this.f22094r;
    }

    public final boolean f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "647421887") ? ((Boolean) iSurgeon.surgeon$dispatch("647421887", new Object[]{this})).booleanValue() : this.f22077i1;
    }

    public final void f4(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1730944132")) {
            iSurgeon.surgeon$dispatch("-1730944132", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        if (!z12) {
            this.f22077i1 = false;
        }
        e0<Boolean> e0Var = this.f22073g1;
        if (kotlin.jvm.internal.i.a(e0Var.d(), Boolean.valueOf(z12))) {
            return;
        }
        e0Var.m(Boolean.valueOf(z12));
    }

    public final void g1(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277549991")) {
            iSurgeon.surgeon$dispatch("-277549991", new Object[]{this, str, str2});
            return;
        }
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.h hVarP1 = p1(this, str, str2, 8);
        this.f22080k.e(hVarP1);
        b4(hVarP1.c());
    }

    @NotNull
    public final e0<String> g2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1001102311") ? (e0) iSurgeon.surgeon$dispatch("-1001102311", new Object[]{this}) : this.f22065c2;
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
        return mapZ3.isEmpty() ? str : j70.a.c(j70.a.f56973a, str, null, null, null, mapZ3, 14);
    }

    @NotNull
    public final e h2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "310509997") ? (e) iSurgeon.surgeon$dispatch("310509997", new Object[]{this}) : this.f22088o;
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
        Integer numA = e50.f.f51927a.a(jSONObject);
        if (numA != null) {
            this.f22066d.Y(numA.intValue());
        }
    }

    @NotNull
    public final LiveData<Long> i2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1475358604") ? (LiveData) iSurgeon.surgeon$dispatch("1475358604", new Object[]{this}) : this.f22067d1;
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
            y50.i iVar = this.f22100u1;
            this.f22100u1 = y50.i.a(iVar == null ? new y50.i((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -1, 33554431) : iVar, str, null, null, null, null, null, null, null, -3, 33554431);
        }
    }

    public final void j1(int i12) {
        String strF;
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "628689352")) {
            iSurgeon.surgeon$dispatch("628689352", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.S1++;
        SkuStateManager skuStateManager = this.f22066d;
        c60.c cVarD = skuStateManager.v().d();
        e0<JSONObject> e0Var = this.F;
        JSONObject jSONObjectD = e0Var.d();
        JSONObject jSONObject = jSONObjectD != null ? jSONObjectD.getJSONObject("pdpCartParams") : null;
        String strF2 = F2();
        long jLongValue = (cVarD == null || (strF = cVarD.f()) == null || (lI = s.i(strF)) == null) ? 0L : lI.longValue();
        String strD = cVarD != null ? cVarD.d() : null;
        String str = this.I;
        String strD2 = skuStateManager.p().d();
        JSONObject jSONObjectD2 = e0Var.d();
        String c12 = tg0.e.q().u().getC();
        kotlin.jvm.internal.i.e(c12, "getInstance().userCountry.getC()");
        this.f22086n.a(new t60.b(strF2, jLongValue, strD, i12, str, strD2, jSONObject, jSONObjectD2, c12, this.S1));
    }

    @Nullable
    public final SelectedShippingInfo j2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1922734699") ? (SelectedShippingInfo) iSurgeon.surgeon$dispatch("-1922734699", new Object[]{this}) : this.J;
    }

    public final void j3(int i12, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-767084282")) {
            iSurgeon.surgeon$dispatch("-767084282", new Object[]{this, str, Integer.valueOf(i12)});
        } else {
            this.f22066d.K(i12, str, null, null);
        }
    }

    public final void j4(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-917067495")) {
            iSurgeon.surgeon$dispatch("-917067495", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f22066d.s().m(Integer.valueOf(i12));
        }
    }

    @NotNull
    public final e0<y50.j.b> k2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "241591677") ? (e0) iSurgeon.surgeon$dispatch("241591677", new Object[]{this}) : this.f22095s;
    }

    public final void k3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1097794054")) {
            iSurgeon.surgeon$dispatch("-1097794054", new Object[]{this, str});
        } else {
            this.f22066d.K(1, "from_detail", str, "review_gallery_channel");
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
        return InstrumentAPI.support(iSurgeon, "487880991") ? ((Boolean) iSurgeon.surgeon$dispatch("487880991", new Object[]{this})).booleanValue() : this.f22106x1;
    }

    public final void l3(@NotNull z50.a item, @NotNull String str, @Nullable String str2, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380139310")) {
            iSurgeon.surgeon$dispatch("380139310", new Object[]{this, item, str, str2, Boolean.valueOf(z12)});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        this.W1 = true;
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g gVarN1 = n1(item);
        if (gVarN1 == null) {
            return;
        }
        this.f22078j.g(gVarN1, z12, str2);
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
        if (strF2 == null || (iVar = this.f22100u1) == null) {
            return null;
        }
        JSONObject jSONObjectD = this.F.d();
        SkuStateManager skuStateManager = this.f22066d;
        c60.c cVarD = skuStateManager.v().d();
        Integer numD = skuStateManager.s().d();
        if (numD == null) {
            numD = 1;
        }
        int iIntValue = numD.intValue();
        JSONObject jSONObject4 = jSONObjectD != null ? jSONObjectD.getJSONObject("bottomBarExtraInfo") : null;
        boolean zA = kotlin.jvm.internal.i.a(jSONObjectD != null ? jSONObjectD.getString("isVirtualProduct") : null, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        if (cVarD != null) {
            cVarD.f();
        }
        String strW = iVar.W();
        skuStateManager.p().d();
        JSONObject jSONObject5 = jSONObject4;
        q50.a aVar2 = new q50.a("detail", strF2, strW, iVar.K(), iVar.L(), iVar.b(), iVar.i());
        int iH = cVarD != null ? cVarD.h() : 0;
        boolean zC = cVarD != null ? cVarD.c() : true;
        Integer numD2 = skuStateManager.q().d();
        JSONObject jSONObject6 = jSONObjectD != null ? jSONObjectD.getJSONObject("i18n") : null;
        String string = jSONObject6 != null ? jSONObject6.getString("sku_out_of_stock") : null;
        String string2 = jSONObject6 != null ? jSONObject6.getString("detail_sku_stock_hint") : null;
        String string3 = jSONObject6 != null ? jSONObject6.getString("sku_limit_per_id_toast") : null;
        long jLongValue = (cVarD == null || (strF = cVarD.f()) == null || (lI = s.i(strF)) == null) ? 0L : lI.longValue();
        JSONObject jSONObject7 = jSONObjectD != null ? jSONObjectD.getJSONObject("pdpBuyParams") : null;
        String string4 = (jSONObjectD == null || (jSONObject2 = jSONObjectD.getJSONObject("pdpBuySkuParams")) == null || (jSONObject3 = jSONObject2.getJSONObject(String.valueOf(jLongValue))) == null) ? null : jSONObject3.getString("customizeInfoId");
        if (string4 != null && string4.length() != 0 && jSONObject7 != null) {
            jSONObject7.put("customizeInfoId", (Object) string4);
        }
        String strD = cVarD != null ? cVarD.d() : null;
        SelectedShippingInfo selectedShippingInfo = this.J;
        String selectedShippingCode = selectedShippingInfo != null ? selectedShippingInfo.getSelectedShippingCode() : null;
        String strValueOf = String.valueOf(hashCode());
        boolean z12 = this.W1;
        y50.i iVar2 = this.f22100u1;
        JSONObject jSONObject8 = jSONObject7;
        boolean zL = this.f22078j.l(iVar2 != null ? iVar2.W() : null, z12);
        JSONObject jSONObjectB = skuStateManager.B();
        if (jSONObjectB == null) {
            appCurrencyCode = CurrencyUtil.getAppCurrencyCode();
        } else {
            JSONObject jSONObject9 = jSONObjectB.getJSONObject(cVarD != null ? cVarD.f() : null);
            if (jSONObject9 == null || (jSONObject = jSONObject9.getJSONObject("skuAmount")) == null || (appCurrencyCode = jSONObject.getString("currencyCode")) == null) {
                appCurrencyCode = CurrencyUtil.getAppCurrencyCode();
            }
        }
        HashMap<String, String> mapD = this.T0.d();
        if (mapD == null) {
            mapD = new HashMap<>();
        }
        HashMap<String, String> mapD2 = this.U0.d();
        if (mapD2 == null) {
            mapD2 = new HashMap<>();
        }
        return new com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g(strF2, zA, strD, jLongValue, iIntValue, selectedShippingCode, aVar2, strValueOf, zL, appCurrencyCode, this.M, this.N, skuStateManager.p().d(), jSONObject8, jSONObject5, jSONObjectD, mapD, mapD2, this.J, jSONObject5 != null ? jSONObject5.getJSONObject("assignCouponInfo") : null, aVar != null ? aVar.l("followStoreInfo") : null, jSONObject6 != null ? jSONObject6.getString("follow_success_tips") : null, jSONObject5 != null ? jSONObject5.getString("shareGroup") : null, jSONObject5 != null ? jSONObject5.getString("shareGroupCode") : null, iH, zC, numD2, string, string2, string3);
    }

    @NotNull
    public final e0<Boolean> n2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "841792112") ? (e0) iSurgeon.surgeon$dispatch("841792112", new Object[]{this}) : this.f22097t;
    }

    public final boolean n3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1152278753")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1152278753", new Object[]{this})).booleanValue();
        }
        JSONObject jSONObjectD = this.F.d();
        String string = jSONObjectD != null ? jSONObjectD.getString("customScene") : null;
        return kotlin.jvm.internal.i.a(string, "nnChannel") || kotlin.jvm.internal.i.a(string, "fullDiscount") || kotlin.jvm.internal.i.a(string, "AEMart");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    public final void n4(@NotNull String country) {
        y50.e eVarD;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898457530")) {
            iSurgeon.surgeon$dispatch("-898457530", new Object[]{this, country});
            return;
        }
        kotlin.jvm.internal.i.f(country, "country");
        this.f22089o1 = country;
        SkuStateManager skuStateManager = this.f22066d;
        String strN = skuStateManager.n();
        if (strN == null || (eVarD = this.f22056a.d()) == null) {
            return;
        }
        String strL = eVarD.l();
        AdjustTriggerType adjustTriggerType = AdjustTriggerType.ChangeCountry;
        JSONObject jSONObjectD = this.F.d();
        String strF = skuStateManager.f((jSONObjectD == null || (jSONObject = jSONObjectD.getJSONObject("localSyncInfo")) == null) ? null : jSONObject.getJSONArray("skuPathList"));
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
        y50.i iVar = this.f22100u1;
        String strM = iVar != null ? iVar.m() : null;
        y50.i iVar2 = this.f22100u1;
        String strF0 = iVar2 != null ? iVar2.f0() : null;
        y50.i iVar3 = this.f22100u1;
        String strB0 = iVar3 != null ? iVar3.b0() : null;
        String str = this.I;
        Integer numD = skuStateManager.s().d();
        if (numD == null) {
            numD = 1;
        }
        G1(this, new com.aliexpress.android.moduleaidetail.usecase.sku.b(strL, eVarD, adjustTriggerType, strN, strF, strM, strF0, strB0, null, str, numD.intValue(), country, this.f22093q1, m3()), "changeCountry", 12);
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
        JSONObject jSONObjectD = this.F.d();
        return kotlin.jvm.internal.i.a((jSONObjectD == null || (jSONObject = jSONObjectD.getJSONObject("itemTagInfo")) == null) ? null : jSONObject.getString("choiceProduct"), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    public final void o4(@NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2126466006")) {
            iSurgeon.surgeon$dispatch("-2126466006", new Object[]{this, arrayList});
        } else {
            this.f22108y1 = arrayList;
        }
    }

    @Override // androidx.p004lifecycle.v0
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
        int i12 = this.Z1;
        this.Z1 = 1 + i12;
        return i12;
    }

    public final boolean q3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1324042309")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1324042309", new Object[]{this})).booleanValue();
        }
        y50.i iVar = this.f22100u1;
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
        Object objM197constructorimpl;
        String jSONString;
        Object objM197constructorimpl2;
        Map<String, Object> innerMap;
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
        JSONObject jSONObjectD = e0Var.d();
        if (kotlin.jvm.internal.i.a((jSONObjectD == null || (jSONObject = jSONObjectD.getJSONObject("appSwitchInfo")) == null) ? null : jSONObject.getString("callHouyiClient"), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            JSONObject jSONObjectD2 = e0Var.d();
            JSONObject jSONObject2 = jSONObjectD2 != null ? jSONObjectD2.getJSONObject("sellerInfo") : null;
            String string = jSONObject2 != null ? jSONObject2.getString("storeId") : null;
            String string2 = jSONObject2 != null ? jSONObject2.getString("storeName") : null;
            try {
                objM197constructorimpl = Result.m197constructorimpl(Uri.encode(string2));
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
            if (Result.m203isFailureimpl(objM197constructorimpl)) {
                objM197constructorimpl = null;
            }
            String str = (String) objM197constructorimpl;
            if (str != null) {
                string2 = str;
            }
            String string3 = jSONObject2 != null ? jSONObject2.getString("sellerId") : null;
            JSONObject jSONObject3 = this.f22098t1;
            if (jSONObject3 == null || (innerMap = jSONObject3.getInnerMap()) == null) {
                jSONString = null;
            } else {
                HashMap map = new HashMap(innerMap);
                map.put("triggerEventTag", "item_discount_panel_click");
                jSONString = JSON.toJSONString(map);
            }
            try {
                objM197constructorimpl2 = Result.m197constructorimpl(Uri.encode(jSONString));
            } catch (Throwable th3) {
                objM197constructorimpl2 = Result.m197constructorimpl(kotlin.g.a(th3));
            }
            String str2 = (String) (Result.m203isFailureimpl(objM197constructorimpl2) ? null : objM197constructorimpl2);
            if (str2 != null) {
                jSONString = str2;
            }
            StringBuilder sb2 = new StringBuilder("aecmd://app/poplist/updaterequest?bizCode=detail&itemId=");
            sb2.append(F2());
            sb2.append("&storeId=");
            sb2.append(string);
            sb2.append("&storeName=");
            com.lazada.msg.ui.component.translationpanel.i.b(sb2, string2, "&positionSign=appDetailPoplayerRealTime&sellerId=", string3, "&extParams=");
            sb2.append(jSONString);
            Nav.d(context).z(sb2.toString());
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
        y50.i iVar = this.f22100u1;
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
            this.f22056a.a();
            this.f22068e.a();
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
        JSONObject jSONObjectD = e0Var.d();
        if (kotlin.jvm.internal.i.a(jSONObjectD != null ? jSONObjectD.getString("customScene") : null, "nnChannel")) {
            JSONObject jSONObjectD2 = e0Var.d();
            if (kotlin.jvm.internal.i.a(jSONObjectD2 != null ? jSONObjectD2.getString("subScene") : null, "freeGift")) {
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
        y50.i iVar = this.f22100u1;
        if (iVar == null) {
            iVar = new y50.i((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -1, 33554431);
        }
        this.f22100u1 = y50.i.a(iVar, str2, null, null, null, null, null, str, null, -3, 25165823);
        j4(1);
        y50.i iVarO1 = o1(str2, str, iVar.W(), iVar.d());
        String str3 = this.X;
        if (str3 != null) {
            N3(str3, null, null);
            this.f22103w.m(l.f58020a);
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
        return InstrumentAPI.support(iSurgeon, "1410135267") ? (LiveData) iSurgeon.surgeon$dispatch("1410135267", new Object[]{this}) : this.f22071f1;
    }

    public final boolean t3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1554654489")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1554654489", new Object[]{this})).booleanValue();
        }
        e0<JSONObject> e0Var = this.F;
        JSONObject jSONObjectD = e0Var.d();
        if (kotlin.jvm.internal.i.a(jSONObjectD != null ? jSONObjectD.getString("customScene") : null, "nnChannel")) {
            JSONObject jSONObjectD2 = e0Var.d();
            if (kotlin.jvm.internal.i.a(jSONObjectD2 != null ? jSONObjectD2.getString("customScene") : null, "nnGlobal")) {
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
        y50.i iVar = this.f22100u1;
        if (iVar == null) {
            iVar = new y50.i((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, -1, 33554431);
        }
        this.f22100u1 = y50.i.a(iVar, str, null, null, null, null, null, str2, null, -3, 25165823);
        j4(1);
        y50.i iVarO1 = o1(str, str2, iVar.W(), iVar.d());
        String str3 = this.Y;
        if (str3 == null) {
            this.R0.m(Boolean.TRUE);
            R3(iVarO1);
        } else {
            N3(str3, null, null);
            this.f22103w.m(l.f58020a);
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
            if (this.f22101v) {
                return;
            }
            this.f22101v = true;
            this.f22099u.m(Boolean.TRUE);
        }
    }

    public final boolean u4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1333512886")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1333512886", new Object[]{this})).booleanValue();
        }
        if (z.f23194a.r1()) {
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

    public final void v3(@NotNull Set componentIds) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1400967686")) {
            iSurgeon.surgeon$dispatch("-1400967686", new Object[]{this, componentIds});
            return;
        }
        kotlin.jvm.internal.i.f(componentIds, "componentIds");
        LinkedHashSet<String> linkedHashSet = this.f22109z;
        ArrayList arrayList = new ArrayList();
        for (Object obj : componentIds) {
            if (!w.E((String) obj)) {
                arrayList.add(obj);
            }
        }
        linkedHashSet.addAll(arrayList);
        if (linkedHashSet.isEmpty()) {
            return;
        }
        this.f22107y.m(new com.alibaba.arch.lifecycle.b<>(y.m0(linkedHashSet)));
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
            this.f22105x.m(new com.alibaba.arch.lifecycle.b<>(l.f58020a));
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
        y50.i iVar = this.f22100u1;
        if (iVar == null) {
            return;
        }
        this.r1 = false;
        this.A = null;
        this.C = System.currentTimeMillis();
        this.f22056a.c(iVar, this.f22089o1, this.f22093q1, new kv1.l<y50.j.a, l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ l invoke(y50.j.a aVar) {
                invoke2(aVar);
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y50.j.a chunk) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-46093129")) {
                    iSurgeon2.surgeon$dispatch("-46093129", new Object[]{this, chunk});
                    return;
                }
                kotlin.jvm.internal.i.f(chunk, "chunk");
                if (this.this$0.B2() == null && chunk.d() != null) {
                    this.this$0.A = chunk.d();
                    AIProductDetailViewModel.Z0(this.this$0, chunk.d());
                }
                this.this$0.d3().add(chunk.a());
                this.this$0.f2().m(chunk);
            }
        }, new kv1.l<y50.j.b, l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$startRequest$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ l invoke(y50.j.b bVar) {
                invoke2(bVar);
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull y50.j.b bVar) {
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

            @Override // kv1.a
            public /* bridge */ /* synthetic */ l invoke() {
                invoke2();
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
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
                this.this$0.R1().m(l.f58020a);
            }
        });
    }

    public final void x1(@Nullable String str) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1640631567")) {
            iSurgeon.surgeon$dispatch("-1640631567", new Object[]{this, str});
        } else {
            LiveData<com.alibaba.arch.i<JSONObject>> liveDataB = this.f22082l.b(str);
            this.f22058a2.n(liveDataB, new com.aliexpress.android.moduleaidetail.viewmodel.b(this, liveDataB, i12));
        }
    }

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<l>> x2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1946580158") ? (e0) iSurgeon.surgeon$dispatch("-1946580158", new Object[]{this}) : this.f22105x;
    }

    public final void x3(@Nullable Object obj) {
        Object objM197constructorimpl;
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
                objM197constructorimpl = Result.m197constructorimpl(Integer.valueOf(jSONObject.getIntValue("index")));
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
            if (Result.m203isFailureimpl(objM197constructorimpl)) {
                objM197constructorimpl = null;
            }
            Integer num = (Integer) objM197constructorimpl;
            int iIntValue = num != null ? num.intValue() : -1;
            boolean zA = kotlin.jvm.internal.i.a(jSONObject.getBoolean("isSkuImage"), Boolean.TRUE);
            if (iIntValue > -1) {
                this.H.m(new a60.d(iIntValue, System.nanoTime(), zA));
            }
            Object obj2 = jSONObject.get("skuPv");
            if (obj2 instanceof GalaxyProductDetail.GalaxySkuPropertyValue) {
                lValueOf = Long.valueOf(((GalaxyProductDetail.GalaxySkuPropertyValue) obj2).getPropertyValueId());
            } else {
                lValueOf = obj2 instanceof ProductDetail.SkuPropertyValue ? Long.valueOf(((ProductDetail.SkuPropertyValue) obj2).getPropertyValueId()) : null;
            }
            Result.m197constructorimpl(lValueOf != null ? this.f22066d.O(String.valueOf(lValueOf.longValue())) : null);
        } catch (Throwable th3) {
            Result.m197constructorimpl(kotlin.g.a(th3));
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
            Boolean boolD = e0Var.d();
            if (boolD == null) {
                boolD = Boolean.FALSE;
            }
            final boolean zBooleanValue = boolD.booleanValue();
            final boolean z12 = !zBooleanValue;
            y50.i iVar = this.f22100u1;
            if (iVar != null && (strJ = iVar.J()) != null) {
                final String str = strJ.length() > 0 ? strJ : null;
                if (str != null) {
                    e0Var.m(Boolean.valueOf(z12));
                    this.T1 = true;
                    String strN = this.f22066d.n();
                    JSONObject jSONObjectD = this.F.d();
                    this.f22070f.c(z12, str, strN, jSONObjectD != null ? jSONObjectD.getString("wishlistParams") : null, new kv1.l<w60.a, l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$toggleWishState$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kv1.l
                        public /* bridge */ /* synthetic */ l invoke(w60.a aVar) {
                            invoke2(aVar);
                            return l.f58020a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull w60.a result) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "1587733100")) {
                                iSurgeon2.surgeon$dispatch("1587733100", new Object[]{this, result});
                                return;
                            }
                            kotlin.jvm.internal.i.f(result, "result");
                            AIProductDetailViewModel aIProductDetailViewModel = this.this$0;
                            aIProductDetailViewModel.T1 = false;
                            if (result instanceof w60.a.d) {
                                Object objA = ((w60.a.d) result).a();
                                if (z12 && objA != null) {
                                    this.this$0.J1.m(new Pair<>(objA, str));
                                }
                                AIProductDetailViewModel.Y0(this.this$0, z12);
                                return;
                            }
                            boolean z13 = result instanceof w60.a.b;
                            e0<Boolean> e0Var2 = aIProductDetailViewModel.H1;
                            if (!z13) {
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
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(0);
                                    }

                                    @Override // kv1.a
                                    public /* bridge */ /* synthetic */ l invoke() {
                                        invoke2();
                                        return l.f58020a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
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
            this.J1.m(null);
        }
    }

    @NotNull
    public final e0<List<j>> y2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "183483905") ? (e0) iSurgeon.surgeon$dispatch("183483905", new Object[]{this}) : this.Y0;
    }

    public final void y3(@NotNull String propertyValueId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360330901")) {
            iSurgeon.surgeon$dispatch("-1360330901", new Object[]{this, propertyValueId});
            return;
        }
        kotlin.jvm.internal.i.f(propertyValueId, "propertyValueId");
        f4(false);
        SkuStateManager skuStateManager = this.f22066d;
        c60.c cVarO = skuStateManager.O(propertyValueId);
        if (cVarO == null) {
            return;
        }
        z4();
        y50.e eVarD = this.f22056a.d();
        if (eVarD == null) {
            return;
        }
        String strL = eVarD.l();
        AdjustTriggerType adjustTriggerType = AdjustTriggerType.ChangeSku;
        String strF = cVarO.f();
        String strF2 = cVarO.f();
        y50.i iVar = this.f22100u1;
        String strM = iVar != null ? iVar.m() : null;
        y50.i iVar2 = this.f22100u1;
        String strF0 = iVar2 != null ? iVar2.f0() : null;
        y50.i iVar3 = this.f22100u1;
        String strB0 = iVar3 != null ? iVar3.b0() : null;
        String str = this.I;
        Integer numD = skuStateManager.s().d();
        if (numD == null) {
            numD = 1;
        }
        G1(this, new com.aliexpress.android.moduleaidetail.usecase.sku.b(strL, eVarD, adjustTriggerType, strF, strF2, strM, strF0, strB0, null, str, numD.intValue(), this.f22089o1, this.f22093q1, m3()), "onSkuPanelApply", 4);
    }

    public final void y4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "222821652")) {
            iSurgeon.surgeon$dispatch("222821652", new Object[]{this});
        } else {
            this.f22064c1.m(Long.valueOf(System.nanoTime()));
        }
    }

    @NotNull
    public final Bundle z1(boolean z12) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "731516544")) {
            return (Bundle) iSurgeon.surgeon$dispatch("731516544", new Object[]{this, Boolean.valueOf(z12)});
        }
        JSONObject jSONObjectD = this.F.d();
        String strF2 = F2();
        if (strF2 == null) {
            strF2 = "";
        }
        StringBuilder sbA = androidx.appcompat.view.a.a("https://m.aliexpress.com/item/appdesc.html?productId=", strF2, "&_currency=");
        sbA.append(CurrencyUtil.getAppCurrencyCode());
        sbA.append("&sellerAdminSeq=");
        String string = (jSONObjectD == null || (jSONObject = jSONObjectD.getJSONObject("sellerInfo")) == null) ? null : jSONObject.getString("sellerId");
        sbA.append(string != null ? string : "");
        sbA.append("&_lang=");
        sbA.append(LanguageUtil.getAppLanguage());
        sbA.append("&hideSpec=");
        sbA.append(z12);
        String string2 = sbA.toString();
        kotlin.jvm.internal.i.e(string2, "StringBuilder(\"https://m…)\n            .toString()");
        Bundle bundle = new Bundle();
        bundle.putString("url", string2);
        bundle.putBoolean(kg0.a.NEED_TRACK, true);
        bundle.putBoolean("isSupportZoom", true);
        bundle.putBoolean("withCloseIcon", true);
        bundle.putBoolean("isShowMenu", false);
        bundle.putBoolean("showBuiltInZoomControls", true);
        bundle.putString("title", com.aidc.immortal.a.f8351a.getString(2131891306));
        bundle.putString("page", "ProductDesc");
        return bundle;
    }

    @NotNull
    public final LiveData<Boolean> z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1572927568") ? (LiveData) iSurgeon.surgeon$dispatch("1572927568", new Object[]{this}) : this.f22075h1;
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
                    this.f22066d.X(linkedHashMap);
                    lVar = l.f58020a;
                }
                Result.m197constructorimpl(lVar);
                z4();
            }
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final void z4() {
        JSONObject jSONObjectB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903499663")) {
            iSurgeon.surgeon$dispatch("903499663", new Object[]{this});
            return;
        }
        SkuStateManager skuStateManager = this.f22066d;
        String strN = skuStateManager.n();
        JSONObject jSONObjectW = skuStateManager.w();
        JSONObject jSONObject = null;
        if (strN != null && strN.length() != 0 && (jSONObjectB = skuStateManager.B()) != null) {
            jSONObject = jSONObjectB.getJSONObject(strN);
        }
        JSONObject jSONObjectD = this.F.d();
        if (jSONObjectD != null) {
            jSONObjectD.put("selectSKUPriceInfo", (Object) jSONObjectW);
        }
        if (jSONObjectD != null) {
            jSONObjectD.put("selectSkuPriceCo", (Object) jSONObject);
        }
        this.Y0.m(r.g(new j("selectSKUPriceInfo", jSONObjectW), new j("selectSkuPriceCo", jSONObject)));
    }
}
