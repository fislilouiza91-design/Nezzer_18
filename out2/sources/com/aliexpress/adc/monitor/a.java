package com.aliexpress.adc.monitor;

import android.taobao.windvane.extra.uc.n;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nADCAppMonitorReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ADCAppMonitorReporter.kt\ncom/aliexpress/adc/monitor/ADCAppMonitorReporter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,282:1\n1855#2,2:283\n1855#2,2:285\n1855#2,2:287\n1855#2,2:289\n1855#2,2:291\n215#3,2:293\n515#4:295\n500#4,6:296\n*S KotlinDebug\n*F\n+ 1 ADCAppMonitorReporter.kt\ncom/aliexpress/adc/monitor/ADCAppMonitorReporter\n*L\n182#1:283,2\n187#1:285,2\n201#1:287,2\n204#1:289,2\n212#1:291,2\n258#1:293,2\n269#1:295\n269#1:296,6\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final List<String> b = r.g(new String[]{"manifestUrl", AHEWrapperView.TEMPLATE, "isColdStart", "webViewGetType", "dataPrefetchCount", "dataPrefetchSuccessCount", "dataPrefetchFailCount", "hitUPRPreload", "deviceLevel", "deviceScore", "isFragment", "fsModuleLoadList", "fsDataRequestBottom", "downloadComboCount", "totalComboCount", "downloadComboList", "offlineResource", "c1", "c2", "c3", "c4", "c5", "c6", "c7", "c8", "c9", "fsRenderType", "fsHeightRatio", "stayTime", "fsDataModuleAmount", "fsDataServerTime21669", "fsDataServerTime21892", "isManualPrefetch", "enableMainDocPrefetch", "traceId", "renderType", "shipToCountry", "bizType", "connectType", "memberId", "isPageInGray", "firstChunkCacheType", "isRebuild", "redirect_url", "amdcBadNet", "realNetSpeed", "tabIndex"});

    @NotNull
    public static final List<String> c = r.g(new String[]{"containerStart", "pageNavigationStart", "firstPageNavigationStart", "startLoadHtml", "cfServiceStart", "cfServiceEnd", "cfModuleStart", "cfModuleEnd", "cfCssLoadStart", "cfCssLoadEnd", "fcStarRequest", "fcEndRequest", "fsDataRequestStart", "fsDataRequestEnd", "fsModuleLoadStart", "fsModuleLoadEnd", "fsModuleRequireStart", "fsModuleRequireEnd", "fsRenderStart", "fsRenderEnd", "fsp", "fsPreRequireStart", "fsPreRequireEnd", "createPHAWorkerStart", "createPHAWorkerEnd", "manifestStartLoad", "manifestParseStart", "manifestParseEnd", "manifestFinishedLoad", "viewStart", "pageCreateStart", "pageLoadRequestStart", "docResponseEnd", "originalRequestTime", "chunk1resultend", "chunk1resultend", "chunk2_21669time", "chunk2_21892time", "chunk2_hsfconnectiontime", "chunk2_hsftransmissiontime", "chunk2modulerenderend", "chunk2modulerenderstart", "chunk2requestend", "chunk2requeststart", "chunk2resultend", "chunk3_21669time", "chunk3_21892time", "chunk3_hsfconnectiontime", "chunk3_hsftransmissiontime", "chunk3modulerenderend", "chunk3modulerenderstart", "chunk3requestend", "chunk3requeststart", "chunk3resultend", "clientChunk1RenderEnd", "clientChunk1RenderStart", "clientChunk2RenderEnd", "clientChunk2RenderStart", PerformanceApi.KEY_CLIENT_CHUNK3_RENDER_END, "clientChunk3RenderStart", "clientRenderEnd", "serverexecuteend", "serverexecutestart", "chunk1_21669time", "chunk1_21892time", "firstChunkLayoutRenderStart", "chunk1requeststart", "oneWayTime", "sendWaitTime", "firstDataTime", "recDataTime", "processTime", "serverRT", "sendSize", "recvSize", "dataSpeed", "requestPocTime", "callbackPocTime", "waitExecute2BuildParamTime", "buildParams2NetworkTime", "netSendStartTime", "firstResponseStart", "adcTTI", "adcRenderEnd", "chunk1", "chunk2", "chunk3", "chunk1Delta", "chunk2Delta", "chunk3Delta", "adc_response", "pageEnterTime", "pageInit"});

    @NotNull
    public static final HashSet<String> d = new HashSet<>();

    @NotNull
    public static final HashSet<String> e = new HashSet<>();

    @NotNull
    public static final AtomicBoolean f = new AtomicBoolean(false);

    public final void a(@NotNull Map<String, String> map) {
        Object obj;
        Map linkedHashMap;
        Map linkedHashMap2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2109661704")) {
            iSurgeon.surgeon$dispatch("2109661704", new Object[]{this, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "performanceData");
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-2090998804");
        HashSet<String> hashSet = d;
        HashSet<String> hashSet2 = e;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-2090998804", new Object[]{this, map});
        } else {
            AtomicBoolean atomicBoolean = f;
            if (!atomicBoolean.get()) {
                atomicBoolean.set(true);
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1114770551")) {
                    iSurgeon3.surgeon$dispatch("-1114770551", new Object[]{this, map});
                } else {
                    Iterator<T> it = b.iterator();
                    while (it.hasNext()) {
                        hashSet.add((String) it.next());
                    }
                    Iterator<T> it2 = c.iterator();
                    while (it2.hasNext()) {
                        hashSet2.add((String) it2.next());
                    }
                    long time = 10000;
                    try {
                        Date date = new SimpleDateFormat("yyyy-MM-dd").parse("2000-01-01");
                        time = date != null ? date.getTime() : 10000L;
                        Result.constructor-impl(l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                    for (String str : map.keySet()) {
                        try {
                            String str2 = map.get(str);
                            Long lValueOf = str2 != null ? Long.valueOf(Long.parseLong(str2)) : null;
                            obj = Result.constructor-impl(Boolean.valueOf((lValueOf == null || lValueOf.longValue() <= time) ? hashSet.add(str) : hashSet2.add(str)));
                        } catch (Throwable th2) {
                            obj = Result.constructor-impl(kotlin.g.a(th2));
                        }
                        if (Result.exceptionOrNull-impl(obj) != null) {
                            hashSet.add(str);
                        }
                    }
                }
                DimensionSet dimensionSetCreate = DimensionSet.create();
                Iterator<String> it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    dimensionSetCreate.addDimension(it3.next());
                }
                MeasureSet measureSetCreate = MeasureSet.create();
                Iterator<String> it4 = hashSet2.iterator();
                while (it4.hasNext()) {
                    measureSetCreate.addMeasure(it4.next());
                }
                AppMonitor.register("ADC", "Performance", measureSetCreate, dimensionSetCreate);
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-718673302")) {
            linkedHashMap = (Map) iSurgeon4.surgeon$dispatch("-718673302", new Object[]{this, map});
        } else {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (hashSet.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "147617250")) {
            linkedHashMap2 = (Map) iSurgeon5.surgeon$dispatch("147617250", new Object[]{this, map});
        } else {
            linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                if (hashSet2.contains(entry2.getKey())) {
                    try {
                        linkedHashMap2.put(entry2.getKey(), Double.valueOf(Double.parseDouble(entry2.getValue())));
                        Result.constructor-impl(l.a);
                    } catch (Throwable th3) {
                        Result.constructor-impl(kotlin.g.a(th3));
                    }
                }
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1723750275")) {
            iSurgeon6.surgeon$dispatch("-1723750275", new Object[]{this, linkedHashMap, linkedHashMap2});
        } else {
            try {
                AppMonitor.Stat.commit("ADC", "Performance", DimensionValueSet.fromStringMap(linkedHashMap), MeasureValueSet.create((Map<String, Double>) linkedHashMap2));
                Result.constructor-impl(l.a);
            } catch (Throwable th4) {
                Result.constructor-impl(kotlin.g.a(th4));
            }
        }
        if (AdcConfigManager.a.e("enable_extra_1999_report", true)) {
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "-759961453")) {
                iSurgeon7.surgeon$dispatch("-759961453", new Object[]{this, map});
                return;
            }
            try {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.putAll(map);
                linkedHashMap3.remove("fsModuleLoadList");
                try {
                    Result.constructor-impl((String) linkedHashMap3.put("ucInitTime", String.valueOf(n.c())));
                } catch (Throwable th5) {
                    Result.constructor-impl(kotlin.g.a(th5));
                }
                ke.i.v("ADC_Performance", "container_pha", linkedHashMap3);
                Result.constructor-impl(l.a);
            } catch (Throwable th6) {
                Result.constructor-impl(kotlin.g.a(th6));
            }
        }
    }
}
