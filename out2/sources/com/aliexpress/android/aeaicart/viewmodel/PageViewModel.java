package com.aliexpress.android.aeaicart.viewmodel;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.i;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.arch.h;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.vm.o;
import com.aliexpress.android.aeaicart.types.manage.ReachLimitProduct;
import com.aliexpress.android.aeaicart.types.recommend.CartReducePriceItem;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.usecase.CheckoutUseCase;
import com.aliexpress.android.aeaicart.usecase.CheckoutUseCase$handleCheckout$1;
import com.aliexpress.android.aeaicart.usecase.CheckoutUseCase$handleCheckout$2;
import com.aliexpress.android.aeaicart.usecase.s;
import com.aliexpress.android.aeaicart.usecase.t;
import com.aliexpress.android.aeaicart.usecase.x;
import com.aliexpress.android.aeaicart.usecase.y;
import com.aliexpress.android.aeaicart.viewmodel.ahe.AHEAddOnProgressBarWidgetNode;
import com.aliexpress.android.aeaicart.viewmodel.ahe.AHECartAddOnTrackEventHandler;
import com.aliexpress.android.aeaicart.viewmodel.ahe.AHECartContextGetDataParser;
import com.aliexpress.android.aeaicart.viewmodel.ahe.AHECartGlobalEventHandler;
import com.aliexpress.android.aeaicart.viewmodel.ahe.CartAheAdapterDelegate;
import com.aliexpress.android.aeaicart.viewmodel.floor.CartSummaryModel;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel;
import com.aliexpress.android.aeaicart.viewmodel.parser.PageConfig;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.d0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.p;
import kotlin.l;
import kotlin.ranges.IntRange;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/viewmodel/PageViewModel;", "Lcom/aliexpress/anc/core/container/vm/o;", "Landroidx/lifecycle/i;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class PageViewModel implements o, i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public CartAheAdapterDelegate A;

    @NotNull
    public final e0<String> B;
    public boolean C;

    @NotNull
    public final lu.b a;

    @NotNull
    public final WeakReference<g> b;

    @NotNull
    public final y c;

    @NotNull
    public final x d;

    @NotNull
    public final com.aliexpress.android.aeaicart.usecase.b e;

    @NotNull
    public final CheckoutUseCase f;

    @NotNull
    public final t g;

    @NotNull
    public final s h;

    @NotNull
    public final b i;

    @NotNull
    public final c j;

    @NotNull
    public final d k;

    @NotNull
    public final e l;

    @NotNull
    public final f m;

    @NotNull
    public List<? extends com.aliexpress.android.aeaicart.viewmodel.a> n;

    @Nullable
    public ANCContainerView.i o;

    @NotNull
    public final e0<List<IAncItemModel>> p;

    @NotNull
    public final e0<List<IAncItemModel>> q;

    @NotNull
    public final e0<List<IAncItemModel>> r;

    @NotNull
    public final e0<List<List<IAncItemModel>>> s;

    @NotNull
    public final e0<h> t;

    @NotNull
    public final e0 u;

    @NotNull
    public final e0<Boolean> v;

    @NotNull
    public final e0<h> w;

    @NotNull
    public final e0 x;
    public boolean y;

    @NotNull
    public final e0<List<AHETemplateItem>> z;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ g a;

        public a(g gVar) {
            this.a = gVar;
        }

        public final void a(@NotNull String str, @NotNull CheckoutUseCase$handleCheckout$2 checkoutUseCase$handleCheckout$2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1673576903")) {
                iSurgeon.surgeon$dispatch("1673576903", new Object[]{this, str, 1000L, checkoutUseCase$handleCheckout$2});
                return;
            }
            kotlin.jvm.internal.i.f(str, CouponCodeRepository.EXTRA_COUPON_INFO);
            this.a.R(str, checkoutUseCase$handleCheckout$2);
            if (l.a == null) {
                checkoutUseCase$handleCheckout$2.invoke();
            }
        }

        public final void b(@NotNull Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1016441081")) {
                iSurgeon.surgeon$dispatch("-1016441081", new Object[]{this, bundle});
            } else {
                kotlin.jvm.internal.i.f(bundle, "bundle");
                this.a.t(bundle);
            }
        }

        public final void c(@NotNull CheckoutUseCase$handleCheckout$1 checkoutUseCase$handleCheckout$1) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "961358405")) {
                iSurgeon.surgeon$dispatch("961358405", new Object[]{this, checkoutUseCase$handleCheckout$1});
            } else {
                this.a.k0(checkoutUseCase$handleCheckout$1);
            }
        }

        public final void d(@NotNull Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "446419693")) {
                iSurgeon.surgeon$dispatch("446419693", new Object[]{this, bundle});
            } else {
                this.a.K1(bundle);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [com.aliexpress.android.aeaicart.viewmodel.b, com.aliexpress.service.eventcenter.a] */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.aliexpress.android.aeaicart.viewmodel.c, com.aliexpress.service.eventcenter.a] */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.aliexpress.android.aeaicart.viewmodel.d, com.aliexpress.service.eventcenter.a] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.aliexpress.android.aeaicart.viewmodel.e, com.aliexpress.service.eventcenter.a] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.aliexpress.android.aeaicart.viewmodel.f, com.aliexpress.service.eventcenter.a] */
    public PageViewModel(@NotNull g gVar, @NotNull Map<String, ? extends Object> map) {
        lu.b bVar = new lu.b();
        bVar.x(map);
        this.a = bVar;
        this.b = new WeakReference<>(gVar);
        this.c = new y(bVar);
        this.d = new x(bVar);
        this.e = new com.aliexpress.android.aeaicart.usecase.b(bVar);
        CheckoutUseCase checkoutUseCase = new CheckoutUseCase(bVar);
        this.f = checkoutUseCase;
        this.g = new t(bVar);
        this.h = new s(bVar);
        kv1.l<Map<String, ? extends Object>, l> lVar = new kv1.l<Map<String, ? extends Object>, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$reloadListener$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return l.a;
            }

            public final void invoke(@Nullable Map<String, ? extends Object> map2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "601153088")) {
                    iSurgeon.surgeon$dispatch("601153088", new Object[]{this, map2});
                } else {
                    this.this$0.F(map2);
                }
            }
        };
        kv1.l<Map<String, ? extends Object>, l> lVar2 = new kv1.l<Map<String, ? extends Object>, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$asyncListener$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return l.a;
            }

            public final void invoke(@Nullable Map<String, ? extends Object> map2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "942989609")) {
                    iSurgeon.surgeon$dispatch("942989609", new Object[]{this, map2});
                } else {
                    this.this$0.E(map2);
                }
            }
        };
        kv1.l<Map<String, ? extends Object>, l> lVar3 = new kv1.l<Map<String, ? extends Object>, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$refreshSummaryListener$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return l.a;
            }

            public final void invoke(@Nullable Map<String, ? extends Object> map2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1355645198")) {
                    iSurgeon.surgeon$dispatch("-1355645198", new Object[]{this, map2});
                } else {
                    PageViewModel.m(this.this$0);
                }
            }
        };
        kv1.l<Map<String, ? extends Object>, l> lVar4 = new kv1.l<Map<String, ? extends Object>, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$checkoutListener$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return l.a;
            }

            public final void invoke(@Nullable Map<String, ? extends Object> map2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1979256787")) {
                    iSurgeon.surgeon$dispatch("-1979256787", new Object[]{this, map2});
                } else {
                    PageViewModel.l(this.this$0, map2);
                }
            }
        };
        kv1.l<Map<String, ? extends Object>, l> lVar5 = new kv1.l<Map<String, ? extends Object>, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$removeSearchRecommendFloorListener$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return l.a;
            }

            public final void invoke(@Nullable Map<String, ? extends Object> map2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-547142205")) {
                    iSurgeon.surgeon$dispatch("-547142205", new Object[]{this, map2});
                } else {
                    this.this$0.J();
                }
            }
        };
        ?? r11 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.android.aeaicart.viewmodel.b
            public final void onEventHandler(EventBean eventBean) {
                PageViewModel.d(this.a, eventBean);
            }
        };
        this.i = r11;
        ?? r12 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.android.aeaicart.viewmodel.c
            public final void onEventHandler(EventBean eventBean) {
                PageViewModel.g(this.a, eventBean);
            }
        };
        this.j = r12;
        ?? r13 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.android.aeaicart.viewmodel.d
            public final void onEventHandler(EventBean eventBean) {
                PageViewModel.e(this.a, eventBean);
            }
        };
        this.k = r13;
        ?? r14 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.android.aeaicart.viewmodel.e
            public final void onEventHandler(EventBean eventBean) {
                PageViewModel.a(this.a, eventBean);
            }
        };
        this.l = r14;
        ?? r15 = new com.aliexpress.service.eventcenter.a() { // from class: com.aliexpress.android.aeaicart.viewmodel.f
            public final void onEventHandler(EventBean eventBean) {
                PageViewModel.j(this.a, eventBean);
            }
        };
        this.m = r15;
        this.n = EmptyList.INSTANCE;
        bVar.c().b("reload", lVar);
        bVar.c().b("async", lVar2);
        bVar.c().b("refresh_summary", lVar3);
        bVar.c().b("checkout", lVar4);
        bVar.c().b("remove_search_recommend_floor", lVar5);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1955153355")) {
            iSurgeon.surgeon$dispatch("1955153355", new Object[]{this});
        } else {
            com.aliexpress.service.utils.l.a("AICART", "[subscribeDataCenterUpdate] registering subscriber, scene=" + bVar.l(), new Object[0]);
            EventCenter.b().e((com.aliexpress.service.eventcenter.a) r11, new EventType[]{EventType.build("CartEvent", 3001)});
            EventCenter.b().e((com.aliexpress.service.eventcenter.a) r12, new EventType[]{EventType.build("CartEvent", 3002)});
            EventCenter.b().e((com.aliexpress.service.eventcenter.a) r13, new EventType[]{EventType.build("CartEvent", 2001)});
            EventCenter.b().e((com.aliexpress.service.eventcenter.a) r14, new EventType[]{EventType.build("AEPerkAppear", 0)});
            EventCenter.b().e((com.aliexpress.service.eventcenter.a) r15, new EventType[]{EventType.build("AEPerkClick", 0)});
        }
        checkoutUseCase.e(new a(gVar));
        this.p = new e0<>();
        this.q = new e0<>();
        this.r = new e0<>();
        this.s = new e0<>();
        new e0();
        this.t = new e0<>();
        this.u = new e0(Boolean.TRUE);
        this.v = new e0<>();
        this.w = new e0<>();
        this.x = new e0();
        this.z = new e0<>();
        this.B = new e0<>();
    }

    public static void a(PageViewModel pageViewModel, EventBean eventBean) {
        Object obj;
        List list;
        l lVar;
        Object next;
        JSONObject jSONObject;
        JSONObject fields;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "98969635")) {
            iSurgeon.surgeon$dispatch("98969635", new Object[]{pageViewModel, eventBean});
            return;
        }
        kotlin.jvm.internal.i.f(pageViewModel, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1120024112")) {
            iSurgeon2.surgeon$dispatch("-1120024112", new Object[]{pageViewModel, eventBean});
            return;
        }
        try {
            String strS = pageViewModel.s(eventBean);
            if (strS == null || !pageViewModel.I() || (list = (List) pageViewModel.L().d()) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof ProductAHEFloorViewModel) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            do {
                lVar = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                fields = ((ProductAHEFloorViewModel) next).getComponent().getFields();
                if (kotlin.jvm.internal.i.a((fields == null || (jSONObject3 = fields.getJSONObject("productBaseView")) == null) ? null : jSONObject3.getString("cartId"), strS)) {
                    break;
                }
            } while (!kotlin.jvm.internal.i.a((fields == null || (jSONObject2 = fields.getJSONObject("itemView")) == null) ? null : jSONObject2.getString("cartId"), strS));
            ProductAHEFloorViewModel productAHEFloorViewModel = (ProductAHEFloorViewModel) next;
            if (productAHEFloorViewModel == null) {
                return;
            }
            JSONObject fields2 = productAHEFloorViewModel.getComponent().getFields();
            boolean booleanValue = (fields2 == null || (jSONObject = fields2.getJSONObject("checkbox")) == null) ? false : jSONObject.getBooleanValue("selected");
            com.aliexpress.service.utils.l.a("AICART", "[handlePerkAppear] cartId=" + strS + ", refresh via selectItem original value=" + booleanValue, new Object[0]);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("cartId", strS);
            jSONObject4.put("isSelected", Boolean.valueOf(booleanValue));
            q<String, JSONObject, Context, l> qVarI1 = productAHEFloorViewModel.i1();
            if (qVarI1 != null) {
                qVarI1.invoke("selectItem", jSONObject4, (Object) null);
                lVar = l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.c("AICART", i.a.a(th2, new StringBuilder("[handlePerkAppear] error: ")), new Object[0]);
        }
    }

    public static void d(PageViewModel pageViewModel, EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1392191204")) {
            iSurgeon.surgeon$dispatch("1392191204", new Object[]{pageViewModel, eventBean});
            return;
        }
        kotlin.jvm.internal.i.f(pageViewModel, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1927628875")) {
            iSurgeon2.surgeon$dispatch("1927628875", new Object[]{pageViewModel, eventBean});
            return;
        }
        Object object = eventBean != null ? eventBean.getObject() : null;
        Map map = object instanceof Map ? (Map) object : null;
        if (map == null) {
            return;
        }
        eu.b bVar = eu.b.a;
        lu.b bVar2 = pageViewModel.a;
        CartScene cartSceneB = bVar.b(bVar2.l());
        Object obj = map.get("scene");
        if (kotlin.jvm.internal.i.a(cartSceneB, obj instanceof CartScene ? (CartScene) obj : null)) {
            Object obj2 = map.get("timestamp");
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (kotlin.jvm.internal.i.a(str, bVar2.o())) {
                return;
            }
            Object obj3 = map.get("ultronContext");
            bVar2.C(obj3 instanceof t20.a ? (t20.a) obj3 : null);
            bVar2.D(str);
            bVar2.s(false);
            bVar2.q(com.aliexpress.android.aeaicart.repo.repository.a.a.b(bVar2.l()));
            pageViewModel.K();
            g gVarW = pageViewModel.w();
            if (gVarW != null) {
                gVarW.L1();
            }
        }
    }

    public static void e(PageViewModel pageViewModel, EventBean eventBean) {
        List<IGalaxyComponent> listC;
        List<IGalaxyComponent> listC2;
        Pair pair;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722681279")) {
            iSurgeon.surgeon$dispatch("-722681279", new Object[]{pageViewModel, eventBean});
            return;
        }
        kotlin.jvm.internal.i.f(pageViewModel, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-119516359")) {
            iSurgeon2.surgeon$dispatch("-119516359", new Object[]{pageViewModel, eventBean});
            return;
        }
        Object object = eventBean != null ? eventBean.getObject() : null;
        Map map = object instanceof Map ? (Map) object : null;
        if (map == null) {
            return;
        }
        Object obj = map.get("scene");
        CartScene cartScene = obj instanceof CartScene ? (CartScene) obj : null;
        eu.b bVar = eu.b.a;
        lu.b bVar2 = pageViewModel.a;
        CartScene cartSceneB = bVar.b(bVar2.l());
        if (cartScene == null || kotlin.jvm.internal.i.a(cartSceneB, cartScene)) {
            Object obj2 = map.get("rollbackData");
            Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
            if (map2 == null || map2.isEmpty()) {
                com.aliexpress.service.utils.l.a("AICART", "[handleNeedRollback] fallback to component.rollBack()", new Object[0]);
                t20.a aVarN = bVar2.n();
                if (aVarN != null && (listC = aVarN.c()) != null) {
                    Iterator<T> it = listC.iterator();
                    while (it.hasNext()) {
                        ((IGalaxyComponent) it.next()).rollBack();
                    }
                }
            } else {
                com.aliexpress.service.utils.l.a("AICART", "[handleNeedRollback] precise rollback, cartIds=" + map2.keySet(), new Object[0]);
                t20.a aVarN2 = bVar2.n();
                if (aVarN2 != null && (listC2 = aVarN2.c()) != null) {
                    for (IGalaxyComponent iGalaxyComponent : listC2) {
                        JSONObject fields = iGalaxyComponent.getFields();
                        Object obj3 = fields != null ? fields.get("itemView") : null;
                        Map map3 = obj3 instanceof Map ? (Map) obj3 : null;
                        Object obj4 = map3 != null ? map3.get("cartId") : null;
                        String str = obj4 instanceof String ? (String) obj4 : null;
                        if (str != null && (pair = (Pair) map2.get(str)) != null) {
                            Boolean bool = (Boolean) pair.component1();
                            bool.booleanValue();
                            Integer num = (Integer) pair.component2();
                            JSONObject fields2 = iGalaxyComponent.getFields();
                            Object obj5 = fields2 != null ? fields2.get("checkbox") : null;
                            Map map4 = p.h(obj5) ? (Map) obj5 : null;
                            if (map4 != null) {
                                map4.put("selected", bool);
                            }
                            if (num != null) {
                                JSONObject fields3 = iGalaxyComponent.getFields();
                                Object obj6 = fields3 != null ? fields3.get("quantityView") : null;
                                Map map5 = p.h(obj6) ? (Map) obj6 : null;
                                if (map5 != null) {
                                    map5.put("current", num.toString());
                                }
                            }
                        }
                    }
                }
            }
            pageViewModel.K();
            g gVarW = pageViewModel.w();
            if (gVarW != null) {
                gVarW.L1();
            }
        }
    }

    public static void f(PageViewModel pageViewModel, List list) {
        CartAheAdapterDelegate cartAheAdapterDelegate;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-152068553")) {
            iSurgeon.surgeon$dispatch("-152068553", new Object[]{pageViewModel, list});
            return;
        }
        kotlin.jvm.internal.i.f(pageViewModel, "this$0");
        if (list == null || (cartAheAdapterDelegate = pageViewModel.A) == null) {
            return;
        }
        cartAheAdapterDelegate.x(list);
    }

    public static void g(PageViewModel pageViewModel, EventBean eventBean) {
        List list;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        CartReducePriceItem cartReducePriceItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-530453745")) {
            iSurgeon.surgeon$dispatch("-530453745", new Object[]{pageViewModel, eventBean});
            return;
        }
        kotlin.jvm.internal.i.f(pageViewModel, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1088023243")) {
            iSurgeon2.surgeon$dispatch("-1088023243", new Object[]{pageViewModel, eventBean});
            return;
        }
        Object object = eventBean != null ? eventBean.getObject() : null;
        Map map = object instanceof Map ? (Map) object : null;
        if (map == null) {
            return;
        }
        eu.b bVar = eu.b.a;
        lu.b bVar2 = pageViewModel.a;
        CartScene cartSceneB = bVar.b(bVar2.l());
        Object obj = map.get("scene");
        if (kotlin.jvm.internal.i.a(cartSceneB, obj instanceof CartScene ? (CartScene) obj : null)) {
            bVar2.q(com.aliexpress.android.aeaicart.repo.repository.a.a.b(bVar2.l()));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1958058716")) {
                iSurgeon3.surgeon$dispatch("-1958058716", new Object[]{pageViewModel});
                return;
            }
            Map<String, Map<String, Object>> mapB = bVar2.b();
            Map<String, Object> map2 = mapB != null ? mapB.get("cartPageRecommendResultMap") : null;
            if (map2 == null || map2.isEmpty()) {
                bVar2.z(null);
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof JSONObject) {
                    jSONObject2 = (JSONObject) value;
                } else if (value instanceof Map) {
                    kotlin.jvm.internal.i.d(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    jSONObject2 = new JSONObject((Map) value);
                } else {
                    jSONObject2 = null;
                }
                if (jSONObject2 != null && (cartReducePriceItem = (CartReducePriceItem) JSON.parseObject(jSONObject2.toJSONString(), CartReducePriceItem.class)) != null) {
                    linkedHashMap.put(key, cartReducePriceItem);
                }
            }
            bVar2.z(linkedHashMap);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-292237631")) {
                iSurgeon4.surgeon$dispatch("-292237631", new Object[]{pageViewModel, linkedHashMap});
                return;
            }
            if (linkedHashMap.isEmpty() || (list = (List) pageViewModel.L().d()) == null) {
                return;
            }
            ArrayList<ProductAHEFloorViewModel> arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof ProductAHEFloorViewModel) {
                    arrayList.add(obj2);
                }
            }
            for (ProductAHEFloorViewModel productAHEFloorViewModel : arrayList) {
                JSONObject fields = productAHEFloorViewModel.getComponent().getFields();
                String string = (fields == null || (jSONObject = fields.getJSONObject("itemView")) == null) ? null : jSONObject.getString("cartId");
                if (string != null && linkedHashMap.containsKey(string)) {
                    JSONObject fields2 = productAHEFloorViewModel.getComponent().getFields();
                    JSONObject jSONObject3 = fields2 != null ? fields2.getJSONObject("itemView") : null;
                    if (jSONObject3 != null) {
                        EventCenter.b().d(EventBean.build(EventType.build("AHE_PRODUCT_REFRESH_EVENT", 10000001), jSONObject3));
                    }
                }
            }
        }
    }

    public static void j(PageViewModel pageViewModel, EventBean eventBean) {
        Object obj;
        List list;
        l lVar;
        Object next;
        JSONObject fields;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1204488893")) {
            iSurgeon.surgeon$dispatch("1204488893", new Object[]{pageViewModel, eventBean});
            return;
        }
        kotlin.jvm.internal.i.f(pageViewModel, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1810163385")) {
            iSurgeon2.surgeon$dispatch("1810163385", new Object[]{pageViewModel, eventBean});
            return;
        }
        try {
            String strS = pageViewModel.s(eventBean);
            if (strS == null || !pageViewModel.I() || (list = (List) pageViewModel.L().d()) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof ProductAHEFloorViewModel) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            do {
                lVar = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                fields = ((ProductAHEFloorViewModel) next).getComponent().getFields();
                if (kotlin.jvm.internal.i.a((fields == null || (jSONObject2 = fields.getJSONObject("productBaseView")) == null) ? null : jSONObject2.getString("cartId"), strS)) {
                    break;
                }
            } while (!kotlin.jvm.internal.i.a((fields == null || (jSONObject = fields.getJSONObject("itemView")) == null) ? null : jSONObject.getString("cartId"), strS));
            ProductAHEFloorViewModel productAHEFloorViewModel = (ProductAHEFloorViewModel) next;
            if (productAHEFloorViewModel == null) {
                return;
            }
            com.aliexpress.service.utils.l.a("AICART", "[handlePerkClick] cartId=" + strS + ", scroll to floor", new Object[0]);
            g gVarW = pageViewModel.w();
            if (gVarW != null) {
                gVarW.I0(productAHEFloorViewModel, true);
                lVar = l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.c("AICART", i.a.a(th2, new StringBuilder("[handlePerkClick] error: ")), new Object[0]);
        }
    }

    public static final void k(PageViewModel pageViewModel, Throwable th, boolean z) {
        g gVarW;
        pageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1413102070")) {
            iSurgeon.surgeon$dispatch("1413102070", new Object[]{pageViewModel, th, Boolean.valueOf(z)});
            return;
        }
        com.aliexpress.service.utils.l.b("AICART", androidx.work.impl.utils.d.a("[handleAsync] onFailure, isLoadMore=", z), th, new Object[0]);
        if (z) {
            pageViewModel.y = false;
        }
        g gVarW2 = pageViewModel.w();
        if (gVarW2 != null) {
            gVarW2.d0(false);
        }
        String message = th.getMessage();
        if (message != null && (gVarW = pageViewModel.w()) != null) {
            gVarW.w(message);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-185283118")) {
            iSurgeon2.surgeon$dispatch("-185283118", new Object[]{pageViewModel});
        }
    }

    public static final void l(PageViewModel pageViewModel, Map map) {
        pageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-4295994")) {
            iSurgeon.surgeon$dispatch("-4295994", new Object[]{pageViewModel, map});
            return;
        }
        Object obj = map != null ? map.get("splitOrder") : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        com.aliexpress.service.utils.l.a("AICART", androidx.work.impl.utils.d.a("[handleCheckout] splitOrder=", zBooleanValue), new Object[0]);
        pageViewModel.f.c(zBooleanValue);
    }

    public static final void m(PageViewModel pageViewModel) {
        pageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813810246")) {
            iSurgeon.surgeon$dispatch("-813810246", new Object[]{pageViewModel});
            return;
        }
        List list = (List) pageViewModel.H().d();
        if (list != null) {
            pageViewModel.H().j(list);
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void A(@Nullable com.aliexpress.anc.core.container.l.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1187709029")) {
            iSurgeon.surgeon$dispatch("-1187709029", new Object[]{this, aVar});
        } else if (kotlin.jvm.internal.i.a(b().d(), Boolean.TRUE) && !this.y) {
            this.y = true;
            this.a.c().a("async", h0.b(new Pair("trigger", "loadMore")));
        }
    }

    @NotNull
    public final lu.b B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-871401035") ? (lu.b) iSurgeon.surgeon$dispatch("-871401035", new Object[]{this}) : this.a;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final e0<h> getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1710014878") ? (e0) iSurgeon.surgeon$dispatch("-1710014878", new Object[]{this}) : this.t;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final e0<List<IAncItemModel>> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-766756177") ? (e0) iSurgeon.surgeon$dispatch("-766756177", new Object[]{this}) : this.q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$1] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$2] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$3] */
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
    public final void E(@Nullable Map<String, ? extends Object> map) {
        g gVarW;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2014582436")) {
            iSurgeon.surgeon$dispatch("-2014582436", new Object[]{this, map});
            return;
        }
        if (map == null) {
            return;
        }
        Object obj = map.get("trigger");
        String str = obj instanceof String ? (String) obj : null;
        final boolean zA = kotlin.jvm.internal.i.a(str, "loadMore");
        com.aliexpress.service.utils.l.a("AICART", "[handleAsync] trigger=" + str + ", isLoadMore=" + zA, new Object[0]);
        if (kotlin.jvm.internal.i.a(this.a.l(), CartScene.ChoiceTab.INSTANCE) && !zA && (gVarW = w()) != null) {
            gVarW.d0(true);
        }
        this.e.c(map, new kv1.l<Map<String, ? extends Object>, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Map<String, ? extends Object>) obj2);
                return l.a;
            }

            public final void invoke(@NotNull Map<String, ? extends Object> map2) {
                g gVarW2;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "150032845")) {
                    iSurgeon2.surgeon$dispatch("150032845", new Object[]{this, map2});
                    return;
                }
                kotlin.jvm.internal.i.f(map2, "info");
                if (ju.b.a(map2.get("needLoading")) && (gVarW2 = this.this$0.w()) != null) {
                    gVarW2.d0(true);
                }
                if (ju.b.a(map2.get("needReload"))) {
                    this.this$0.B().u();
                    g gVarW3 = this.this$0.w();
                    if (gVarW3 != null) {
                        gVarW3.L1();
                    }
                    this.this$0.B().c().a("refresh_summary", null);
                    Object obj2 = map2.get("affectedCartIds");
                    List<String> list = obj2 instanceof List ? (List) obj2 : null;
                    List list2 = list;
                    if (list2 == null || list2.isEmpty()) {
                        EventCenter.b().d(EventBean.build(EventType.build("AHE_PRODUCT_REFRESH_EVENT", 10000001), new JSONObject()));
                        return;
                    }
                    for (String str2 : list) {
                        EventCenter eventCenterB = EventCenter.b();
                        EventType eventTypeBuild = EventType.build("AHE_PRODUCT_REFRESH_EVENT", 10000001);
                        JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("cartId", str2);
                        l lVar = l.a;
                        eventCenterB.d(EventBean.build(eventTypeBuild, jSONObjectA));
                    }
                }
            }
        }, new kv1.l<Map<String, ? extends Object>, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Map<String, ? extends Object>) obj2);
                return l.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v2, types: [com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$2$1] */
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
            public final void invoke(@NotNull Map<String, ? extends Object> map2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1111646862")) {
                    iSurgeon2.surgeon$dispatch("1111646862", new Object[]{this, map2});
                    return;
                }
                kotlin.jvm.internal.i.f(map2, "<anonymous parameter 0>");
                com.aliexpress.service.utils.l.a("AICART", "[handleAsync] onSuccess, isLoadMore=" + zA, new Object[0]);
                this.K();
                g gVarW2 = this.w();
                if (gVarW2 != null) {
                    gVarW2.L1();
                }
                if (zA) {
                    PageViewModel pageViewModel = this;
                    pageViewModel.y = false;
                    EmptyList emptyList = (List) pageViewModel.L().d();
                    if (emptyList == null) {
                        emptyList = EmptyList.INSTANCE;
                    }
                    final PageViewModel pageViewModel2 = this;
                    pageViewModel.h.e(emptyList, new kv1.l<String, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$2.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((String) obj2);
                            return l.a;
                        }

                        public final void invoke(@NotNull String str2) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "2075692532")) {
                                iSurgeon3.surgeon$dispatch("2075692532", new Object[]{this, str2});
                                return;
                            }
                            kotlin.jvm.internal.i.f(str2, DialogData.ActionBtn.ACTION_URL);
                            g gVarW3 = pageViewModel2.w();
                            if (gVarW3 != null) {
                                gVarW3.N(str2);
                            }
                        }
                    });
                }
                g gVarW3 = this.w();
                if (gVarW3 != null) {
                    gVarW3.d0(false);
                }
            }
        }, new kv1.l<Throwable, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleAsync$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Throwable) obj2);
                return l.a;
            }

            public final void invoke(@NotNull Throwable th) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1382609857")) {
                    iSurgeon2.surgeon$dispatch("-1382609857", new Object[]{this, th});
                } else {
                    kotlin.jvm.internal.i.f(th, "it");
                    PageViewModel.k(this.this$0, th, zA);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [com.aliexpress.android.aeaicart.viewmodel.PageViewModel$prepareReloadState$1] */
    /* JADX WARN: Type inference failed for: r0v24, types: [com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleReload$1] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleReload$2] */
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
    public final void F(@Nullable Map<String, ? extends Object> map) {
        g gVarW;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-93717415")) {
            iSurgeon.surgeon$dispatch("-93717415", new Object[]{this, map});
            return;
        }
        Object obj = map != null ? map.get("trigger") : null;
        final String str = obj instanceof String ? (String) obj : null;
        StringBuilder sbA = androidx.appcompat.view.a.a("[handleReload] trigger=", str, ", scene=");
        lu.b bVar = this.a;
        sbA.append(bVar.l());
        com.aliexpress.service.utils.l.a("AICART", sbA.toString(), new Object[0]);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-307479702")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-307479702", new Object[]{this, str})).booleanValue();
        } else if (kotlin.jvm.internal.i.a(str, "firstRender") && this.c.b()) {
            if (bVar.f()) {
                com.aliexpress.service.utils.l.a("AICART", "[handleReload] firstRender disk cache HIT, render as loading placeholder", new Object[0]);
                K();
            } else {
                com.aliexpress.service.utils.l.a("AICART", "[handleReload] firstRender memory cache HIT", new Object[0]);
                fu.a aVar = fu.a.a;
                if (!aVar.b() || su.b.a.b() == null) {
                    p();
                } else {
                    g gVarW2 = w();
                    if (gVarW2 != null) {
                        gVarW2.C();
                    }
                    g gVarW3 = w();
                    if (gVarW3 != 0) {
                        gVarW3.x1(aVar.c(), new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$prepareReloadState$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m141invoke();
                                return l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m141invoke() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "401676833")) {
                                    iSurgeon3.surgeon$dispatch("401676833", new Object[]{this});
                                } else {
                                    this.this$0.p();
                                }
                            }
                        });
                    }
                }
                zBooleanValue = false;
            }
        } else if (kotlin.jvm.internal.i.a(str, "firstRender")) {
            com.aliexpress.service.utils.l.a("AICART", "[handleReload] firstRender no cache, show placeholder", new Object[0]);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "416147572")) {
                iSurgeon3.surgeon$dispatch("416147572", new Object[]{this});
            } else {
                IntRange intRange = new IntRange(1, 4);
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(intRange));
                d0 it = intRange.iterator();
                while (it.hasNext()) {
                    it.c();
                    arrayList.add(new com.aliexpress.android.aeaicart.viewmodel.floor.e(new GalaxyComponent(new JSONObject(), "native", new JSONObject(), i0.e()), bVar));
                }
                L().m(arrayList);
                com.aliexpress.service.utils.l.a("AICART", "[injectPlaceholderFloors] injected 4 placeholders", new Object[0]);
            }
        } else if (kotlin.jvm.internal.i.a(str, "silentRefresh")) {
            com.aliexpress.service.utils.l.a("AICART", "[handleReload] silentRefresh, keep current data and refresh in background", new Object[0]);
        } else {
            CartScene cartSceneL = bVar.l();
            CartScene cartSceneA = eu.b.a.a(cartSceneL);
            if ((kotlin.jvm.internal.i.a(cartSceneL, CartScene.Default.INSTANCE) || kotlin.jvm.internal.i.a(cartSceneA, CartScene.FilterItem.INSTANCE)) && kotlin.jvm.internal.i.a(str, "filter") && (gVarW = w()) != null) {
                gVarW.d0(true);
            }
        }
        if (zBooleanValue) {
            this.d.c(map, new kv1.a<l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleReload$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m140invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m140invoke() {
                    List list;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1689718927")) {
                        iSurgeon4.surgeon$dispatch("-1689718927", new Object[]{this});
                        return;
                    }
                    com.aliexpress.service.utils.l.a("AICART", "[handleReload] renderRequest onSuccess, trigger=" + str + ", scene=" + this.B().l(), new Object[0]);
                    this.K();
                    if (kotlin.jvm.internal.i.a(str, "refreshCart") && (list = (List) this.L().d()) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : list) {
                            if (obj2 instanceof com.aliexpress.android.aeaicart.viewmodel.floor.f) {
                                arrayList2.add(obj2);
                            }
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            ((com.aliexpress.android.aeaicart.viewmodel.floor.f) it2.next()).e1();
                        }
                    }
                    g gVarW4 = this.w();
                    if (gVarW4 != null) {
                        gVarW4.d0(false);
                    }
                    this.getState().m(h.d);
                    g gVarW5 = this.w();
                    if (gVarW5 != null) {
                        gVarW5.L1();
                    }
                    ANCContainerView.i iVar = this.o;
                    if (iVar != null) {
                        iVar.a(true);
                    }
                    PageViewModel pageViewModel = this;
                    pageViewModel.o = null;
                    pageViewModel.N();
                    if (kotlin.jvm.internal.i.a(str, "firstRender")) {
                        this.o();
                    }
                    if (kotlin.jvm.internal.i.a(str, "filter")) {
                        return;
                    }
                    this.M();
                }
            }, new kv1.l<Throwable, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$handleReload$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Throwable) obj2);
                    return l.a;
                }

                public final void invoke(@NotNull Throwable th) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1907785435")) {
                        iSurgeon4.surgeon$dispatch("-1907785435", new Object[]{this, th});
                        return;
                    }
                    kotlin.jvm.internal.i.f(th, "<anonymous parameter 0>");
                    com.aliexpress.service.utils.l.c("AICART", "[handleReload] renderRequest onFailure, scene=" + this.this$0.B().l() + ", trigger=" + str, new Object[0]);
                    g gVarW4 = this.this$0.w();
                    if (gVarW4 != null) {
                        gVarW4.d0(false);
                    }
                    this.this$0.getState().m(h.d);
                    ANCContainerView.i iVar = this.this$0.o;
                    if (iVar != null) {
                        iVar.a(false);
                    }
                    this.this$0.o = null;
                }
            });
        }
    }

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
    public final void G(@NotNull ANCContainerView aNCContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-716692872")) {
            iSurgeon.surgeon$dispatch("-716692872", new Object[]{this, aNCContainerView});
            return;
        }
        kotlin.jvm.internal.i.f(aNCContainerView, "ancContainerView");
        x0 x0Var = new x0(com.lazada.msg.ui.component.translationpanel.i.a("carts", true));
        x0Var.n(AHECartAddOnTrackEventHandler.AHE_EVENT_CART_ADDON_TRACK, new AHECartAddOnTrackEventHandler());
        x0Var.n(AHECartGlobalEventHandler.DX_EVENT_CART_GLOBAL_EVENT, new AHECartGlobalEventHandler());
        x0Var.m(AHECartContextGetDataParser.DX_EVENT_CART_CONTEXT_GET, new AHECartContextGetDataParser(new WeakReference(this)));
        x0Var.q(AHEAddOnProgressBarWidgetNode.AHE_ADDON_WIDGET_NODE_ID, new AHEAddOnProgressBarWidgetNode.Builder());
        CartAheAdapterDelegate cartAheAdapterDelegate = new CartAheAdapterDelegate(x0Var);
        cartAheAdapterDelegate.h = xu.b.a.a();
        this.A = cartAheAdapterDelegate;
        Context context = aNCContainerView.getContext();
        androidx.lifecycle.x xVar = context instanceof androidx.lifecycle.x ? (androidx.lifecycle.x) context : null;
        if (xVar != null) {
            this.z.f(xVar, new com.alibaba.global.payment.ui.viewholder2.d0(this, 1));
        }
        ANCAdapterHelper adapterHelper = aNCContainerView.getAdapterHelper();
        CartAheAdapterDelegate cartAheAdapterDelegate2 = this.A;
        kotlin.jvm.internal.i.c(cartAheAdapterDelegate2);
        cartAheAdapterDelegate2.setLifecycleOwner(adapterHelper.h());
        adapterHelper.g().E().k(IAncItemModel.class, cartAheAdapterDelegate2);
    }

    public final boolean I() {
        g gVarW;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2049056698")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2049056698", new Object[]{this})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(this.a.l(), CartScene.Default.INSTANCE) && (gVarW = w()) != null && gVarW.q2();
    }

    public final void J() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-387999599")) {
            iSurgeon.surgeon$dispatch("-387999599", new Object[]{this});
            return;
        }
        try {
            List list = (List) L().d();
            if (list == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!(((IAncItemModel) obj) instanceof com.aliexpress.android.aeaicart.viewmodel.floor.g)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() != list.size()) {
                L().m(arrayList);
            }
        } catch (Exception e) {
            com.aliexpress.service.utils.l.b("AICART", "removeSearchRecommendFloor failed", e, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v16, types: [com.aliexpress.android.aeaicart.viewmodel.PageViewModel$repackageAndReload$5$1] */
    public final void K() {
        Object obj;
        IGalaxyComponent iGalaxyComponent;
        JSONArray jSONArray;
        JSONObject fields;
        Object next;
        IGalaxyComponent iGalaxyComponent2;
        ArrayList arrayList;
        g gVarW;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1466300624")) {
            iSurgeon.surgeon$dispatch("-1466300624", new Object[]{this});
            return;
        }
        lu.b bVar = this.a;
        t20.a aVarN = bVar.n();
        StringBuilder sb = new StringBuilder("[repackageAndReload] ultronContext=");
        sb.append(aVarN != null);
        com.aliexpress.service.utils.l.a("AICART", sb.toString(), new Object[0]);
        if (aVarN == null) {
            return;
        }
        yu.b bVarB = yu.a.a.b(aVarN, bVar);
        StringBuilder sb2 = new StringBuilder("[repackageAndReload] parsed: header=");
        List<IAncItemModel> listE = bVarB.e();
        CartSummaryModel cartSummaryModel = null;
        sb2.append(listE != null ? Integer.valueOf(listE.size()) : null);
        sb2.append(", body=");
        List<IAncItemModel> listB = bVarB.b();
        sb2.append(listB != null ? Integer.valueOf(listB.size()) : null);
        sb2.append(", footer=");
        List<IAncItemModel> listC = bVarB.c();
        sb2.append(listC != null ? Integer.valueOf(listC.size()) : null);
        sb2.append(", hasMore=");
        sb2.append(bVarB.d());
        com.aliexpress.service.utils.l.a("AICART", sb2.toString(), new Object[0]);
        try {
            gd0.e.a.a().q("Cart");
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        Iterator<T> it = this.n.iterator();
        while (it.hasNext()) {
            ((com.aliexpress.android.aeaicart.viewmodel.a) it.next()).Y0();
        }
        ListBuilder listBuilderA = kotlin.collections.q.a();
        List<IAncItemModel> listE2 = bVarB.e();
        if (listE2 != null) {
            for (IAncItemModel iAncItemModel : listE2) {
                com.aliexpress.android.aeaicart.viewmodel.a aVar = iAncItemModel instanceof com.aliexpress.android.aeaicart.viewmodel.a ? (com.aliexpress.android.aeaicart.viewmodel.a) iAncItemModel : null;
                if (aVar != null) {
                    listBuilderA.add(aVar);
                }
            }
        }
        List<IAncItemModel> listB2 = bVarB.b();
        if (listB2 != null) {
            for (IAncItemModel iAncItemModel2 : listB2) {
                com.aliexpress.android.aeaicart.viewmodel.a aVar2 = iAncItemModel2 instanceof com.aliexpress.android.aeaicart.viewmodel.a ? (com.aliexpress.android.aeaicart.viewmodel.a) iAncItemModel2 : null;
                if (aVar2 != null) {
                    listBuilderA.add(aVar2);
                }
            }
        }
        List<IAncItemModel> listC2 = bVarB.c();
        if (listC2 != null) {
            for (IAncItemModel iAncItemModel3 : listC2) {
                com.aliexpress.android.aeaicart.viewmodel.a aVar3 = iAncItemModel3 instanceof com.aliexpress.android.aeaicart.viewmodel.a ? (com.aliexpress.android.aeaicart.viewmodel.a) iAncItemModel3 : null;
                if (aVar3 != null) {
                    listBuilderA.add(aVar3);
                }
            }
        }
        List<? extends com.aliexpress.android.aeaicart.viewmodel.a> listBuild = listBuilderA.build();
        this.n = listBuild;
        Iterator<T> it2 = listBuild.iterator();
        while (it2.hasNext()) {
            ((com.aliexpress.android.aeaicart.viewmodel.a) it2.next()).Z0();
        }
        bVar.v(bVarB.f());
        wu.i iVar = wu.i.a;
        JSONObject jSONObjectA = iVar.a();
        PageConfig pageConfigF = bVarB.f();
        iVar.c(iVar.b(jSONObjectA, pageConfigF != null ? pageConfigF.getGlobal_price_local_config() : null));
        StringBuilder sb3 = new StringBuilder("[repackageAndReload] localPriceConfigCache updated, keys=");
        JSONObject jSONObjectA2 = iVar.a();
        sb3.append(jSONObjectA2 != null ? jSONObjectA2.size() : 0);
        com.aliexpress.service.utils.l.a("AICART", sb3.toString(), new Object[0]);
        this.z.m(bVarB.a());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-764628071")) {
            iSurgeon2.surgeon$dispatch("-764628071", new Object[]{this, aVarN});
        } else {
            try {
                List<IGalaxyComponent> listC3 = aVarN.c();
                if (listC3 != null) {
                    Iterator<T> it3 = listC3.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                        iGalaxyComponent2 = (IGalaxyComponent) next;
                        if (kotlin.jvm.internal.i.a(iGalaxyComponent2.getTag(), "cart_island")) {
                            break;
                        }
                    } while (!kotlin.jvm.internal.i.a(iGalaxyComponent2.getType(), "cart_island"));
                    iGalaxyComponent = (IGalaxyComponent) next;
                } else {
                    iGalaxyComponent = null;
                }
                JSONObject jSONObject = (iGalaxyComponent == null || (fields = iGalaxyComponent.getFields()) == null) ? null : fields.getJSONObject("reachLimitNoticeVO");
                if (jSONObject == null || (jSONArray = jSONObject.getJSONArray("reachLimitGroupList")) == null || jSONArray.isEmpty()) {
                    bVar.y(null);
                } else {
                    bVar.y(jSONObject);
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                com.aliexpress.service.utils.l.c("AICART", i.a.a(th3, new StringBuilder("[parseReachLimitNoticeData] error: ")), new Object[0]);
                bVar.y(null);
            }
        }
        JSONObject jSONObjectJ = bVar.j();
        if (jSONObjectJ != null && (gVarW = w()) != 0) {
            gVarW.V1(jSONObjectJ, new kv1.p<String, List<? extends ReachLimitProduct>, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$repackageAndReload$5$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((String) obj2, (List<? extends ReachLimitProduct>) obj3);
                    return l.a;
                }

                public final void invoke(@NotNull String str, @NotNull List<? extends ReachLimitProduct> list) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "2116702975")) {
                        iSurgeon3.surgeon$dispatch("2116702975", new Object[]{this, str, list});
                        return;
                    }
                    kotlin.jvm.internal.i.f(str, "operationType");
                    kotlin.jvm.internal.i.f(list, "selectedItems");
                    this.this$0.O(str, list);
                }
            });
        }
        n().m(bVarB.e());
        L().m(bVarB.b());
        H().m(bVarB.c());
        b().m(Boolean.valueOf(bVarB.d()));
        if (kotlin.jvm.internal.i.a(bVar.l(), CartScene.Default.INSTANCE)) {
            List<IAncItemModel> listB3 = bVarB.b();
            if (listB3 != null) {
                arrayList = new ArrayList();
                for (Object obj2 : listB3) {
                    if (obj2 instanceof com.aliexpress.android.aeaicart.viewmodel.a) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = null;
            }
            List<IAncItemModel> listC4 = bVarB.c();
            if (listC4 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : listC4) {
                    if (obj3 instanceof CartSummaryModel) {
                        arrayList2.add(obj3);
                    }
                }
                cartSummaryModel = (CartSummaryModel) kotlin.collections.y.I(arrayList2);
            }
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            su.b.a.d(arrayList, cartSummaryModel);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.aeaicart.viewmodel.PageViewModel$reportGrowthFirstScreen$1] */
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
    public final void M() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "333251836")) {
            iSurgeon.surgeon$dispatch("333251836", new Object[]{this});
            return;
        }
        g gVarW = w();
        if (gVarW == null || !gVarW.q2()) {
            this.C = true;
            return;
        }
        this.C = false;
        EmptyList emptyList = (List) L().d();
        if (emptyList == null) {
            emptyList = EmptyList.INSTANCE;
        }
        this.h.f(emptyList, new kv1.l<String, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$reportGrowthFirstScreen$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return l.a;
            }

            public final void invoke(@NotNull String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1565272693")) {
                    iSurgeon2.surgeon$dispatch("1565272693", new Object[]{this, str});
                    return;
                }
                kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
                g gVarW2 = this.this$0.w();
                if (gVarW2 != null) {
                    gVarW2.N(str);
                }
            }
        });
    }

    public final void N() {
        g gVarW;
        g gVarW2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1259942805")) {
            iSurgeon.surgeon$dispatch("1259942805", new Object[]{this});
            return;
        }
        PageConfig pageConfigG = this.a.g();
        if (pageConfigG == null) {
            return;
        }
        JSONObject globalDataToastTip = pageConfigG.getGlobalDataToastTip();
        if (globalDataToastTip != null) {
            String string = globalDataToastTip.getString("tip");
            String string2 = globalDataToastTip.getString("bizType");
            if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            int intValue = globalDataToastTip.getIntValue("expireHour");
            if (string != null && string.length() != 0 && (gVarW2 = w()) != null) {
                gVarW2.p0(intValue, string, string2);
            }
        }
        JSONArray newFunctionGuidance = pageConfigG.getNewFunctionGuidance();
        if (newFunctionGuidance == null || newFunctionGuidance.size() <= 0 || (gVarW = w()) == null) {
            return;
        }
        gVarW.g2(newFunctionGuidance);
    }

    public final void O(@NotNull String str, @NotNull List<? extends ReachLimitProduct> list) {
        Object obj;
        lu.b bVar = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "132040057")) {
            iSurgeon.surgeon$dispatch("132040057", new Object[]{this, str, list});
            return;
        }
        try {
            t20.a aVarN = bVar.n();
            if (aVarN != null) {
                List<IGalaxyComponent> listC = aVarN.c();
                IGalaxyComponent iGalaxyComponent = null;
                Object obj2 = null;
                if (listC != null) {
                    for (Object obj3 : listC) {
                        IGalaxyComponent iGalaxyComponent2 = (IGalaxyComponent) obj3;
                        if (!kotlin.jvm.internal.i.a(iGalaxyComponent2.getTag(), "cart_island") && !kotlin.jvm.internal.i.a(iGalaxyComponent2.getType(), "cart_island")) {
                        }
                        obj2 = obj3;
                    }
                    iGalaxyComponent = (IGalaxyComponent) obj2;
                }
                if (iGalaxyComponent != null) {
                    iGalaxyComponent.record();
                    iGalaxyComponent.writeFields("operationType", str);
                    iGalaxyComponent.writeFields("deleteItemVOS", JSON.toJSON(list));
                    bVar.c().a("async", i0.i(new Pair[]{new Pair("trigger", str), new Pair("asyncObject", iGalaxyComponent)}));
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.c("AICART", i.a.a(th2, new StringBuilder("[triggerIslandAsync] error: ")), new Object[0]);
        }
    }

    public final void P() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58903836")) {
            iSurgeon.surgeon$dispatch("-58903836", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.l.a("AICART", "[unsubscribeDataCenterUpdate] unregistering subscriber", new Object[0]);
        EventCenter.b().f(this.i);
        EventCenter.b().f(this.j);
        EventCenter.b().f(this.k);
        EventCenter.b().f(this.l);
        EventCenter.b().f(this.m);
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "477329415") ? (e0) iSurgeon.surgeon$dispatch("477329415", new Object[]{this}) : this.w;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "42227922") ? (e0) iSurgeon.surgeon$dispatch("42227922", new Object[]{this}) : this.s;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<Boolean> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "477979596") ? (LiveData) iSurgeon.surgeon$dispatch("477979596", new Object[]{this}) : this.u;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<JSONObject> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1568277356") ? (LiveData) iSurgeon.surgeon$dispatch("1568277356", new Object[]{this}) : this.x;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void l0(@Nullable ANCContainerView.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1117442443")) {
            iSurgeon.surgeon$dispatch("1117442443", new Object[]{this, iVar});
            return;
        }
        StringBuilder sb = new StringBuilder("[refresh] PTR triggered, callback=");
        sb.append(iVar != null);
        com.aliexpress.service.utils.l.a("AICART", sb.toString(), new Object[0]);
        this.o = iVar;
        getState().m(h.e);
        this.a.c().a("reload", h0.b(new Pair("trigger", "refreshCart")));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.aeaicart.viewmodel.PageViewModel$adjustContentOffsetIfNeeded$scrolled$1] */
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
    public final void o() {
        g gVarW;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-276352786")) {
            iSurgeon.surgeon$dispatch("-276352786", new Object[]{this});
            return;
        }
        EmptyList emptyList = (List) L().d();
        if (emptyList == null) {
            emptyList = EmptyList.INSTANCE;
        }
        if (this.g.b(emptyList, new kv1.l<IAncItemModel, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.PageViewModel$adjustContentOffsetIfNeeded$scrolled$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((IAncItemModel) obj);
                return l.a;
            }

            public final void invoke(@NotNull IAncItemModel iAncItemModel) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "523362604")) {
                    iSurgeon2.surgeon$dispatch("523362604", new Object[]{this, iAncItemModel});
                    return;
                }
                kotlin.jvm.internal.i.f(iAncItemModel, "floor");
                g gVarW2 = this.this$0.w();
                if (gVarW2 != null) {
                    gVarW2.I0(iAncItemModel, false);
                }
            }
        }) || (gVarW = w()) == null) {
            return;
        }
        gVarW.p();
    }

    public final void onCreate(@NotNull androidx.lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-775613445")) {
            iSurgeon.surgeon$dispatch("-775613445", new Object[]{this, xVar});
        }
    }

    public final void onDestroy(@NotNull androidx.lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "76817355")) {
            iSurgeon.surgeon$dispatch("76817355", new Object[]{this, xVar});
        } else {
            P();
        }
    }

    public final void onPause(@NotNull androidx.lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-980517113")) {
            iSurgeon.surgeon$dispatch("-980517113", new Object[]{this, xVar});
        }
    }

    public final void onResume(@NotNull androidx.lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685631380")) {
            iSurgeon.surgeon$dispatch("-1685631380", new Object[]{this, xVar});
        }
    }

    public final void onStart(@NotNull androidx.lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967320179")) {
            iSurgeon.surgeon$dispatch("1967320179", new Object[]{this, xVar});
        }
    }

    public final void onStop(@NotNull androidx.lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1957131199")) {
            iSurgeon.surgeon$dispatch("-1957131199", new Object[]{this, xVar});
        }
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2055666276")) {
            iSurgeon.surgeon$dispatch("2055666276", new Object[]{this});
            return;
        }
        K();
        g gVarW = w();
        if (gVarW != null) {
            gVarW.L1();
        }
        e0<h> state = getState();
        h hVar = h.d;
        state.m(h.d);
        N();
        o();
        M();
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1987081602")) {
            iSurgeon.surgeon$dispatch("-1987081602", new Object[]{this});
            return;
        }
        lu.b bVar = this.a;
        if (kotlin.jvm.internal.i.a(bVar.l(), CartScene.Search.INSTANCE) || com.aliexpress.android.aeaicart.repo.repository.a.a.a(bVar.l()) != null || bVar.n() == null) {
            return;
        }
        com.aliexpress.service.utils.l.a("AICART", "[checkStaleAndReload] data stale (identityStr changed or cache cleared), reset to Default + silentRefresh", new Object[0]);
        bVar.A(CartScene.Default.INSTANCE);
        bVar.r(null);
        bVar.c().a("reload", h0.b(new Pair("trigger", "silentRefresh")));
    }

    public final String s(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1019901601")) {
            return (String) iSurgeon.surgeon$dispatch("-1019901601", new Object[]{this, eventBean});
        }
        Object object = eventBean != null ? eventBean.getObject() : null;
        Map map = object instanceof Map ? (Map) object : null;
        Object obj = map != null ? map.get("cartId") : null;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str;
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1600779667")) {
            iSurgeon.surgeon$dispatch("-1600779667", new Object[]{this});
        } else if (this.C) {
            M();
        }
    }

    @NotNull
    public final e0<List<AHETemplateItem>> u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1768602200") ? (e0) iSurgeon.surgeon$dispatch("-1768602200", new Object[]{this}) : this.z;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final e0<List<IAncItemModel>> H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1873431775") ? (e0) iSurgeon.surgeon$dispatch("-1873431775", new Object[]{this}) : this.r;
    }

    @Nullable
    public final g w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1365123432") ? (g) iSurgeon.surgeon$dispatch("-1365123432", new Object[]{this}) : this.b.get();
    }

    @NotNull
    public final e0<String> x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1821764809") ? (e0) iSurgeon.surgeon$dispatch("1821764809", new Object[]{this}) : this.B;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final e0<List<IAncItemModel>> L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1730416859") ? (e0) iSurgeon.surgeon$dispatch("1730416859", new Object[]{this}) : this.p;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final e0<Boolean> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1398615072") ? (e0) iSurgeon.surgeon$dispatch("-1398615072", new Object[]{this}) : this.v;
    }
}
