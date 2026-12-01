package com.alibaba.aliexpress.android.search.core.refine;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpress.android.search.core.net.bean.error.NetError;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nFilterWeexPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterWeexPresenter.kt\ncom/alibaba/aliexpress/android/search/core/refine/FilterWeexPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,213:1\n1855#2,2:214\n*S KotlinDebug\n*F\n+ 1 FilterWeexPresenter.kt\ncom/alibaba/aliexpress/android/search/core/refine/FilterWeexPresenter\n*L\n60#1:214,2\n*E\n"})
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final y9.e f7174a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public a f7176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FilterPlugin.b f7177d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Handler f7175b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f7178e = new LinkedHashMap();

    public f(@NotNull y9.e eVar) {
        this.f7174a = eVar;
    }

    public static void a(f fVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-468048860")) {
            iSurgeon.surgeon$dispatch("-468048860", new Object[]{fVar, jSONObject});
            return;
        }
        i.f(fVar, "this$0");
        FilterPlugin.b bVar = fVar.f7177d;
        if (bVar == null) {
            i.o("iView");
            throw null;
        }
        if (bVar.a()) {
            FilterPlugin.b bVar2 = fVar.f7177d;
            if (bVar2 == null) {
                i.o("iView");
                throw null;
            }
            bVar2.e();
            FilterPlugin.b bVar3 = fVar.f7177d;
            if (bVar3 == null) {
                i.o("iView");
                throw null;
            }
            String jSONString = jSONObject.toJSONString();
            i.e(jSONString, "result.toJSONString()");
            bVar3.b(jSONString);
            FilterPlugin.b bVar4 = fVar.f7177d;
            if (bVar4 != null) {
                bVar4.c(jSONObject);
            } else {
                i.o("iView");
                throw null;
            }
        }
    }

    public static void b(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1891608860")) {
            iSurgeon.surgeon$dispatch("1891608860", new Object[]{fVar});
            return;
        }
        i.f(fVar, "this$0");
        FilterPlugin.b bVar = fVar.f7177d;
        if (bVar != null) {
            bVar.e();
        } else {
            i.o("iView");
            throw null;
        }
    }

    public static l c(f fVar, String str, d61.f.e eVar) {
        ba.d dVar;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1063196829")) {
            return (l) iSurgeon.surgeon$dispatch("1063196829", new Object[]{fVar, str, eVar});
        }
        i.f(fVar, "this$0");
        ca.h hVar = new ca.h();
        LinkedHashMap linkedHashMap = fVar.f7178e;
        hVar.f4506b = linkedHashMap;
        y9.e eVar2 = fVar.f7174a;
        Map<String, String> mapL = eVar2.l();
        if (mapL != null) {
            linkedHashMap.putAll(mapL);
        }
        linkedHashMap.put("refine_conf", "1");
        if (str != null) {
            JSONObject object = JSON.parseObject(str);
            Set<String> setKeySet = object.keySet();
            i.e(setKeySet, "newParamsJson.keys");
            for (String str2 : setKeySet) {
                String string = object.getString(str2);
                if (!i.a(str2, "enableFilterOnlyRefine") && !i.a(str2, "isCloseWindow") && string != null) {
                    i.e(str2, "key");
                    linkedHashMap.put(str2, string);
                }
            }
        }
        linkedHashMap.put("loadFilter", "true");
        boolean z10 = eVar2 instanceof la.e;
        if (z10) {
            hVar.f4505a = new ca.h.a("mtop.relationrecommend.aliexpressrecommend.recommend", "1.0", "MainSearchFilterNew");
            String strO = ((la.e) eVar2).O();
            i.e(strO, "currentDatasource.appId");
            linkedHashMap.put("appId", strO);
            linkedHashMap.put("page", SplashScreen.track.spmD);
            String strS = la.e.S(hVar.f4506b);
            i.e(strS, "parseOldParamToTppParamStr(mtopNetRequest.params)");
            linkedHashMap.put("params", strS);
        }
        hVar.f4506b = linkedHashMap;
        ISurgeon iSurgeon2 = $surgeonFlag;
        l lVar = null;
        if (InstrumentAPI.support(iSurgeon2, "-2048557213")) {
            ((Boolean) iSurgeon2.surgeon$dispatch("-2048557213", new Object[]{fVar, eVar2})).getClass();
        } else if (z10) {
            try {
                a aVarE = fVar.e();
                JSONObject jSONObjectB = aVarE != null ? aVarE.b(linkedHashMap) : null;
                if (jSONObjectB != null) {
                    fVar.f(jSONObjectB);
                } else {
                    Result.constructor-impl(l.a);
                }
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1479129080")) {
            dVar = (ba.d) iSurgeon3.surgeon$dispatch("1479129080", new Object[]{fVar, hVar});
        } else {
            ca.h.a aVar = hVar.f4505a;
            va0.a eVar3 = new e(aVar.f4696c, aVar.f4694a, aVar.f4695b, "POST");
            HashMap map = hVar.f4506b;
            if (map != null) {
                for (String str3 : map.keySet()) {
                    HashMap map2 = hVar.f4506b;
                    i.c(map2);
                    eVar3.putRequest(str3, (String) map2.get(str3));
                }
            }
            dVar = new ba.d();
            try {
                if (GdmNetConfig.e().l()) {
                    com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPreExecute(eVar3);
                }
                String str4 = (String) oc.b.a.a().b(eVar3);
                if (str4 != null) {
                    byte[] bytes = str4.getBytes(kotlin.text.d.b);
                    i.e(bytes, "this as java.lang.String).getBytes(charset)");
                    dVar.j(bytes);
                } else {
                    dVar.k(new NetError(0, "request exception"));
                }
                if (GdmNetConfig.e().l()) {
                    hc.c cVar = new hc.c();
                    cVar.g(str4);
                    cVar.h(eVar3.getResponseHeader());
                    com.alibaba.aliexpress.gundam.ocean.netscene.i.b().onPostExecute((com.alibaba.aliexpress.gundam.ocean.netscene.e) eVar3, (Object) cVar);
                }
            } catch (GdmBaseException e10) {
                dVar.k(new NetError(6, "request exception", e10));
            } catch (Exception e11) {
                dVar.k(new NetError(0, "request exception", e11));
            }
        }
        try {
            if (dVar.h() || dVar.b() == null) {
                jSONObject = null;
            } else {
                Object obj = JSON.parse(dVar.b(), new Feature[0]);
                i.d(obj, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                jSONObject = (JSONObject) obj;
                try {
                    fVar.f(jSONObject);
                } catch (Exception unused) {
                    fVar.f7175b.post(new androidx.profileinstaller.i(fVar, 2));
                }
            }
        } catch (Exception unused2) {
            jSONObject = null;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1375781684")) {
            iSurgeon4.surgeon$dispatch("-1375781684", new Object[]{fVar, eVar2, jSONObject});
        } else if (z10) {
            try {
                a aVarE2 = fVar.e();
                if (aVarE2 != null) {
                    aVarE2.a(jSONObject, linkedHashMap);
                    lVar = l.a;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th3) {
                Result.constructor-impl(kotlin.g.a(th3));
            }
        }
        return l.a;
    }

    public final void d(@NotNull FilterPlugin.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "745658129")) {
            iSurgeon.surgeon$dispatch("745658129", new Object[]{this, bVar});
        } else {
            this.f7177d = bVar;
        }
    }

    @Nullable
    public final a e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "29710149")) {
            return (a) iSurgeon.surgeon$dispatch("29710149", new Object[]{this});
        }
        if (this.f7176c == null) {
            this.f7176c = new a();
        }
        return this.f7176c;
    }

    public final void f(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-367976954")) {
            iSurgeon.surgeon$dispatch("-367976954", new Object[]{this, jSONObject});
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("body");
        if (jSONObject2 != null) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("pageInfo");
            JSONObject jSONObject4 = jSONObject2.getJSONObject("mods");
            JSONObject jSONObject5 = jSONObject4 != null ? jSONObject4.getJSONObject("searchRefineFilters") : null;
            JSONObject jSONObject6 = new JSONObject();
            if (jSONObject3 == null || jSONObject5 == null) {
                return;
            }
            jSONObject3.remove("spTraceData");
            jSONObject3.remove("summaryQueryUrl");
            jSONObject3.remove("spQueryUrl");
            jSONObject6.put("pageInfo", jSONObject3);
            jSONObject6.put("searchRefineFilters", jSONObject5);
            this.f7175b.post(new b30.b(this, jSONObject6, 2));
        }
    }

    public final void g(@Nullable final String str) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-660411940")) {
            iSurgeon.surgeon$dispatch("-660411940", new Object[]{this, str});
            return;
        }
        FilterPlugin.b bVar = this.f7177d;
        if (bVar == null) {
            i.o("iView");
            throw null;
        }
        bVar.d(true);
        d61.e.b().f(new d61.f.a() { // from class: com.alibaba.aliexpress.android.search.core.refine.d
            public final Object run(d61.f.b bVar2) {
                switch (i10) {
                    case 0:
                        return f.c((f) this, (String) str, (d61.f.e) bVar2);
                    default:
                        return up0.c.e((up0.c) this, (CountDownLatch) str, (d61.f.e) bVar2);
                }
            }
        }, d61.d.a.e);
    }
}
