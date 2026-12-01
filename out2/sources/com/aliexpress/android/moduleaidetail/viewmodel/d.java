package com.aliexpress.android.moduleaidetail.viewmodel;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.aepageflash.cache.CacheItem;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.orange.OrangeConfig;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object c(d dVar, c cVar, ContinuationImpl continuationImpl) {
        ClientCacheManager$findBatchFromDisk$1 clientCacheManager$findBatchFromDisk$1;
        if (continuationImpl instanceof ClientCacheManager$findBatchFromDisk$1) {
            clientCacheManager$findBatchFromDisk$1 = (ClientCacheManager$findBatchFromDisk$1) continuationImpl;
            int i = clientCacheManager$findBatchFromDisk$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                clientCacheManager$findBatchFromDisk$1.label = i - Integer.MIN_VALUE;
            } else {
                clientCacheManager$findBatchFromDisk$1 = new ClientCacheManager$findBatchFromDisk$1(dVar, continuationImpl);
            }
        } else {
            clientCacheManager$findBatchFromDisk$1 = new ClientCacheManager$findBatchFromDisk$1(dVar, continuationImpl);
        }
        Object objI = clientCacheManager$findBatchFromDisk$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = clientCacheManager$findBatchFromDisk$1.label;
        if (i2 == 0) {
            kotlin.g.b(objI);
            if (!dVar.j(cVar)) {
                return null;
            }
            String strH = dVar.h(cVar);
            PageFlashCenter pageFlashCenterA = PageFlashCenter.j.a();
            clientCacheManager$findBatchFromDisk$1.L$0 = dVar;
            clientCacheManager$findBatchFromDisk$1.label = 1;
            objI = pageFlashCenterA.i(strH, "Batch-UltronDetail", clientCacheManager$findBatchFromDisk$1);
            if (objI == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = (d) clientCacheManager$findBatchFromDisk$1.L$0;
            kotlin.g.b(objI);
        }
        CacheItem cacheItem = (CacheItem) objI;
        if (cacheItem == null) {
            return null;
        }
        return dVar.a(cacheItem);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object f(d dVar, c cVar, ContinuationImpl continuationImpl) {
        ClientCacheManager$findRepeatFromDisk$1 clientCacheManager$findRepeatFromDisk$1;
        if (continuationImpl instanceof ClientCacheManager$findRepeatFromDisk$1) {
            clientCacheManager$findRepeatFromDisk$1 = (ClientCacheManager$findRepeatFromDisk$1) continuationImpl;
            int i = clientCacheManager$findRepeatFromDisk$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                clientCacheManager$findRepeatFromDisk$1.label = i - Integer.MIN_VALUE;
            } else {
                clientCacheManager$findRepeatFromDisk$1 = new ClientCacheManager$findRepeatFromDisk$1(dVar, continuationImpl);
            }
        } else {
            clientCacheManager$findRepeatFromDisk$1 = new ClientCacheManager$findRepeatFromDisk$1(dVar, continuationImpl);
        }
        Object objI = clientCacheManager$findRepeatFromDisk$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = clientCacheManager$findRepeatFromDisk$1.label;
        if (i2 == 0) {
            kotlin.g.b(objI);
            if (!dVar.j(cVar)) {
                return null;
            }
            String strI = i(dVar, cVar);
            PageFlashCenter pageFlashCenterA = PageFlashCenter.j.a();
            clientCacheManager$findRepeatFromDisk$1.L$0 = dVar;
            clientCacheManager$findRepeatFromDisk$1.label = 1;
            objI = pageFlashCenterA.i(strI, "Repeat-UltronDetail", clientCacheManager$findRepeatFromDisk$1);
            if (objI == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = (d) clientCacheManager$findRepeatFromDisk$1.L$0;
            kotlin.g.b(objI);
        }
        CacheItem cacheItem = (CacheItem) objI;
        if (cacheItem == null) {
            return null;
        }
        return dVar.n(cacheItem);
    }

    public static String i(d dVar, c cVar) {
        Object obj;
        String jSONString;
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632741724")) {
            return (String) iSurgeon.surgeon$dispatch("-632741724", new Object[]{dVar, cVar, "Repeat-UltronDetail"});
        }
        HashMap map = new HashMap();
        map.put("productId", cVar.e());
        String strC = cVar.c();
        Object obj2 = null;
        if (strC != null) {
            try {
                obj = Result.constructor-impl(URLDecoder.decode(strC, "UTF-8"));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            obj2 = (String) (Result.isFailure-impl(obj) ? null : obj);
        }
        map.put("pdp_ext_f", obj2);
        map.put("pdpNPI", cVar.d());
        map.put("timeZone", ug0.j.f());
        ib0.a aVarC = ib0.a.c();
        String str = InitSecurityBridge.BLANK_STRING;
        String strN = aVarC.n("outside_original_url", InitSecurityBridge.BLANK_STRING);
        if (!TextUtils.isEmpty(strN)) {
            map.put("originalUrl", strN);
        }
        map.put("isTrafficSessionValid", String.valueOf(gg0.h.c()));
        map.put("clientType", "android");
        String strH = cVar.h();
        if (strH != null && strH.length() > 0) {
            map.put("sourceType", cVar.h());
        }
        String strA = cVar.a();
        if (strA != null && strA.length() > 0) {
            map.put("channel", cVar.a());
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Boolean bool = Boolean.TRUE;
            linkedHashMap.put("newPdp", bool);
            linkedHashMap.put("galaxyDetail", bool);
            z zVar = z.a;
            if (zVar.d()) {
                linkedHashMap.put("newBottomBar", "1");
            }
            linkedHashMap.put("longImageExp", Boolean.valueOf(kotlin.jvm.internal.i.a(zVar.D0(), "true")));
            jSONString = JSON.toJSONString(linkedHashMap);
            kotlin.jvm.internal.i.e(jSONString, "toJSONString(extMap)");
            try {
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                str = jSONString;
                th = th2;
                Result.constructor-impl(kotlin.g.a(th));
                jSONString = str;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        map.put(LoginRefererHolder.EXT_PARAM, jSONString);
        return PageFlashCenter.j.a().f("Repeat-UltronDetail", map);
    }

    public final String a(CacheItem cacheItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-702469327")) {
            return (String) iSurgeon.surgeon$dispatch("-702469327", new Object[]{this, cacheItem});
        }
        Object data = cacheItem.getData();
        if (data instanceof String) {
            Object data2 = cacheItem.getData();
            kotlin.jvm.internal.i.d(data2, "null cannot be cast to non-null type kotlin.String");
            return (String) data2;
        }
        if (data instanceof JSONObject) {
            return JSON.toJSONString(cacheItem.getData());
        }
        return null;
    }

    @Nullable
    public final Object b(@NotNull c cVar, @NotNull CacheDataManager$startFindCache$4$batchDiskJson$1 cacheDataManager$startFindCache$4$batchDiskJson$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "749216148") ? iSurgeon.surgeon$dispatch("749216148", new Object[]{this, cVar, cacheDataManager$startFindCache$4$batchDiskJson$1}) : c(this, cVar, cacheDataManager$startFindCache$4$batchDiskJson$1);
    }

    @Nullable
    public final String d(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2012645872")) {
            return (String) iSurgeon.surgeon$dispatch("2012645872", new Object[]{this, cVar});
        }
        kotlin.jvm.internal.i.f(cVar, "params");
        CacheItem cacheItemH = PageFlashCenter.j.a().h(h(cVar), "Batch-UltronDetail");
        if (cacheItemH == null) {
            return null;
        }
        return a(cacheItemH);
    }

    @Nullable
    public final Object e(@NotNull c cVar, @NotNull CacheDataManager$startFindCache$3$diskJson$1 cacheDataManager$startFindCache$3$diskJson$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1828362281") ? iSurgeon.surgeon$dispatch("1828362281", new Object[]{this, cVar, cacheDataManager$startFindCache$3$diskJson$1}) : f(this, cVar, cacheDataManager$startFindCache$3$diskJson$1);
    }

    @Nullable
    public final String g(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1039645883")) {
            return (String) iSurgeon.surgeon$dispatch("-1039645883", new Object[]{this, cVar});
        }
        kotlin.jvm.internal.i.f(cVar, "params");
        CacheItem cacheItemH = PageFlashCenter.j.a().h(i(this, cVar), "Repeat-UltronDetail");
        if (cacheItemH == null) {
            return null;
        }
        return n(cacheItemH);
    }

    public final String h(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-184036605")) {
            return (String) iSurgeon.surgeon$dispatch("-184036605", new Object[]{this, cVar});
        }
        HashMap map = new HashMap();
        map.put("productId", cVar.e());
        String strA = cVar.a();
        if (strA != null && strA.length() > 0) {
            map.put("channel", cVar.a());
        }
        map.put("galaxyDetail", "true");
        return PageFlashCenter.j.a().f("Batch-UltronDetail", map);
    }

    public final boolean j(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153392198")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("153392198", new Object[]{this, cVar})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "c2d_flash_disk_enable", "true");
        boolean z = config != null ? Boolean.parseBoolean(config) : true;
        String config2 = OrangeConfig.getInstance().getConfig("ae_detail_switches", "repeat2d_flash_disk_enable", "true");
        boolean z2 = config2 != null ? Boolean.parseBoolean(config2) : true;
        String config3 = OrangeConfig.getInstance().getConfig("ae_detail_switches", "repeatDetailShareDiskCache", "true");
        boolean z3 = config3 != null ? Boolean.parseBoolean(config3) : true;
        if (!kotlin.jvm.internal.i.a(cVar.f(), "cart")) {
            z = z2;
        }
        return z || z3;
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1229567950")) {
            iSurgeon.surgeon$dispatch("-1229567950", new Object[]{this});
        }
    }

    public final void l(@NotNull String str, @NotNull String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1259518206")) {
            iSurgeon.surgeon$dispatch("-1259518206", new Object[]{this, str, str2, str3});
            return;
        }
        try {
            JSONObject object = JSON.parseObject(str);
            if (object == null) {
                return;
            }
            object.put("galaxyDetail", Boolean.TRUE);
            PageFlashCenter.j.a().z("Batch-UltronDetail", h(new c(str2, null, str3, null, null, null, null, false, null)), object.toJSONString());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void m(@NotNull String str, @NotNull c cVar) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "125686232")) {
            iSurgeon.surgeon$dispatch("125686232", new Object[]{this, str, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(str, "rawJson");
        kotlin.jvm.internal.i.f(cVar, "params");
        z zVar = z.a;
        if (zVar.z()) {
            try {
                JSONObject object = JSON.parseObject(str);
                if (object == null) {
                    return;
                }
                JSONObject jSONObject3 = object.getJSONObject("result");
                if (jSONObject3 != null && (jSONObject = jSONObject3.getJSONObject("global")) != null && (jSONObject2 = jSONObject.getJSONObject("bizContext")) != null && !zVar.Z0()) {
                    jSONObject2.put("fromCache", "true");
                }
                if (zVar.t()) {
                    object.put("newPdp", Boolean.TRUE);
                }
                object.put("galaxyDetail", Boolean.TRUE);
                PageFlashCenter.j.a().z("Repeat-UltronDetail", i(this, cVar), object.toJSONString());
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public final String n(CacheItem cacheItem) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-664481425")) {
            return (String) iSurgeon.surgeon$dispatch("-664481425", new Object[]{this, cacheItem});
        }
        String strA = a(cacheItem);
        if (strA != null) {
            try {
                obj = Result.constructor-impl(JSON.parseObject(strA));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject != null && ((!z.a.t() || kotlin.jvm.internal.i.a(jSONObject.getBoolean("newPdp"), Boolean.TRUE)) && kotlin.jvm.internal.i.a(jSONObject.getBoolean("galaxyDetail"), Boolean.TRUE))) {
                return strA;
            }
        }
        return null;
    }
}
