package x30;

import aj1.j;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import c40.l;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PopxListResult;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.utils.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile boolean b;

    @Nullable
    public static PopxListResult.PopxEventBean c;
    public static long d;

    @NotNull
    public static final Pattern f;

    @Nullable
    public static Handler g;

    @Nullable
    public static d h;

    @NotNull
    public static List<Integer> i;
    public static boolean j;
    public static boolean k;
    public static int l;

    @NotNull
    public static String m;

    @NotNull
    public static final e a = new e();

    @NotNull
    public static String e = InitSecurityBridge.BLANK_STRING;

    static {
        Pattern patternCompile = Pattern.compile("[0-9]*");
        i.e(patternCompile, "compile(\"[0-9]*\")");
        f = patternCompile;
        i = EmptyList.INSTANCE;
        m = InitSecurityBridge.BLANK_STRING;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException */
    public static Object a(String str, String str2, long j2, long j3, String str3, d61.f.e eVar) throws GdmBaseException {
        e eVar2 = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948348357")) {
            return iSurgeon.surgeon$dispatch("1948348357", new Object[]{str, str2, Long.valueOf(j2), Long.valueOf(j3), str3, eVar});
        }
        i.f(str2, "$counter");
        i.f(str3, "$sessionId");
        try {
            eVar2.k("reportStart", str, str2);
            z30.b bVar = new z30.b();
            HashMap map = new HashMap();
            map.put("duration", str2);
            map.put("startTimestamp", String.valueOf(j2));
            map.put("timestamp", String.valueOf(j3));
            map.put(INoCaptchaComponent.sessionId, str3);
            HashMap map2 = new HashMap();
            map2.put("eventTag", str);
            map2.put("eventInfo", map);
            ArrayList arrayList = new ArrayList();
            arrayList.add(map2);
            bVar.putRequest("eventList", JSON.toJSONString(arrayList));
            String strRequest = bVar.request();
            if (x.c(strRequest)) {
                eVar2.k("reportFail", str, str2);
            } else {
                try {
                    if (Boolean.TRUE.equals(JSON.parseObject(strRequest).getBoolean("result"))) {
                        eVar2.k("reportSuccess", str, str2);
                    } else {
                        eVar2.k("reportFail", str, str2);
                    }
                } catch (Exception e2) {
                    eVar2.k("reportFail", str, str2);
                    l.a("HouyiEventsHandler_requestDuration", e2);
                }
            }
            i.l(strRequest, "requestDuration result: ");
            return null;
        } catch (Exception e3) {
            eVar2.k("reportFail", str, str2);
            l.a("HouyiEventsHandler_requestDuration", e3);
            return null;
        }
    }

    public static Object b(String str, Map map, String str2, String str3, String str4, d61.f.e eVar) {
        e eVar2 = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440635844")) {
            return iSurgeon.surgeon$dispatch("-440635844", new Object[]{str, map, str2, str3, str4, eVar});
        }
        i.f(str, "$eventTag");
        try {
            eVar2.k("reportStart", str, null);
            z30.b bVar = new z30.b();
            HashMap map2 = new HashMap();
            map2.put("eventTag", str);
            HashMap map3 = new HashMap();
            if (map != null) {
                map3.putAll(map);
            }
            map2.put("eventInfo", map3);
            ArrayList arrayList = new ArrayList();
            arrayList.add(map2);
            bVar.h(JSON.toJSONString(arrayList));
            eVar2.d(bVar, str2, str3);
            if (str4 == null) {
                str4 = InitSecurityBridge.BLANK_STRING;
            }
            bVar.j(str4);
            if (x.c(bVar.request())) {
                eVar2.k("reportFail", str, null);
                return null;
            }
            eVar2.k("reportSuccess", str, null);
            return null;
        } catch (Exception e2) {
            eVar2.k("reportFail", str, null);
            l.a("HouyiEventsHandler_mtopReportEvent", e2);
            return null;
        }
    }

    public static final void c(e eVar, final String str, final long j2, final long j3, final String str2, final String str3) {
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291460979")) {
            iSurgeon.surgeon$dispatch("-1291460979", new Object[]{eVar, str, Long.valueOf(j2), Long.valueOf(j3), str2, str3});
        } else {
            d61.e.b().b(new d61.f.a() { // from class: x30.c
                public final Object run(d61.f.b bVar) {
                    return e.a(str3, str, j2, j3, str2, (d61.f.e) bVar);
                }
            });
        }
    }

    @JvmStatic
    public static final void h(@Nullable String str, @Nullable HashMap map, @Nullable k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647900105")) {
            iSurgeon.surgeon$dispatch("1647900105", new Object[]{str, map, kVar});
        } else {
            i(str, map, kVar, null);
        }
    }

    @JvmStatic
    public static final void i(@Nullable final String str, @Nullable final Map<String, ? extends Object> map, @Nullable k kVar, @Nullable final String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1364303699")) {
            iSurgeon.surgeon$dispatch("1364303699", new Object[]{str, map, kVar, str2});
            return;
        }
        if (x.c(str)) {
            return;
        }
        try {
            e eVar = a;
            Pair<String, String> pairJ = eVar.j(kVar);
            final String str3 = (String) pairJ.component1();
            final String str4 = (String) pairJ.component2();
            if (x.c(str3)) {
                eVar.k("reportSkipNoDistributionId", str, null);
                return;
            }
            i.c(str);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1571071643")) {
                iSurgeon2.surgeon$dispatch("-1571071643", new Object[]{eVar, str, map, str3, str4, str2});
            } else {
                d61.e.b().b(new d61.f.a() { // from class: x30.b
                    public final Object run(d61.f.b bVar) {
                        return e.b(str, map, str3, str4, str2, (d61.f.e) bVar);
                    }
                });
            }
        } catch (Exception e2) {
            l.a("HouyiEventsHandler_reportEvent", e2);
        }
    }

    @JvmStatic
    public static final void l(@Nullable String str, @Nullable String str2, @Nullable Map map, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076319597")) {
            iSurgeon.surgeon$dispatch("1076319597", new Object[]{str, Boolean.valueOf(z), str2, map});
            return;
        }
        try {
            HashMap map2 = new HashMap();
            map2.put("method", str);
            if (!z && !x.c(str2)) {
                map2.put("reason", str2);
            }
            if (map != null && !map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    String str3 = (String) entry.getKey();
                    String str4 = (String) entry.getValue();
                    if (!x.c(str3) && !map2.containsKey(str3)) {
                        map2.put(str3, str4);
                    }
                }
            }
            map2.put("popTrackTag", "true");
            j.e(z ? "AEPLEventHandlerSuccess" : "AEPLEventHandlerFail", map2);
        } catch (Exception e2) {
            l.a("HouyiEventsHandler_trackHandlerResult", e2);
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void m(@Nullable String str, @Nullable String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-919407848")) {
            iSurgeon.surgeon$dispatch("-919407848", new Object[]{str, Boolean.valueOf(z), str2});
        } else {
            l(str, str2, null, z);
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void n(@Nullable String str, @Nullable String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1640334817")) {
            iSurgeon.surgeon$dispatch("-1640334817", new Object[]{str, Boolean.valueOf(z), str2});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("method", str);
            if (!z && !x.c(str2)) {
                map.put("reason", str2);
            }
            map.put("popTrackTag", "true");
            j.e(z ? "AEPLJSModuleSuccess" : "AEPLJSModuleFail", map);
        } catch (Exception e2) {
            l.a("HouyiEventsHandler_trackJSModuleResult", e2);
        }
    }

    public final void d(z30.b bVar, String str, String str2) {
        LoginInfo loginInfoC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269555138")) {
            iSurgeon.surgeon$dispatch("-269555138", new Object[]{this, bVar, str, str2});
            return;
        }
        try {
            bVar.i();
            bVar.d();
            bVar.c(wa0.b.c());
            bVar.f(ne.a.c(com.aidc.immortal.a.a));
            bVar.m(tg0.e.q().g());
            bVar.e(bb0.b.j().getAppCurrencyCode());
            bVar.l(tg0.i.e().getAppLanguage());
            if (!x.c(str)) {
                bVar.g(str);
            }
            if (!x.c(str2)) {
                bVar.k(str2);
            }
            if (!j61.a.b().k() || (loginInfoC = j61.a.b().c()) == null || TextUtils.isEmpty(loginInfoC.adminSeq)) {
                return;
            }
            bVar.b(loginInfoC.adminSeq);
        } catch (Exception e2) {
            l.a("HouyiEventsHandler_fillCommonContext", e2);
        }
    }

    public final void e(@Nullable PopxListResult.PopxEventBean popxEventBean) {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897679268")) {
            iSurgeon.surgeon$dispatch("1897679268", new Object[]{this, popxEventBean});
            return;
        }
        if (b || popxEventBean == null || popxEventBean.getEvents() == null || popxEventBean.getEvents().isEmpty()) {
            return;
        }
        for (PopxListResult.PopxEventBean.EventsBean eventsBean : popxEventBean.getEvents()) {
            if (eventsBean.getEventTag() != null && eventsBean.getEventConfig() != null) {
                c = popxEventBean;
                b = true;
                String string = UUID.randomUUID().toString();
                i.e(string, "randomUUID().toString()");
                e = string;
                break;
            }
        }
        PopxListResult.PopxEventBean popxEventBean2 = c;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1417906842")) {
            iSurgeon2.surgeon$dispatch("1417906842", new Object[]{this, popxEventBean2});
            return;
        }
        if (popxEventBean2 == null) {
            return;
        }
        d = System.currentTimeMillis();
        for (PopxListResult.PopxEventBean.EventsBean eventsBean2 : popxEventBean2.getEvents()) {
            if (eventsBean2.getEventTag() != null && x.f(eventsBean2.getEventTag()) && eventsBean2.getEventConfig() != null && !eventsBean2.getEventConfig().isEmpty()) {
                String eventTag = eventsBean2.getEventTag();
                i.e(eventTag, "event.eventTag");
                JSONObject eventConfig = eventsBean2.getEventConfig();
                i.e(eventConfig, "event.eventConfig");
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-827167376")) {
                    iSurgeon3.surgeon$dispatch("-827167376", new Object[]{this, eventTag, eventConfig});
                } else if ("app_session_duration".equals(eventTag)) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1234535047")) {
                        iSurgeon4.surgeon$dispatch("1234535047", new Object[]{this, eventTag, eventConfig});
                    } else {
                        String string2 = eventConfig.getString("duration");
                        if (x.f(string2)) {
                            i.e(string2, "duration");
                            List listM = w.M(string2, new String[]{","}, 0, 6);
                            if (!listM.isEmpty()) {
                                Iterator it = listM.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z = true;
                                        break;
                                    }
                                    String str = (String) it.next();
                                    ISurgeon iSurgeon5 = $surgeonFlag;
                                    if (!(InstrumentAPI.support(iSurgeon5, "25528381") ? ((Boolean) iSurgeon5.surgeon$dispatch("25528381", new Object[]{this, str})).booleanValue() : x.c(str) ? false : f.matcher(str).matches()) || Integer.parseInt(str) < 0) {
                                        z = false;
                                        break;
                                    }
                                }
                                if (z) {
                                    k("eventConfiged", eventTag, "0");
                                    List list = listM;
                                    ArrayList arrayList = new ArrayList(s.m(list));
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
                                    }
                                    List<Integer> listD0 = y.d0(y.B(arrayList));
                                    ISurgeon iSurgeon6 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon6, "1876168016")) {
                                        iSurgeon6.surgeon$dispatch("1876168016", new Object[]{this, listD0, eventTag});
                                    } else {
                                        m = eventTag;
                                        k("timerStart", eventTag, String.valueOf(l));
                                        i = listD0;
                                        j = true;
                                        k = false;
                                        l = 0;
                                        Handler handler = new Handler(Looper.getMainLooper());
                                        g = handler;
                                        d dVar = new d(eventTag);
                                        h = dVar;
                                        handler.postDelayed(dVar, 1000L);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void f() {
        Handler handler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-438222613")) {
            iSurgeon.surgeon$dispatch("-438222613", new Object[]{this});
            return;
        }
        if (!j || k) {
            return;
        }
        i.l(Integer.valueOf(l), "onEnterBackground counter: ");
        k("timerStop", m, String.valueOf(l));
        k = true;
        d dVar = h;
        if (dVar == null || (handler = g) == null) {
            return;
        }
        handler.removeCallbacks(dVar);
    }

    public final void g() {
        Handler handler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "189937846")) {
            iSurgeon.surgeon$dispatch("189937846", new Object[]{this});
            return;
        }
        if (j && k) {
            i.l(Integer.valueOf(l), "onEnterForeground counter: ");
            k("timerStart", m, String.valueOf(l));
            k = false;
            d dVar = h;
            if (dVar == null || (handler = g) == null) {
                return;
            }
            handler.postDelayed(dVar, 1000L);
        }
    }

    public final Pair<String, String> j(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-784241970")) {
            return (Pair) iSurgeon.surgeon$dispatch("-784241970", new Object[]{this, kVar});
        }
        try {
            BaseConfigItem baseConfigItemW = kVar.w();
            if (baseConfigItemW == null) {
                return new Pair<>((Object) null, (Object) null);
            }
            String str = baseConfigItemW.params;
            if (x.c(str)) {
                return new Pair<>((Object) null, (Object) null);
            }
            JSONObject object = JSON.parseObject(str);
            i.e(object, "parseObject(rawParams)");
            JSONObject jSONObject = object.getJSONObject(AHEWrapperView.DATA);
            String string = object.getString("distributionId");
            if (string == null) {
                string = jSONObject == null ? null : jSONObject.getString("distributionId");
            }
            String string2 = object.getString(TrackConst.TRACK);
            if (string2 == null) {
                string2 = jSONObject == null ? null : jSONObject.getString(TrackConst.TRACK);
            }
            return new Pair<>(string, string2);
        } catch (Exception e2) {
            l.a("HouyiEventsHandler_resolveDistributionId", e2);
            return new Pair<>((Object) null, (Object) null);
        }
    }

    public final void k(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1887242476")) {
            iSurgeon.surgeon$dispatch("1887242476", new Object[]{this, str, str2, str3});
            return;
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("eventTag", str2, INoCaptchaComponent.status, str);
        mapA.put("duration", str3);
        mapA.put("popTrackTag", "true");
        j.e("AEUGPopEventReport", mapA);
    }
}
