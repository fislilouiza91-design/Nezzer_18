package com.aliexpress.android.placeorder.viewmodel;

import android.app.Activity;
import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.types.SubmitOrderError;
import com.aliexpress.android.placeorder.types.SubmitOrderResult;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.track.TrackHelper;
import com.taobao.tao.log.TLog;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import kotlin.text.t;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SubmitFlowDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SubmitOrderUseCase a;

    @NotNull
    public final d80.h b;

    @NotNull
    public final d80.g c;

    @NotNull
    public final com.aliexpress.android.galaxy.datamodel.imp.a d;

    @NotNull
    public final PlaceOrderViewModel e;

    @NotNull
    public final PlaceOrderViewModel$submitFlowDelegate$1 f;

    @NotNull
    public final PlaceOrderViewModel$submitFlowDelegate$2 g;

    @NotNull
    public final l<SubmitOrderResult.RenderData, kotlin.l> h;

    @Nullable
    public final com.aliexpress.android.placeorder.usecase.b i;

    @Nullable
    public final PlaceOrderViewModel$submitFlowDelegate$4 j;

    @Nullable
    public final PlaceOrderViewModel$submitFlowDelegate$5 k;

    @NotNull
    public final PlaceOrderViewModel$submitFlowDelegate$6 l;

    @NotNull
    public final PlaceOrderViewModel$submitFlowDelegate$7 m;

    @NotNull
    public final e0<Object> n;

    @NotNull
    public final e0<String> o;

    @NotNull
    public final e0<Map<String, String>> p;

    @NotNull
    public final e0<Boolean> q;

    @Nullable
    public Lambda r;

    /* JADX INFO: renamed from: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/aliexpress/android/placeorder/types/SubmitOrderResult$RenderData;", "it", "Lkotlin/l;", "invoke", "(Lcom/aliexpress/android/placeorder/types/SubmitOrderResult$RenderData;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public final class AnonymousClass1 extends Lambda implements l<SubmitOrderResult.RenderData, kotlin.l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        public final void invoke(@NotNull SubmitOrderResult.RenderData renderData) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1052696288")) {
                iSurgeon.surgeon$dispatch("-1052696288", new Object[]{this, renderData});
            } else {
                kotlin.jvm.internal.i.f(renderData, "it");
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((SubmitOrderResult.RenderData) obj);
            return kotlin.l.a;
        }
    }

    public SubmitFlowDelegate(SubmitOrderUseCase submitOrderUseCase, d80.h hVar, d80.g gVar, com.aliexpress.android.galaxy.datamodel.imp.a aVar, PlaceOrderViewModel placeOrderViewModel, PlaceOrderViewModel$submitFlowDelegate$1 placeOrderViewModel$submitFlowDelegate$1, PlaceOrderViewModel$submitFlowDelegate$2 placeOrderViewModel$submitFlowDelegate$2, PlaceOrderViewModel$submitFlowDelegate$3 placeOrderViewModel$submitFlowDelegate$3, com.aliexpress.android.placeorder.usecase.b bVar, PlaceOrderViewModel$submitFlowDelegate$4 placeOrderViewModel$submitFlowDelegate$4, PlaceOrderViewModel$submitFlowDelegate$5 placeOrderViewModel$submitFlowDelegate$5, PlaceOrderViewModel$submitFlowDelegate$6 placeOrderViewModel$submitFlowDelegate$6, PlaceOrderViewModel$submitFlowDelegate$7 placeOrderViewModel$submitFlowDelegate$7) {
        e0<Object> e0Var = new e0<>();
        e0<String> e0Var2 = new e0<>();
        e0<Map<String, String>> e0Var3 = new e0<>((Object) null);
        e0<Boolean> e0Var4 = new e0<>(Boolean.FALSE);
        this.a = submitOrderUseCase;
        this.b = hVar;
        this.c = gVar;
        this.d = aVar;
        this.e = placeOrderViewModel;
        this.f = placeOrderViewModel$submitFlowDelegate$1;
        this.g = placeOrderViewModel$submitFlowDelegate$2;
        this.h = placeOrderViewModel$submitFlowDelegate$3;
        this.i = bVar;
        this.j = placeOrderViewModel$submitFlowDelegate$4;
        this.k = placeOrderViewModel$submitFlowDelegate$5;
        this.l = placeOrderViewModel$submitFlowDelegate$6;
        this.m = placeOrderViewModel$submitFlowDelegate$7;
        this.n = e0Var;
        this.o = e0Var2;
        this.p = e0Var3;
        this.q = e0Var4;
        this.r = null;
    }

    public static final void a(SubmitFlowDelegate submitFlowDelegate, SubmitOrderResult.RenderData renderData) {
        submitFlowDelegate.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-735662130")) {
            iSurgeon.surgeon$dispatch("-735662130", new Object[]{submitFlowDelegate, renderData});
            return;
        }
        submitFlowDelegate.p("PlaceOrderRequestAsyncSuccess", (Map) submitFlowDelegate.l.invoke((Object) null));
        submitFlowDelegate.f();
        submitFlowDelegate.h.invoke(renderData);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0164 A[Catch: Exception -> 0x0146, TryCatch #3 {Exception -> 0x0146, blocks: (B:32:0x00b4, B:34:0x00bb, B:37:0x00e1, B:39:0x00e7, B:41:0x0108, B:55:0x014b, B:57:0x0154, B:59:0x015a, B:60:0x015e, B:62:0x0164, B:64:0x016c, B:66:0x0180, B:67:0x018f, B:50:0x0134, B:69:0x0198, B:71:0x019e, B:86:0x0200, B:88:0x0209, B:90:0x020f, B:91:0x0213, B:93:0x0219, B:95:0x0221, B:96:0x0233, B:84:0x01ef, B:72:0x01af, B:81:0x01de, B:73:0x01c0, B:75:0x01cc, B:42:0x0116, B:44:0x0122), top: B:112:0x00b4, inners: #0, #1 }] */
    public static final void b(SubmitFlowDelegate submitFlowDelegate, SubmitOrderResult.CheckoutData checkoutData) {
        double d;
        Object obj;
        double d2;
        JSONArray jSONArray;
        List listM;
        PageConfig pageConfigC;
        Map<String, Object> mapD;
        Map<String, Object> mapD2;
        submitFlowDelegate.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709139911")) {
            iSurgeon.surgeon$dispatch("1709139911", new Object[]{submitFlowDelegate, checkoutData});
            return;
        }
        PlaceOrderViewModel$submitFlowDelegate$2 placeOrderViewModel$submitFlowDelegate$2 = submitFlowDelegate.g;
        g gVar = (g) placeOrderViewModel$submitFlowDelegate$2.invoke();
        if (gVar != null && (mapD2 = gVar.d()) != null) {
            List<String> orderIds = checkoutData.getOrderIds();
            mapD2.put("orderIds", orderIds != null ? y.N(orderIds, "|", (String) null, (String) null, (l) null, 62) : null);
        }
        g gVar2 = (g) placeOrderViewModel$submitFlowDelegate$2.invoke();
        if (gVar2 != null && (mapD = gVar2.d()) != null) {
            mapD.put("submitTraceId", checkoutData.getTraceID());
        }
        b80.c cVar = b80.c.a;
        if (cVar.a()) {
            submitFlowDelegate.c.a(e80.a.d.a);
        }
        tg0.e.q().g();
        submitFlowDelegate.p("PlaceOrderRequestSuccess", (Map) submitFlowDelegate.l.invoke((Object) null));
        g gVar3 = (g) placeOrderViewModel$submitFlowDelegate$2.invoke();
        JSONObject priceLogInfo = (gVar3 == null || (pageConfigC = gVar3.c()) == null) ? null : pageConfigC.getPriceLogInfo();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1266784023")) {
            iSurgeon2.surgeon$dispatch("1266784023", new Object[]{submitFlowDelegate, priceLogInfo});
        } else {
            try {
                ArrayList arrayList = new ArrayList();
                if (priceLogInfo != null) {
                    JSONObject jSONObject = priceLogInfo.getJSONObject("placeOrderPriceInfo");
                    JSONArray jSONArray2 = jSONObject.getJSONArray("summary");
                    JSONArray jSONArray3 = jSONObject.getJSONArray("summaryPriceInfo");
                    if (jSONArray2 != null && jSONArray2.size() > 0) {
                        JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                        String string = jSONObject2.getString("summaryAmount");
                        kotlin.jvm.internal.i.e(string, "summaryPrice");
                        List listM2 = w.M(string, new String[]{"!"}, 0, 6);
                        if (listM2.size() >= 3) {
                            obj = listM2.get(0);
                            try {
                                kotlin.text.j jVarFind$default = Regex.find$default(new Regex("\\d+(\\.\\d+)?"), t.p((String) listM2.get(2), ",", "."), 0, 2, (Object) null);
                                d2 = jVarFind$default != null ? Double.parseDouble(jVarFind$default.getValue()) : 0.0d;
                            } catch (Exception e) {
                                TLog.loge("TrackHelper", "parse price error:" + e);
                                d2 = 0.0d;
                            }
                            jSONArray = jSONObject2.getJSONArray("productPrice");
                            if (jSONArray != null && jSONArray.size() > 0) {
                                for (Object obj2 : jSONArray) {
                                    if (obj2 instanceof String) {
                                        listM = w.M((CharSequence) obj2, new String[]{"!"}, 0, 6);
                                        if (!listM.isEmpty()) {
                                            arrayList.add(new TrackHelper.FirebaseItem((String) listM.get(0), InitSecurityBridge.BLANK_STRING));
                                        }
                                    }
                                }
                            }
                            TrackHelper.o((String) obj, d2, arrayList);
                        } else {
                            obj = InitSecurityBridge.BLANK_STRING;
                        }
                        d2 = 0.0d;
                        jSONArray = jSONObject2.getJSONArray("productPrice");
                        if (jSONArray != null) {
                            while (r0.hasNext()) {
                                if (obj2 instanceof String) {
                                    listM = w.M((CharSequence) obj2, new String[]{"!"}, 0, 6);
                                    if (!listM.isEmpty()) {
                                        arrayList.add(new TrackHelper.FirebaseItem((String) listM.get(0), InitSecurityBridge.BLANK_STRING));
                                    }
                                }
                            }
                        }
                        TrackHelper.o((String) obj, d2, arrayList);
                    } else if (jSONArray3 != null && jSONArray3.size() > 0) {
                        JSONObject jSONObject3 = jSONArray3.getJSONObject(0);
                        String string2 = jSONObject3.getString("payCurrency");
                        kotlin.jvm.internal.i.e(string2, "totalPriceInfo.getString(\"payCurrency\")");
                        try {
                            String string3 = jSONObject3.getString("finalPriceStr");
                            kotlin.jvm.internal.i.e(string3, "totalPriceInfo.getString(\"finalPriceStr\")");
                            try {
                                kotlin.text.j jVarFind$default2 = Regex.find$default(new Regex("\\d+(\\.\\d+)?"), t.p(string3, ",", "."), 0, 2, (Object) null);
                                d = jVarFind$default2 != null ? Double.parseDouble(jVarFind$default2.getValue()) : 0.0d;
                            } catch (Exception e2) {
                                TLog.loge("TrackHelper", "parse price error:" + e2);
                                d = 0.0d;
                            }
                        } catch (Exception e3) {
                            TLog.loge("TrackHelper", "parse finalPriceStr error:" + e3);
                        }
                        JSONArray jSONArray4 = jSONObject3.getJSONArray("productPriceInfo");
                        if (jSONArray4 != null && jSONArray4.size() > 0) {
                            for (Object obj3 : jSONArray4) {
                                if (obj3 instanceof JSONObject) {
                                    arrayList.add(new TrackHelper.FirebaseItem(((JSONObject) obj3).getString("productId"), InitSecurityBridge.BLANK_STRING));
                                }
                            }
                        }
                        TrackHelper.o(string2, d, arrayList);
                    }
                }
            } catch (Exception e4) {
                TLog.loge("SubmitFlowDelegate", "trackFirebaseBeginCheckout error:" + e4);
            }
        }
        IAdcService iAdcService = (IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class);
        if (iAdcService != null) {
            JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("sourceType", "nnRefresh");
            kotlin.l lVar = kotlin.l.a;
            iAdcService.postGlobalEvent("AEGlobalPlaceOrderSuccessEvent", jSONObjectA);
        }
        EventCenter.b().d(EventBean.build(EventType.build("ShopCartEvent", 100)));
        EventCenter.b().d(EventBean.build(EventType.build("AECreateOrderSuccessEvent", 1607699)));
        if (cVar.c()) {
            b.b.b("AECreateOrderEvent", 1607698, EventCenter.b());
        }
        submitFlowDelegate.f();
        submitFlowDelegate.c(checkoutData);
    }

    public final void c(SubmitOrderResult.CheckoutData checkoutData) {
        PageConfig pageConfigC;
        PageConfig pageConfigC2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1965746040")) {
            iSurgeon.surgeon$dispatch("-1965746040", new Object[]{this, checkoutData});
            return;
        }
        d80.h hVar = this.b;
        AEFrontPaymentEngine aEFrontPaymentEngineU = hVar.u();
        String string = null;
        if (!(aEFrontPaymentEngineU != null)) {
            aEFrontPaymentEngineU = null;
        }
        if (aEFrontPaymentEngineU == null) {
            return;
        }
        g gVar = (g) invoke();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cashierToken", checkoutData.getPaymentId());
        jSONObject.put("orderIds", checkoutData.getOrderIds());
        String jSONString = jSONObject.toJSONString();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("actionBarTitle", (gVar == null || (pageConfigC2 = gVar.c()) == null) ? null : pageConfigC2.getMTopHeadTitle());
        if (gVar != null && (pageConfigC = gVar.c()) != null) {
            string = Boolean.valueOf(pageConfigC.getPaDSelected()).toString();
        }
        linkedHashMap.put("PaDSelected", string);
        if (kotlin.jvm.internal.i.a(hVar.y(), "3")) {
            linkedHashMap.put(PlaceOrderActivity.STEP_MODE_KEY, "3");
        }
        for (Map.Entry<String, String> entry : checkoutData.getPaymentParams().entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        aEFrontPaymentEngineU.h(linkedHashMap, jSONString);
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-211721587")) {
            return (Map) iSurgeon.surgeon$dispatch("-211721587", new Object[]{this});
        }
        d80.h hVar = this.b;
        String strC = hVar.C();
        String strB = hVar.B();
        try {
            AEFrontPaymentEngine aEFrontPaymentEngineU = hVar.u();
            a80.a.d.a().f(aEFrontPaymentEngineU != null ? aEFrontPaymentEngineU.u() : null);
        } catch (Exception unused) {
        }
        return i0.i(new Pair[]{new Pair("bindCardParams", strC), new Pair("paymentOption", strB), new Pair("frontComponentDataJsonStr", strC), new Pair("paymentComponentData", strC), new Pair("lastAction", "placeorder")});
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124089610")) {
            iSurgeon.surgeon$dispatch("-124089610", new Object[]{this});
            return;
        }
        this.b.j0(true);
        invoke(d80.e.c.a);
        this.c.a(new e80.a.n(true));
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853446162")) {
            iSurgeon.surgeon$dispatch("853446162", new Object[]{this});
            return;
        }
        this.b.j0(false);
        invoke(d80.e.b.a);
        this.c.a(new e80.a.n(false));
    }

    @NotNull
    public final e0<Object> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1133699350") ? (e0) iSurgeon.surgeon$dispatch("-1133699350", new Object[]{this}) : this.n;
    }

    @NotNull
    public final e0<String> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1783782400") ? (e0) iSurgeon.surgeon$dispatch("1783782400", new Object[]{this}) : this.o;
    }

    @NotNull
    public final e0<Boolean> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1257395619") ? (e0) iSurgeon.surgeon$dispatch("1257395619", new Object[]{this}) : this.q;
    }

    @NotNull
    public final e0<Map<String, String>> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-577921690") ? (e0) iSurgeon.surgeon$dispatch("-577921690", new Object[]{this}) : this.p;
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$1] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$2] */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$3] */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$4] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$5] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$6] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$8] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$7] */
    public final void k(@NotNull String str, @Nullable d80.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912731954")) {
            iSurgeon.surgeon$dispatch("-1912731954", new Object[]{this, str, dVar});
            return;
        }
        final g gVar = (g) invoke();
        if (gVar == null) {
            return;
        }
        e();
        this.a.d(this.e, this.b, gVar.c(), str, dVar == null ? new d80.l() : dVar, new SubmitOrderUseCase.b(new l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "289107232")) {
                    iSurgeon2.surgeon$dispatch("289107232", new Object[]{this, str2});
                    return;
                }
                kotlin.jvm.internal.i.f(str2, INoCaptchaComponent.errorCode);
                this.this$0.f();
                this.this$0.j().j(this.this$0.d());
            }
        }, new l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "300423359")) {
                    iSurgeon2.surgeon$dispatch("300423359", new Object[]{this, str2});
                    return;
                }
                kotlin.jvm.internal.i.f(str2, INoCaptchaComponent.errorCode);
                this.this$0.f();
                this.this$0.q(h0.b(new Pair(INoCaptchaComponent.errorCode, str2)));
                this.this$0.j().j(this.this$0.d());
            }
        }, new l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "311739486")) {
                    iSurgeon2.surgeon$dispatch("311739486", new Object[]{this, str2});
                    return;
                }
                kotlin.jvm.internal.i.f(str2, INoCaptchaComponent.errorCode);
                this.this$0.f();
                this.this$0.q(h0.b(new Pair(INoCaptchaComponent.errorCode, str2)));
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m947invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m947invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1704428301")) {
                    iSurgeon2.surgeon$dispatch("-1704428301", new Object[]{this});
                } else {
                    SubmitFlowDelegate submitFlowDelegate = this.this$0;
                    submitFlowDelegate.p("LaunchPlaceOrderRequest", (Map) submitFlowDelegate.l.invoke((Object) null));
                }
            }
        }, new l<SubmitOrderResult, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SubmitOrderResult) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull SubmitOrderResult submitOrderResult) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1746658165")) {
                    iSurgeon2.surgeon$dispatch("-1746658165", new Object[]{this, submitOrderResult});
                    return;
                }
                kotlin.jvm.internal.i.f(submitOrderResult, "result");
                this.this$0.f();
                SubmitFlowDelegate submitFlowDelegate = this.this$0;
                submitFlowDelegate.p("PlaceOrderRequestSuccess", (Map) submitFlowDelegate.l.invoke((Object) null));
                this.this$0.i().m(Boolean.TRUE);
                if (submitOrderResult instanceof SubmitOrderResult.CheckoutData) {
                    this.this$0.c((SubmitOrderResult.CheckoutData) submitOrderResult);
                } else {
                    this.this$0.g().j((Object) null);
                }
            }
        }, new l<SubmitOrderError, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SubmitOrderError) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull SubmitOrderError submitOrderError) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2645665")) {
                    iSurgeon2.surgeon$dispatch("-2645665", new Object[]{this, submitOrderError});
                    return;
                }
                kotlin.jvm.internal.i.f(submitOrderError, "error");
                this.this$0.j().j(this.this$0.d());
                this.this$0.m(submitOrderError);
            }
        }, new kv1.a<Boolean>() { // from class: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m948invoke() {
                boolean z = false;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2098944653")) {
                    return (Boolean) iSurgeon2.surgeon$dispatch("2098944653", new Object[]{this});
                }
                com.aliexpress.android.placeorder.usecase.b bVar = this.this$0.i;
                com.aliexpress.android.placeorder.usecase.b.a aVarD = bVar != null ? bVar.d(gVar.c(), this.this$0.b) : null;
                if (aVarD instanceof com.aliexpress.android.placeorder.usecase.b.a.C0079b ? true : aVarD instanceof com.aliexpress.android.placeorder.usecase.b.a.c) {
                    this.this$0.f();
                    this.this$0.j().j(this.this$0.d());
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }, new l<e80.a, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handleFillCardSubmit$8
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((e80.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull e80.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1734045172")) {
                    iSurgeon2.surgeon$dispatch("-1734045172", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "event");
                    this.this$0.c.a(aVar);
                }
            }
        }));
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$1] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$2] */
    /* JADX WARN: Type inference failed for: r3v14, types: [com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$3] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$4] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$5] */
    public final void l(@NotNull IGalaxyComponent iGalaxyComponent) {
        Map mapE;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803681468")) {
            iSurgeon.surgeon$dispatch("1803681468", new Object[]{this, iGalaxyComponent});
            return;
        }
        g gVar = (g) invoke();
        if (gVar == null) {
            return;
        }
        d80.h hVar = this.b;
        if (hVar.H()) {
            return;
        }
        JSONObject fields = iGalaxyComponent.getFields();
        JSONObject jSONObject2 = fields != null ? fields.getJSONObject("utParams") : null;
        if (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("args")) == null) {
            mapE = i0.e();
        } else {
            Set setKeySet = jSONObject.keySet();
            kotlin.jvm.internal.i.e(setKeySet, "args.keys");
            int iA = h0.a(s.m(setKeySet));
            if (iA < 16) {
                iA = 16;
            }
            mapE = new LinkedHashMap(iA);
            for (Object obj : setKeySet) {
                Object obj2 = jSONObject.get((String) obj);
                mapE.put(obj, obj2 != null ? obj2.toString() : null);
            }
        }
        p("PlaceOrder", (Map) invoke(i0.m(mapE, h0.b(new Pair("actionType", "GalaxyCheckoutEvent")))));
        if (y51.c.b().a().b()) {
            return;
        }
        e();
        com.aliexpress.android.placeorder.usecase.b bVar = this.i;
        com.aliexpress.android.placeorder.usecase.b.a aVarD = bVar != null ? bVar.d(gVar.c(), hVar) : null;
        if (aVarD instanceof com.aliexpress.android.placeorder.usecase.b.a.C0079b) {
            f();
            Lambda lambda = this.r;
            if (lambda != null ? ((Boolean) lambda.invoke(gVar.c().getCodInfo())).booleanValue() : false) {
                o("NEED_VALIDATE_PHONE_CLIENT");
                return;
            }
            e();
        } else if (aVarD instanceof com.aliexpress.android.placeorder.usecase.b.a.c) {
            f();
            o("DIALOG_INTERCEPT_CLIENT");
            PlaceOrderViewModel$submitFlowDelegate$4 placeOrderViewModel$submitFlowDelegate$4 = this.j;
            if (placeOrderViewModel$submitFlowDelegate$4 != null) {
                placeOrderViewModel$submitFlowDelegate$4.invoke(((com.aliexpress.android.placeorder.usecase.b.a.c) aVarD).a());
                return;
            }
            return;
        }
        com.aliexpress.android.galaxy.datamodel.imp.a aVar = this.d;
        String strA = aVar.k().a(aVar, iGalaxyComponent);
        kotlin.jvm.internal.i.e(strA, "galaxyContext.engine.asy…laxyContext, triggerData)");
        this.a.c(this.e, this.b, gVar.c(), strA, new SubmitOrderUseCase.a(new l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                invoke((String) obj3);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-315335356")) {
                    iSurgeon2.surgeon$dispatch("-315335356", new Object[]{this, str});
                    return;
                }
                kotlin.jvm.internal.i.f(str, INoCaptchaComponent.errorCode);
                this.this$0.o(str.concat("_CLIENT"));
                this.this$0.f();
                this.this$0.h().j(str);
            }
        }, new l<String, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                invoke((String) obj3);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-304019229")) {
                    iSurgeon2.surgeon$dispatch("-304019229", new Object[]{this, str});
                    return;
                }
                kotlin.jvm.internal.i.f(str, INoCaptchaComponent.errorCode);
                this.this$0.q(h0.b(new Pair(INoCaptchaComponent.errorCode, str)));
                this.this$0.f();
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m949invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m949invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "986990776")) {
                    iSurgeon2.surgeon$dispatch("986990776", new Object[]{this});
                } else {
                    SubmitFlowDelegate submitFlowDelegate = this.this$0;
                    submitFlowDelegate.p("LaunchPlaceOrderRequest", (Map) submitFlowDelegate.l.invoke((Object) null));
                }
            }
        }, new l<SubmitOrderResult, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                invoke((SubmitOrderResult) obj3);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull SubmitOrderResult submitOrderResult) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1681329754")) {
                    iSurgeon2.surgeon$dispatch("-1681329754", new Object[]{this, submitOrderResult});
                    return;
                }
                kotlin.jvm.internal.i.f(submitOrderResult, "result");
                if (submitOrderResult instanceof SubmitOrderResult.CheckoutData) {
                    SubmitFlowDelegate.b(this.this$0, (SubmitOrderResult.CheckoutData) submitOrderResult);
                } else if (submitOrderResult instanceof SubmitOrderResult.RenderData) {
                    SubmitFlowDelegate.a(this.this$0, (SubmitOrderResult.RenderData) submitOrderResult);
                }
            }
        }, new l<SubmitOrderError, kotlin.l>() { // from class: com.aliexpress.android.placeorder.viewmodel.SubmitFlowDelegate$handlePlaceOrder$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                invoke((SubmitOrderError) obj3);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull SubmitOrderError submitOrderError) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "969293028")) {
                    iSurgeon2.surgeon$dispatch("969293028", new Object[]{this, submitOrderError});
                } else {
                    kotlin.jvm.internal.i.f(submitOrderError, "error");
                    this.this$0.m(submitOrderError);
                }
            }
        }));
    }

    public final void m(@NotNull SubmitOrderError submitOrderError) {
        com.aliexpress.android.placeorder.usecase.b bVar;
        g gVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443676506")) {
            iSurgeon.surgeon$dispatch("443676506", new Object[]{this, submitOrderError});
            return;
        }
        boolean z = submitOrderError instanceof SubmitOrderError.ComplianceError;
        e0<String> e0Var = this.o;
        if (z) {
            f();
            e0Var.j(((SubmitOrderError.ComplianceError) submitOrderError).getErrorCode());
            return;
        }
        if (submitOrderError instanceof SubmitOrderError.InterceptError) {
            f();
            return;
        }
        boolean z2 = submitOrderError instanceof SubmitOrderError.LimitError;
        PlaceOrderViewModel$submitFlowDelegate$6 placeOrderViewModel$submitFlowDelegate$6 = this.l;
        if (z2) {
            SubmitOrderError.LimitError limitError = (SubmitOrderError.LimitError) submitOrderError;
            p("PlaceOrderRequestFailure", (Map) placeOrderViewModel$submitFlowDelegate$6.invoke(i0.i(new Pair[]{new Pair(INoCaptchaComponent.errorCode, limitError.getMsg()), new Pair("errorMessage", submitOrderError.getMessage())})));
            this.n.j(limitError.getDialogData());
            f();
            return;
        }
        if (submitOrderError instanceof SubmitOrderError.NetworkError) {
            SubmitOrderError.NetworkError networkError = (SubmitOrderError.NetworkError) submitOrderError;
            p("PlaceOrderRequestFailure", (Map) placeOrderViewModel$submitFlowDelegate$6.invoke(i0.i(new Pair[]{new Pair(INoCaptchaComponent.errorCode, networkError.getMsg()), new Pair("errorMessage", submitOrderError.getMessage())})));
            Object rawException = networkError.getRawException();
            PlaceOrderViewModel$submitFlowDelegate$2 placeOrderViewModel$submitFlowDelegate$2 = this.g;
            g gVar2 = (g) placeOrderViewModel$submitFlowDelegate$2.invoke();
            Activity activity = gVar2 != null ? gVar2.getActivity() : null;
            if (rawException != null && activity != null) {
                boolean zC = ug0.i.c(rawException instanceof Exception ? (Exception) rawException : null, activity);
                if (!zC && (rawException instanceof AeResultException)) {
                    AeResultException aeResultException = (AeResultException) rawException;
                    zC = ug0.i.b(aeResultException, activity, aeResultException.getMessage());
                }
                if (zC) {
                    f();
                    return;
                }
            }
            if (networkError.getDialogData() != null) {
                PlaceOrderViewModel$submitFlowDelegate$4 placeOrderViewModel$submitFlowDelegate$4 = this.j;
                if (placeOrderViewModel$submitFlowDelegate$4 != null) {
                    placeOrderViewModel$submitFlowDelegate$4.invoke(networkError.getDialogData());
                }
                f();
                return;
            }
            String businessErrorCode = networkError.getBusinessErrorCode();
            if (businessErrorCode != null && (bVar = this.i) != null && (gVar = (g) placeOrderViewModel$submitFlowDelegate$2.invoke()) != null && bVar.b(gVar, businessErrorCode, this.k)) {
                f();
                return;
            }
            String message = submitOrderError.getMessage();
            if (message == null) {
                message = com.aidc.immortal.a.a.getString(2131887390);
            }
            e0Var.m(message);
            f();
        }
    }

    public final void n(@NotNull l<? super PageConfig.CODInfo, Boolean> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "146158773")) {
            iSurgeon.surgeon$dispatch("146158773", new Object[]{this, lVar});
        } else {
            this.r = (Lambda) lVar;
        }
    }

    public final void o(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "958198545")) {
            iSurgeon.surgeon$dispatch("958198545", new Object[]{this, str});
        } else {
            q(h0.b(new Pair(INoCaptchaComponent.errorCode, str)));
        }
    }

    public final void p(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1098295721")) {
            iSurgeon.surgeon$dispatch("-1098295721", new Object[]{this, str, map});
        } else {
            invoke(str, map);
        }
    }

    public final void q(Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-522723010")) {
            iSurgeon.surgeon$dispatch("-522723010", new Object[]{this, "PlaceOrderBlockReasonTrack", map});
        } else {
            p("PlaceOrderBlockReasonTrack", (Map) invoke(map));
        }
    }
}
