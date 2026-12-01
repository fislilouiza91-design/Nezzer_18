package com.aliexpress.android.placeorder.repo;

import aa0.u0;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamFinishResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanParam2Result;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.placeorder.types.AsyncRefreshParams;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.RenderParams;
import com.aliexpress.android.placeorder.types.SubmitOrderError;
import com.aliexpress.android.placeorder.types.SubmitOrderParams;
import com.aliexpress.android.placeorder.types.SubmitOrderResult;
import com.aliexpress.android.placeorder.usecase.DialogLifecycleManager$handleAddrInfoFilled$2;
import com.aliexpress.android.placeorder.usecase.DialogLifecycleManager$handleCpfContinue$2;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$1;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$2;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$3;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageNormal$1;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$1;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$2;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$3;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.track.TrackHelper;
import com.taobao.tao.log.TLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k implements com.aliexpress.android.placeorder.repo.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Lambda a;
        public final /* synthetic */ k b;

        public a(kv1.l<? super Result<j<JSONObject>>, kotlin.l> lVar, k kVar) {
            this.a = (Lambda) lVar;
            this.b = kVar;
        }

        public final void onBusinessResult(@Nullable BusinessResult businessResult) {
            JSONObject runtimeException;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-891652555")) {
                iSurgeon.surgeon$dispatch("-891652555", new Object[]{this, businessResult});
                return;
            }
            Lambda lambda = this.a;
            if (businessResult == null) {
                lambda.invoke(Result.box-impl(Result.constructor-impl(kotlin.g.a(new RuntimeException("Null result")))));
                return;
            }
            Object obj = businessResult.get("StatisticData");
            ec.l lVar = obj instanceof ec.l ? (ec.l) obj : null;
            String str = lVar != null ? lVar.n : null;
            if (!businessResult.isSuccessful()) {
                Object data = businessResult.getData();
                runtimeException = data instanceof AkException ? (AkException) data : null;
                if (runtimeException == null) {
                    runtimeException = new RuntimeException("Request failed");
                }
                lambda.invoke(Result.box-impl(Result.constructor-impl(kotlin.g.a(runtimeException))));
                return;
            }
            Object data2 = businessResult.getData();
            runtimeException = data2 instanceof JSONObject ? (JSONObject) data2 : null;
            if (runtimeException == null) {
                lambda.invoke(Result.box-impl(Result.constructor-impl(kotlin.g.a(new RuntimeException("Invalid response")))));
                return;
            }
            k kVar = this.b;
            kVar.o(runtimeException);
            kVar.p(runtimeException);
            lambda.invoke(Result.box-impl(Result.constructor-impl(new j(runtimeException, str))));
        }
    }

    public static final class b implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Lambda a;

        public b(kv1.l<? super Result<? extends JSONObject>, kotlin.l> lVar) {
            this.a = (Lambda) lVar;
        }

        public final void onBusinessResult(@Nullable BusinessResult businessResult) {
            JSONObject runtimeException;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2064402699")) {
                iSurgeon.surgeon$dispatch("-2064402699", new Object[]{this, businessResult});
                return;
            }
            Lambda lambda = this.a;
            if (businessResult == null) {
                lambda.invoke(Result.box-impl(Result.constructor-impl(kotlin.g.a(new RuntimeException("Null result")))));
                return;
            }
            if (!businessResult.isSuccessful()) {
                Object data = businessResult.getData();
                runtimeException = data instanceof AkException ? (AkException) data : null;
                if (runtimeException == null) {
                    runtimeException = new RuntimeException("Request failed");
                }
                lambda.invoke(Result.box-impl(Result.constructor-impl(kotlin.g.a(runtimeException))));
                return;
            }
            Object data2 = businessResult.getData();
            runtimeException = data2 instanceof JSONObject ? (JSONObject) data2 : null;
            if (runtimeException != null) {
                lambda.invoke(Result.box-impl(Result.constructor-impl(runtimeException)));
            } else {
                lambda.invoke(Result.box-impl(Result.constructor-impl(kotlin.g.a(new RuntimeException("Invalid response")))));
            }
        }
    }

    public static final class c implements nc.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Ref.BooleanRef a;
        public final /* synthetic */ Handler b;
        public final /* synthetic */ Ref.ObjectRef<Map<String, JSONObject>> c;
        public final /* synthetic */ Ref.ObjectRef<JSONObject> d;
        public final /* synthetic */ Ref.ObjectRef<ec.l> e;
        public final /* synthetic */ Ref.IntRef f;
        public final /* synthetic */ k g;
        public final /* synthetic */ boolean h;
        public final /* synthetic */ Lambda i;
        public final /* synthetic */ Lambda j;
        public final /* synthetic */ Lambda k;

        public c(Ref.BooleanRef booleanRef, Handler handler, Ref.ObjectRef<Map<String, JSONObject>> objectRef, Ref.ObjectRef<JSONObject> objectRef2, Ref.ObjectRef<ec.l> objectRef3, Ref.IntRef intRef, k kVar, boolean z, kv1.p<? super Integer, ? super j<JSONObject>, kotlin.l> pVar, kv1.l<? super Throwable, kotlin.l> lVar, kv1.a<kotlin.l> aVar) {
            this.a = booleanRef;
            this.b = handler;
            this.c = objectRef;
            this.d = objectRef2;
            this.e = objectRef3;
            this.f = intRef;
            this.g = kVar;
            this.h = z;
            this.i = (Lambda) pVar;
            this.j = (Lambda) lVar;
            this.k = (Lambda) aVar;
        }

        public static void a(kv1.l lVar, Exception exc) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1050310792")) {
                iSurgeon.surgeon$dispatch("-1050310792", new Object[]{lVar, exc});
            } else {
                lVar.invoke(exc);
            }
        }

        public static void b(GdmMtopStreamResponse gdmMtopStreamResponse, k kVar, Ref.IntRef intRef, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, kv1.l lVar, kv1.p pVar, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1305495362")) {
                iSurgeon.surgeon$dispatch("1305495362", new Object[]{gdmMtopStreamResponse, objectRef, objectRef2, objectRef3, intRef, kVar, Boolean.valueOf(z), pVar, lVar});
            } else {
                kotlin.jvm.internal.i.f(kVar, "this$0");
                k.h(gdmMtopStreamResponse, kVar, intRef, objectRef, objectRef2, objectRef3, lVar, pVar, z);
            }
        }

        public static void c(kv1.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1329831845")) {
                iSurgeon.surgeon$dispatch("1329831845", new Object[]{aVar});
            } else {
                aVar.invoke();
            }
        }

        public final void onError(@NotNull GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-78584853")) {
                iSurgeon.surgeon$dispatch("-78584853", new Object[]{this, gdmMtopStreamErrorResponse});
                return;
            }
            kotlin.jvm.internal.i.f(gdmMtopStreamErrorResponse, "resp");
            Exception runtimeException = gdmMtopStreamErrorResponse.exception;
            if (runtimeException == null) {
                runtimeException = new RuntimeException("Stream request failed");
            }
            boolean z = this.a.element;
            Lambda lambda = this.j;
            if (z) {
                lambda.invoke(runtimeException);
            } else {
                this.b.postDelayed(new l((kv1.l) lambda, runtimeException), 100L);
            }
        }

        public final void onFinish(@NotNull GdmMtopStreamFinishResponse gdmMtopStreamFinishResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1052578609")) {
                iSurgeon.surgeon$dispatch("1052578609", new Object[]{this, gdmMtopStreamFinishResponse});
                return;
            }
            boolean z = this.a.element;
            Lambda lambda = this.k;
            if (z) {
                lambda.invoke();
            } else {
                this.b.postDelayed(new u0(lambda), 100L);
            }
        }

        public final void onReceiveData(@NotNull final GdmMtopStreamResponse gdmMtopStreamResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-605260938")) {
                iSurgeon.surgeon$dispatch("-605260938", new Object[]{this, gdmMtopStreamResponse});
                return;
            }
            Ref.BooleanRef booleanRef = this.a;
            boolean z = booleanRef.element;
            final Ref.IntRef intRef = this.f;
            final Ref.ObjectRef<ec.l> objectRef = this.e;
            final Ref.ObjectRef<JSONObject> objectRef2 = this.d;
            final Ref.ObjectRef<Map<String, JSONObject>> objectRef3 = this.c;
            final Lambda lambda = this.j;
            final Lambda lambda2 = this.i;
            if (z) {
                k.h(gdmMtopStreamResponse, this.g, intRef, objectRef3, objectRef2, objectRef, lambda, lambda2, this.h);
                booleanRef.element = false;
            } else {
                final k kVar = this.g;
                final boolean z2 = this.h;
                this.b.postDelayed(new Runnable(gdmMtopStreamResponse, kVar, intRef, objectRef3, objectRef2, objectRef, lambda, lambda2, z2) { // from class: com.aliexpress.android.placeorder.repo.m
                    public final /* synthetic */ GdmMtopStreamResponse a;
                    public final /* synthetic */ Ref.ObjectRef b;
                    public final /* synthetic */ Ref.ObjectRef c;
                    public final /* synthetic */ Ref.ObjectRef d;
                    public final /* synthetic */ Ref.IntRef e;
                    public final /* synthetic */ k f;
                    public final /* synthetic */ boolean g;
                    public final /* synthetic */ Lambda h;
                    public final /* synthetic */ Lambda i;

                    {
                        this.g = z2;
                        this.h = (Lambda) lambda2;
                        this.i = (Lambda) lambda;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Lambda lambda3 = this.h;
                        Lambda lambda4 = this.i;
                        GdmMtopStreamResponse gdmMtopStreamResponse2 = this.a;
                        Ref.ObjectRef objectRef4 = this.b;
                        Ref.ObjectRef objectRef5 = this.c;
                        Ref.ObjectRef objectRef6 = this.d;
                        k.c.b(gdmMtopStreamResponse2, this.f, this.e, objectRef4, objectRef5, objectRef6, lambda4, lambda3, this.g);
                    }
                }, 100L);
            }
        }
    }

    public static final class d implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Lambda a;
        public final /* synthetic */ k b;
        public final /* synthetic */ i c;

        public d(kv1.l<? super Result<? extends SubmitOrderResult>, kotlin.l> lVar, k kVar, i iVar) {
            this.a = (Lambda) lVar;
            this.b = kVar;
            this.c = iVar;
        }

        public final void onBusinessResult(@Nullable BusinessResult businessResult) {
            Object obj;
            String message;
            JSONObject businessErrorCode;
            Object obj2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-475377848")) {
                iSurgeon.surgeon$dispatch("-475377848", new Object[]{this, businessResult});
                return;
            }
            Lambda lambda = this.a;
            if (businessResult == null) {
                lambda.invoke(Result.box-impl(Result.constructor-impl(kotlin.g.a(new RuntimeException("Null result")))));
                return;
            }
            Object obj3 = businessResult.get("StatisticData");
            JSONObject jSONObject = null;
            ec.l lVar = obj3 instanceof ec.l ? (ec.l) obj3 : null;
            String str = lVar != null ? lVar.n : null;
            boolean zIsSuccessful = businessResult.isSuccessful();
            k kVar = this.b;
            if (zIsSuccessful) {
                Object data = businessResult.getData();
                jSONObject = data instanceof JSONObject ? (JSONObject) data : null;
                if (jSONObject == null) {
                    lambda.invoke(Result.box-impl(Result.constructor-impl(kotlin.g.a(new RuntimeException("Invalid response")))));
                    return;
                }
                try {
                    obj2 = Result.constructor-impl(k.j(kVar, jSONObject, str));
                } catch (Throwable th) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj2);
                lambda.invoke(th2 == null ? Result.box-impl(Result.constructor-impl((SubmitOrderResult) obj2)) : Result.box-impl(Result.constructor-impl(kotlin.g.a(th2))));
                return;
            }
            Object data2 = businessResult.getData();
            GdmBaseException gdmBaseException = data2 instanceof AkException ? (AkException) data2 : null;
            boolean z = gdmBaseException instanceof AeResultException;
            if (z) {
                AeResultException aeResultException = (AeResultException) gdmBaseException;
                if (aeResultException.traceId == null) {
                    aeResultException.traceId = str;
                }
            }
            try {
                Object obj4 = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this.c).rr.b.a;
                obj = Result.constructor-impl(obj4 instanceof GdmOceanParam2Result ? (GdmOceanParam2Result) obj4 : null);
            } catch (Throwable th3) {
                obj = Result.constructor-impl(kotlin.g.a(th3));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            SubmitOrderResult.ExtraInfo extraInfoI = k.i(kVar, (GdmOceanParam2Result) obj);
            if (gdmBaseException == null || (message = gdmBaseException.getMessage()) == null) {
                message = "Request failed";
            }
            DialogData dialogData = extraInfoI != null ? extraInfoI.getDialogData() : null;
            if (extraInfoI == null || (businessErrorCode = extraInfoI.getBusinessErrorCode()) == null) {
                AeResultException aeResultException2 = z ? (AeResultException) gdmBaseException : null;
                if (aeResultException2 != null) {
                    jSONObject = aeResultException2.code;
                }
            } else {
                jSONObject = businessErrorCode;
            }
            lambda.invoke(Result.box-impl(Result.constructor-impl(kotlin.g.a(new SubmitOrderError.NetworkError(message, dialogData, jSONObject, gdmBaseException)))));
        }
    }

    public static final void h(GdmMtopStreamResponse gdmMtopStreamResponse, k kVar, Ref.IntRef intRef, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, kv1.l lVar, kv1.p pVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1958749672")) {
            iSurgeon.surgeon$dispatch("1958749672", new Object[]{objectRef, objectRef2, objectRef3, intRef, kVar, Boolean.valueOf(z), pVar, lVar, gdmMtopStreamResponse});
            return;
        }
        try {
            JSONObject jSONObject = gdmMtopStreamResponse.jsonObject;
            if (jSONObject == null) {
                return;
            }
            if ("DIFF_MODE".equals(jSONObject.getString("streamProtocolType"))) {
                objectRef.element = com.aliexpress.android.placeorder.repo.a.a.b(jSONObject);
            } else {
                objectRef2.element = jSONObject;
                objectRef3.element = gdmMtopStreamResponse.statisticData;
            }
            JSONObject jSONObjectA = com.aliexpress.android.placeorder.repo.a.a.a((JSONObject) objectRef2.element, (Map) objectRef.element);
            if (jSONObjectA != null) {
                jSONObject = jSONObjectA;
            }
            int i = intRef.element + 1;
            intRef.element = i;
            if (i == 1) {
                kVar.o(jSONObject);
                if (z) {
                    kVar.p(jSONObject);
                }
            }
            ec.l lVar2 = (ec.l) objectRef3.element;
            pVar.invoke(Integer.valueOf(intRef.element), new j(jSONObject, lVar2 != null ? lVar2.n : null));
        } catch (Exception e) {
            lVar.invoke(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    public static final SubmitOrderResult.ExtraInfo i(k kVar, GdmOceanParam2Result gdmOceanParam2Result) {
        SubmitOrderResult.ExtraInfo extraInfo;
        Object obj;
        kVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1352449236")) {
            return (SubmitOrderResult.ExtraInfo) iSurgeon.surgeon$dispatch("-1352449236", new Object[]{kVar, gdmOceanParam2Result});
        }
        if (gdmOceanParam2Result != null) {
            try {
                JSONObject jSONObject = gdmOceanParam2Result.body;
                if (jSONObject != null) {
                    extraInfo = (SubmitOrderResult.ExtraInfo) jSONObject.getObject("extraInfo", SubmitOrderResult.ExtraInfo.class);
                } else {
                    extraInfo = null;
                }
                obj = Result.constructor-impl(extraInfo);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            extraInfo = null;
            obj = Result.constructor-impl(extraInfo);
        }
        return (SubmitOrderResult.ExtraInfo) (Result.isFailure-impl(obj) ? null : obj);
    }

    public static final SubmitOrderResult j(k kVar, JSONObject jSONObject, String str) throws SubmitOrderError.LimitError {
        Object obj;
        kVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "731209436")) {
            return (SubmitOrderResult) iSurgeon.surgeon$dispatch("731209436", new Object[]{kVar, jSONObject, str});
        }
        JSONArray jSONArray = jSONObject.getJSONArray("orderIds");
        if (jSONArray != null && (!jSONArray.isEmpty())) {
            Object javaObject = JSON.toJavaObject(jSONObject, SubmitOrderResult.CheckoutData.class);
            ((SubmitOrderResult.CheckoutData) javaObject).setTraceID(str);
            kotlin.jvm.internal.i.e(javaObject, "toJavaObject(data, Submi…eEyeTraceId\n            }");
            return (SubmitOrderResult) javaObject;
        }
        if (!kotlin.jvm.internal.i.a(jSONObject.getBoolean("success"), Boolean.FALSE) || !jSONObject.containsKey("dialogData")) {
            return new SubmitOrderResult.RenderData(jSONObject);
        }
        String string = jSONObject.getString(INoCaptchaComponent.errorCode);
        if (string == null) {
            string = "LOCAL_SENTINEL_LIMIT";
        }
        try {
            obj = Result.constructor-impl(kVar.n(jSONObject));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        throw new SubmitOrderError.LimitError(string, (DialogData) obj);
    }

    public static final void k(k kVar, BusinessResult businessResult) {
        String string;
        kVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1062352161")) {
            iSurgeon.surgeon$dispatch("1062352161", new Object[]{kVar, businessResult, null});
            return;
        }
        try {
            if (businessResult.isSuccessful()) {
                Object data = businessResult.getData();
                JSONObject jSONObject = data instanceof JSONObject ? (JSONObject) data : null;
                Object obj = jSONObject != null ? jSONObject.get("payBottomSection_84370") : null;
                JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
                Object obj2 = jSONObject2 != null ? jSONObject2.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) : null;
                JSONObject jSONObject3 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                Object obj3 = jSONObject3 != null ? jSONObject3.get("orderSummary") : null;
                JSONObject jSONObject4 = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
                Object obj4 = jSONObject4 != null ? jSONObject4.get("total") : null;
                JSONObject jSONObject5 = obj4 instanceof JSONObject ? (JSONObject) obj4 : null;
                double d2 = (jSONObject5 == null || (string = jSONObject5.getString("value")) == null) ? 0.0d : Double.parseDouble(string);
                Object json = JSON.toJSON(businessResult.getRequestParams());
                JSONObject jSONObject6 = json instanceof JSONObject ? (JSONObject) json : null;
                TrackHelper.i(String.valueOf(jSONObject6 != null ? jSONObject6.getString("_currency") : null));
                TrackHelper.k(d2);
            }
        } catch (Exception e) {
            TLog.loge("TrackHelper", "setFirebaseParams error:" + e);
        }
    }

    @Override // com.aliexpress.android.placeorder.repo.b
    public final void a(@NotNull RenderParams renderParams, @NotNull PlaceOrderViewModel$loadPageNormal$1 placeOrderViewModel$loadPageNormal$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-850728573")) {
            iSurgeon.surgeon$dispatch("-850728573", new Object[]{this, renderParams, placeOrderViewModel$loadPageNormal$1});
            return;
        }
        e eVar = new e();
        for (Map.Entry<String, String> entry : p.a.a(renderParams).entrySet()) {
            eVar.putRequest(entry.getKey(), entry.getValue());
        }
        hc.f.e(30001).k(eVar).j(true).h(new n(placeOrderViewModel$loadPageNormal$1, this), true).f().u();
    }

    @Override // com.aliexpress.android.placeorder.repo.b
    public final void b(@NotNull SubmitOrderParams submitOrderParams, @NotNull kv1.l<? super Result<? extends SubmitOrderResult>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14058421")) {
            iSurgeon.surgeon$dispatch("14058421", new Object[]{this, submitOrderParams, lVar});
            return;
        }
        i iVar = new i();
        iVar.putRequest("params", submitOrderParams.getGalaxyParams());
        iVar.putRequest("source", "android_" + com.aliexpress.service.utils.a.k(com.aidc.immortal.a.a));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(submitOrderParams.getCollectedData());
        String paymentComponentData = submitOrderParams.getPaymentComponentData();
        if (paymentComponentData != null) {
            linkedHashMap.put("paymentComponentData", paymentComponentData);
        }
        String paymentOption = submitOrderParams.getPaymentOption();
        if (paymentOption != null) {
            linkedHashMap.put("paymentOption", paymentOption);
        }
        linkedHashMap.put("productJsonString", submitOrderParams.getProductJsonString());
        linkedHashMap.put("submitref", submitOrderParams.getSubmitref());
        String additionalParams = submitOrderParams.getAdditionalParams();
        if (additionalParams != null) {
            linkedHashMap.put("additionalParams", additionalParams);
        }
        String extraParam = submitOrderParams.getExtraParam();
        if (extraParam != null) {
            linkedHashMap.put("extraParam", extraParam);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            iVar.putRequest(str, value == null ? true : value instanceof String ? value != null ? value.toString() : null : JSON.toJSONString(value));
        }
        hc.f.e(30001).k(iVar).j(true).h(new d(lVar, this, iVar), true).f().u();
    }

    @Override // com.aliexpress.android.placeorder.repo.b
    public final void c(@NotNull RenderParams renderParams, @NotNull PlaceOrderViewModel$loadPageStream$1 placeOrderViewModel$loadPageStream$1, @NotNull PlaceOrderViewModel$loadPageStream$2 placeOrderViewModel$loadPageStream$2, @NotNull PlaceOrderViewModel$loadPageStream$3 placeOrderViewModel$loadPageStream$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1723334033")) {
            iSurgeon.surgeon$dispatch("-1723334033", new Object[]{this, renderParams, placeOrderViewModel$loadPageStream$1, placeOrderViewModel$loadPageStream$2, placeOrderViewModel$loadPageStream$3});
            return;
        }
        f fVar = new f();
        for (Map.Entry<String, String> entry : p.a.a(renderParams).entrySet()) {
            fVar.putRequest(entry.getKey(), entry.getValue());
        }
        m(fVar, placeOrderViewModel$loadPageStream$1, placeOrderViewModel$loadPageStream$2, placeOrderViewModel$loadPageStream$3, false);
    }

    @Override // com.aliexpress.android.placeorder.repo.b
    public final void d(long j, @NotNull String str, @NotNull final DialogLifecycleManager$handleCpfContinue$2 dialogLifecycleManager$handleCpfContinue$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651720378")) {
            iSurgeon.surgeon$dispatch("651720378", new Object[]{this, Long.valueOf(j), str, dialogLifecycleManager$handleCpfContinue$2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "cpf");
        h hVar = new h();
        hVar.putRequest("id", String.valueOf(j));
        hVar.putRequest("cpf", str);
        l(hVar, new kv1.l<Result<? extends JSONObject>, kotlin.l>() { // from class: com.aliexpress.android.placeorder.repo.OrderRepositoryImpl$submitCPF$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m866invoke(((Result) obj).unbox-impl());
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m866invoke(@NotNull Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1604901545")) {
                    iSurgeon2.surgeon$dispatch("1604901545", new Object[]{this, obj});
                    return;
                }
                kv1.l<Result<kotlin.l>, kotlin.l> lVar = dialogLifecycleManager$handleCpfContinue$2;
                if (Result.isSuccess-impl(obj)) {
                    obj = kotlin.l.a;
                }
                lVar.invoke(Result.box-impl(Result.constructor-impl(obj)));
            }
        });
    }

    @Override // com.aliexpress.android.placeorder.repo.b
    public final void e(@NotNull AsyncRefreshParams asyncRefreshParams, @NotNull PlaceOrderViewModel$handleAsyncRefreshStream$1 placeOrderViewModel$handleAsyncRefreshStream$1, @NotNull PlaceOrderViewModel$handleAsyncRefreshStream$2 placeOrderViewModel$handleAsyncRefreshStream$2, @NotNull PlaceOrderViewModel$handleAsyncRefreshStream$3 placeOrderViewModel$handleAsyncRefreshStream$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2003184023")) {
            iSurgeon.surgeon$dispatch("-2003184023", new Object[]{this, asyncRefreshParams, placeOrderViewModel$handleAsyncRefreshStream$1, placeOrderViewModel$handleAsyncRefreshStream$2, placeOrderViewModel$handleAsyncRefreshStream$3});
            return;
        }
        kotlin.jvm.internal.i.f(asyncRefreshParams, "params");
        com.aliexpress.android.placeorder.repo.d dVar = new com.aliexpress.android.placeorder.repo.d();
        dVar.putRequest("params", asyncRefreshParams.getParams());
        String frontComponentDataJsonStr = asyncRefreshParams.getFrontComponentDataJsonStr();
        if (frontComponentDataJsonStr != null) {
            dVar.putRequest("frontComponentDataJsonStr", frontComponentDataJsonStr);
        }
        String paymentComponentData = asyncRefreshParams.getPaymentComponentData();
        if (paymentComponentData != null) {
            dVar.putRequest("paymentComponentData", paymentComponentData);
        }
        String paymentOption = asyncRefreshParams.getPaymentOption();
        if (paymentOption != null) {
            dVar.putRequest("paymentOption", paymentOption);
        }
        String additionalParams = asyncRefreshParams.getAdditionalParams();
        if (additionalParams != null) {
            dVar.putRequest("additionalParams", additionalParams);
        }
        String extraParam = asyncRefreshParams.getExtraParam();
        if (extraParam != null) {
            dVar.putRequest("extraParam", extraParam);
        }
        m(dVar, placeOrderViewModel$handleAsyncRefreshStream$1, placeOrderViewModel$handleAsyncRefreshStream$2, placeOrderViewModel$handleAsyncRefreshStream$3, true);
    }

    @Override // com.aliexpress.android.placeorder.repo.b
    public final void f(@NotNull AsyncRefreshParams asyncRefreshParams, @NotNull kv1.l<? super Result<j<JSONObject>>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-855940163")) {
            iSurgeon.surgeon$dispatch("-855940163", new Object[]{this, asyncRefreshParams, lVar});
            return;
        }
        kotlin.jvm.internal.i.f(asyncRefreshParams, "params");
        com.aliexpress.android.placeorder.repo.c cVar = new com.aliexpress.android.placeorder.repo.c();
        cVar.putRequest("params", asyncRefreshParams.getParams());
        String frontComponentDataJsonStr = asyncRefreshParams.getFrontComponentDataJsonStr();
        if (frontComponentDataJsonStr != null) {
            cVar.putRequest("frontComponentDataJsonStr", frontComponentDataJsonStr);
        }
        String paymentComponentData = asyncRefreshParams.getPaymentComponentData();
        if (paymentComponentData != null) {
            cVar.putRequest("paymentComponentData", paymentComponentData);
        }
        String paymentOption = asyncRefreshParams.getPaymentOption();
        if (paymentOption != null) {
            cVar.putRequest("paymentOption", paymentOption);
        }
        String additionalParams = asyncRefreshParams.getAdditionalParams();
        if (additionalParams != null) {
            cVar.putRequest("additionalParams", additionalParams);
        }
        String extraParam = asyncRefreshParams.getExtraParam();
        if (extraParam != null) {
            cVar.putRequest("extraParam", extraParam);
        }
        hc.f.e(30001).k(cVar).j(true).h(new a(lVar, this), true).f().u();
    }

    @Override // com.aliexpress.android.placeorder.repo.b
    public final void g(@Nullable Long l, @Nullable String str, @NotNull String str2, @NotNull final DialogLifecycleManager$handleAddrInfoFilled$2 dialogLifecycleManager$handleAddrInfoFilled$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-842117622")) {
            iSurgeon.surgeon$dispatch("-842117622", new Object[]{this, l, str, str2, dialogLifecycleManager$handleAddrInfoFilled$2});
            return;
        }
        kotlin.jvm.internal.i.f(str2, "value");
        g gVar = new g();
        gVar.putRequest("id", String.valueOf(l));
        gVar.putRequest("fieldName", str);
        gVar.putRequest("value", str2);
        l(gVar, new kv1.l<Result<? extends JSONObject>, kotlin.l>() { // from class: com.aliexpress.android.placeorder.repo.OrderRepositoryImpl$submitAddressField$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m865invoke(((Result) obj).unbox-impl());
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m865invoke(@NotNull Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-347190258")) {
                    iSurgeon2.surgeon$dispatch("-347190258", new Object[]{this, obj});
                    return;
                }
                kv1.l<Result<kotlin.l>, kotlin.l> lVar = dialogLifecycleManager$handleAddrInfoFilled$2;
                if (Result.isSuccess-impl(obj)) {
                    obj = kotlin.l.a;
                }
                lVar.invoke(Result.box-impl(Result.constructor-impl(obj)));
            }
        });
    }

    public final void l(va0.a<JSONObject> aVar, kv1.l<? super Result<? extends JSONObject>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-80503082")) {
            iSurgeon.surgeon$dispatch("-80503082", new Object[]{this, aVar, lVar});
        } else {
            hc.f.e(30001).k(aVar).j(true).h(new b(lVar), true).f().u();
        }
    }

    public final void m(va0.c<JSONObject> cVar, kv1.p<? super Integer, ? super j<JSONObject>, kotlin.l> pVar, kv1.l<? super Throwable, kotlin.l> lVar, kv1.a<kotlin.l> aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-182803693")) {
            iSurgeon.surgeon$dispatch("-182803693", new Object[]{this, cVar, pVar, lVar, aVar, Boolean.valueOf(z)});
            return;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        Handler handler = new Handler(Looper.getMainLooper());
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        cVar.asyncStreamModeRequest(new c(booleanRef, handler, objectRef2, objectRef, objectRef3, intRef, this, z, pVar, lVar, aVar));
    }

    public final DialogData n(JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1908060714")) {
            return (DialogData) iSurgeon.surgeon$dispatch("1908060714", new Object[]{this, jSONObject});
        }
        try {
            DialogData.Companion companion = DialogData.INSTANCE;
            JSONObject jSONObject2 = jSONObject.getJSONObject("dialogData");
            obj = Result.constructor-impl(companion.a(jSONObject2 != null ? jSONObject2.toJSONString() : null));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (DialogData) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final void o(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "524719006")) {
            iSurgeon.surgeon$dispatch("524719006", new Object[]{this, jSONObject});
            return;
        }
        try {
            Result.constructor-impl(r20.d.j(jSONObject, "PlaceOrder", "PlaceOrderActivity"));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void p(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1893530172")) {
            iSurgeon.surgeon$dispatch("1893530172", new Object[]{this, jSONObject});
            return;
        }
        try {
            v20.a.a.a(jSONObject, "PlaceOrder", "PlaceOrderActivity");
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
