package com.ahe.android.hybridengine.monitor;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AHEAppMonitor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ub0.d.c f5258a;

    public static JSONObject a(String str, String str2, String str3, AHETemplateItem aHETemplateItem, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2064070716")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-2064070716", new Object[]{str, str2, str3, aHETemplateItem, map});
        }
        JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("bizName", "AHE");
        if (!TextUtils.isEmpty(str)) {
            jSONObjectA.put("sceneName", (Object) str);
        }
        if (TextUtils.isEmpty(str3)) {
            jSONObjectA.put("serviceId", (Object) "AHE_Default_Service_Id");
        } else {
            jSONObjectA.put("serviceId", (Object) str3);
        }
        if (!TextUtils.isEmpty(str2)) {
            jSONObjectA.put("featureType", (Object) str2);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        jSONObjectA.put("version", (Object) (InstrumentAPI.support(iSurgeon2, "247392621") ? (String) iSurgeon2.surgeon$dispatch("247392621", new Object[0]) : "3.0"));
        jSONObjectA.put("samplingRate", (Object) "1.0");
        if (aHETemplateItem != null) {
            if (aHETemplateItem.isBatchHotLoad()) {
                jSONObjectA.put("batchHotLoad", (Object) "true");
            }
            if (!TextUtils.isEmpty(aHETemplateItem.name)) {
                jSONObjectA.put("templateName", (Object) aHETemplateItem.name);
            }
            jSONObjectA.put("templateVersion", (Object) a50.a.d(new StringBuilder(), aHETemplateItem.version, CodeInputView.EMPTY_TEXT));
            if (!TextUtils.isEmpty(aHETemplateItem.templateUrl)) {
                jSONObjectA.put("templateUrl", (Object) aHETemplateItem.templateUrl);
            }
            jSONObjectA.put("templateType", (Object) Integer.valueOf(aHETemplateItem.getTemplateType()));
        }
        if (map != null && map.size() > 0) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                    jSONObjectA.put((String) entry.getKey(), entry.getValue());
                }
            }
        }
        return jSONObjectA;
    }

    public static String b(String str, String str2, AHETemplateItem aHETemplateItem, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1664779783")) {
            return (String) iSurgeon.surgeon$dispatch("-1664779783", new Object[]{str, str2, aHETemplateItem, map, CodeInputView.EMPTY_TEXT});
        }
        StringBuilder sbC = ag0.i.c("[", str, "]:", str2, "|");
        JSONObject jSONObject = new JSONObject();
        if (aHETemplateItem != null) {
            jSONObject.put("template", (Object) aHETemplateItem.name);
            jSONObject.put("version", (Object) Long.valueOf(aHETemplateItem.version));
        }
        if (map != null && map.size() > 0) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        jSONObject.put("error", (Object) CodeInputView.EMPTY_TEXT);
        sbC.append(jSONObject.toJSONString());
        return sbC.toString();
    }

    public static Map c(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-23648852") ? (Map) iSurgeon.surgeon$dispatch("-23648852", new Object[]{Float.valueOf(f10)}) : new HashMap<String, String>(f10) { // from class: com.ahe.android.hybridengine.monitor.AHEAppMonitor.4
            final /* synthetic */ float val$consumingTime;

            {
                this.val$consumingTime = f10;
                put("ConsumingTime", String.valueOf(f10 / 1000000.0f));
            }
        };
    }

    public static boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980919166")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1980919166", new Object[0])).booleanValue();
        }
        return 0.002d > Math.random();
    }

    public static void e(ub0.d.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "16002732")) {
            iSurgeon.surgeon$dispatch("16002732", new Object[]{cVar});
        } else {
            f5258a = cVar;
        }
    }

    public static void f(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "594685782")) {
            iSurgeon.surgeon$dispatch("594685782", new Object[]{map});
        } else {
            f.d(map);
        }
    }

    public static void g(@NonNull String str, @NonNull String str2, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1571993823")) {
            iSurgeon.surgeon$dispatch("1571993823", new Object[]{0, str, "PreRender", str2, map});
            return;
        }
        try {
            s5.c.h(new b(str, str2, map));
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    public static void h(@NonNull com.ahe.android.hybridengine.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046360224")) {
            iSurgeon.surgeon$dispatch("2046360224", new Object[]{hVar});
        } else {
            i(hVar, false);
        }
    }

    public static void i(@NonNull com.ahe.android.hybridengine.h hVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-987296716")) {
            iSurgeon.surgeon$dispatch("-987296716", new Object[]{hVar, Boolean.valueOf(z10)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1090351720")) {
            iSurgeon2.surgeon$dispatch("-1090351720", new Object[]{hVar, Boolean.valueOf(z10)});
        } else {
            f.e(hVar, z10);
        }
        k.c().a(hVar, z10);
    }

    public static void j(AHERuntimeContext aHERuntimeContext, int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "330590088")) {
            iSurgeon.surgeon$dispatch("330590088", new Object[]{aHERuntimeContext, "AHE_SCRIPT", "AHE_SCRIPT_ERROR", Integer.valueOf(i10), str});
            return;
        }
        try {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
            if (aHERuntimeContext.f() != null) {
                hVar.b(aHERuntimeContext.f().a());
            }
            hVar.f5155b = aHERuntimeContext.k();
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("AHE_SCRIPT", "AHE_SCRIPT_ERROR", i10);
            aVar.f5163e = str;
            hVar.f5156c.add(aVar);
            h(hVar);
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    public static void k(String str, AHETemplateItem aHETemplateItem, String str2, String str3, int i10, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-741555038")) {
            iSurgeon.surgeon$dispatch("-741555038", new Object[]{str, aHETemplateItem, str2, str3, Integer.valueOf(i10), str4});
            return;
        }
        try {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(str);
            hVar.f5155b = aHETemplateItem;
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a(str2, str3, i10);
            aVar.f5163e = str4;
            hVar.f5156c.add(aVar);
            h(hVar);
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    public static void l(int i10, @NonNull String str, String str2, @NonNull String str3, AHETemplateItem aHETemplateItem, Map map, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-595838658")) {
            iSurgeon.surgeon$dispatch("-595838658", new Object[]{Integer.valueOf(i10), str, str2, str3, aHETemplateItem, map, Double.valueOf(d10), Boolean.TRUE});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1193455849")) {
            iSurgeon2.surgeon$dispatch("-1193455849", new Object[]{Integer.valueOf(i10), str, str2, str3, aHETemplateItem, map, Double.valueOf(d10), Boolean.TRUE});
        } else if (i10 == 0 || 2 == i10) {
            try {
                boolean zR = m4.a.r();
                if (!zR || AHEngine.y() || d()) {
                    s5.c.h(new a(str3, aHETemplateItem, map, str2, str, d10, zR));
                }
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
        if (!m4.a.r()) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1415627968")) {
                iSurgeon3.surgeon$dispatch("1415627968", new Object[]{Integer.valueOf(i10), str, str2, str3, aHETemplateItem, map, Double.valueOf(d10)});
            } else {
                f.f(i10, str, str2, str3, aHETemplateItem, map, d10);
            }
        }
        k.c().b(i10, str, str2, str3, aHETemplateItem, d10);
    }
}
