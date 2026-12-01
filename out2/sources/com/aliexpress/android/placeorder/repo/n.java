package com.aliexpress.android.placeorder.repo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.RenderError;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageNormal$1;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.service.task.task.BusinessResult;
import kotlin.Result;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PlaceOrderViewModel$loadPageNormal$1 a;
    public final /* synthetic */ k b;

    public n(PlaceOrderViewModel$loadPageNormal$1 placeOrderViewModel$loadPageNormal$1, k kVar) {
        this.a = placeOrderViewModel$loadPageNormal$1;
        this.b = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.RuntimeException] */
    public final void onBusinessResult(@Nullable BusinessResult businessResult) {
        AkException akException;
        AkException akException2;
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1350636422")) {
            iSurgeon.surgeon$dispatch("1350636422", new Object[]{this, businessResult});
            return;
        }
        PlaceOrderViewModel$loadPageNormal$1 placeOrderViewModel$loadPageNormal$1 = this.a;
        if (businessResult == null) {
            placeOrderViewModel$loadPageNormal$1.invoke(Result.box-impl(Result.constructor-impl(kotlin.g.a(new RuntimeException("Null result")))));
            return;
        }
        Object obj3 = businessResult.get("StatisticData");
        ?? runtimeException = 0;
        ?? runtimeException2 = 0;
        ec.l lVar = obj3 instanceof ec.l ? (ec.l) obj3 : null;
        String str = lVar != null ? lVar.n : null;
        if (!businessResult.isSuccessful()) {
            Object data = businessResult.getData();
            if (data instanceof AkException) {
                akException = (AkException) data;
            }
            if (runtimeException == 0) {
                runtimeException = akException;
                runtimeException = new RuntimeException("Request failed");
            }
            runtimeException = akException;
            placeOrderViewModel$loadPageNormal$1.invoke(Result.box-impl(Result.constructor-impl(kotlin.g.a((Throwable) runtimeException))));
            return;
        }
        Object data2 = businessResult.getData();
        JSONObject jSONObject = data2 instanceof JSONObject ? (JSONObject) data2 : null;
        if (jSONObject == null) {
            Object data3 = businessResult.getData();
            if (data3 instanceof AkException) {
                akException2 = (AkException) data3;
            }
            if (runtimeException2 == 0) {
                runtimeException2 = akException2;
                runtimeException2 = new RuntimeException("Request failed");
            }
            runtimeException2 = akException2;
            placeOrderViewModel$loadPageNormal$1.invoke(Result.box-impl(Result.constructor-impl(kotlin.g.a((Throwable) runtimeException2))));
            return;
        }
        boolean zA = kotlin.jvm.internal.i.a(jSONObject.getBoolean("success"), Boolean.FALSE);
        k kVar = this.b;
        if (zA && jSONObject.containsKey("dialogData")) {
            String string = jSONObject.getString(INoCaptchaComponent.errorCode);
            if (string == null) {
                string = "LOCAL_RENDER_LIMIT";
            }
            String str2 = string;
            try {
                obj2 = Result.constructor-impl(kVar.n(jSONObject));
            } catch (Throwable th) {
                obj2 = Result.constructor-impl(kotlin.g.a(th));
            }
            obj = Result.constructor-impl(kotlin.g.a(new RenderError.NetworkError(str2, (DialogData) (Result.isFailure-impl(obj2) ? null : obj2), null, 4, null)));
        } else {
            kVar.o(jSONObject);
            obj = Result.constructor-impl(new j(jSONObject, str));
        }
        placeOrderViewModel$loadPageNormal$1.invoke(Result.box-impl(obj));
        k.k(kVar, businessResult);
    }
}
