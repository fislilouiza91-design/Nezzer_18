package com.aliexpress.adc.bridge.api;

import android.text.TextUtils;
import as.g;
import as.m;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.j;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import cr.a;
import cr.e;
import cr.f;
import ir.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/adc/bridge/api/DataPrefetchApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", "Lcr/a;", "cacheItem", "Lkotlin/l;", "addDataPrefetchPerformance", "(Lcr/a;)V", InitSecurityBridge.BLANK_STRING, "success", "recordPrefetchResult", "(Z)V", "Lcom/alibaba/fastjson/JSONObject;", "options", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "getData", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "call", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class DataPrefetchApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String NAME = "dataPrefetch";

    @NotNull
    private static final String TAG = "DataPrefetchApi";

    public static final class b implements f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ com.aliexpress.adc.bridge.handlers.b.a a;
        public final /* synthetic */ DataPrefetchApi b;

        public b(com.aliexpress.adc.bridge.handlers.b.a aVar, DataPrefetchApi dataPrefetchApi) {
            this.a = aVar;
            this.b = dataPrefetchApi;
        }

        @Override // cr.f
        public final void a(@Nullable a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1187465144")) {
                iSurgeon.surgeon$dispatch("-1187465144", new Object[]{this, aVar});
                return;
            }
            this.a.onSuccess(aVar.a());
            DataPrefetchApi dataPrefetchApi = this.b;
            dataPrefetchApi.addDataPrefetchPerformance(aVar);
            dataPrefetchApi.recordPrefetchResult(true);
        }

        @Override // cr.f
        public final void b(@Nullable ADCErrorType aDCErrorType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-949886935")) {
                iSurgeon.surgeon$dispatch("-949886935", new Object[]{this, aDCErrorType, ADCError.ERR_MSG_DATA_PREFETCH_FAILED});
            } else {
                this.a.a(aDCErrorType, ADCError.ERR_MSG_DATA_PREFETCH_FAILED);
                this.b.recordPrefetchResult(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addDataPrefetchPerformance(a cacheItem) {
        g webView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-532610889")) {
            iSurgeon.surgeon$dispatch("-532610889", new Object[]{this, cacheItem});
            return;
        }
        if (cacheItem == null || (webView = getWebView()) == null) {
            return;
        }
        try {
            webView.addPerformance("prefetchDataStart", String.valueOf(cacheItem.e()), true);
            webView.addPerformance("prefetchDataEnd", String.valueOf(cacheItem.d()), true);
            webView.addPerformance("originalRequestTime", String.valueOf(cacheItem.d() - cacheItem.e()), true);
            boolean zG = cacheItem.g();
            webView.addPerformance("isManualPrefetch", String.valueOf(zG), true);
            if (zG) {
                String strB = cacheItem.b();
                if (strB == null) {
                    strB = InitSecurityBridge.BLANK_STRING;
                }
                com.aliexpress.adc.monitor.g.c.f(strB, "used");
            }
            JSONObject jSONObjectC = cacheItem.c();
            Integer integer = jSONObjectC.getInteger("key_size");
            i.e(integer, "response.getInteger(\"key_size\")");
            int iIntValue = integer.intValue();
            if (iIntValue >= 0) {
                webView.addPerformance("requestDataSize", String.valueOf(iIntValue / 1024), true);
            }
            String string = jSONObjectC.getString("traceId");
            i.e(string, "response.getString(\"traceId\")");
            if (!TextUtils.isEmpty(string)) {
                webView.addPerformance("traceId", string, true);
            }
            String string2 = jSONObjectC.getString("responseCode");
            if (!TextUtils.isEmpty(string2)) {
                i.e(string2, "respCode");
                webView.addPerformance("responseCode", string2, true);
            }
            String string3 = jSONObjectC.getString("connectType");
            i.e(string3, "response.getString(\"connectType\")");
            if (!TextUtils.isEmpty(string3)) {
                webView.addPerformance("connectType", string3, true);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordPrefetchResult(boolean success) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608321426")) {
            iSurgeon.surgeon$dispatch("608321426", new Object[]{this, Boolean.valueOf(success)});
            return;
        }
        m webMonitorInfo = getWebMonitorInfo();
        if (webMonitorInfo == null) {
            return;
        }
        if (success) {
            webMonitorInfo.k(webMonitorInfo.i() + 1);
        } else {
            webMonitorInfo.j(webMonitorInfo.h() + 1);
        }
    }

    @AdcApi(mainThread = false, name = "call")
    public final void call(@NotNull JSONObject options, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1068477794")) {
            iSurgeon.surgeon$dispatch("-1068477794", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        e eVarC = c.a().c();
        if (eVarC == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "AdcSdk not init, dataPrefetch is null");
            return;
        }
        try {
            JSONArray jSONArray = options.getJSONArray("data_prefetch");
            if (jSONArray == null) {
                callback.a(ADCErrorType.REFERENCE_ERROR, "data_prefetch key is null");
                return;
            }
            cr.b bVarH = getAppController().h();
            JSONArray jSONArrayA = bVarH != null ? bVarH.a(jSONArray) : null;
            if (jSONArrayA == null) {
                callback.a(ADCErrorType.REFERENCE_ERROR, "modifyPrefetchArray is null");
            } else {
                eVarC.b(jSONArrayA);
                callback.onSuccess(null);
            }
        } catch (Exception e) {
            callback.a(ADCErrorType.CLIENT_ERROR, "caught an exception: " + e);
        }
    }

    @AdcApi(mainThread = false, name = "getData")
    public final void getData(@NotNull JSONObject options, @NotNull com.aliexpress.adc.bridge.handlers.b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-349780796")) {
            iSurgeon.surgeon$dispatch("-349780796", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        if (j.a.f()) {
            d.f("getData from api: " + JSON.toJSONString(options));
        }
        if (!AdcConfigManager.a.e("enable_data_prefetches_v2", true)) {
            callback.a(ADCErrorType.CONFIG_ERROR, "Data prefetch disabled by rule.");
            return;
        }
        if (!options.containsKey("key")) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "Parameter key does not exist.");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String string = options.getString("key");
        if (TextUtils.isEmpty(string)) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "Parameter key shouldn't be empty.");
            return;
        }
        jSONObject.put("key", string);
        if (getAppController().isDisposed()) {
            callback.a(ADCErrorType.CLIENT_ERROR, "appController is disposed");
            return;
        }
        e eVarC = c.a().c();
        if (eVarC == null) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "DataPrefetchAdapter not init!");
            return;
        }
        i.e(string, "fetchKey");
        if (eVarC.a(string)) {
            eVarC.d(string, new b(callback, this));
            d.i(TAG, "data for key" + string + "is still in prefetching");
            return;
        }
        if (!eVarC.containsKey(string)) {
            callback.a(ADCErrorType.REFERENCE_ERROR, android.taobao.windvane.extra.uc.i.b("The key( ", string, " ) has no prefetched data."));
            return;
        }
        a aVarE = eVarC.e(string);
        callback.onSuccess(aVarE != null ? aVarE.a() : null);
        addDataPrefetchPerformance(aVarE);
        recordPrefetchResult(true);
    }
}
