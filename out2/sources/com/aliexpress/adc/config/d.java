package com.aliexpress.adc.config;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.utils.m;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nPreRenderConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreRenderConfig.kt\ncom/aliexpress/adc/config/PreRenderConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,143:1\n1855#2,2:144\n*S KotlinDebug\n*F\n+ 1 PreRenderConfig.kt\ncom/aliexpress/adc/config/PreRenderConfig\n*L\n58#1:144,2\n*E\n"})
public final class d extends BaseOrangeConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d d = new d();

    @Nullable
    public static ConcurrentHashMap<String, a> e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final ArrayList a;

        @Nullable
        public final Long b;
        public final long c;

        public a(@Nullable ArrayList arrayList, @Nullable Long l, long j) {
            this.a = arrayList;
            this.b = l;
            this.c = j;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-334440672")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-334440672", new Object[]{this})).booleanValue();
            }
            ArrayList arrayList = this.a;
            if (!arrayList.isEmpty()) {
                long j = this.c;
                if (j != 0) {
                    long jB = b();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        long jLongValue = ((Number) it.next()).longValue();
                        if (jB >= jLongValue && jB < jLongValue + j) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        public final long b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2064113295") ? ((Long) iSurgeon.surgeon$dispatch("2064113295", new Object[]{this})).longValue() : System.currentTimeMillis() / ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC);
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1552522225")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1552522225", new Object[]{this})).booleanValue();
            }
            Long l = this.b;
            return l != null && b() > l.longValue();
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1086084596")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1086084596", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a.equals(aVar.a) && i.a(this.b, aVar.b) && this.c == aVar.c) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-90360381")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-90360381", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            Long l = this.b;
            int iHashCode2 = l != null ? l.hashCode() : 0;
            long j = this.c;
            return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1802792097")) {
                return (String) iSurgeon.surgeon$dispatch("1802792097", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("RegionTime(startTimeList=");
            sb.append(this.a);
            sb.append(", endTime=");
            sb.append(this.b);
            sb.append(", delayTime=");
            return androidx.appcompat.view.menu.a.b(sb, this.c, ')');
        }
    }

    @Override // com.aliexpress.adc.config.BaseOrangeConfig
    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-195293583") ? (String) iSurgeon.surgeon$dispatch("-195293583", new Object[]{this}) : "adc_prerender_config";
    }

    @Override // com.aliexpress.adc.config.BaseOrangeConfig
    public final void n(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726196522")) {
            iSurgeon.surgeon$dispatch("-726196522", new Object[]{this, map});
        } else {
            i.f(map, AHEWrapperView.DATA);
            e = null;
        }
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1426501156")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1426501156", new Object[]{this})).booleanValue();
        }
        return c("enable_home_tab_prerender_again", true) && m.a.b() <= e(80, "home_tab_prerender_again_device_score");
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1012289896") ? ((Boolean) iSurgeon.surgeon$dispatch("1012289896", new Object[]{this})).booleanValue() : c("enable_save_snapshot_for_prerender", true);
    }

    @Nullable
    public final a s() {
        String lowerCase;
        a aVar;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1602560584")) {
            return (a) iSurgeon.surgeon$dispatch("-1602560584", new Object[]{this});
        }
        String strG = tg0.e.q().g();
        if (strG != null) {
            Locale locale = Locale.ROOT;
            i.e(locale, "ROOT");
            lowerCase = strG.toLowerCase(locale);
            i.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null || lowerCase.length() == 0) {
            return null;
        }
        if (e == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1339667941")) {
                iSurgeon2.surgeon$dispatch("1339667941", new Object[]{this});
            } else {
                com.aliexpress.adc.utils.d.p("start initRegionTimeConfig");
                if (e == null) {
                    e = new ConcurrentHashMap<>();
                    try {
                        String strH = d.h("region_config", InitSecurityBridge.BLANK_STRING);
                        if (strH.length() > 0) {
                            JSONObject object = JSON.parseObject(strH);
                            Long l = object.getLong("delay_time");
                            long jLongValue = l == null ? 0L : l.longValue();
                            JSONObject jSONObject = object.getJSONObject("region_time");
                            if (jSONObject != null) {
                                Set<String> setKeySet = jSONObject.keySet();
                                i.e(setKeySet, "regionTimeObj.keys");
                                for (String str : setKeySet) {
                                    JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                                    String string = jSONObject2.getString("start_time");
                                    List listM = string != null ? w.M(string, new String[]{","}, 0, 6) : null;
                                    ArrayList arrayList = new ArrayList();
                                    List list = listM;
                                    if (list != null && !list.isEmpty()) {
                                        Iterator it = listM.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
                                        }
                                    }
                                    a aVar2 = new a(arrayList, jSONObject2.getLong("end_time"), jLongValue);
                                    i.e(str, "it");
                                    for (String str2 : w.M(str, new String[]{","}, 0, 6)) {
                                        ConcurrentHashMap<String, a> concurrentHashMap = e;
                                        if (concurrentHashMap != null) {
                                            concurrentHashMap.put(str2, aVar2);
                                        }
                                    }
                                }
                            }
                        }
                        obj = Result.constructor-impl(l.a);
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(g.a(th));
                    }
                    Throwable th2 = Result.exceptionOrNull-impl(obj);
                    if (th2 != null) {
                        com.aliexpress.adc.utils.d.p("initRegionTimeConfig error : " + th2);
                    }
                }
            }
        }
        ConcurrentHashMap<String, a> concurrentHashMap2 = e;
        if (concurrentHashMap2 != null && (aVar = concurrentHashMap2.get(lowerCase)) != null) {
            return aVar;
        }
        ConcurrentHashMap<String, a> concurrentHashMap3 = e;
        if (concurrentHashMap3 != null) {
            return concurrentHashMap3.get(ManifestProperty.FetchType.DEFAULT);
        }
        return null;
    }
}
