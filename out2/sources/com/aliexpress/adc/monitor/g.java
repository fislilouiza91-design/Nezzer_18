package com.aliexpress.adc.monitor;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.ui.p;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.bridge.api.SnapshotApi;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.manifest.model.ManifestModel;
import com.aliexpress.adc.ssr.StreamingSsrConfig;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.m;
import com.aliexpress.adc.utils.x;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.collections.v;
import kotlin.collections.y;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kotlin.text.Regex;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nMonitorManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MonitorManager.kt\ncom/aliexpress/adc/monitor/MonitorManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,634:1\n1#2:635\n32#3,2:636\n1855#4,2:638\n215#5,2:640\n37#6,2:642\n*S KotlinDebug\n*F\n+ 1 MonitorManager.kt\ncom/aliexpress/adc/monitor/MonitorManager\n*L\n341#1:636,2\n393#1:638,2\n414#1:640,2\n586#1:642,2\n*E\n"})
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final a c = new a();
    public static boolean d = true;

    @NotNull
    public final JSONObject a = new JSONObject(new ConcurrentHashMap());

    @NotNull
    public final List<String> b = r.g(new String[]{"activityId", "renderType", "ucWebview", "htmlLoadStage", "netErrorCode", "htmlRequestForeground", "netErrorCode"});

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final String a(@Nullable JSONObject jSONObject) {
            String string;
            String str = "ssr";
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2043395420")) {
                return (String) iSurgeon.surgeon$dispatch("2043395420", new Object[]{this, jSONObject});
            }
            String string2 = jSONObject != null ? jSONObject.getString("renderType") : null;
            if (string2 != null && string2.length() != 0) {
                return string2;
            }
            String str2 = "csr";
            if (jSONObject != null) {
                try {
                    string = jSONObject.getString("manifestUrl");
                } catch (Throwable th) {
                    th = th;
                    Result.constructor-impl(kotlin.g.a(th));
                    return str2;
                }
            } else {
                string = null;
            }
            if (string == null) {
                return "csr";
            }
            Uri uriB = x.b(string);
            er.a aVar = er.a.a;
            boolean zN = aVar.N(uriB);
            boolean zA = kotlin.jvm.internal.i.a(jSONObject.get("hitStreamingSsrSnapshot"), "true");
            if (kotlin.jvm.internal.i.a(jSONObject.get("isPreRender"), "true")) {
                str = "prerender";
            } else if (zN) {
                str = "ssrSnapshot";
            } else if (zA) {
                str = "streamingSsrSnapshot";
            } else if (kotlin.jvm.internal.i.a(aVar.k(string), "ssr")) {
                Object obj = jSONObject.get("fsRenderType");
                String str3 = obj instanceof String ? (String) obj : null;
                if (str3 != null && str3.length() != 0) {
                    kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.String");
                    str = (String) obj;
                } else if (jSONObject.containsKey("firstChunkCacheType") || StreamingSsrConfig.a.c(string)) {
                    str = "streamingSsr";
                }
            } else {
                str = er.a.M(uriB) ? SnapshotApi.NAME : "csr";
            }
            try {
                Result.constructor-impl(l.a);
                return str;
            } catch (Throwable th2) {
                th = th2;
                str2 = str;
                Result.constructor-impl(kotlin.g.a(th));
                return str2;
            }
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1460132831") ? ((Boolean) iSurgeon.surgeon$dispatch("1460132831", new Object[]{this})).booleanValue() : g.d;
        }

        @JvmStatic
        public final void c(@NotNull String str, @Nullable String str2, @Nullable String str3, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-831040873")) {
                iSurgeon.surgeon$dispatch("-831040873", new Object[]{this, str, str2, str3, Boolean.valueOf(z)});
                return;
            }
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(DialogData.ActionBtn.ACTION_URL, str);
                if (str2 != null && str2.length() != 0) {
                    linkedHashMap.put("pageId", str2);
                }
                if (str3 != null && str3.length() != 0) {
                    linkedHashMap.put("traceId", str3);
                }
                linkedHashMap.put("isSSR", z ? "1" : "0");
                ke.i.v("ADC404Page", "container_pha", linkedHashMap);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        @JvmStatic
        public final void d(@NotNull LinkedHashMap linkedHashMap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2135298032")) {
                iSurgeon.surgeon$dispatch("2135298032", new Object[]{this, linkedHashMap});
                return;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(linkedHashMap);
            ke.i.v("AEAdcException", "container_pha", linkedHashMap2);
        }

        @JvmStatic
        public final void e(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1673235872")) {
                iSurgeon.surgeon$dispatch("1673235872", new Object[]{this, str});
                return;
            }
            kotlin.jvm.internal.i.f(str, "message");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("message", str);
            ke.i.v("ADCInitFail", "container_pha", linkedHashMap);
        }

        public final void f(@NotNull String str, @NotNull String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1609590367")) {
                iSurgeon.surgeon$dispatch("-1609590367", new Object[]{this, str, str2});
                return;
            }
            kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("deviceLevel", String.valueOf(m.a.a())), new Pair(DialogData.ActionBtn.ACTION_URL, str)});
            com.aliexpress.adc.utils.d.q("ADCDataPrefetch, status= " + str2 + ", url = " + str);
            if (str2.equals("start")) {
                ke.i.v("ADCDataPrefetchStart", "container_pha", linkedHashMapK);
            } else if (str2.equals("used")) {
                ke.i.v("ADCPrefetchDataUsed", "container_pha", linkedHashMapK);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void a(JSONObject jSONObject) {
        yq.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-112995257")) {
            iSurgeon.surgeon$dispatch("-112995257", new Object[]{jSONObject});
            return;
        }
        mr.a aVarJ = ir.c.a().j();
        try {
            String strA = c.a(jSONObject);
            switch (strA.hashCode()) {
                case -1157052938:
                    dVar = !strA.equals("ssrSnapshot") ? new yq.c(jSONObject, aVarJ) : new yq.f(jSONObject, aVarJ);
                    break;
                case -950587911:
                    if (strA.equals("prerender")) {
                        dVar = new yq.d(jSONObject, aVarJ);
                    }
                    break;
                case -806962608:
                    if (strA.equals("streamingSsr")) {
                        dVar = new yq.g(jSONObject, aVarJ);
                    }
                    break;
                case 98818:
                    if (strA.equals("csr")) {
                        dVar = new yq.a(jSONObject, aVarJ);
                    }
                    break;
                case 114194:
                    if (strA.equals("ssr")) {
                        dVar = new yq.e(jSONObject, aVarJ);
                    }
                    break;
                default:
                    break;
            }
            if (com.aliexpress.adc.utils.l.a.b()) {
                dVar.f(dVar.e());
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void b(g gVar, as.m mVar, JSONObject jSONObject) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "433889873")) {
            iSurgeon.surgeon$dispatch("433889873", new Object[]{gVar, mVar, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(gVar, "this$0");
        kotlin.jvm.internal.i.f(jSONObject, "$whiteInfo");
        try {
            com.aliexpress.adc.utils.d.z("reportData, run task");
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1992458750");
            JSONObject jSONObject2 = gVar.a;
            if (zSupport) {
                iSurgeon2.surgeon$dispatch("-1992458750", new Object[]{gVar, mVar});
            } else if (mVar != null) {
                jSONObject2.putAll(mVar.g());
            }
            gVar.n(jSONObject2, mVar != null ? mVar.d() : null);
            gVar.d(jSONObject2);
            if (jSONObject2.containsKey("loadUIError") || jSONObject2.containsKey("whiteResponseCode")) {
                com.aliexpress.adc.utils.d.q("exception case");
                com.aliexpress.adc.utils.d.z("reportData, exception case");
                if (AdcConfigManager.a.e("enable_user_action_report", true)) {
                    gVar.p(gVar.l(jSONObject2));
                }
            } else {
                AdcConfigManager adcConfigManager = AdcConfigManager.a;
                boolean zE = adcConfigManager.e("disable_report_when_activity_rebuild", true);
                if (kotlin.jvm.internal.i.a(jSONObject2.get("isRebuild"), Boolean.TRUE) && zE) {
                    com.aliexpress.adc.utils.d.A("rebuild page do not report");
                    i.a.g(jSONObject2);
                } else {
                    jSONObject2.put("load_image_cost_time", Long.valueOf(tr.a.a.a()));
                    jSONObject2.put("isColdStart", Boolean.valueOf(d));
                    d = false;
                    jSONObject2.put("key_report_flag", "true");
                    jSONObject2.put("enableInRenderGpu", String.valueOf(y.f.a.J));
                    Map<String, String> mapL = gVar.l(jSONObject2);
                    com.aliexpress.adc.monitor.a.a.a(mapL);
                    if (adcConfigManager.e("enable_user_action_report", true)) {
                        gVar.p(mapL);
                    }
                    if (com.aliexpress.adc.utils.l.a.b()) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1743627030")) {
                            iSurgeon3.surgeon$dispatch("-1743627030", new Object[]{gVar, jSONObject2});
                        } else {
                            String jSONString = jSONObject2.toJSONString();
                            kotlin.jvm.internal.i.e(jSONString, "performanceData.toJSONString()");
                            com.aliexpress.adc.utils.d.q(jSONString);
                            TaskUtil.a.g(new p(jSONObject2, 1), "reportDev");
                        }
                    }
                    try {
                        Object obj3 = jSONObject2.get("manifestUrl");
                        obj2 = Result.constructor-impl(obj3 instanceof String ? (String) obj3 : null);
                    } catch (Throwable th) {
                        obj2 = Result.constructor-impl(kotlin.g.a(th));
                    }
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    String str = (String) obj2;
                    if (er.a.a(str != null ? x.b(str) : null)) {
                        com.aliexpress.adc.utils.d.z("reportData, will write to log, " + str);
                        com.aliexpress.adc.utils.r.a(jSONObject2, jSONObject);
                        com.aliexpress.adc.utils.d.z("reportData, did write to log");
                    }
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            com.aliexpress.service.utils.l.d("adc_PerfManager", th3, new Object[0]);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void c(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-34031055")) {
            iSurgeon.surgeon$dispatch("-34031055", new Object[]{this, str, jSONObject});
            return;
        }
        String string = jSONObject.getString("fsRenderEnd");
        String str2 = ImageSet.ID_ALL_MEDIA;
        if (string == null) {
            string = ImageSet.ID_ALL_MEDIA;
        }
        int iHashCode = str.hashCode();
        String str3 = InitSecurityBridge.BLANK_STRING;
        switch (iHashCode) {
            case -1396399052:
                if (str.equals("streamingSsrSnapshot")) {
                    string = jSONObject.getString("clientChunk1RenderEnd");
                    kotlin.jvm.internal.i.e(string, "performanceData.getString(\"clientChunk1RenderEnd\")");
                }
                break;
            case -1157052938:
                if (str.equals("ssrSnapshot")) {
                    string = jSONObject.getString("clientChunk1RenderEnd");
                    kotlin.jvm.internal.i.e(string, "performanceData.getString(\"clientChunk1RenderEnd\")");
                }
                break;
            case -950587911:
                if (str.equals("prerender")) {
                    string = jSONObject.getString("fsp");
                    kotlin.jvm.internal.i.e(string, "performanceData.getString(\"fsp\")");
                }
                break;
            case -806962608:
                if (str.equals("streamingSsr")) {
                    String string2 = jSONObject.getString("clientChunk2RenderEnd");
                    if (string2 == null) {
                        string2 = InitSecurityBridge.BLANK_STRING;
                    }
                    String string3 = jSONObject.getString(PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END);
                    if (string3 == null) {
                        string3 = InitSecurityBridge.BLANK_STRING;
                    }
                    if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                        try {
                            string = String.valueOf(Math.max(Long.parseLong(string2), Long.parseLong(string3)));
                            Result.constructor-impl(l.a);
                        } catch (Throwable th) {
                            Result.constructor-impl(kotlin.g.a(th));
                        }
                    } else if (!TextUtils.isEmpty(string2)) {
                        string = string2;
                    } else if (!TextUtils.isEmpty(string3)) {
                        string = string3;
                    }
                }
                break;
            case 98818:
                if (str.equals("csr")) {
                    String string4 = jSONObject.getString("fsRenderEnd");
                    if (string4 != null) {
                        str2 = string4;
                    }
                    string = str2;
                }
                break;
            case 114194:
                if (str.equals("ssr")) {
                    string = jSONObject.getString("docResponseEnd");
                    kotlin.jvm.internal.i.e(string, "performanceData.getString(\"docResponseEnd\")");
                }
                break;
        }
        jSONObject.put("adcRenderEnd", string);
        try {
            long longValue = jSONObject.getLongValue("pageNavigationStart");
            String string5 = jSONObject.getString("manifestUrl");
            if (string5 != null) {
                str3 = string5;
            }
            long j = Long.parseLong(i(str3, string, String.valueOf(longValue), jSONObject));
            if (j > 0 && longValue > 0) {
                long j2 = j - longValue;
                if (j2 <= 0) {
                    j2 = 30;
                }
                jSONObject.put("adcTTI", String.valueOf(j2));
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void d(JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "515459437")) {
            iSurgeon.surgeon$dispatch("515459437", new Object[]{this, jSONObject});
            return;
        }
        try {
            String string = jSONObject.getString("manifestUrl");
            if (string == null) {
                return;
            }
            String queryParameter = x.b(string).getQueryParameter("wh_pid");
            if (queryParameter != null) {
                jSONObject.put("bizType", queryParameter);
            }
            jSONObject.put("renderType", c.a(jSONObject));
            Object obj2 = jSONObject.get("renderType");
            kotlin.jvm.internal.i.d(obj2, "null cannot be cast to non-null type kotlin.String");
            c(jSONObject, (String) obj2);
            jSONObject.put("language", j());
            jSONObject.put("shipToCountry", tg0.e.q().g());
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.adc.utils.d.j("adc_PerfManager", th2);
        }
    }

    public final void e(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "799198814")) {
            iSurgeon.surgeon$dispatch("799198814", new Object[]{this, uri});
            return;
        }
        JSONObject jSONObject = this.a;
        jSONObject.put("solutionType", er.a.a.j(uri));
        jSONObject.put("pageId", er.a.m(uri));
        jSONObject.put("activityId", er.a.g(uri));
    }

    public final void f(@NotNull ManifestModel manifestModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582855791")) {
            iSurgeon.surgeon$dispatch("1582855791", new Object[]{this, manifestModel});
            return;
        }
        kotlin.jvm.internal.i.f(manifestModel, "manifestModel");
        ArrayList<String> arrayList = manifestModel.offlineResources;
        g(Integer.valueOf((arrayList == null || arrayList.size() <= 0) ? 0 : 1), "offlineResource");
        ManifestProperty manifestProperty = manifestModel.manifestProperty;
        if (manifestProperty != null) {
            g(Long.valueOf(manifestProperty.a), "manifestStartLoad");
            g(Long.valueOf(manifestProperty.b), "manifestFinishedLoad");
            g(Long.valueOf(manifestProperty.c), "manifestParseStart");
            g(Long.valueOf(manifestProperty.d), "manifestParseEnd");
        }
    }

    public final void g(@NotNull Object obj, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-747714579")) {
            iSurgeon.surgeon$dispatch("-747714579", new Object[]{this, str, obj});
        } else {
            kotlin.jvm.internal.i.f(obj, AHEWrapperView.DATA);
            this.a.put(str, obj);
        }
    }

    public final void h(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2056664965")) {
            iSurgeon.surgeon$dispatch("2056664965", new Object[]{this, str});
        } else {
            this.a.put(str, Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final String i(String str, String str2, String str3, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-597665639")) {
            return (String) iSurgeon.surgeon$dispatch("-597665639", new Object[]{this, str, jSONObject, str2, str3});
        }
        if ((w.u(str, "_launcherTID", false) || w.u(str, "_launchTID", false)) && AdcConfigManager.a.e("enable_launch_fix_client_end", true)) {
            try {
                String string = jSONObject.getString("adcWebviewAttachedTime");
                if (string == null) {
                    string = ImageSet.ID_ALL_MEDIA;
                }
                long jR = r(string);
                long jR2 = r(str3);
                long jR3 = r(str2);
                com.aliexpress.adc.utils.d.z("clientAttachedTimeLong = " + jR + ", originClientStartLong = " + jR2 + ", originClientEndLong = " + jR3);
                if (jR3 <= 0 || jR2 <= 0 || jR <= 0 || jR2 <= jR3) {
                    Result.constructor-impl(l.a);
                    return str2;
                }
                com.aliexpress.adc.utils.d.z("clientStart > clientEnd, adjust clientEnd to clientAttachedTime");
                return string;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return str2;
    }

    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1378774628")) {
            return (String) iSurgeon.surgeon$dispatch("1378774628", new Object[]{this});
        }
        String str = InitSecurityBridge.BLANK_STRING;
        try {
            if (tg0.i.e().getAppLanguage() == null) {
                str = "en_US";
            } else {
                String appLanguage = tg0.i.e().getAppLanguage();
                kotlin.jvm.internal.i.e(appLanguage, "{\n                Langua…appLanguage\n            }");
                str = appLanguage;
            }
            if (w.u(str, "_", false)) {
                str = ((String[]) new Regex("_").split(str, 0).toArray(new String[0]))[0];
            }
            Result.constructor-impl(l.a);
            return str;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return str;
        }
    }

    @NotNull
    public final JSONObject k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-936275236") ? (JSONObject) iSurgeon.surgeon$dispatch("-936275236", new Object[]{this}) : this.a;
    }

    public final Map<String, String> l(JSONObject jSONObject) {
        String str;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1532628431")) {
            return (Map) iSurgeon.surgeon$dispatch("1532628431", new Object[]{this, jSONObject});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Iterator it = jSONObject.entrySet().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                str = InitSecurityBridge.BLANK_STRING;
                if (!zHasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                kotlin.jvm.internal.i.e(str2, "key");
                Object value = entry.getValue();
                if (value != null && (string = value.toString()) != null) {
                    str = string;
                }
                linkedHashMap.put(str2, str);
            }
            String string2 = jSONObject.getString("manifestUrl");
            if (string2 != null) {
                str = string2;
            }
            linkedHashMap.put("manifestUrl", str);
            m mVar = m.a;
            linkedHashMap.put("deviceLevel", String.valueOf(mVar.a()));
            linkedHashMap.put("deviceScore", String.valueOf(mVar.b()));
            String string3 = jSONObject.getString("preRenderAttached");
            if (string3 != null) {
                linkedHashMap.put("fspTimestamp", string3);
            }
            linkedHashMap.put("newADC", "true");
            Result.constructor-impl(l.a);
            return linkedHashMap;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return linkedHashMap;
        }
    }

    public final List<String> m(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1566995119")) {
            return (List) iSurgeon.surgeon$dispatch("-1566995119", new Object[]{this, str});
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray array = JSON.parseArray(str);
            int size = array.size();
            for (int i = 0; i < size; i++) {
                String string = array.getJSONObject(i).getString("uri");
                kotlin.jvm.internal.i.e(string, "uri");
                Iterator<T> it = com.aliexpress.adc.utils.h.a(string).iterator();
                while (it.hasNext()) {
                    arrayList.add(com.aliexpress.adc.utils.g.c((String) it.next()));
                }
            }
            Result.constructor-impl(l.a);
            return arrayList;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return arrayList;
        }
    }

    public final void n(JSONObject jSONObject, CopyOnWriteArrayList copyOnWriteArrayList) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1222199268")) {
            iSurgeon.surgeon$dispatch("-1222199268", new Object[]{this, jSONObject, copyOnWriteArrayList});
            return;
        }
        if (copyOnWriteArrayList == null || (string = jSONObject.getString("fsModuleLoadList")) == null) {
            return;
        }
        try {
            List<String> listM = m(string);
            if (!listM.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (String str : listM) {
                    if (copyOnWriteArrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
                JSONArray array = JSON.parseArray(JSON.toJSONString(arrayList));
                v.w(arrayList);
                jSONObject.put("totalComboCount", String.valueOf(listM.size()));
                jSONObject.put("downloadComboCount", String.valueOf(arrayList.size()));
                jSONObject.put("downloadComboList", array);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void o(@Nullable as.m mVar, @NotNull JSONObject jSONObject) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065827119")) {
            iSurgeon.surgeon$dispatch("-1065827119", new Object[]{this, mVar, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "whiteInfo");
        if (kotlin.jvm.internal.i.a(this.a.get("key_report_flag"), "true")) {
            com.aliexpress.adc.utils.d.q("has report");
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1722803645")) {
            iSurgeon2.surgeon$dispatch("1722803645", new Object[]{this, mVar, jSONObject});
        } else {
            TaskUtil.h(new f(i, jSONObject, this, mVar), PerformanceApi.NAME);
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0120  */
    public final void p(Map<String, String> map) {
        long jCurrentTimeMillis;
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148666833")) {
            iSurgeon.surgeon$dispatch("148666833", new Object[]{this, map});
            return;
        }
        try {
            String str = map.get("responseCode");
            int i = str != null ? Integer.parseInt(str) : -1;
            String str2 = map.get("traceId");
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            if (map.containsKey("manifestUrl")) {
                String str3 = map.get("manifestUrl");
                jSONObject.put(DialogData.ActionBtn.ACTION_URL, str3);
                String strD = map.get("pageId");
                if (strD == null || strD.length() == 0) {
                    strD = com.aliexpress.adc.utils.w.a.d(str3);
                }
                jSONObject.put("pageId", strD);
                if (map.containsKey("solutionType")) {
                    jSONObject.put("bizName", map.get("solutionType"));
                } else {
                    jSONObject.put("bizName", er.a.a.k(str3));
                }
            }
            ArrayList<String> arrayListJ0 = y.j0(AdcConfigManager.a.j("user_action_report_keys", EmptyList.INSTANCE));
            for (String str4 : this.b) {
                if (!arrayListJ0.contains(str4)) {
                    arrayListJ0.add(str4);
                }
            }
            for (String str5 : arrayListJ0) {
                if (map.containsKey(str5)) {
                    jSONObject.put(str5, map.get(str5));
                }
            }
            if (map.containsKey("pageNavigationStart")) {
                Object obj3 = null;
                try {
                    String str6 = map.get("pageNavigationStart");
                    obj2 = Result.constructor-impl(str6 != null ? Long.valueOf(Long.parseLong(str6)) : null);
                } catch (Throwable th) {
                    obj2 = Result.constructor-impl(kotlin.g.a(th));
                }
                if (!Result.isFailure-impl(obj2)) {
                    obj3 = obj2;
                }
                Long l = (Long) obj3;
                if (l != null) {
                    jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
                    jSONObject.put("stayTime", jCurrentTimeMillis);
                } else {
                    jCurrentTimeMillis = 0;
                }
            } else {
                jCurrentTimeMillis = 0;
            }
            if (i == 200) {
                try {
                    String str7 = map.get("adcTTI");
                    obj = Result.constructor-impl(Long.valueOf(str7 != null ? Long.parseLong(str7) : 0L));
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(kotlin.g.a(th2));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = 0L;
                }
                long jLongValue = ((Number) obj).longValue();
                f.a.getClass();
                f.c("ADC", "pageLoad", (String) null, str2, jSONObject, jLongValue);
            } else if (i != -1 || jCurrentTimeMillis >= AdcConfigManager.a.g(1000L, "user_track_stay_time_threshold")) {
                if (i == 302 && er.a.r(map.get("redirect_url"))) {
                    i = SecExceptionCode.SEC_ERROR_DYN_ENC_GET_DATA_FILE_KEY_FAILED;
                }
                jSONObject.put("respCode", i);
                f.a.getClass();
                f.a("ADC", "pageLoad", "USER_ACTION_RENDER_ERROR_CLIENT", InitSecurityBridge.BLANK_STRING, str2, jSONObject);
            } else {
                LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("traceId", str2)});
                Iterator<String> itKeys = jSONObject.keys();
                kotlin.jvm.internal.i.e(itKeys, "extraInfo.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    kotlin.jvm.internal.i.e(next, "key");
                    linkedHashMapK.put(next, jSONObject.getString(next));
                }
                ke.i.t("ADC", "AdcPageLoadFail", linkedHashMapK);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th3) {
            Result.constructor-impl(kotlin.g.a(th3));
        }
    }

    public final void q(@NotNull Uri uri, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1897248837")) {
            iSurgeon.surgeon$dispatch("-1897248837", new Object[]{this, str, uri});
            return;
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        kotlin.jvm.internal.i.f(uri, "uri");
        g(str, "manifestUrl");
        try {
            e(uri);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final long r(String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "878350326")) {
            return ((Long) iSurgeon.surgeon$dispatch("878350326", new Object[]{this, str})).longValue();
        }
        try {
            obj = Result.constructor-impl(Long.valueOf(Long.parseLong(str)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Long l = (Long) obj;
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }
}
