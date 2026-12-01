package com.aliexpress.module.cart.anc.biz;

import androidx.appcompat.app.AppCompatActivity;
import androidx.credentials.d1;
import androidx.p004lifecycle.d0;
import androidx.p004lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.module.cart.anc.engine.ANCCartEngine;
import com.aliexpress.module.cart.engine.REFRESH_TYPE;
import com.aliexpress.module.cart.engine.data.RenderData;
import com.aliexpress.module.placeorder.service.internal.PlaceOrderPageFlash;
import com.aliexpress.module.shopcart.service.constants.CartEventConstants;
import com.aliexpress.module.traffic.service.constants.TrafficConstants;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import io.reactivex.internal.functions.Functions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/module/cart/anc/biz/ANCCartChoiceViewModel;", "Lcom/aliexpress/module/cart/anc/engine/e;", "<init>", "()V", "a", "module-cart_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ANCCartChoiceViewModel extends com.aliexpress.module.cart.anc.engine.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a C = new a();

    @NotNull
    public final d0<wl0.c> D;

    public static final class a extends com.aliexpress.module.cart.anc.engine.e.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final l f28532c = new l();

        public static uu1.o e(uu1.l lVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-709683116") ? (uu1.o) iSurgeon.surgeon$dispatch("-709683116", new Object[]{lVar}) : lVar;
        }

        @NotNull
        public final uu1.p<RenderData, RenderData> f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1219619956") ? (uu1.p) iSurgeon.surgeon$dispatch("-1219619956", new Object[]{this}) : this.f28532c;
        }
    }

    public static final class b implements bg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // bg0.c
        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1945141664")) {
                iSurgeon.surgeon$dispatch("-1945141664", new Object[]{this});
            }
        }

        @Override // bg0.c
        public final void onLoginSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1504170381")) {
                iSurgeon.surgeon$dispatch("1504170381", new Object[]{this});
            } else {
                com.aliexpress.module.cart.anc.engine.e.x1(ANCCartChoiceViewModel.this, REFRESH_TYPE.RENDER, false, null, 12);
            }
        }
    }

    public static final /* synthetic */ class c implements f0, kotlin.jvm.internal.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ANCCartChoiceViewModel$choiceLiveData$1$1 f28534a;

        public c(ANCCartChoiceViewModel$choiceLiveData$1$1 aNCCartChoiceViewModel$choiceLiveData$1$1) {
            this.f28534a = aNCCartChoiceViewModel$choiceLiveData$1$1;
        }

        @Override // kotlin.jvm.internal.f
        @NotNull
        public final kotlin.c<?> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "456578173") ? (kotlin.c) iSurgeon.surgeon$dispatch("456578173", new Object[]{this}) : this.f28534a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "51737734")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("51737734", new Object[]{this, obj})).booleanValue();
            }
            if ((obj instanceof f0) && (obj instanceof kotlin.jvm.internal.f)) {
                return kotlin.jvm.internal.i.a(b(), ((kotlin.jvm.internal.f) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1791544259") ? ((Integer) iSurgeon.surgeon$dispatch("-1791544259", new Object[]{this})).intValue() : b().hashCode();
        }

        @Override // androidx.p004lifecycle.f0
        public final /* synthetic */ void onChanged(Object obj) {
            invoke(obj);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.aliexpress.module.cart.anc.biz.ANCCartChoiceViewModel$choiceLiveData$1$1] */
    public ANCCartChoiceViewModel() {
        final d0<wl0.c> d0Var = new d0<>();
        d0Var.n(I(), new c(new kv1.l<RenderData.PageConfig, kotlin.l>() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartChoiceViewModel$choiceLiveData$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(RenderData.PageConfig pageConfig) {
                invoke2(pageConfig);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable RenderData.PageConfig pageConfig) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1786814655")) {
                    iSurgeon.surgeon$dispatch("1786814655", new Object[]{this, pageConfig});
                    return;
                }
                ANCCartChoiceViewModel aNCCartChoiceViewModel = this.this$0;
                d0<wl0.c> d0Var2 = d0Var;
                try {
                    List<wl0.c> listN1 = aNCCartChoiceViewModel.N1();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listN1) {
                        wl0.c cVar = (wl0.c) obj;
                        if (kotlin.jvm.internal.i.a(cVar.getData().getTag(), "app_cart_total_component") || kotlin.jvm.internal.i.a(cVar.getData().getType(), "app_cart_total_component")) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        JSONObject fields = ((wl0.c) arrayList.get(0)).getData().getFields();
                        kotlin.jvm.internal.i.e(fields, "it[0].data.fields");
                        RenderData.PageConfig pageConfigD = aNCCartChoiceViewModel.I().d();
                        fields.put("customType", pageConfigD != null ? pageConfigD.customType : null);
                        JSONObject fields2 = ((wl0.c) arrayList.get(0)).getData().getFields();
                        kotlin.jvm.internal.i.e(fields2, "it[0].data.fields");
                        RenderData.PageConfig pageConfigD2 = aNCCartChoiceViewModel.I().d();
                        fields2.put("cartLinesInfo", pageConfigD2 != null ? pageConfigD2.cartLinesInfo : null);
                        d0Var2.m((wl0.c) arrayList.get(0));
                    }
                    Result.m197constructorimpl(kotlin.l.f58020a);
                } catch (Throwable th2) {
                    Result.m197constructorimpl(kotlin.g.a(th2));
                }
            }
        }));
        this.D = d0Var;
    }

    public static void I1(ANCCartChoiceViewModel$loadMore$1 aNCCartChoiceViewModel$loadMore$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-607042017")) {
            iSurgeon.surgeon$dispatch("-607042017", new Object[]{aNCCartChoiceViewModel$loadMore$1, obj});
        } else {
            aNCCartChoiceViewModel$loadMore$1.invoke(obj);
        }
    }

    public static void J1(ANCCartChoiceViewModel$refreshInner$1 aNCCartChoiceViewModel$refreshInner$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155806180")) {
            iSurgeon.surgeon$dispatch("155806180", new Object[]{aNCCartChoiceViewModel$refreshInner$1, obj});
        } else {
            aNCCartChoiceViewModel$refreshInner$1.invoke(obj);
        }
    }

    public static void K1(AnonymousClass2 anonymousClass2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1853013019")) {
            iSurgeon.surgeon$dispatch("-1853013019", new Object[]{anonymousClass2, obj});
        } else {
            anonymousClass2.invoke(obj);
        }
    }

    public static void L1(ANCCartChoiceViewModel$loadMore$2 aNCCartChoiceViewModel$loadMore$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-169032514")) {
            iSurgeon.surgeon$dispatch("-169032514", new Object[]{aNCCartChoiceViewModel$loadMore$2, obj});
        } else {
            aNCCartChoiceViewModel$loadMore$2.invoke(obj);
        }
    }

    public static void M1(AnonymousClass1 anonymousClass1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2003944774")) {
            iSurgeon.surgeon$dispatch("2003944774", new Object[]{anonymousClass1, obj});
        } else {
            anonymousClass1.invoke(obj);
        }
    }

    public static void Q1(ANCCartChoiceViewModel$refreshInner$2 aNCCartChoiceViewModel$refreshInner$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593815683")) {
            iSurgeon.surgeon$dispatch("593815683", new Object[]{aNCCartChoiceViewModel$refreshInner$2, obj});
        } else {
            aNCCartChoiceViewModel$refreshInner$2.invoke(obj);
        }
    }

    public static void R1(ANCCartChoiceViewModel this$0, String str, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273844311")) {
            iSurgeon.surgeon$dispatch("273844311", new Object[]{this$0, str, businessResult});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            b.b.b(PlaceOrderPageFlash.GET_COUPON_EVENT_NAME, PlaceOrderPageFlash.GET_COUPON_EVENT_ID, EventCenter.b());
        } else if (numValueOf != null) {
            numValueOf.intValue();
        }
        this$0.S0(str, null, false);
    }

    public static final void S1(ANCCartChoiceViewModel aNCCartChoiceViewModel, RenderData renderData) {
        aNCCartChoiceViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50276486")) {
            iSurgeon.surgeon$dispatch("50276486", new Object[]{aNCCartChoiceViewModel, renderData});
            return;
        }
        ke.i.B(aNCCartChoiceViewModel.j1().b(), false, aNCCartChoiceViewModel.s1(null));
        HashMap map = new HashMap();
        map.put(ManifestProperty.FetchType.CACHE, Double.valueOf(renderData.f29332c ? 1.0d : 0.0d));
        ke.i.k("Page_Cart", null, map);
        EventCenter eventCenterB = EventCenter.b();
        EventBean eventBeanBuild = EventBean.build(EventType.build(CartEventConstants.ShopCart.CART_EVENT, 1004));
        eventBeanBuild.object = d1.c(MtopJSBridge.MtopJSParam.DATA_TYPE, TrafficConstants.PPC_DYNAMIC_ROUTE_SOURCE_TYPE_ASYNC);
        eventCenterB.d(eventBeanBuild);
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [com.aliexpress.module.cart.anc.biz.ANCCartChoiceViewModel$loadMore$2, java.io.Serializable] */
    @Override // com.aliexpress.module.cart.anc.engine.e, com.aliexpress.anc.core.container.vm.o
    public final void A(@Nullable com.aliexpress.anc.core.container.l.a aVar) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1421482913")) {
            iSurgeon.surgeon$dispatch("-1421482913", new Object[]{this, aVar});
            return;
        }
        if (Boolean.FALSE.equals(b().d())) {
            return;
        }
        Integer numD = H0().d();
        if (numD != null && 5 == numD.intValue()) {
            return;
        }
        Integer numD2 = H0().d();
        if (numD2 != null && 2 == numD2.intValue()) {
            return;
        }
        H0().m(5);
        io.reactivex.disposables.a aVarI1 = i1();
        uu1.l<R> lVarB = m1().o(null).b(this.C.f());
        uu1.r rVar = wu1.a.f72510a;
        ar1.e.b(rVar);
        aVarI1.b(lVarB.g(rVar).i(new g(new kv1.l<RenderData, kotlin.l>() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartChoiceViewModel$loadMore$1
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
                if (InstrumentAPI.support(iSurgeon2, "-1991669165")) {
                    iSurgeon2.surgeon$dispatch("-1991669165", new Object[]{this, data});
                    return;
                }
                ANCCartChoiceViewModel aNCCartChoiceViewModel = this.this$0;
                kotlin.jvm.internal.i.e(data, "data");
                aNCCartChoiceViewModel.y1(data);
                this.this$0.H0().m(0);
            }
        }, i12), new h(new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartChoiceViewModel$loadMore$2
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
                if (InstrumentAPI.support(iSurgeon2, "-1812907941")) {
                    iSurgeon2.surgeon$dispatch("-1812907941", new Object[]{this, it});
                    return;
                }
                this.this$0.H0().m(3);
                ANCCartChoiceViewModel aNCCartChoiceViewModel = this.this$0;
                kotlin.jvm.internal.i.e(it, "it");
                aNCCartChoiceViewModel.q1(it);
            }
        }, i12), Functions.f56072c));
    }

    public final void U1(@Nullable String str, @Nullable List list) {
        String strN;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1618649501")) {
            iSurgeon.surgeon$dispatch("1618649501", new Object[]{this, list, str});
            return;
        }
        ke.i.H(j1().b().getPage(), "Checkout", "Cart", s1(null));
        if (!j61.a.b().k()) {
            HashMap mapA = android.taobao.windvane.jsbridge.c.a("scene", "cart_buy_now", "source", "Cart");
            mapA.put("bizCode", "order");
            bg0.a.c(h1(), mapA, new b());
            return;
        }
        if (list == null || (strN = y.N(list, ",", null, null, null, 62)) == null) {
            strN = "";
        }
        if (str == null || str.length() == 0) {
            S0(strN, null, false);
        } else {
            W0(str, new i(this, strN, 0));
        }
    }

    @NotNull
    public final d0<wl0.c> V1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-717498671") ? (d0) iSurgeon.surgeon$dispatch("-717498671", new Object[]{this}) : this.D;
    }

    public final void W1(@NotNull final REFRESH_TYPE refreshType, final boolean z12, @Nullable final kv1.a<kotlin.l> aVar) {
        int i12 = 1;
        int i13 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2774930")) {
            iSurgeon.surgeon$dispatch("-2774930", new Object[]{this, refreshType, Boolean.valueOf(z12), aVar});
            return;
        }
        kotlin.jvm.internal.i.f(refreshType, "refreshType");
        if (REFRESH_TYPE.PTR == refreshType) {
            H0().m(7);
        } else if (REFRESH_TYPE.RENDER == refreshType) {
            H0().m(1);
        } else if (REFRESH_TYPE.LOADING == refreshType) {
            H0().m(2);
        } else {
            H0().d();
        }
        boolean z13 = REFRESH_TYPE.RENDER == refreshType;
        if (yl0.j.f74571a.e()) {
            com.aliexpress.module.cart.biz.data.b.f29120a.g().set(true);
        }
        io.reactivex.disposables.a aVarI1 = i1();
        uu1.l lVarB = m1().r(null, z13).b(this.C.d());
        uu1.r rVar = wu1.a.f72510a;
        ar1.e.b(rVar);
        aVarI1.b(lVarB.g(rVar).i(new com.aliexpress.app.init.tasks.y(new kv1.l<RenderData, kotlin.l>() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartChoiceViewModel$refreshInner$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(RenderData renderData) {
                invoke2(renderData);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RenderData renderData) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1632991411")) {
                    iSurgeon2.surgeon$dispatch("1632991411", new Object[]{this, renderData});
                    return;
                }
                if (!renderData.f29332c) {
                    yl0.j.f74571a.g();
                }
                RenderData.PageConfig pageConfigA = renderData.a();
                if (pageConfigA != null) {
                    pageConfigA.notBreath = z12;
                }
                this.y1(renderData);
                this.H0().m(4);
                kv1.a<kotlin.l> aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
                ANCCartChoiceViewModel.S1(this, renderData);
            }
        }, i12), new f(new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartChoiceViewModel$refreshInner$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                if (InstrumentAPI.support(iSurgeon2, "-1699967301")) {
                    iSurgeon2.surgeon$dispatch("-1699967301", new Object[]{this, it});
                    return;
                }
                if (REFRESH_TYPE.RENDER == refreshType) {
                    this.H0().m(6);
                } else {
                    this.H0().m(3);
                }
                ANCCartChoiceViewModel aNCCartChoiceViewModel = this;
                kotlin.jvm.internal.i.e(it, "it");
                aNCCartChoiceViewModel.q1(it);
                ke.i.k("Page_Cart", null, null);
            }
        }, i13), Functions.f56072c));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.aliexpress.module.cart.anc.biz.ANCCartChoiceViewModel$handleEvent$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.aliexpress.module.cart.anc.biz.ANCCartChoiceViewModel$handleEvent$2, kotlin.jvm.internal.Lambda] */
    @Override // com.aliexpress.module.cart.anc.engine.e, eg0.e
    public final boolean handleEvent(@NotNull eg0.a<?> event) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954470129")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-954470129", new Object[]{this, event})).booleanValue();
        }
        kotlin.jvm.internal.i.f(event, "event");
        if (event instanceof wl0.a) {
            s1(null).put("miniCartAsync", "false");
            H0().m(2);
            io.reactivex.disposables.a aVarI1 = i1();
            uu1.l lVarB = com.aliexpress.module.cart.engine.data.a.b(m1(), ((wl0.c) ((wl0.a) event).object).getData(), null, false, 6).b(this.C.c());
            uu1.r rVar = wu1.a.f72510a;
            ar1.e.b(rVar);
            aVarI1.b(lVarB.g(rVar).i(new j(new kv1.l<RenderData, kotlin.l>() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartChoiceViewModel.handleEvent.1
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
                    if (InstrumentAPI.support(iSurgeon2, "-946653480")) {
                        iSurgeon2.surgeon$dispatch("-946653480", new Object[]{this, data});
                        return;
                    }
                    ANCCartChoiceViewModel aNCCartChoiceViewModel = ANCCartChoiceViewModel.this;
                    kotlin.jvm.internal.i.e(data, "data");
                    aNCCartChoiceViewModel.y1(data);
                    ANCCartChoiceViewModel.this.H0().m(0);
                    com.aliexpress.module.cart.biz.data.b.f29120a.g().set(true);
                    EventCenter eventCenterB = EventCenter.b();
                    EventBean eventBeanBuild = EventBean.build(EventType.build(CartEventConstants.ShopCart.CART_EVENT, 1004));
                    eventBeanBuild.object = d1.c(MtopJSBridge.MtopJSParam.DATA_TYPE, TrafficConstants.PPC_DYNAMIC_ROUTE_SOURCE_TYPE_ASYNC);
                    eventCenterB.d(eventBeanBuild);
                }
            }, i12), new k(new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.module.cart.anc.biz.ANCCartChoiceViewModel.handleEvent.2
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
                    if (InstrumentAPI.support(iSurgeon2, "199764896")) {
                        iSurgeon2.surgeon$dispatch("199764896", new Object[]{this, it});
                        return;
                    }
                    ANCCartChoiceViewModel.this.H0().m(3);
                    ANCCartChoiceViewModel aNCCartChoiceViewModel = ANCCartChoiceViewModel.this;
                    kotlin.jvm.internal.i.e(it, "it");
                    aNCCartChoiceViewModel.q1(it);
                }
            }, 0), Functions.f56072c));
        }
        return true;
    }

    @Override // com.aliexpress.module.cart.anc.engine.e
    public final void r1(@NotNull ANCCartEngine aNCCartEngine, @NotNull AppCompatActivity context, @NotNull com.aliexpress.module.cart.engine.data.a repository) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1779388895")) {
            iSurgeon.surgeon$dispatch("1779388895", new Object[]{this, aNCCartEngine, context, repository});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(repository, "repository");
        super.r1(aNCCartEngine, context, repository);
        com.aliexpress.module.cart.anc.engine.e.x1(this, REFRESH_TYPE.RENDER, false, null, 12);
    }

    @Override // com.aliexpress.module.cart.anc.engine.e
    public final void v1(@NotNull REFRESH_TYPE refreshType, boolean z12, @Nullable Map<String, String> map, boolean z13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615564290")) {
            iSurgeon.surgeon$dispatch("-615564290", new Object[]{this, refreshType, Boolean.valueOf(z12), map, Boolean.FALSE});
        } else {
            kotlin.jvm.internal.i.f(refreshType, "refreshType");
            W1(refreshType, false, null);
        }
    }
}
