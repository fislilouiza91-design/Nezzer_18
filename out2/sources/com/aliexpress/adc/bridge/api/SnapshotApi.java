package com.aliexpress.adc.bridge.api;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.adc.bridge.handlers.b;
import com.aliexpress.adc.config.e;
import com.aliexpress.adc.prefetch.html.h;
import com.aliexpress.adc.prefetch.html.j;
import com.aliexpress.adc.ssr.chunk.CacheItemType;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import er.a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import sr.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/adc/bridge/api/SnapshotApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "options", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "Lkotlin/l;", SnapshotApi.METHOD_SAVE_DATA, "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "clearData", "saveCsrHtml", "clearCsrHtml", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnapshotApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private static final long DEFAULT_CSR_EXPIRE_TIME = 86400;

    @NotNull
    public static final String METHOD_SAVE_DATA = "saveData";

    @NotNull
    public static final String NAME = "snapshot";

    /* JADX INFO: renamed from: com.aliexpress.adc.bridge.api.SnapshotApi$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        public final void a(@NotNull JSONObject jSONObject, @NotNull b.a aVar, @NotNull CacheItemType cacheItemType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "590462883")) {
                iSurgeon.surgeon$dispatch("590462883", new Object[]{this, jSONObject, aVar, cacheItemType});
                return;
            }
            i.f(jSONObject, "options");
            i.f(aVar, "callback");
            i.f(cacheItemType, "cacheType");
            try {
                if (!e.d.x()) {
                    d.e("SnapshotApi saveData failed , enableSSRSnapShot = false");
                    aVar.a(ADCErrorType.OTHERS, "SnapshotApi saveData failed , enableSSRSnapShot = false");
                    return;
                }
                String string = jSONObject.getString("key");
                String str = InitSecurityBridge.BLANK_STRING;
                if (string == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
                String string2 = jSONObject.getString(AHEWrapperView.DATA);
                if (string2 != null) {
                    str = string2;
                }
                if (TextUtils.isEmpty(string)) {
                    d.e("SnapshotApi saveData failed , url = null");
                    aVar.a(ADCErrorType.OTHERS, "SnapshotApi saveData failed , url = null");
                    return;
                }
                Uri uri = Uri.parse(string);
                i.e(uri, "uri");
                if (!l.a(uri)) {
                    d.e("SnapshotApi saveData failed , isSSRMode = false");
                    aVar.a(ADCErrorType.OTHERS, "SnapshotApi saveData failed , isSSRMode = false");
                    return;
                }
                d.e("SnapshotApi saveData url = ".concat(string));
                j.a.l(uri, str, cacheItemType);
                d.e("SnapshotApi saveData pageId:" + a.m(uri) + " success");
                aVar.onSuccess(null);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    @JvmStatic
    public static final void saveSnapShot(@NotNull JSONObject jSONObject, @NotNull b.a aVar, @NotNull CacheItemType cacheItemType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1018945829")) {
            iSurgeon.surgeon$dispatch("-1018945829", new Object[]{jSONObject, aVar, cacheItemType});
        } else {
            INSTANCE.a(jSONObject, aVar, cacheItemType);
        }
    }

    @AdcApi(mainThread = false, name = "clearCsrHtml")
    public final void clearCsrHtml(@NotNull JSONObject options, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1075012445")) {
            iSurgeon.surgeon$dispatch("1075012445", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        try {
            e eVar = e.d;
            if (!eVar.r()) {
                d.e("SnapshotApi clearCsrHtml failed , enableCsrSnapshot = false");
                callback.a(ADCErrorType.OTHERS, "SnapshotApi clearCsrHtml failed , enableCsrSnapshot = false");
                return;
            }
            String string = options.getString("key");
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            if (TextUtils.isEmpty(string)) {
                d.e("SnapshotApi clearCsrHtml failed , url = null");
                callback.a(ADCErrorType.OTHERS, "SnapshotApi clearCsrHtml failed , url = null");
                return;
            }
            Uri uri = Uri.parse(string);
            i.e(uri, "uri");
            if (!eVar.s(uri)) {
                String strConcat = "SnapshotApi clearCsrHtml failed , uri not in csr snapshot whitelist, url = ".concat(string);
                d.e(strConcat);
                callback.a(ADCErrorType.OTHERS, strConcat);
            } else {
                d.e("SnapshotApi clearCsrHtml url = ".concat(string));
                h.a.a(uri);
                d.e("SnapshotApi clearCsrHtml success");
                callback.onSuccess(null);
                Result.constructor-impl(kotlin.l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @AdcApi(mainThread = false, name = "clearData")
    public final void clearData(@NotNull JSONObject options, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324948094")) {
            iSurgeon.surgeon$dispatch("324948094", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        try {
            if (!e.d.x()) {
                d.e("SnapshotApi clearData failed , enableSSRSnapShot = false");
                callback.a(ADCErrorType.OTHERS, "SnapshotApi clearData failed , enableSSRSnapShot = false");
                return;
            }
            String string = options.getString("key");
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            if (TextUtils.isEmpty(string)) {
                d.e("SnapshotApi clearData failed , url = null");
                callback.a(ADCErrorType.OTHERS, "SnapshotApi clearData failed , url = null");
                return;
            }
            Uri uri = Uri.parse(string);
            i.e(uri, "uri");
            if (!l.a(uri)) {
                d.e("SnapshotApi clearData isSSRMode = false");
                return;
            }
            d.e("SnapshotApi clearData url = ".concat(string));
            j.a.g(uri);
            d.e("SnapshotApi clearData pageId:" + a.m(uri) + " success");
            callback.onSuccess(null);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @AdcApi(mainThread = false, name = "saveCsrHtml")
    public final void saveCsrHtml(@NotNull JSONObject options, @NotNull b.a callback) {
        String path;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1527712567")) {
            iSurgeon.surgeon$dispatch("1527712567", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        try {
            e eVar = e.d;
            if (!eVar.r()) {
                d.e("SnapshotApi saveCsrHtml failed , enableCsrSnapshot = false");
                callback.a(ADCErrorType.OTHERS, "SnapshotApi saveCsrHtml failed , enableCsrSnapshot = false");
                return;
            }
            String string = options.getString("key");
            String str = InitSecurityBridge.BLANK_STRING;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            String string2 = options.getString(AHEWrapperView.DATA);
            if (string2 != null) {
                str = string2;
            }
            if (TextUtils.isEmpty(string)) {
                d.e("SnapshotApi saveCsrHtml failed , url = null");
                callback.a(ADCErrorType.OTHERS, "SnapshotApi saveCsrHtml failed , url = null");
                return;
            }
            if (TextUtils.isEmpty(str)) {
                d.e("SnapshotApi saveCsrHtml failed , html = null");
                callback.a(ADCErrorType.OTHERS, "SnapshotApi saveCsrHtml failed , html = null");
                return;
            }
            long longValue = options.getLongValue("expireTime");
            if (longValue <= 0) {
                longValue = DEFAULT_CSR_EXPIRE_TIME;
            }
            Uri uri = Uri.parse(string);
            String host = uri.getHost();
            if (host != null && host.length() != 0 && (path = uri.getPath()) != null && path.length() != 0) {
                if (!eVar.s(uri)) {
                    String strConcat = "SnapshotApi saveCsrHtml failed , uri not in csr snapshot whitelist, url = ".concat(string);
                    d.e(strConcat);
                    callback.a(ADCErrorType.OTHERS, strConcat);
                    return;
                }
                d.e("SnapshotApi saveCsrHtml url = " + string + ", expireTime = " + longValue + 's');
                h.a.f(uri, str, longValue);
                d.e("SnapshotApi saveCsrHtml success");
                callback.onSuccess(null);
                Result.constructor-impl(kotlin.l.a);
                return;
            }
            String strConcat2 = "SnapshotApi saveCsrHtml failed , invalid url: host or path is empty, url = ".concat(string);
            d.e(strConcat2);
            callback.a(ADCErrorType.OTHERS, strConcat2);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @AdcApi(mainThread = false, name = METHOD_SAVE_DATA)
    public final void saveData(@NotNull JSONObject options, @NotNull b.a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-626702620")) {
            iSurgeon.surgeon$dispatch("-626702620", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        INSTANCE.a(options, callback, CacheItemType.TYPE_UPDATE_SNP);
    }
}
