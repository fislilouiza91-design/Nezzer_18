package com.aliexpress.android.moduleaisku.repo;

import android.os.Bundle;
import b61.b;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.aepageflash.cache.CacheItem;
import com.aliexpress.android.moduleaisku.data.p000repo.AISkuRepoImpl;
import com.aliexpress.android.moduleaisku.repo.AISkuPanelFlashCache;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.orange.OrangeConfig;
import i70.c;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuPanelFlashCache {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AISkuPanelFlashCache a = new AISkuPanelFlashCache();

    @NotNull
    public static final e b = f.b(new a<AISkuRepoImpl>() { // from class: com.aliexpress.android.moduleaisku.repo.AISkuPanelFlashCache$preloadRepo$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final AISkuRepoImpl m782invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1681323246") ? (AISkuRepoImpl) iSurgeon.surgeon$dispatch("1681323246", new Object[]{this}) : new AISkuRepoImpl();
        }
    });

    @NotNull
    public static final Set<String> c;

    static {
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        i.e(setSynchronizedSet, "synchronizedSet(mutableSetOf())");
        c = setSynchronizedSet;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    public static void a(AISkuPanelFlashCache aISkuPanelFlashCache, String str, BusinessResult businessResult) {
        Object data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1333743779")) {
            iSurgeon.surgeon$dispatch("1333743779", new Object[]{aISkuPanelFlashCache, str, businessResult});
            return;
        }
        i.f(aISkuPanelFlashCache, "$this_runCatching");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1558186472")) {
            iSurgeon2.surgeon$dispatch("1558186472", new Object[]{aISkuPanelFlashCache, str, businessResult});
            return;
        }
        c.remove(str);
        if (businessResult == null) {
            data = null;
        } else {
            if (!businessResult.isSuccessful()) {
                businessResult = null;
            }
            if (businessResult != null) {
                data = businessResult.getData();
            } else {
                data = null;
            }
        }
        String str2 = data instanceof String ? (String) data : null;
        if (str2 != null) {
            String str3 = str2.length() > 0 ? str2 : null;
            if (str3 != null) {
                try {
                    PageFlashCenter.j.a().z("Ultron_SKU", str, str3);
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        }
    }

    public final Map<String, String> b(c.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1798835441")) {
            return (Map) iSurgeon.surgeon$dispatch("-1798835441", new Object[]{this, aVar});
        }
        com.aliexpress.android.moduleaisku.util.c cVar = com.aliexpress.android.moduleaisku.util.c.a;
        String strA = aVar.A();
        String strB = aVar.B();
        String strG = aVar.G();
        String strValueOf = String.valueOf(aVar.y());
        String strH = aVar.H();
        String strR = aVar.R();
        String strH2 = aVar.h();
        String strV = aVar.V();
        String strD = aVar.D();
        String strE = aVar.E();
        String strF = aVar.f();
        boolean zT = aVar.t();
        boolean zL = aVar.l();
        boolean zU = aVar.u();
        String strN = aVar.N();
        SelectedShippingInfo selectedShippingInfoM = aVar.m();
        return cVar.a(strA, strB, strG, strValueOf, strH, strR, strH2, strV, strD, strE, strF, zT, zL, zU, strN, selectedShippingInfoM != null ? selectedShippingInfoM.getSelectedShippingCode() : null, aVar.J(), aVar.Q(), aVar.X(), aVar.C(), aVar.L(), aVar.j(), aVar.p());
    }

    public final boolean c() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927121133")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1927121133", new Object[]{this})).booleanValue();
        }
        try {
            String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "enableSkuPanelStreamFlash", "true");
            obj = Result.constructor-impl(Boolean.valueOf(config != null ? Boolean.parseBoolean(config) : true));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Boolean bool = Boolean.TRUE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    @Nullable
    public final String d(@NotNull c.a aVar) {
        String jSONString;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-907076081")) {
            return (String) iSurgeon.surgeon$dispatch("-907076081", new Object[]{this, aVar});
        }
        i.f(aVar, "pageParams");
        if (!c()) {
            return null;
        }
        String strE = e(aVar);
        if (strE != null) {
            try {
                CacheItem cacheItemH = PageFlashCenter.j.a().h(strE, "Ultron_SKU");
                if (cacheItemH != null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-778240190")) {
                        jSONString = (String) iSurgeon2.surgeon$dispatch("-778240190", new Object[]{this, cacheItemH});
                    } else {
                        Object data = cacheItemH.getData();
                        if (data instanceof String) {
                            jSONString = (String) data;
                        } else if (data instanceof JSONObject) {
                            jSONString = JSON.toJSONString(data);
                        } else {
                            jSONString = null;
                        }
                    }
                } else {
                    jSONString = null;
                }
                obj = Result.constructor-impl(jSONString);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            jSONString = null;
            obj = Result.constructor-impl(jSONString);
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Nullable
    public final String e(@NotNull c.a aVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-543410673")) {
            return (String) iSurgeon.surgeon$dispatch("-543410673", new Object[]{this, aVar});
        }
        i.f(aVar, "pageParams");
        if (aVar.G().length() == 0) {
            return null;
        }
        try {
            obj = Result.constructor-impl(b(aVar));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Map<String, String> map = (Map) obj;
        if (map != null) {
            return a.h(map);
        }
        return null;
    }

    public final void f(@Nullable Bundle bundle) {
        Object obj;
        final String strH;
        Object obj2;
        boolean zBooleanValue;
        Object obj3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1457666605")) {
            iSurgeon.surgeon$dispatch("1457666605", new Object[]{this, bundle});
            return;
        }
        if (!c() || bundle == null) {
            return;
        }
        try {
            obj = Result.constructor-impl(b(c.a.a(bundle)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Map<String, String> map = (Map) obj;
        if (map == null || (strH = h(map)) == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-604630145");
        Set<String> set = c;
        if (zSupport) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-604630145", new Object[]{this, strH})).booleanValue();
        } else {
            try {
                obj2 = Result.constructor-impl(PageFlashCenter.j.a().h(strH, "Ultron_SKU"));
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(g.a(th2));
            }
            zBooleanValue = ((CacheItem) (Result.isFailure-impl(obj2) ? null : obj2)) == null && set.add(strH);
        }
        if (zBooleanValue) {
            try {
                ISurgeon iSurgeon3 = $surgeonFlag;
                (InstrumentAPI.support(iSurgeon3, "-1929543530") ? (AISkuRepoImpl) iSurgeon3.surgeon$dispatch("-1929543530", new Object[]{this}) : (AISkuRepoImpl) b.getValue()).f(map, new b() { // from class: i70.i
                    public final void onBusinessResult(BusinessResult businessResult) {
                        AISkuPanelFlashCache.a(this.a, strH, businessResult);
                    }
                });
                obj3 = Result.constructor-impl(l.a);
            } catch (Throwable th3) {
                obj3 = Result.constructor-impl(g.a(th3));
            }
            if (Result.exceptionOrNull-impl(obj3) != null) {
                set.remove(strH);
            }
        }
    }

    public final void g(@Nullable Bundle bundle, @Nullable String str) {
        String strE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1884967997")) {
            iSurgeon.surgeon$dispatch("1884967997", new Object[]{this, bundle, str});
            return;
        }
        if (!c() || bundle == null || str == null || str.length() == 0) {
            return;
        }
        c.a aVarA = c.a.a(bundle);
        if (!AISkuWarehouseCacheKey.a.b(aVarA.A(), str) || (strE = e(aVarA)) == null) {
            return;
        }
        try {
            PageFlashCenter.j.a().z("Ultron_SKU", strE, str);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final String h(Map<String, String> map) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1928117982")) {
            return (String) iSurgeon.surgeon$dispatch("-1928117982", new Object[]{this, map});
        }
        String str = map.get("pdp_ext_f");
        try {
            obj = Result.constructor-impl(PageFlashCenter.j.a().f("Ultron_SKU", map));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return AISkuWarehouseCacheKey.a.a((String) obj, str);
    }
}
