package o40;

import android.taobao.windvane.extra.uc.v;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.common.util.TimeTracer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final o a = new o();
    public static final List<p> b = com.aliexpress.android.aesearch.category.module.categorynav.d.b();

    public final void a(@Nullable String str) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1437787335")) {
            iSurgeon.surgeon$dispatch("1437787335", new Object[]{this, str, IGlobalHouyiService.Constant.TYPE_AHE});
            return;
        }
        if (j.a.t0() || str.length() == 0) {
            return;
        }
        try {
            List<p> list = b;
            kotlin.jvm.internal.i.e(list, "templateRenderCostTimeList");
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((p) next).b(), str));
            p pVar = (p) next;
            if (pVar != null) {
                pVar.h(IGlobalHouyiService.Constant.TYPE_AHE);
                pVar.g(Boolean.valueOf(j.a.r0().get()));
                pVar.f(Long.valueOf(System.currentTimeMillis()));
                return;
            }
            h hVar = h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                System.out.println((Object) (strC0 + ": LaunchPreRequester 调用 traceTemplateLoadEnd 前先调用 traceTemplateRenderStageStart"));
                if (hVar.d()) {
                    hVar.a().add("LaunchPreRequester 调用 traceTemplateLoadEnd 前先调用 traceTemplateRenderStageStart");
                }
            }
        } catch (Exception e) {
            h hVar2 = h.a;
            String strC1 = j.a.c0();
            if (hVar2.c()) {
                StringBuilder sbB = v.b(strC1, ": ");
                sbB.append("LaunchPreRequester traceTemplateLoadEnd error ,template = " + ((Object) str) + " , stage = ahe , error: " + ((Object) e.getMessage()));
                System.out.println((Object) sbB.toString());
                if (hVar2.d()) {
                    hVar2.a().add("LaunchPreRequester traceTemplateLoadEnd error ,template = " + ((Object) str) + " , stage = ahe , error: " + ((Object) e.getMessage()));
                }
            }
        }
    }

    public final void b(@Nullable String str, @Nullable String str2) {
        TimeTracer.TimeRecord timeRecordC;
        Object next;
        Object next2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1699338275")) {
            iSurgeon.surgeon$dispatch("1699338275", new Object[]{this, str, str2});
            return;
        }
        if (j.a.t0() || str.length() == 0 || str2.length() == 0) {
            return;
        }
        try {
            List<p> list = b;
            kotlin.jvm.internal.i.e(list, "templateRenderCostTimeList");
            Iterator<T> it = list.iterator();
            do {
                timeRecordC = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((p) next).b(), str));
            p pVar = (p) next;
            if (pVar != null) {
                Iterator<T> it2 = pVar.a().iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!kotlin.jvm.internal.i.a(((p.a) next2).b(), str2));
                p.a aVar = (p.a) next2;
                if (aVar != null) {
                    timeRecordC = aVar.c();
                }
                TimeTracer.b(timeRecordC);
                return;
            }
            h hVar = h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                System.out.println((Object) (strC0 + ": LaunchPreRequester 调用 traceTemplateLoadStageEnd 前先调用 traceTemplateRenderStageStart"));
                if (hVar.d()) {
                    hVar.a().add("LaunchPreRequester 调用 traceTemplateLoadStageEnd 前先调用 traceTemplateRenderStageStart");
                }
            }
        } catch (Exception e) {
            h hVar2 = h.a;
            String strC1 = j.a.c0();
            if (hVar2.c()) {
                StringBuilder sbB = v.b(strC1, ": ");
                sbB.append("LaunchPreRequester traceTemplateRenderStageEnd error ,template = " + ((Object) str) + " , stage = " + ((Object) str2) + " , error: " + ((Object) e.getMessage()));
                System.out.println((Object) sbB.toString());
                if (hVar2.d()) {
                    hVar2.a().add("LaunchPreRequester traceTemplateRenderStageEnd error ,template = " + ((Object) str) + " , stage = " + ((Object) str2) + " , error: " + ((Object) e.getMessage()));
                }
            }
        }
    }

    public final void c(@Nullable String str, @Nullable String str2) {
        Object next;
        List<p> list = b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-151666308")) {
            iSurgeon.surgeon$dispatch("-151666308", new Object[]{this, str, str2});
            return;
        }
        if (j.a.t0() || str.length() == 0 || str2.length() == 0) {
            return;
        }
        try {
            kotlin.jvm.internal.i.e(list, "templateRenderCostTimeList");
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((p) next).b(), str));
            p pVar = (p) next;
            if (pVar != null) {
                List<p.a> listA = list.get(list.indexOf(pVar)).a();
                p.a aVar = new p.a(str2);
                aVar.e(TimeTracer.a(str2));
                kotlin.l lVar = kotlin.l.a;
                listA.add(aVar);
                return;
            }
            p pVar2 = new p(str);
            List<p.a> listA2 = pVar2.a();
            p.a aVar2 = new p.a(str2);
            aVar2.e(TimeTracer.a(str2));
            kotlin.l lVar2 = kotlin.l.a;
            listA2.add(aVar2);
            list.add(pVar2);
        } catch (Exception e) {
            h hVar = h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                StringBuilder sbB = v.b(strC0, ": ");
                sbB.append("LaunchPreRequester traceTemplateRenderStageStart error ,template = " + ((Object) str) + " , stage = " + ((Object) str2) + " , error: " + ((Object) e.getMessage()));
                System.out.println((Object) sbB.toString());
                if (hVar.d()) {
                    hVar.a().add("LaunchPreRequester traceTemplateRenderStageStart error ,template = " + ((Object) str) + " , stage = " + ((Object) str2) + " , error: " + ((Object) e.getMessage()));
                }
            }
        }
    }

    public final void d(@Nullable String str, @Nullable Map<String, String> map) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460218340")) {
            iSurgeon.surgeon$dispatch("-1460218340", new Object[]{this, str, map});
            return;
        }
        if (j.a.t0() || map == null || map.isEmpty()) {
            return;
        }
        try {
            List<p> list = b;
            kotlin.jvm.internal.i.e(list, "templateRenderCostTimeList");
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((p) next).b(), str));
            p pVar = (p) next;
            if (pVar != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    List<p.a> listA = pVar.a();
                    p.a aVar = new p.a(entry.getKey());
                    aVar.d(entry.getValue());
                    kotlin.l lVar = kotlin.l.a;
                    listA.add(aVar);
                }
                return;
            }
            h hVar = h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                System.out.println((Object) (strC0 + ": LaunchPreRequester 调用 traceTemplateRenderTime 前先调用 traceTemplateRenderStageStart"));
                if (hVar.d()) {
                    hVar.a().add("LaunchPreRequester 调用 traceTemplateRenderTime 前先调用 traceTemplateRenderStageStart");
                }
            }
        } catch (Exception e) {
            h hVar2 = h.a;
            String strC1 = j.a.c0();
            if (hVar2.c()) {
                StringBuilder sbB = v.b(strC1, ": ");
                sbB.append(kotlin.jvm.internal.i.l(e.getMessage(), "LaunchPreRequester traceTemplateRenderTime error : "));
                System.out.println((Object) sbB.toString());
                if (hVar2.d()) {
                    hVar2.a().add(kotlin.jvm.internal.i.l(e.getMessage(), "LaunchPreRequester traceTemplateRenderTime error : "));
                }
            }
        }
    }

    public final void e(@NotNull LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "473615561")) {
            iSurgeon.surgeon$dispatch("473615561", new Object[]{this, linkedHashMap});
            return;
        }
        List<p> list = b;
        if (list.isEmpty()) {
            return;
        }
        try {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            for (p pVar : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isOnScreen", pVar.d());
                jSONObject.put("type", pVar.c());
                jSONObject.put("templateStartUpperScreen", pVar.e());
                List<p.a> listA = pVar.a();
                ArrayList arrayList = new ArrayList(s.m(listA));
                long time = 0;
                for (p.a aVar : listA) {
                    String strA = aVar.a();
                    if (strA == null || strA.length() == 0) {
                        TimeTracer.TimeRecord timeRecordC = aVar.c();
                        aVar.d(timeRecordC == null ? null : Long.valueOf(timeRecordC.getTime()).toString());
                        TimeTracer.TimeRecord timeRecordC2 = aVar.c();
                        time += timeRecordC2 == null ? 0L : timeRecordC2.getTime();
                    }
                    aVar.e(null);
                    jSONObject.put(aVar.b(), aVar.a());
                    arrayList.add(kotlin.l.a);
                }
                jSONObject.put("renderAllTime", String.valueOf(time));
                concurrentHashMap.put(pVar.b(), jSONObject);
            }
            linkedHashMap.put("perf_floor_info", JSON.toJSONString(concurrentHashMap));
        } catch (Throwable th) {
            h hVar = h.a;
            String strC0 = j.a.c0();
            if (hVar.c()) {
                StringBuilder sbB = v.b(strC0, ": ");
                sbB.append(kotlin.jvm.internal.i.l(th.getMessage(), "trackTemplate error: "));
                System.out.println((Object) sbB.toString());
                if (hVar.d()) {
                    hVar.a().add(kotlin.jvm.internal.i.l(th.getMessage(), "trackTemplate error: "));
                }
            }
        }
    }
}
