package com.aliexpress.adc.config;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.j;
import com.aliexpress.adc.utils.q;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nBaseOrangeConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseOrangeConfig.kt\ncom/aliexpress/adc/config/BaseOrangeConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,202:1\n1855#2,2:203\n1855#2,2:205\n*S KotlinDebug\n*F\n+ 1 BaseOrangeConfig.kt\ncom/aliexpress/adc/config/BaseOrangeConfig\n*L\n52#1:203,2\n194#1:205,2\n*E\n"})
public abstract class BaseOrangeConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentHashMap<String, String> a = new ConcurrentHashMap<>();

    @NotNull
    public final ConcurrentHashMap<String, JSONArray> b = new ConcurrentHashMap<>();

    @NotNull
    public final kotlin.e c = f.b(new kv1.a<ab0.c>() { // from class: com.aliexpress.adc.config.BaseOrangeConfig$currentKvCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ab0.c m15invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1918132559") ? (ab0.c) iSurgeon.surgeon$dispatch("-1918132559", new Object[]{this}) : new ab0.c(com.aidc.immortal.a.a, this.this$0.g());
        }
    });

    public static void a(BaseOrangeConfig baseOrangeConfig, String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "102776813")) {
            iSurgeon.surgeon$dispatch("102776813", new Object[]{baseOrangeConfig, str, map});
            return;
        }
        i.f(baseOrangeConfig, "this$0");
        if (i.a(baseOrangeConfig.g(), str)) {
            i.e(map, "configMap");
            baseOrangeConfig.o(map);
        }
    }

    public final List<String> b(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-852371653")) {
            return (List) iSurgeon.surgeon$dispatch("-852371653", new Object[]{this, jSONArray});
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : jSONArray) {
            if (obj instanceof String) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean c(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2139655312")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2139655312", new Object[]{this, str, Boolean.valueOf(z)})).booleanValue();
        }
        try {
            String str2 = this.a.get(str);
            if (str2 != null) {
                return Boolean.parseBoolean(str2);
            }
            String strL = l(str);
            if (strL != null) {
                return Boolean.parseBoolean(strL);
            }
            Result.constructor-impl(l.a);
            return z;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return z;
        }
    }

    public final float d(@NotNull String str, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379894666")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1379894666", new Object[]{this, str, Float.valueOf(f)})).floatValue();
        }
        try {
            String str2 = this.a.get(str);
            if (str2 != null) {
                return Float.parseFloat(str2);
            }
            String strL = l(str);
            if (strL != null) {
                return Float.parseFloat(strL);
            }
            Result.constructor-impl(l.a);
            return f;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return f;
        }
    }

    public final int e(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-297301681")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-297301681", new Object[]{this, str, Integer.valueOf(i)})).intValue();
        }
        i.f(str, "key");
        try {
            String str2 = this.a.get(str);
            if (str2 != null) {
                return Integer.parseInt(str2);
            }
            String strL = l(str);
            if (strL != null) {
                return Integer.parseInt(strL);
            }
            Result.constructor-impl(l.a);
            return i;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return i;
        }
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1053351572")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1053351572", new Object[]{this, "cdn_html_prefetch_timeout", 86400000L})).longValue();
        }
        try {
            String str = this.a.get("cdn_html_prefetch_timeout");
            if (str != null) {
                return Long.parseLong(str);
            }
            String strL = l("cdn_html_prefetch_timeout");
            if (strL != null) {
                return Long.parseLong(strL);
            }
            Result.constructor-impl(l.a);
            return 86400000L;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return 86400000L;
        }
    }

    @NotNull
    public abstract String g();

    @NotNull
    public final String h(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1935859041")) {
            return (String) iSurgeon.surgeon$dispatch("-1935859041", new Object[]{this, str, str2});
        }
        try {
            String str3 = this.a.get(str);
            if (str3 != null) {
                return str3;
            }
            String strL = l(str);
            if (strL != null) {
                return strL;
            }
            Result.constructor-impl(l.a);
            return str2;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return str2;
        }
    }

    @NotNull
    public final List<String> i(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "578909241")) {
            return (List) iSurgeon.surgeon$dispatch("578909241", new Object[]{this, str});
        }
        ConcurrentHashMap<String, JSONArray> concurrentHashMap = this.b;
        try {
            JSONArray jSONArray = concurrentHashMap.get(str);
            if (jSONArray != null) {
                return b(jSONArray);
            }
            String strH = h(str, InitSecurityBridge.BLANK_STRING);
            if (strH.length() == 0) {
                return EmptyList.INSTANCE;
            }
            JSONArray array = JSON.parseArray(strH);
            i.e(array, "it");
            concurrentHashMap.put(str, array);
            return b(array);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return EmptyList.INSTANCE;
        }
    }

    @NotNull
    public final List<String> j(@NotNull String str, @NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1339703351")) {
            return (List) iSurgeon.surgeon$dispatch("-1339703351", new Object[]{this, str, list});
        }
        i.f(list, "defaultValue");
        try {
            String strL = this.a.get(str);
            if (strL == null) {
                strL = l(str);
            }
            return strL == null ? list : w.M(strL, new String[]{","}, 0, 6);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return EmptyList.INSTANCE;
        }
    }

    public final ab0.a k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-167251673") ? (ab0.a) iSurgeon.surgeon$dispatch("-167251673", new Object[]{this}) : (ab0.a) this.c.getValue();
    }

    public final String l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1381080899")) {
            return (String) iSurgeon.surgeon$dispatch("-1381080899", new Object[]{this, str});
        }
        try {
            if (!k().contains(str)) {
                return null;
            }
            String string = k().getString(str);
            this.a.put(str, string);
            return string;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return null;
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1761062884")) {
            iSurgeon.surgeon$dispatch("1761062884", new Object[]{this});
        } else {
            q.a.b(g(), new com.alibaba.global.payment.paypal.c(this));
        }
    }

    public abstract void n(@NotNull Map<String, String> map);

    public final void o(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1962296037")) {
            iSurgeon.surgeon$dispatch("-1962296037", new Object[]{this, map});
            return;
        }
        i.f(map, AHEWrapperView.DATA);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1428986463");
        ConcurrentHashMap<String, String> concurrentHashMap = this.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("1428986463", new Object[]{this});
        } else {
            concurrentHashMap.clear();
            this.b.clear();
            k().b();
        }
        for (String str : map.keySet()) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-2126148463")) {
                iSurgeon3.surgeon$dispatch("-2126148463", new Object[]{this, str, map});
            } else {
                try {
                    String str2 = map.get(str);
                    concurrentHashMap.put(str, str2);
                    k().putString(str, str2);
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        }
        n(map);
    }

    public final void p(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1018848545")) {
            iSurgeon.surgeon$dispatch("-1018848545", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        if (j.a.f()) {
            try {
                this.a.put(str, String.valueOf(z));
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }
}
