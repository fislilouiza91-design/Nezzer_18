package com.aliexpress.android.order.ahe;

import android.content.Context;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.r0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.AsacHolder;
import com.aliexpress.android.order.ahe.OrderAHECollectCouponEventHandler;
import com.aliexpress.android.order.ui.l0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.service.task.task.BusinessResult;
import ec.g;
import hc.f;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;
import va0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0015\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/android/order/ahe/OrderAHECollectCouponEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lcom/alibaba/fastjson/JSONObject;", "actionButton", InitSecurityBridge.BLANK_STRING, "useCouponText", "useCouponScheme", AHEWrapperView.DATA, "Lb61/b;", "createCouponCallback", "(Lcom/ahe/android/hybridengine/AHERuntimeContext;Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)Lb61/b;", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderAHECollectCouponEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_ID = -6121093175406999193L;
    private static final int GUNDAM_BUSINESS_ID = 600001;

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/aliexpress/android/order/ahe/OrderAHECollectCouponEventHandler$b", "Lva0/a;", "Lcom/alibaba/fastjson/JSONObject;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class b extends a<JSONObject> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super("mtop.ae.ump.display.strategy.assgin", "mtop.ae.ump.display.strategy.assgin", "1.0", NetType.POST);
            this.a = str;
        }

        @NotNull
        public final g getExtraHeaders() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "581112762")) {
                return (g) iSurgeon.surgeon$dispatch("581112762", new Object[]{this});
            }
            String str = this.a;
            if (str == null || str.length() == 0) {
                g extraHeaders = super/*com.alibaba.aliexpress.gundam.ocean.netscene.e*/.getExtraHeaders();
                i.e(extraHeaders, "super.getExtraHeaders()");
                return extraHeaders;
            }
            g gVarC = new g.a().a(AsacHolder.ASAC, str).c();
            i.e(gVarC, "Builder().add(\"asac\", asac).build()");
            return gVarC;
        }
    }

    private final b61.b createCouponCallback(final AHERuntimeContext runtimeContext, final JSONObject actionButton, final String useCouponText, final String useCouponScheme, final JSONObject data) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1918772826") ? (b61.b) iSurgeon.surgeon$dispatch("-1918772826", new Object[]{this, runtimeContext, actionButton, useCouponText, useCouponScheme, data}) : new b61.b() { // from class: v70.a
            public final void onBusinessResult(BusinessResult businessResult) {
                OrderAHECollectCouponEventHandler.m832createCouponCallback$lambda2(actionButton, useCouponScheme, useCouponText, runtimeContext, data, businessResult);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX INFO: renamed from: createCouponCallback$lambda-2, reason: not valid java name */
    public static final void m832createCouponCallback$lambda2(JSONObject jSONObject, String str, String str2, AHERuntimeContext aHERuntimeContext, JSONObject jSONObject2, BusinessResult businessResult) {
        JSONObject jSONObject3;
        AHERootView aHERootViewT;
        Context context;
        AHERootView aHERootViewT2;
        com.ahe.android.hybridengine.g gVarV;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1887391756")) {
            iSurgeon.surgeon$dispatch("1887391756", new Object[]{jSONObject, str, str2, aHERuntimeContext, jSONObject2, businessResult});
            return;
        }
        i.f(jSONObject, "$actionButton");
        i.f(jSONObject2, "$data");
        AHEngine string = null;
        if (businessResult.isSuccessful() && (businessResult.getData() instanceof JSONObject)) {
            Object data = businessResult.getData();
            i.d(data, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
            if (i.a(((JSONObject) data).getBoolean("resultFlag"), Boolean.TRUE)) {
                jSONObject.put("actionType", "OPEN_URL");
                jSONObject.put("href", str);
                jSONObject.put(AEDetailRichTextBannerItem.TYPE_TEXT, str2);
                if (aHERuntimeContext != null && (gVarV = aHERuntimeContext.v()) != null) {
                    string = gVarV.e();
                }
                if (string == null || (aHERootViewT2 = aHERuntimeContext.T()) == null) {
                    return;
                }
                string.Z(aHERootViewT2, new JSONObject(jSONObject2.getInnerMap()));
                return;
            }
        }
        if (businessResult.isSuccessful()) {
            Object data2 = businessResult.getData();
            if (data2 instanceof JSONObject) {
                jSONObject3 = (JSONObject) data2;
            } else {
                jSONObject3 = null;
            }
        } else {
            jSONObject3 = null;
        }
        String string2 = jSONObject3 != null ? jSONObject3.getString("resultMSG") : null;
        if (string2 != null && string2.length() != 0) {
            v70.b.a(string2, aHERuntimeContext);
            return;
        }
        if (aHERuntimeContext != null && (aHERootViewT = aHERuntimeContext.T()) != null && (context = aHERootViewT.getContext()) != null) {
            string = context.getString(2131886716);
        }
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        v70.b.a(string, aHERuntimeContext);
    }

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        JSONObject jSONObject;
        String string;
        JSONArray jSONArray;
        JSONObject jSONObject2;
        JSONArray jSONArray2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-152444162")) {
            iSurgeon.surgeon$dispatch("-152444162", new Object[]{this, event, args, runtimeContext});
            return;
        }
        JSONObject jSONObject3 = null;
        JSONObject jSONObjectT = runtimeContext != null ? runtimeContext.t() : null;
        if (jSONObjectT == null) {
            return;
        }
        r0 r0VarA0 = runtimeContext.a0();
        l0 l0Var = r0VarA0 instanceof l0 ? (l0) r0VarA0 : null;
        if (l0Var == null || l0Var.h() == null) {
            return;
        }
        try {
            JSONObject jSONObject4 = jSONObjectT.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
            if (jSONObject4 != null && (jSONArray = jSONObject4.getJSONArray("couponList")) != null && (jSONObject2 = jSONArray.getJSONObject(0)) != null && (jSONArray2 = jSONObject2.getJSONArray("buttons")) != null) {
                jSONObject3 = jSONArray2.getJSONObject(0);
            }
            JSONObject jSONObject5 = jSONObject3;
            if (jSONObject5 != null && (jSONObject = jSONObject5.getJSONObject("extMap")) != null && (string = jSONObject.getString("bizExtension")) != null) {
                String string2 = jSONObject.getString(AsacHolder.ASAC);
                String string3 = jSONObject.getString("useCouponText");
                String string4 = jSONObject.getString("useCouponScheme");
                b bVar = new b(string2);
                bVar.putRequest("bizExtension", string);
                if (string2 != null && string2.length() != 0) {
                    bVar.putRequest(AsacHolder.ASAC, string2);
                }
                f.e(GUNDAM_BUSINESS_ID).k(bVar).h(createCouponCallback(runtimeContext, jSONObject5, string3, string4, jSONObjectT), true).f().u();
                Result.constructor-impl(l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
