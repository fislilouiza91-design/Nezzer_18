package o40;

import android.taobao.windvane.extra.uc.v;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import com.aliexpress.android.home.base.monitor.RenderFlowRecord;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.module.update.service.IUpdateService;
import dh0.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static long c;
    public static long d;
    public static long e;
    public static long f;
    public static long g;
    public static long h;
    public static long j;
    public static boolean k;
    public static long l;
    public static long m;
    public static long n;
    public static boolean o;
    public static long p;
    public static boolean q;

    @Nullable
    public static Boolean r;
    public static boolean s;

    @NotNull
    public static final q a = new q();

    @NotNull
    public static final RenderFlowRecord b = new RenderFlowRecord();

    @NotNull
    public static final LinkedHashMap<String, Long> i = new LinkedHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, Long> t = new ConcurrentHashMap<>();

    @NotNull
    public static final ArrayList<String> u = kotlin.collections.r.c(new String[]{"HFOnCreate", "HFOnCreateView", "HFOnResume", "HFOnViewCreated", "HFOnActivityCreated", "ADC_NewInstance_Index_0"});

    public final void a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-996819532")) {
            iSurgeon.surgeon$dispatch("-996819532", new Object[]{this, str});
        } else {
            if (k || !s || q) {
                return;
            }
            System.currentTimeMillis();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864366979")) {
            iSurgeon.surgeon$dispatch("864366979", new Object[]{this});
            return;
        }
        if (k || !s) {
            return;
        }
        if (!q) {
            System.currentTimeMillis();
        }
        h hVar = h.a;
        String strC0 = j.a.c0();
        if (hVar.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": NetSourceApiStart"));
            if (hVar.d()) {
                hVar.a().add("NetSourceApiStart");
            }
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1548701576")) {
            iSurgeon.surgeon$dispatch("1548701576", new Object[]{this});
        } else {
            o = true;
        }
    }

    public final void d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "117582867")) {
            iSurgeon.surgeon$dispatch("117582867", new Object[]{this, str});
        } else {
            o = false;
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1887770401")) {
            iSurgeon.surgeon$dispatch("1887770401", new Object[]{this});
            return;
        }
        if (k || !s) {
            return;
        }
        h hVar = h.a;
        String strC0 = j.a.c0();
        if (hVar.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": RenderCacheStart"));
            if (hVar.d()) {
                hVar.a().add("RenderCacheStart");
            }
        }
        System.currentTimeMillis();
    }

    public final void f(@Nullable String str, @Nullable String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1803228316")) {
            iSurgeon.surgeon$dispatch("-1803228316", new Object[]{this, str, Boolean.valueOf(z), str2});
            return;
        }
        if (k || !s) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1792279639");
        RenderFlowRecord renderFlowRecord = b;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1792279639", new Object[]{this});
        } else if (renderFlowRecord.f().e() == 0) {
            renderFlowRecord.f().i(f);
            renderFlowRecord.f().h(h);
            renderFlowRecord.f().f(d);
            renderFlowRecord.f().g(e);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - d;
        j jVar = j.a;
        if (jCurrentTimeMillis >= jVar.C()) {
            k = true;
            h hVar = h.a;
            String strC0 = jVar.c0();
            if (hVar.c()) {
                System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": warmup track end, trace floor skip"));
                if (hVar.d()) {
                    hVar.a().add("warmup track end, trace floor skip");
                    return;
                }
                return;
            }
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2019439322")) {
            iSurgeon3.surgeon$dispatch("2019439322", new Object[]{this, str2, str, Boolean.valueOf(z)});
        } else {
            h hVar2 = h.a;
            String strC1 = jVar.c0();
            if (hVar2.c()) {
                System.out.println((Object) androidx.room.j.e(v.b(strC1, ": "), "warmup traceFloor ", str));
                if (hVar2.d()) {
                    hVar2.a().add(kotlin.jvm.internal.i.l(str, "warmup traceFloor "));
                }
            }
            boolean zK0 = x40.e.a.k0();
            LinkedHashMap<String, Long> linkedHashMap = i;
            if (zK0 && "AHE-SnapShot".equals(str2)) {
                if (!linkedHashMap.containsKey(str)) {
                    linkedHashMap.put(str, Long.valueOf(System.currentTimeMillis() - h));
                    System.currentTimeMillis();
                    j = System.currentTimeMillis() - f;
                    System.currentTimeMillis();
                    g = System.currentTimeMillis() - e;
                    c = System.currentTimeMillis();
                    String strC2 = jVar.c0();
                    if (hVar2.c()) {
                        StringBuilder sbB = v.b(strC2, ": ");
                        StringBuilder sbB2 = d20.c.b("warmup lifecycle--bind floor snapshot: ", str, ", isCache = ", ", renderType = ", z);
                        sbB2.append((Object) str2);
                        sbB.append(sbB2.toString());
                        System.out.println((Object) sbB.toString());
                        if (hVar2.d()) {
                            ArrayList<String> arrayListA = hVar2.a();
                            StringBuilder sbB3 = d20.c.b("warmup lifecycle--bind floor snapshot: ", str, ", isCache = ", ", renderType = ", z);
                            sbB3.append((Object) str2);
                            arrayListA.add(sbB3.toString());
                        }
                    }
                }
            } else if (!z) {
                jVar.k1();
                if (!linkedHashMap.containsKey(str)) {
                    linkedHashMap.put(str, Long.valueOf(System.currentTimeMillis() - h));
                    String strC3 = jVar.c0();
                    if (hVar2.c()) {
                        StringBuilder sbB4 = v.b(strC3, ": ");
                        sbB4.append("warmup lifecycle--bind floor isRunOtherRecord : " + ((Object) str) + ", isCache = " + z);
                        System.out.println((Object) sbB4.toString());
                        if (hVar2.d()) {
                            hVar2.a().add("warmup lifecycle--bind floor isRunOtherRecord : " + ((Object) str) + ", isCache = " + z);
                        }
                    }
                }
            } else if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, Long.valueOf(System.currentTimeMillis() - h));
                System.currentTimeMillis();
                j = System.currentTimeMillis() - f;
                g = System.currentTimeMillis() - e;
                String strC4 = jVar.c0();
                if (hVar2.c()) {
                    StringBuilder sbB5 = v.b(strC4, ": ");
                    StringBuilder sbB6 = d20.c.b("warmup lifecycle--bind floor cache: ", str, ", isCache = ", ", renderType = ", z);
                    sbB6.append((Object) str2);
                    sbB5.append(sbB6.toString());
                    System.out.println((Object) sbB5.toString());
                    if (hVar2.d()) {
                        ArrayList<String> arrayListA2 = hVar2.a();
                        StringBuilder sbB7 = d20.c.b("warmup lifecycle--bind floor cache: ", str, ", isCache = ", ", renderType = ", z);
                        sbB7.append((Object) str2);
                        arrayListA2.add(sbB7.toString());
                    }
                }
            }
        }
        renderFlowRecord.k(str, str2, z);
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1509424030")) {
            iSurgeon.surgeon$dispatch("-1509424030", new Object[]{this});
            return;
        }
        if (k) {
            return;
        }
        s = true;
        h hVar = h.a;
        String strC0 = j.a.c0();
        if (hVar.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": method: warmup on activity create"));
            if (hVar.d()) {
                hVar.a().add("method: warmup on activity create");
            }
        }
        f = System.currentTimeMillis();
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "24162945")) {
            iSurgeon.surgeon$dispatch("24162945", new Object[]{this});
            return;
        }
        if (k || !s) {
            return;
        }
        h hVar = h.a;
        String strC0 = j.a.c0();
        if (hVar.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": method: warmup on fragment create"));
            if (hVar.d()) {
                hVar.a().add("method: warmup on fragment create");
            }
        }
        d = System.currentTimeMillis();
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1901687216")) {
            iSurgeon.surgeon$dispatch("1901687216", new Object[]{this});
        } else {
            if (k || !s) {
                return;
            }
            e = System.currentTimeMillis();
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1124158773")) {
            iSurgeon.surgeon$dispatch("1124158773", new Object[]{this});
        } else {
            if (k || !s) {
                return;
            }
            h = System.currentTimeMillis();
        }
    }

    public final void k(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206604081")) {
            iSurgeon.surgeon$dispatch("-206604081", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "methodName");
        j jVar = j.a;
        if (!jVar.y() || k) {
            return;
        }
        ConcurrentHashMap<String, Long> concurrentHashMap = t;
        Long lValueOf = concurrentHashMap.get(str);
        if (lValueOf == null) {
            lValueOf = Long.valueOf(System.currentTimeMillis());
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - lValueOf.longValue();
        concurrentHashMap.put(str, Long.valueOf(jCurrentTimeMillis));
        h hVar = h.a;
        String strC0 = jVar.c0();
        if (hVar.c()) {
            StringBuilder sbB = v.b(strC0, ": ");
            sbB.append("method: " + str + "， cost " + jCurrentTimeMillis);
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                hVar.a().add("method: " + str + "， cost " + jCurrentTimeMillis);
            }
        }
    }

    public final void l(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1770488040")) {
            iSurgeon.surgeon$dispatch("1770488040", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "methodName");
        if (!j.a.y() || k) {
            return;
        }
        t.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-112286291")) {
            iSurgeon.surgeon$dispatch("-112286291", new Object[]{this, InitSecurityBridge.BLANK_STRING});
        } else {
            if (k || !s) {
                return;
            }
            r = Boolean.TRUE;
            System.currentTimeMillis();
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-210359084")) {
            iSurgeon.surgeon$dispatch("-210359084", new Object[]{this});
            return;
        }
        if (!k && s && n == 0) {
            n = System.currentTimeMillis();
            h hVar = h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                StringBuilder sbB = v.b(strC0, ": ");
                sbB.append(kotlin.jvm.internal.i.l(Long.valueOf(n - m), "method: warmup trackLayout end cost "));
                System.out.println((Object) sbB.toString());
                if (hVar.d()) {
                    hVar.a().add(kotlin.jvm.internal.i.l(Long.valueOf(n - m), "method: warmup trackLayout end cost "));
                }
            }
        }
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647376531")) {
            iSurgeon.surgeon$dispatch("-647376531", new Object[]{this});
            return;
        }
        if (!k && s && m == 0) {
            h hVar = h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": method: warmup trackLayout start"));
                if (hVar.d()) {
                    hVar.a().add("method: warmup trackLayout start");
                }
            }
            m = System.currentTimeMillis();
        }
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-335244952")) {
            iSurgeon.surgeon$dispatch("-335244952", new Object[]{this});
            return;
        }
        if (!k && s && l == 0) {
            l = System.currentTimeMillis();
            h hVar = h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                StringBuilder sbB = v.b(strC0, ": ");
                sbB.append(kotlin.jvm.internal.i.l(Long.valueOf(l - p), "method: warmup trackMeasure end first time， cost "));
                System.out.println((Object) sbB.toString());
                if (hVar.d()) {
                    hVar.a().add(kotlin.jvm.internal.i.l(Long.valueOf(l - p), "method: warmup trackMeasure end first time， cost "));
                }
            }
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-403611391")) {
            iSurgeon.surgeon$dispatch("-403611391", new Object[]{this});
            return;
        }
        if (!k && s && p == 0) {
            h hVar = h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": method: warmup trackMeasure start first time"));
                if (hVar.d()) {
                    hVar.a().add("method: warmup trackMeasure start first time");
                }
            }
            p = System.currentTimeMillis();
        }
    }

    public final void r() {
        long jLongValue;
        Object obj;
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "447542841")) {
            iSurgeon.surgeon$dispatch("447542841", new Object[]{this});
            return;
        }
        if (q) {
            return;
        }
        if (!s || j == 0) {
            h hVar = h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                StringBuilder sbB = v.b(strC0, ": ");
                sbB.append("warmup upload fail:  isActivityCrated = " + s + ", TTI = " + j + CartChoiceBarView.spaceAfterAmount);
                System.out.println((Object) sbB.toString());
                if (hVar.d()) {
                    hVar.a().add("warmup upload fail:  isActivityCrated = " + s + ", TTI = " + j + CartChoiceBarView.spaceAfterAmount);
                    return;
                }
                return;
            }
            return;
        }
        q = true;
        k = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-74759860")) {
            map = (Map) iSurgeon2.surgeon$dispatch("-74759860", new Object[]{this});
        } else {
            x40.e eVar = x40.e.a;
            boolean zG0 = eVar.g0();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("shipto", tg0.e.q().g());
            linkedHashMap.put(ManifestProperty.FetchType.NETWORK, u.a(com.aidc.immortal.a.a));
            linkedHashMap.put("deviceLevel", DeviceEvaluateManager.a.e());
            IUpdateService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class);
            linkedHashMap.put("newDeviceLevel", serviceInstance == null ? null : Integer.valueOf(serviceInstance.getDeviceLevel()).toString());
            j jVar = j.a;
            linkedHashMap.put("isHitPreRequest", String.valueOf(jVar.h0()));
            linkedHashMap.put("isFirstOpenAfterInstall", String.valueOf(zG0));
            linkedHashMap.put("bizType", "homepage");
            linkedHashMap.put("gopPageId", eVar.B());
            linkedHashMap.put("floorList", InitSecurityBridge.BLANK_STRING);
            linkedHashMap.put("openAppType", android.taobao.windvane.connect.b.g.toString());
            linkedHashMap.put("Application-FloorRenderEnd", String.valueOf(j));
            linkedHashMap.put("isHitPerfBeyondAB", String.valueOf(eVar.d0()));
            linkedHashMap.put("isEnablePainterStrategy", String.valueOf(eVar.a0()));
            linkedHashMap.put("isEnableDXAsyncRender", String.valueOf(eVar.V()));
            linkedHashMap.put("isEnableAsyncInflate", String.valueOf(eVar.k()));
            linkedHashMap.put("isAsyncInflateMainXmlHit", String.valueOf(eVar.M()));
            linkedHashMap.put("isAsyncInflateBottomBarHit", String.valueOf(eVar.L()));
            linkedHashMap.put("isAsyncInflateTabLayoutHit", String.valueOf(eVar.N()));
            linkedHashMap.put("traceId", jVar.N());
            linkedHashMap.put("flashType", eVar.c0() ? "1" : "0");
            linkedHashMap.put("launchType", eVar.O() ? "1" : "2");
            linkedHashMap.put("renderType", eVar.G());
            linkedHashMap.put("isFromSnapshot", eVar.k0() ? "true" : "false");
            linkedHashMap.put("applicationCost", String.valueOf(android.taobao.windvane.connect.b.d()));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("flashType", eVar.c0() ? "1" : "0");
            jSONObject.put("isSnapShotDataEmpty", String.valueOf(jVar.q0()));
            jSONObject.put("hitDXEngineLazyInit", String.valueOf(jVar.E()));
            jSONObject.put("hitAHEEngineAsyncInit", String.valueOf(jVar.D()));
            jSONObject.put("snapShotDataValid", String.valueOf(jVar.Y()));
            jSONObject.put("isPreloadBySelfAgainSuccess", String.valueOf(jVar.k0()));
            jSONObject.put("isCacheRenderFlowSuccess", String.valueOf(o));
            Boolean bool = r;
            jSONObject.put("isNetRenderFlowSuccess", bool == null ? null : bool.toString());
            jSONObject.put("isFromCache", String.valueOf(jVar.g0()));
            jSONObject.put("isPreloadDBCacheSuccess", String.valueOf(jVar.l0()));
            jSONObject.put("loadCacheType", jVar.M());
            jSONObject.put("launchType", eVar.O() ? "1" : "2");
            jSONObject.put("applicationCost", String.valueOf(android.taobao.windvane.connect.b.d()));
            jSONObject.put("isFromSnapshot", eVar.k0() ? "true" : "false");
            jSONObject.put("isHitPerfBeyondAB", String.valueOf(eVar.d0()));
            jSONObject.put("isEnableDXAsyncRender", String.valueOf(eVar.V()));
            jSONObject.put("isNetCallbackBeforeCache", String.valueOf(jVar.j0()));
            jSONObject.put("homeTotalCost", String.valueOf(j));
            jSONObject.put("mainActivityToVPCreate", String.valueOf(h - f));
            jSONObject.put("VPCreateToHomeFragResume", String.valueOf(e - h));
            jSONObject.put("homeFragResumeToInteractive", String.valueOf(g));
            jSONObject.put("homeFragCreateToInteractive", String.valueOf(g));
            jSONObject.put("VPMeasureCost", String.valueOf(l - p));
            jSONObject.put("VPLayoutCost", String.valueOf(n - m));
            jSONObject.put("VPMeasureBeforeGapCost", String.valueOf(p));
            jSONObject.put("VPLayoutBeforeGapCost", String.valueOf(m - l));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "844486671")) {
                jLongValue = ((Long) iSurgeon3.surgeon$dispatch("844486671", new Object[]{a})).longValue();
            } else {
                try {
                    Iterator<String> it = u.iterator();
                    long j2 = 0;
                    while (it.hasNext()) {
                        Long l2 = t.get(it.next());
                        Long l3 = l2 instanceof Long ? l2 : null;
                        long jLongValue2 = l3 == null ? 0L : l3.longValue();
                        if (1 <= jLongValue2 && jLongValue2 <= 99) {
                            j2 += jLongValue2;
                        }
                    }
                    jLongValue = (l - p) - j2;
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                    jLongValue = 0;
                }
            }
            jSONObject.put("adcTotalCost", String.valueOf(jLongValue));
            jSONObject.put("appStartTime", String.valueOf(com.aliexpress.module.launcher.monitor.util.b.b.get()));
            jSONObject.put("lastRenderSystemTime", String.valueOf(c));
            jSONObject.putAll(b.b());
            try {
                ConcurrentHashMap<String, Long> concurrentHashMap = t;
                if (!concurrentHashMap.isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry<String, Long> entry : concurrentHashMap.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                    jSONObject.put("home_method_info", jSONObject2.toString());
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                h hVar2 = h.a;
                String strC1 = j.a.c0();
                if (hVar2.c()) {
                    StringBuilder sbB2 = v.b(strC1, ": ");
                    sbB2.append(kotlin.jvm.internal.i.l(th3.getMessage(), "HomeFlowMonitor:: track error launch: "));
                    System.out.println((Object) sbB2.toString());
                    if (hVar2.d()) {
                        hVar2.a().add(kotlin.jvm.internal.i.l(th3.getMessage(), "HomeFlowMonitor:: track error launch: "));
                    }
                }
                kotlin.l lVar = kotlin.l.a;
            }
            kotlin.l lVar2 = kotlin.l.a;
            linkedHashMap.put("bizData", jSONObject.toJSONString());
            linkedHashMap.put("TTI", String.valueOf(j));
            map = linkedHashMap;
        }
        ke.i.u("PageRenderStatistics_WarmUp", map);
        h hVar3 = h.a;
        String strC2 = j.a.c0();
        if (hVar3.c()) {
            StringBuilder sbB3 = v.b(strC2, ": ");
            sbB3.append(kotlin.jvm.internal.i.l(map, "warmup upload: "));
            System.out.println((Object) sbB3.toString());
            if (hVar3.d()) {
                hVar3.a().add(kotlin.jvm.internal.i.l(map, "warmup upload: "));
            }
        }
    }
}
