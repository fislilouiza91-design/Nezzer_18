package com.aliexpress.adc.config;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.j;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAdcSwitcherConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdcSwitcherConfig.kt\ncom/aliexpress/adc/config/AdcSwitcherConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,433:1\n1855#2,2:434\n215#3,2:436\n*S KotlinDebug\n*F\n+ 1 AdcSwitcherConfig.kt\ncom/aliexpress/adc/config/AdcSwitcherConfig\n*L\n408#1:434,2\n429#1:436,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentHashMap<String, String> a = new ConcurrentHashMap<>();

    @NotNull
    public final ConcurrentHashMap<String, JSONArray> b = new ConcurrentHashMap<>();

    @Nullable
    public ab0.a c;

    public final List<String> a(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-184851081")) {
            return (List) iSurgeon.surgeon$dispatch("-184851081", new Object[]{this, jSONArray});
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : jSONArray) {
            if (obj instanceof String) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean b(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735965295")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1735965295", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue();
        }
        try {
            String str2 = this.a.get(str);
            if (str2 != null) {
                return Boolean.parseBoolean(str2);
            }
            String strH = h(str);
            if (strH != null) {
                return Boolean.parseBoolean(strH);
            }
            Result.constructor-impl(l.a);
            return z;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return z;
        }
    }

    public final int c(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2072871404")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2072871404", new Object[]{this, str, Integer.valueOf(i)})).intValue();
        }
        try {
            String str2 = this.a.get(str);
            if (str2 != null) {
                return Integer.parseInt(str2);
            }
            String strH = h(str);
            if (strH != null) {
                return Integer.parseInt(strH);
            }
            Result.constructor-impl(l.a);
            return i;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return i;
        }
    }

    public final long d(long j, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-261438137")) {
            return ((Long) iSurgeon.surgeon$dispatch("-261438137", new Object[]{this, str, Long.valueOf(j)})).longValue();
        }
        try {
            String str2 = this.a.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            String strH = h(str);
            if (strH != null) {
                return Long.parseLong(strH);
            }
            Result.constructor-impl(l.a);
            return j;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return j;
        }
    }

    @NotNull
    public final String e(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "177026298")) {
            return (String) iSurgeon.surgeon$dispatch("177026298", new Object[]{this, str, str2});
        }
        try {
            String str3 = this.a.get(str);
            if (str3 != null) {
                return str3;
            }
            String strH = h(str);
            if (strH != null) {
                return strH;
            }
            Result.constructor-impl(l.a);
            return str2;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return str2;
        }
    }

    @NotNull
    public final List<String> f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1150789826")) {
            return (List) iSurgeon.surgeon$dispatch("-1150789826", new Object[]{this, str});
        }
        ConcurrentHashMap<String, JSONArray> concurrentHashMap = this.b;
        try {
            JSONArray jSONArray = concurrentHashMap.get(str);
            if (jSONArray != null) {
                return a(jSONArray);
            }
            String strE = e(str, InitSecurityBridge.BLANK_STRING);
            if (strE.length() == 0) {
                return EmptyList.INSTANCE;
            }
            JSONArray array = JSON.parseArray(strE);
            i.e(array, "it");
            concurrentHashMap.put(str, array);
            return a(array);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return EmptyList.INSTANCE;
        }
    }

    @NotNull
    public final List<String> g(@NotNull String str, @NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1036564700")) {
            return (List) iSurgeon.surgeon$dispatch("-1036564700", new Object[]{this, str, list});
        }
        i.f(list, "defaultValue");
        try {
            String strH = this.a.get(str);
            if (strH == null) {
                strH = h(str);
            }
            return strH == null ? list : w.M(strH, new String[]{","}, 0, 6);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return EmptyList.INSTANCE;
        }
    }

    public final String h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772205063")) {
            return (String) iSurgeon.surgeon$dispatch("-1772205063", new Object[]{this, str});
        }
        if (this.c == null) {
            this.c = new ab0.c(com.aidc.immortal.a.a, "adc_switcher");
        }
        ab0.a aVar = this.c;
        if (aVar != null && !aVar.contains(str)) {
            return null;
        }
        ab0.a aVar2 = this.c;
        String string = aVar2 != null ? aVar2.getString(str) : null;
        this.a.put(str, string);
        return string;
    }

    public final void i(@Nullable ab0.a aVar, @NotNull Map<String, String> map) {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-252994388")) {
            iSurgeon.surgeon$dispatch("-252994388", new Object[]{this, aVar, map});
            return;
        }
        i.f(map, AHEWrapperView.DATA);
        this.c = aVar;
        ConcurrentHashMap<String, String> concurrentHashMap = this.a;
        concurrentHashMap.clear();
        this.b.clear();
        ab0.a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.b();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-951782015")) {
            iSurgeon2.surgeon$dispatch("-951782015", new Object[]{this, map});
            return;
        }
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "610700245")) {
                iSurgeon3.surgeon$dispatch("610700245", new Object[]{this, key, map});
            } else if (this.c != null) {
                try {
                    String str = map.get(key);
                    concurrentHashMap.put(key, str);
                    ab0.a aVar3 = this.c;
                    if (aVar3 != null) {
                        aVar3.putString(key, str);
                        lVar = l.a;
                    } else {
                        lVar = null;
                    }
                    Result.constructor-impl(lVar);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        }
    }

    public final void j(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "75461987")) {
            iSurgeon.surgeon$dispatch("75461987", new Object[]{this, str, str2});
            return;
        }
        i.f(str2, "value");
        if (j.a.f()) {
            try {
                this.a.put(str, str2);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }
}
