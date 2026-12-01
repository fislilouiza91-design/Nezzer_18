package com.aliexpress.android.aehome.page.repo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();

    public static final String g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2006235348")) {
            return (String) iSurgeon.surgeon$dispatch("2006235348", new Object[]{str});
        }
        if (str.length() <= 1024) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String strSubstring = str.substring(0, 1024);
        kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring);
        sb.append("..(");
        sb.append(str.length());
        sb.append(')');
        return sb.toString();
    }

    public static void h(h hVar, long j, long j2, Map map, boolean z, Long l, String str, String str2, String str3, int i) {
        if ((i & 32) != 0) {
            l = null;
        }
        if ((i & 64) != 0) {
            str = null;
        }
        String str4 = (i & 256) != 0 ? null : str2;
        if ((i & 512) != 0) {
            str3 = null;
        }
        hVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-274193732");
        String str5 = str;
        Long l2 = l;
        if (zSupport) {
            iSurgeon.surgeon$dispatch("-274193732", new Object[]{hVar, Long.valueOf(j), Long.valueOf(j2), "mtop.ae.gop.recommended", map, Boolean.valueOf(z), l2, str5, null, str4, str3, null, null});
            return;
        }
        try {
            Map<String, String> mapB = hVar.b(j, j2, "mtop.ae.gop.recommended", map, z, l2, str5);
            if (!z) {
                hVar.a(str4, str3, mapB);
            }
            hVar.d("harnessHomeRecommendRequest", mapB);
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[RtTracker] trackRecommendRequest threw: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                System.out.println((Object) sb.toString());
            }
        }
    }

    public static void i(h hVar, long j, long j2, Map map, boolean z, Long l, Long l2, Long l3, String str, String str2, String str3, String str4) {
        hVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1909382212")) {
            iSurgeon.surgeon$dispatch("-1909382212", new Object[]{hVar, Long.valueOf(j), Long.valueOf(j2), "mtop.ae.gop.render.stream", map, Boolean.valueOf(z), l, l2, l3, str, null, str2, str3, null, null, str4});
            return;
        }
        try {
            hVar.d("harnessHomeStreamRequest", hVar.c(j, j2, map, z, l, l2, l3, str, str2, str3, str4));
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[RtTracker] trackStreamRequest threw: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                System.out.println((Object) sb.toString());
            }
        }
    }

    public final void a(String str, String str2, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671669530")) {
            iSurgeon.surgeon$dispatch("-1671669530", new Object[]{this, map, null, str, str2, null, null});
            return;
        }
        if (str != null && str.length() != 0) {
            map.put("errorDomain", str);
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        map.put("errorMessage", str2);
    }

    public final Map<String, String> b(long j, long j2, String str, Map<String, String> map, boolean z, Long l, String str2) {
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1566775266")) {
            return (Map) iSurgeon.surgeon$dispatch("-1566775266", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), str, map, Boolean.valueOf(z), l, str2});
        }
        HashMap map2 = new HashMap();
        long j3 = j2 - j;
        if (j3 < 0) {
            j3 = 0;
        }
        map2.put("pageName", "Page_Home");
        map2.put("startTs", String.valueOf(j));
        map2.put("endTs", String.valueOf(j2));
        map2.put("rt", String.valueOf(j3));
        if (l != null) {
            map2.put("serverRt", l.toString());
            if (j3 >= l.longValue()) {
                map2.put("netRt", String.valueOf(j3 - l.longValue()));
            }
        }
        if (str.length() != 0) {
            map2.put("apiName", str);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1056447077")) {
            str3 = (String) iSurgeon2.surgeon$dispatch("-1056447077", new Object[]{this, map});
        } else {
            str3 = InitSecurityBridge.BLANK_STRING;
            if (map != null && !map.isEmpty()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (key != null && key.length() != 0 && value != null) {
                            jSONObject.put(key, g(value));
                        }
                    }
                    String jSONString = jSONObject.toJSONString();
                    kotlin.jvm.internal.i.e(jSONString, "{\n            val json =….toJSONString()\n        }");
                    str3 = jSONString;
                } catch (Throwable th) {
                    if (vw.e.a.f()) {
                        StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                        sb.append("[RtTracker] serializeParams threw: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                        System.out.println((Object) sb.toString());
                    }
                }
            }
        }
        map2.put("params", str3);
        map2.put("isSuccess", z ? "1" : "0");
        if (str2 != null && str2.length() != 0) {
            map2.put("eagleeyeTraceId", str2);
        }
        return map2;
    }

    @NotNull
    public final Map c(long j, long j2, @Nullable Map map, boolean z, @Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334742298")) {
            return (Map) iSurgeon.surgeon$dispatch("-334742298", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), "mtop.ae.gop.render.stream", map, Boolean.valueOf(z), l, l2, l3, str, null, str2, str3, null, null, str4});
        }
        Map<String, String> mapB = b(j, j2, "mtop.ae.gop.render.stream", map, z, l3, str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1267837992")) {
            iSurgeon2.surgeon$dispatch("-1267837992", new Object[]{this, mapB, Long.valueOf(j), l, l2});
        } else {
            if (l != null) {
                mapB.put("chunk1Ts", l.toString());
                long jLongValue = l.longValue() - j;
                if (jLongValue < 0) {
                    jLongValue = 0;
                }
                mapB.put("chunk1RT", String.valueOf(jLongValue));
            }
            if (l2 != null) {
                mapB.put("chunk2Ts", l2.toString());
                long jLongValue2 = l2.longValue() - j;
                mapB.put("chunk2RT", String.valueOf(jLongValue2 >= 0 ? jLongValue2 : 0L));
            }
        }
        if (!z) {
            a(str2, str3, mapB);
        }
        mapB.put("merged", str4);
        return mapB;
    }

    public final void d(String str, Map<String, String> map) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390578930")) {
            iSurgeon.surgeon$dispatch("-1390578930", new Object[]{this, str, map});
            return;
        }
        try {
            ke.i.u(str, map);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 == null || !vw.e.a.f()) {
            return;
        }
        StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
        StringBuilder sbA = androidx.appcompat.view.a.a("[RtTracker] commit threw event=", str, ": ");
        sbA.append(th2.getClass().getSimpleName());
        sbA.append(": ");
        sbA.append(th2.getMessage());
        sb.append(sbA.toString());
        System.out.println((Object) sb.toString());
    }

    @NotNull
    public final Pair<Long, String> e(@Nullable BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-631233393")) {
            return (Pair) iSurgeon.surgeon$dispatch("-631233393", new Object[]{this, businessResult});
        }
        ec.l lVar = null;
        if (businessResult == null) {
            return new Pair<>((Object) null, (Object) null);
        }
        try {
            Object obj = businessResult.get("StatisticData");
            if (obj instanceof ec.l) {
                lVar = (ec.l) obj;
            }
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[RtTracker] extractStatistic(BR) threw: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                System.out.println((Object) sb.toString());
            }
        }
        return f(lVar);
    }

    @NotNull
    public final Pair<Long, String> f(@Nullable ec.l lVar) {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1875036995")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1875036995", new Object[]{this, lVar});
        }
        if (lVar == null) {
            return new Pair<>((Object) null, (Object) null);
        }
        try {
            String str = lVar.o;
            if (str == null || (lI = kotlin.text.s.i(str)) == null || lI.longValue() < 0) {
                lI = null;
            }
            String str2 = lVar.n;
            if (str2 == null || str2.length() <= 0) {
                str2 = null;
            }
            return new Pair<>(lI, str2);
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[RtTracker] extractStatistic threw: " + th.getClass().getSimpleName() + ": " + th.getMessage());
                System.out.println((Object) sb.toString());
            }
            return new Pair<>((Object) null, (Object) null);
        }
    }
}
