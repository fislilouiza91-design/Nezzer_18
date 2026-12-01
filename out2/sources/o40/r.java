package o40;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.bridge.api.SnapshotApi;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static boolean b;
    public static long c;
    public static boolean d;
    public static boolean e;

    @NotNull
    public static final r a = new r();

    @NotNull
    public static final ConcurrentHashMap<String, ConcurrentHashMap<Integer, List<a>>> f = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, LinkedHashMap<String, String>> g = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, List<String>> h = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, HashSet<String>> i = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, String> j = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, Integer> k = new ConcurrentHashMap<>();

    @NotNull
    public static final Object l = i0.i(new Pair[]{new Pair("bindView", 4), new Pair("dxAsyncRender", 4), new Pair("aheSpRender", 4), new Pair("aheAsyncRender", 4), new Pair("renderFlow", 4), new Pair("refreshView", 4), new Pair("dataFlow", 5), new Pair("301", 5), new Pair("preRequestFlow", 5), new Pair("preRenderFlow", 5), new Pair("500", 6), new Pair("501", 6), new Pair("502", 6), new Pair("200", 7), new Pair("1000", 1), new Pair("300", 1)});

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;

        @Nullable
        public final String b;

        public a(@Nullable String str, @Nullable String str2) {
            this.a = str;
            this.b = str2;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1402019906") ? (String) iSurgeon.surgeon$dispatch("1402019906", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1732657163") ? (String) iSurgeon.surgeon$dispatch("-1732657163", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-65669154")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-65669154", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "10053525")) {
                return ((Integer) iSurgeon.surgeon$dispatch("10053525", new Object[]{this})).intValue();
            }
            String str = this.a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.b;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-924067569")) {
                return (String) iSurgeon.surgeon$dispatch("-924067569", new Object[]{this});
            }
            return "ErrorInfo(methodName=" + ((Object) this.a) + ", errorMsg=" + ((Object) this.b) + ')';
        }
    }

    public static kotlin.l a(JSONObject jSONObject, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1442980508")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-1442980508", new Object[]{jSONObject, eVar});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = jSONObject.toString();
        kotlin.jvm.internal.i.e(string, "detectResult.toString()");
        linkedHashMap.put("detectResult", string);
        linkedHashMap.putAll(a.h());
        ke.i.u("Home_WhiteScreen_Track", linkedHashMap);
        e = true;
        return kotlin.l.a;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.Map] */
    public static void w(String str, String str2, String str3) {
        List<a> listPutIfAbsent;
        ConcurrentHashMap<Integer, List<a>> concurrentHashMapPutIfAbsent;
        r rVar = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "6914416")) {
            iSurgeon.surgeon$dispatch("6914416", new Object[]{rVar, str, str2, str3, "common"});
            return;
        }
        if (rVar.l() || str == null || str.length() == 0) {
            return;
        }
        Integer num = (Integer) l.get(str);
        int iIntValue = num != null ? num.intValue() : 1;
        a aVar = new a(str2, str3);
        ConcurrentHashMap<String, ConcurrentHashMap<Integer, List<a>>> concurrentHashMap = f;
        ConcurrentHashMap<Integer, List<a>> concurrentHashMap2 = concurrentHashMap.get("common");
        if (concurrentHashMap2 == null && (concurrentHashMapPutIfAbsent = concurrentHashMap.putIfAbsent("common", (concurrentHashMap2 = new ConcurrentHashMap<>()))) != null) {
            concurrentHashMap2 = concurrentHashMapPutIfAbsent;
        }
        ConcurrentHashMap<Integer, List<a>> concurrentHashMap3 = concurrentHashMap2;
        Integer numValueOf = Integer.valueOf(iIntValue);
        List<a> arrayList = concurrentHashMap3.get(numValueOf);
        if (arrayList == null && (listPutIfAbsent = concurrentHashMap3.putIfAbsent(numValueOf, (arrayList = new ArrayList<>()))) != null) {
            arrayList = listPutIfAbsent;
        }
        arrayList.add(aVar);
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder("WhiteScreenMonitor: ");
            sb.append("traceErrorByCode: type=common, errorCode=" + ((Object) str) + ", mappedErrorCode=" + iIntValue + ", arg=" + ((Object) str2) + ", msg=" + ((Object) str3));
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                hVar.a().add("traceErrorByCode: type=common, errorCode=" + ((Object) str) + ", mappedErrorCode=" + iIntValue + ", arg=" + ((Object) str2) + ", msg=" + ((Object) str3));
            }
        }
    }

    public final JSONObject b() {
        boolean zBooleanValue;
        LinkedHashMap<String, String> linkedHashMap;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1478165901")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1478165901", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        Map<String, Object> mapC = c(SnapshotApi.NAME);
        Map<String, Object> mapC2 = c("cacheRender");
        Map<String, Object> mapC3 = c(ManifestProperty.FetchType.NETWORK);
        Object obj = mapC.get("success");
        Boolean bool = Boolean.TRUE;
        boolean zA = kotlin.jvm.internal.i.a(obj, bool);
        boolean zA2 = kotlin.jvm.internal.i.a(mapC2.get("success"), bool);
        boolean zA3 = kotlin.jvm.internal.i.a(mapC3.get("success"), bool);
        boolean zA4 = kotlin.jvm.internal.i.a(mapC.get("hitStage"), bool);
        boolean zA5 = kotlin.jvm.internal.i.a(mapC2.get("hitStage"), bool);
        boolean zA6 = kotlin.jvm.internal.i.a(mapC3.get("hitStage"), bool);
        kotlin.jvm.internal.i.a(mapC.get("hasError"), bool);
        boolean zA7 = kotlin.jvm.internal.i.a(mapC2.get("hasError"), bool);
        boolean zA8 = kotlin.jvm.internal.i.a(mapC3.get("hasError"), bool);
        kotlin.jvm.internal.i.a(mapC.get("hasEnd"), bool);
        boolean zA9 = kotlin.jvm.internal.i.a(mapC2.get("hasEnd"), bool);
        boolean zA10 = kotlin.jvm.internal.i.a(mapC3.get("hasEnd"), bool);
        if (x40.e.a.g0()) {
            if (!zA10) {
                jSONObject.put("code", 11);
                jSONObject.put("msg", "firstInstall_noRequest");
                return jSONObject;
            }
            if (zA3) {
                jSONObject.put("code", 31);
                jSONObject.put("msg", "firstInstall_unknown");
                return jSONObject;
            }
            jSONObject.put("code", 12);
            jSONObject.put("msg", "firstInstall_requestError");
            return jSONObject;
        }
        if ((zA10 && !zA3) || (zA8 && zA6)) {
            jSONObject.put("code", Integer.valueOf(j(19, ManifestProperty.FetchType.NETWORK)));
            jSONObject.put("msg", "netWork_stageFail&is2ndSuccess" + zA2 + "&is1stSuccess" + zA);
            return jSONObject;
        }
        if (j.a.m0() && !zA10) {
            jSONObject.put("code", 20);
            jSONObject.put("msg", "netWork_stageFail&is2ndSuccess" + zA2 + "&is1stSuccess" + zA);
            return jSONObject;
        }
        if (zA2 && (linkedHashMap = g.get(ManifestProperty.FetchType.NETWORK)) != null && (str = linkedHashMap.get("handleHomeRequestEnd")) != null && str.length() > 0 && !zA10) {
            jSONObject.put("code", 21);
            jSONObject.put("msg", "netWork_stageFail&is2ndSuccess" + zA2 + "&is1stSuccess" + zA);
            return jSONObject;
        }
        if (((zA9 && !zA2) || (zA7 && zA5)) && !zA10) {
            jSONObject.put("code", Integer.valueOf(j(18, "cacheRender")));
            jSONObject.put("msg", kotlin.jvm.internal.i.l(Boolean.valueOf(zA), "cacheRender_stageFail&is1stSuccess"));
            return jSONObject;
        }
        if (!zA4 && !zA5 && !zA6) {
            jSONObject.put("code", 13);
            jSONObject.put("msg", "stageNotHit");
            return jSONObject;
        }
        if (!zA && !zA9 && !zA7) {
            jSONObject.put("code", Integer.valueOf(j(17, SnapshotApi.NAME)));
            jSONObject.put("msg", "snapShot_stageFail");
            return jSONObject;
        }
        if (k(6)) {
            jSONObject.put("code", 14);
            jSONObject.put("msg", "pageError");
            return jSONObject;
        }
        if (k(4)) {
            jSONObject.put("code", 36);
            jSONObject.put("msg", "hasRenderError");
            return jSONObject;
        }
        if (k(5)) {
            jSONObject.put("code", 37);
            jSONObject.put("msg", "hasDataError");
            return jSONObject;
        }
        if (k(2)) {
            jSONObject.put("code", 34);
            jSONObject.put("msg", "hasEmptyResult");
            return jSONObject;
        }
        if (k(3)) {
            jSONObject.put("code", 35);
            jSONObject.put("msg", "hasFewResult");
            return jSONObject;
        }
        if (k(7)) {
            jSONObject.put("code", 39);
            jSONObject.put("msg", "hasBizError");
            return jSONObject;
        }
        if (k(1)) {
            jSONObject.put("code", 33);
            jSONObject.put("msg", "hasCommonError");
            return jSONObject;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "-170733851")) {
            Collection<ConcurrentHashMap<Integer, List<a>>> collectionValues = f.values();
            kotlin.jvm.internal.i.e(collectionValues, "errorMap.values");
            Collection<ConcurrentHashMap<Integer, List<a>>> collection = collectionValues;
            if (collection.isEmpty()) {
                zBooleanValue = false;
                break;
            }
            Iterator<T> it = collection.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    zBooleanValue = false;
                    break;
                }
                Collection collectionValues2 = ((ConcurrentHashMap) it.next()).values();
                kotlin.jvm.internal.i.e(collectionValues2, "codeMap.values");
                Collection<List> collection2 = collectionValues2;
                if (!collection2.isEmpty()) {
                    for (List list : collection2) {
                        kotlin.jvm.internal.i.e(list, "it");
                        if (!list.isEmpty()) {
                            zBooleanValue = true;
                            break loop0;
                        }
                    }
                }
            }
        } else {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-170733851", new Object[]{this})).booleanValue();
        }
        if (zBooleanValue) {
            jSONObject.put("code", 32);
            jSONObject.put("msg", "hasOtherError");
            return jSONObject;
        }
        jSONObject.put("code", 31);
        jSONObject.put("msg", "unknown");
        return jSONObject;
    }

    public final Map<String, Object> c(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1321524316")) {
            return (Map) iSurgeon.surgeon$dispatch("1321524316", new Object[]{this, str});
        }
        EmptyList emptyList = (List) h.get(str);
        if (emptyList == null) {
            emptyList = EmptyList.INSTANCE;
        }
        List<String> list = (Iterable) emptyList;
        boolean z4 = list instanceof Collection;
        if (!z4 || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (t.l((String) it.next(), "start", false)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (!z4 || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                }
                if (t.l((String) it2.next(), "end", false)) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        Map mapE = (ConcurrentHashMap) f.get(str);
        if (mapE == null) {
            mapE = i0.e();
        }
        Collection collectionValues = mapE.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it3 = collectionValues.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z3 = false;
                    break;
                }
                if (!((List) it3.next()).isEmpty()) {
                    z3 = true;
                    break;
                }
            }
        } else {
            z3 = false;
            break;
        }
        return i0.i(new Pair[]{new Pair("hitStage", Boolean.valueOf(z)), new Pair("hasEnd", Boolean.valueOf(z2)), new Pair("hasError", Boolean.valueOf(z3)), new Pair("success", Boolean.valueOf(z && z2 && !z3))});
    }

    public final void d(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1489641562")) {
            iSurgeon.surgeon$dispatch("1489641562", new Object[]{this, jSONObject});
        } else {
            if (l()) {
                return;
            }
            d61.e.b().b(new gu.a(1, jSONObject));
        }
    }

    @NotNull
    public final Map<String, String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "889916481")) {
            return (Map) iSurgeon.surgeon$dispatch("889916481", new Object[]{this});
        }
        j jVar = j.a;
        Pair pair = new Pair("apiStartTime", String.valueOf(jVar.R().get("apiStartTime")));
        Pair pair2 = new Pair("apiEndTime", String.valueOf(jVar.R().get("apiEndTime")));
        String strX = jVar.X();
        String str = InitSecurityBridge.BLANK_STRING;
        if (strX == null) {
            strX = InitSecurityBridge.BLANK_STRING;
        }
        Pair pair3 = new Pair("serverRT", strX);
        Pair pair4 = new Pair("isNetRenderFlowSuccess", String.valueOf(jVar.R().get("isNetRenderFlowSuccess")));
        Pair pair5 = new Pair("apiResultCode", String.valueOf(jVar.R().get("apiResultCode")));
        Pair pair6 = new Pair("apiResultMsg", String.valueOf(jVar.R().get("apiResultMsg")));
        String strN = jVar.N();
        if (strN != null) {
            str = strN;
        }
        return i0.i(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, new Pair("eagleEyeTraceId", str)});
    }

    public final Map<String, String> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2122736637")) {
            return (Map) iSurgeon.surgeon$dispatch("2122736637", new Object[]{this});
        }
        x40.e eVar = x40.e.a;
        Pair pair = new Pair("isFirstInstall", String.valueOf(eVar.g0()));
        Pair pair2 = new Pair("launchType", eVar.O() ? "1" : "2");
        Pair pair3 = new Pair("flashType", eVar.c0() ? "1" : "0");
        Pair pair4 = new Pair("isSnapShotFlow", String.valueOf(eVar.k0()));
        j jVar = j.a;
        return i0.i(new Pair[]{pair, pair2, pair3, pair4, new Pair("isHitPreRequest", String.valueOf(jVar.h0())), new Pair("isRenderByPreRequest", String.valueOf(jVar.m0())), new Pair("isCacheRenderFlow", String.valueOf(jVar.g0())), new Pair("isHitPerfBeyondAB", String.valueOf(eVar.d0())), new Pair("isScreenScroll", String.valueOf(e.a.j())), new Pair("openAppType", android.taobao.windvane.connect.b.g.toString()), new Pair("hitCdnBackupData", String.valueOf(b)), new Pair("cdnBackupPreloadTime", String.valueOf(c)), new Pair("isSaveCacheExecuted", String.valueOf(d)), new Pair("isEnableCDNCacheOpt", String.valueOf(eVar.R())), new Pair("isTopBarReload", String.valueOf(jVar.s0())), new Pair("gopPageId", eVar.B())});
    }

    @NotNull
    public final Map<String, Object> g(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1707899418")) {
            return (Map) iSurgeon.surgeon$dispatch("1707899418", new Object[]{this, Boolean.valueOf(z)});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObjectB = a.b();
            if (z) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, ConcurrentHashMap<Integer, List<a>>> entry : f.entrySet()) {
                    String key = entry.getKey();
                    for (Map.Entry<Integer, List<a>> entry2 : entry.getValue().entrySet()) {
                        int iIntValue = entry2.getKey().intValue();
                        List<a> value = entry2.getValue();
                        if (!value.isEmpty()) {
                            for (a aVar : value) {
                                String str = key + '_' + iIntValue + '_' + ((Object) aVar.b());
                                String strA = aVar.a();
                                if (strA == null) {
                                    strA = "null";
                                }
                                linkedHashMap2.put(str, strA);
                            }
                        }
                    }
                }
                linkedHashMap.put("errorMsg", linkedHashMap2);
            } else {
                String string = jSONObjectB.getString("msg");
                kotlin.jvm.internal.i.e(string, "errorCode.getString(\"msg\")");
                linkedHashMap.put("errorMsg", string);
            }
            linkedHashMap.put(INoCaptchaComponent.errorCode, Integer.valueOf(jSONObjectB.getIntValue("code")));
            Result.constructor-impl(kotlin.l.a);
            return linkedHashMap;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return linkedHashMap;
        }
    }

    @NotNull
    public final Map<String, String> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1385571036")) {
            return (Map) iSurgeon.surgeon$dispatch("-1385571036", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            r rVar = a;
            String jSONString = JSON.toJSONString(rVar.f());
            kotlin.jvm.internal.i.e(jSONString, "toJSONString(getBaseInfoMap())");
            linkedHashMap.put("baseInfo", jSONString);
            String jSONString2 = JSON.toJSONString(j);
            kotlin.jvm.internal.i.e(jSONString2, "toJSONString(containerTimeMap)");
            linkedHashMap.put("containerInfo", jSONString2);
            j jVar = j.a;
            String jSONString3 = JSON.toJSONString(jVar.k());
            kotlin.jvm.internal.i.e(jSONString3, "toJSONString(HomeFlowMonitor.getApmInfoMap())");
            linkedHashMap.put("apmInfo", jSONString3);
            String jSONString4 = JSON.toJSONString(rVar.g(true));
            kotlin.jvm.internal.i.e(jSONString4, "toJSONString(getErrorInfo(true))");
            linkedHashMap.put("errorInfo", jSONString4);
            ISurgeon iSurgeon2 = $surgeonFlag;
            String jSONString5 = JSON.toJSONString(InstrumentAPI.support(iSurgeon2, "-54757634") ? (Map) iSurgeon2.surgeon$dispatch("-54757634", new Object[]{rVar}) : g);
            kotlin.jvm.internal.i.e(jSONString5, "toJSONString(getHitTimeMap())");
            linkedHashMap.put("hitTimeMap", jSONString5);
            ISurgeon iSurgeon3 = $surgeonFlag;
            String jSONString6 = JSON.toJSONString(InstrumentAPI.support(iSurgeon3, "-1160698455") ? (Map) iSurgeon3.surgeon$dispatch("-1160698455", new Object[]{rVar}) : k);
            kotlin.jvm.internal.i.e(jSONString6, "toJSONString(getDataSizeMap())");
            linkedHashMap.put("dataSizeMap", jSONString6);
            String jSONString7 = JSON.toJSONString(rVar.i());
            kotlin.jvm.internal.i.e(jSONString7, "toJSONString(getStageInfoMap())");
            linkedHashMap.put("stageInfo", jSONString7);
            String jSONString8 = JSON.toJSONString(i);
            kotlin.jvm.internal.i.e(jSONString8, "toJSONString(hitExposureMap)");
            linkedHashMap.put("exposureMap", jSONString8);
            String jSONString9 = JSON.toJSONString(jVar.Z());
            kotlin.jvm.internal.i.e(jSONString9, "toJSONString(HomeFlowMon…tSnapShotRenderInfoMap())");
            linkedHashMap.put("snapshotRenderInfo", jSONString9);
            String jSONString10 = JSON.toJSONString(jVar.S());
            kotlin.jvm.internal.i.e(jSONString10, "toJSONString(HomeFlowMon…or.getPreRenderInfoMap())");
            linkedHashMap.put("preRenderInfo", jSONString10);
            String jSONString11 = JSON.toJSONString(jVar.s());
            kotlin.jvm.internal.i.e(jSONString11, "toJSONString(HomeFlowMon….getCacheRenderInfoMap())");
            linkedHashMap.put("cacheRenderInfo", jSONString11);
            String jSONString12 = JSON.toJSONString(jVar.R());
            kotlin.jvm.internal.i.e(jSONString12, "toJSONString(HomeFlowMon…or.getNetRenderInfoMap())");
            linkedHashMap.put("netRenderInfo", jSONString12);
            Result.constructor-impl(kotlin.l.a);
            return linkedHashMap;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return linkedHashMap;
        }
    }

    public final Map<String, Map<String, Object>> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-918505270") ? (Map) iSurgeon.surgeon$dispatch("-918505270", new Object[]{this}) : i0.i(new Pair[]{new Pair(SnapshotApi.NAME, c(SnapshotApi.NAME)), new Pair("preRender", c("preRender")), new Pair("oldChain", c("oldChain")), new Pair("cacheRender", c("cacheRender")), new Pair(ManifestProperty.FetchType.NETWORK, c(ManifestProperty.FetchType.NETWORK))});
    }

    public final int j(int i2, String str) {
        Collection<List<a>> collectionValues;
        List<a> list;
        List<a> list2;
        List<a> list3;
        List<a> list4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12417574")) {
            return ((Integer) iSurgeon.surgeon$dispatch("12417574", new Object[]{this, str, Integer.valueOf(i2)})).intValue();
        }
        ConcurrentHashMap<Integer, List<a>> concurrentHashMap = f.get(str);
        if (concurrentHashMap != null && (list4 = concurrentHashMap.get(5)) != null && (!list4.isEmpty())) {
            return 3;
        }
        if (concurrentHashMap != null && (list3 = concurrentHashMap.get(2)) != null && (!list3.isEmpty())) {
            return 1;
        }
        if (concurrentHashMap != null && (list2 = concurrentHashMap.get(4)) != null && (!list2.isEmpty())) {
            return 15;
        }
        if (concurrentHashMap != null && (list = concurrentHashMap.get(3)) != null && (!list.isEmpty())) {
            return 2;
        }
        if (concurrentHashMap == null || (collectionValues = concurrentHashMap.values()) == null) {
            return i2;
        }
        Collection<List<a>> collection = collectionValues;
        if (collection.isEmpty()) {
            return i2;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            List list5 = (List) it.next();
            kotlin.jvm.internal.i.e(list5, "it");
            if (!list5.isEmpty()) {
                return 16;
            }
        }
        return i2;
    }

    public final boolean k(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1827318227")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1827318227", new Object[]{this, Integer.valueOf(i2)})).booleanValue();
        }
        Collection<ConcurrentHashMap<Integer, List<a>>> collectionValues = f.values();
        kotlin.jvm.internal.i.e(collectionValues, "errorMap.values");
        Collection<ConcurrentHashMap<Integer, List<a>>> collection = collectionValues;
        if (!collection.isEmpty()) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                List list = (List) ((ConcurrentHashMap) it.next()).get(Integer.valueOf(i2));
                if (list != null && (!list.isEmpty())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1579884163")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1579884163", new Object[]{this})).booleanValue();
        }
        return e || x40.e.a.b();
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2069190144")) {
            iSurgeon.surgeon$dispatch("-2069190144", new Object[]{this});
            return;
        }
        e = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1615899278")) {
            iSurgeon2.surgeon$dispatch("1615899278", new Object[]{this});
            return;
        }
        f.clear();
        g.clear();
        h.clear();
        k.clear();
        i.clear();
        j.clear();
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "475253836")) {
            iSurgeon.surgeon$dispatch("475253836", new Object[]{this});
        } else {
            e = false;
        }
    }

    public final void o() {
        ConcurrentHashMap<Integer, List<a>> concurrentHashMapPutIfAbsent;
        List<a> listPutIfAbsent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-408264649")) {
            iSurgeon.surgeon$dispatch("-408264649", new Object[]{this, 4, SnapshotApi.NAME});
            return;
        }
        try {
            ConcurrentHashMap<String, ConcurrentHashMap<Integer, List<a>>> concurrentHashMap = f;
            ConcurrentHashMap<Integer, List<a>> concurrentHashMap2 = concurrentHashMap.get(SnapshotApi.NAME);
            if (concurrentHashMap2 == null && (concurrentHashMapPutIfAbsent = concurrentHashMap.putIfAbsent(SnapshotApi.NAME, (concurrentHashMap2 = new ConcurrentHashMap<>()))) != null) {
                concurrentHashMap2 = concurrentHashMapPutIfAbsent;
            }
            ConcurrentHashMap<Integer, List<a>> concurrentHashMap3 = concurrentHashMap2;
            List<a> arrayList = concurrentHashMap3.get(4);
            if (arrayList == null && (listPutIfAbsent = concurrentHashMap3.putIfAbsent(4, (arrayList = new ArrayList<>()))) != null) {
                arrayList = listPutIfAbsent;
            }
            arrayList.clear();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void p(long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "206182226")) {
            iSurgeon.surgeon$dispatch("206182226", new Object[]{this, Long.valueOf(j2)});
        } else {
            c = j2;
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191131905")) {
            iSurgeon.surgeon$dispatch("191131905", new Object[]{this, Boolean.TRUE});
        } else {
            b = true;
        }
    }

    public final void r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1636250615")) {
            iSurgeon.surgeon$dispatch("1636250615", new Object[]{this, Boolean.TRUE});
        } else {
            d = true;
        }
    }

    public final void s(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430265222")) {
            iSurgeon.surgeon$dispatch("-430265222", new Object[]{this, "onCreate", str});
            return;
        }
        ConcurrentHashMap<String, String> concurrentHashMap = j;
        String str2 = concurrentHashMap.get("onCreate");
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        StringBuilder sbA = m0.b.a(str2);
        if (str == null) {
            str = "null";
        }
        sbA.append(str);
        sbA.append('_');
        sbA.append(System.currentTimeMillis());
        sbA.append('&');
        concurrentHashMap.put("onCreate", sbA.toString());
    }

    public final void t(int i2, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-464648680")) {
            iSurgeon.surgeon$dispatch("-464648680", new Object[]{this, str, Integer.valueOf(i2), str2});
            return;
        }
        if (l()) {
            return;
        }
        k.put(str2, Integer.valueOf(i2));
        if (i2 < 4) {
            u(3, str, "dataLess", str2);
        }
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder("WhiteScreenMonitor: ");
            StringBuilder sbC = ag0.i.c("traceDataSize: type=", str2, ", methodName=", str, ", size=");
            sbC.append(i2);
            sb.append(sbC.toString());
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                StringBuilder sbC2 = ag0.i.c("traceDataSize: type=", str2, ", methodName=", str, ", size=");
                sbC2.append(i2);
                arrayListA.add(sbC2.toString());
            }
        }
    }

    public final void u(int i2, @NotNull String str, @Nullable String str2, @NotNull String str3) {
        List<a> listPutIfAbsent;
        ConcurrentHashMap<Integer, List<a>> concurrentHashMapPutIfAbsent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "982878997")) {
            iSurgeon.surgeon$dispatch("982878997", new Object[]{this, Integer.valueOf(i2), str, str2, str3});
            return;
        }
        kotlin.jvm.internal.i.f(str, "methodName");
        if (l()) {
            return;
        }
        a aVar = new a(str, str2);
        ConcurrentHashMap<String, ConcurrentHashMap<Integer, List<a>>> concurrentHashMap = f;
        ConcurrentHashMap<Integer, List<a>> concurrentHashMap2 = concurrentHashMap.get(str3);
        if (concurrentHashMap2 == null && (concurrentHashMapPutIfAbsent = concurrentHashMap.putIfAbsent(str3, (concurrentHashMap2 = new ConcurrentHashMap<>()))) != null) {
            concurrentHashMap2 = concurrentHashMapPutIfAbsent;
        }
        ConcurrentHashMap<Integer, List<a>> concurrentHashMap3 = concurrentHashMap2;
        Integer numValueOf = Integer.valueOf(i2);
        List<a> arrayList = concurrentHashMap3.get(numValueOf);
        if (arrayList == null && (listPutIfAbsent = concurrentHashMap3.putIfAbsent(numValueOf, (arrayList = new ArrayList<>()))) != null) {
            arrayList = listPutIfAbsent;
        }
        arrayList.add(aVar);
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder("WhiteScreenMonitor: ");
            StringBuilder sbD = com.aliexpress.framework.pojo.b.d(i2, "traceError: type=", str3, ", errorCode=", ", method=");
            sbD.append(str);
            sbD.append(", msg=");
            sbD.append((Object) str2);
            sb.append(sbD.toString());
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                StringBuilder sbD2 = com.aliexpress.framework.pojo.b.d(i2, "traceError: type=", str3, ", errorCode=", ", method=");
                sbD2.append(str);
                sbD2.append(", msg=");
                sbD2.append((Object) str2);
                arrayListA.add(sbD2.toString());
            }
        }
    }

    public final void x(@NotNull String str, @NotNull String str2) {
        HashSet<String> hashSetPutIfAbsent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595109725")) {
            iSurgeon.surgeon$dispatch("-1595109725", new Object[]{this, str, str2});
            return;
        }
        if (l()) {
            return;
        }
        try {
            ConcurrentHashMap<String, HashSet<String>> concurrentHashMap = i;
            HashSet<String> hashSet = concurrentHashMap.get(str2);
            if (hashSet == null && (hashSetPutIfAbsent = concurrentHashMap.putIfAbsent(str2, (hashSet = new HashSet<>()))) != null) {
                hashSet = hashSetPutIfAbsent;
            }
            Result.constructor-impl(Boolean.valueOf(hashSet.add(str)));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void y(@NotNull String str, @NotNull String str2) {
        List<String> listPutIfAbsent;
        LinkedHashMap<String, String> linkedHashMapPutIfAbsent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1748463976")) {
            iSurgeon.surgeon$dispatch("1748463976", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "nodeName");
        if (l()) {
            return;
        }
        ConcurrentHashMap<String, LinkedHashMap<String, String>> concurrentHashMap = g;
        LinkedHashMap<String, String> linkedHashMap = concurrentHashMap.get(str2);
        if (linkedHashMap == null && (linkedHashMapPutIfAbsent = concurrentHashMap.putIfAbsent(str2, (linkedHashMap = new LinkedHashMap<>()))) != null) {
            linkedHashMap = linkedHashMapPutIfAbsent;
        }
        LinkedHashMap<String, String> linkedHashMap2 = linkedHashMap;
        ConcurrentHashMap<String, List<String>> concurrentHashMap2 = h;
        List<String> arrayList = concurrentHashMap2.get(str2);
        if (arrayList == null && (listPutIfAbsent = concurrentHashMap2.putIfAbsent(str2, (arrayList = new ArrayList<>()))) != null) {
            arrayList = listPutIfAbsent;
        }
        List<String> list = arrayList;
        linkedHashMap2.put(str, String.valueOf(System.currentTimeMillis()));
        list.add(str);
        h hVar = h.a;
        if (hVar.c()) {
            StringBuilder sb = new StringBuilder("WhiteScreenMonitor: ");
            StringBuilder sbC = ag0.i.c("traceHitTime: type=", str2, ", node=", str, ", time=");
            sbC.append((Object) linkedHashMap2.get(str));
            sbC.append(", stackSize=");
            sbC.append(list.size());
            sb.append(sbC.toString());
            System.out.println((Object) sb.toString());
            if (hVar.d()) {
                ArrayList<String> arrayListA = hVar.a();
                StringBuilder sbC2 = ag0.i.c("traceHitTime: type=", str2, ", node=", str, ", time=");
                sbC2.append((Object) linkedHashMap2.get(str));
                sbC2.append(", stackSize=");
                sbC2.append(list.size());
                arrayListA.add(sbC2.toString());
            }
        }
    }
}
