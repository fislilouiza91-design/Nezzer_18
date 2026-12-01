package com.aliexpress.android.placeorder.repo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.IPageFlash;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.aepageflash.cache.CacheItem;
import com.aliexpress.android.placeorder.types.RenderParams;
import com.taobao.tao.log.TLog;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject a(@NotNull RenderParams renderParams) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762502063")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1762502063", new Object[]{this, renderParams});
        }
        kotlin.jvm.internal.i.f(renderParams, "params");
        PageFlashCenter pageFlashCenterA = PageFlashCenter.j.a();
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            Map mapJ = InstrumentAPI.support(iSurgeon2, "879497855") ? (Map) iSurgeon2.surgeon$dispatch("879497855", new Object[]{this, renderParams}) : i0.j("contextID", p.a.a(renderParams));
            IPageFlash iPageFlashO = pageFlashCenterA.o("Semi_PlaceOrder");
            List<String> listExcludeParamsForGenerateCacheKey = iPageFlashO != null ? iPageFlashO.excludeParamsForGenerateCacheKey() : null;
            String strF = pageFlashCenterA.f("Semi_PlaceOrder", mapJ);
            CacheItem cacheItemH = pageFlashCenterA.h(strF, "Semi_PlaceOrder");
            StringBuilder sb = new StringBuilder("stage=READ_RESULT result=");
            sb.append(cacheItemH == null ? "MISS" : "HIT");
            sb.append(" pageFlash=");
            sb.append(iPageFlashO != null ? iPageFlashO.getClass().getName() : null);
            sb.append(" exclude=");
            sb.append(listExcludeParamsForGenerateCacheKey);
            sb.append(" key=");
            sb.append(strF);
            sb.append(" keyParams=");
            sb.append(mapJ);
            String string = sb.toString();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-799773681")) {
                iSurgeon3.surgeon$dispatch("-799773681", new Object[]{this, string});
            } else {
                try {
                    TLog.logi("SemiPrefetch", string);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            obj = Result.constructor-impl(cacheItemH);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            String str = "stage=READ_ERROR type=" + th3.getClass().getName() + " message=" + th3.getMessage();
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-161091911")) {
                iSurgeon4.surgeon$dispatch("-161091911", new Object[]{this, str});
            } else {
                try {
                    TLog.loge("SemiPrefetch", str);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th4) {
                    Result.constructor-impl(kotlin.g.a(th4));
                }
            }
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        CacheItem cacheItem = (CacheItem) obj;
        Object data = cacheItem != null ? cacheItem.getData() : null;
        if (data instanceof JSONObject) {
            return (JSONObject) data;
        }
        return null;
    }
}
