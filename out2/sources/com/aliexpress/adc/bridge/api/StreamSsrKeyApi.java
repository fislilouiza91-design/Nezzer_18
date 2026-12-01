package com.aliexpress.adc.bridge.api;

import android.text.TextUtils;
import com.ahe.android.hybridengine.q;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.api.StreamSsrKeyApi;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.adc.bridge.handlers.b;
import com.aliexpress.adc.cache.j;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.ssr.chunk.ChunkCacheItem;
import com.aliexpress.adc.ssr.chunk.FirstChunkStorage;
import com.aliexpress.adc.utils.l;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/aliexpress/adc/bridge/api/StreamSsrKeyApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "params", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "Lkotlin/l;", ManifestProperty.FetchType.UPDATE, "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StreamSsrKeyApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String NAME = "streamSsr";

    /* JADX INFO: Access modifiers changed from: private */
    public static final void update$lambda$1$lambda$0(StreamSsrKeyApi streamSsrKeyApi, String str, boolean z) {
        l.a aVarA;
        l.a aVarA2;
        l.a aVarA3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017686908")) {
            iSurgeon.surgeon$dispatch("-1017686908", new Object[]{streamSsrKeyApi, str, Boolean.valueOf(z)});
            return;
        }
        i.f(streamSsrKeyApi, "this$0");
        String strI = streamSsrKeyApi.getAppController().i();
        FirstChunkStorage firstChunkStorage = new FirstChunkStorage(strI, null);
        ChunkCacheItem chunkCacheItemC = firstChunkStorage.c();
        if (chunkCacheItemC != null) {
            i.e(str, "cacheKey");
            chunkCacheItemC.setCacheKey(str);
            if (!z) {
                chunkCacheItemC.setContent(InitSecurityBridge.BLANK_STRING);
            }
            l.a aVarA4 = q.a("firstChunkCache");
            if (aVarA4 != null && (aVarA = aVarA4.a("clear", "action")) != null && (aVarA2 = aVarA.a(str, "fccKey")) != null) {
                l.a aVarA5 = aVarA2.a(String.valueOf(chunkCacheItemC.getContent().length() == 0), "content");
                if (aVarA5 != null && (aVarA3 = aVarA5.a(strI, DialogData.ActionBtn.ACTION_URL)) != null) {
                    aVarA3.d();
                }
            }
            firstChunkStorage.e(chunkCacheItemC);
        }
    }

    @AdcApi(mainThread = false, name = "updateCacheKey")
    public final void update(@NotNull JSONObject params, @NotNull b.a callback) {
        l.a aVarA;
        l.a aVarA2;
        final boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1517505597")) {
            iSurgeon.surgeon$dispatch("1517505597", new Object[]{this, params, callback});
            return;
        }
        i.f(params, "params");
        i.f(callback, "callback");
        final String string = params.getString("cacheKey");
        if (!i.a(params.get("clearFcc"), Boolean.FALSE) && !i.a(params.get("clearFcc"), "false")) {
            z = false;
        }
        l.a aVarA3 = q.a("ClearCacheKey");
        if (aVarA3 != null && (aVarA = aVarA3.a(Boolean.valueOf(z), "notClear")) != null && (aVarA2 = aVarA.a(string, "cacheKey")) != null) {
            aVarA2.d();
        }
        if (string == null || TextUtils.isEmpty(string)) {
            callback.a(ADCErrorType.REFERENCE_ERROR, "cacheKey is null");
            return;
        }
        try {
            j.a.b(2000L, new Runnable() { // from class: wp.a
                @Override // java.lang.Runnable
                public final void run() {
                    StreamSsrKeyApi.update$lambda$1$lambda$0(this.a, string, z);
                }
            });
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        callback.onSuccess(null);
    }
}
