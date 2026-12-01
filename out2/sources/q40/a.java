package q40;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.home.base.debug.f;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.config.IAppConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.i;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import o40.h;
import org.jetbrains.annotations.NotNull;
import tg0.e;
import y51.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static String b = "";

    @NotNull
    public static String c = "";

    public static void a(String str, String str2, String str3, JSONObject jSONObject, AHETemplateItem aHETemplateItem, boolean z) {
        String string;
        IAppConfig iAppConfigA;
        String string2 = null;
        a aVar = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529845755")) {
            iSurgeon.surgeon$dispatch("-1529845755", new Object[]{aVar, str, str2, "measureHeightFail", str3, jSONObject, aHETemplateItem, Boolean.valueOf(z), null});
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!f.a.q(aHETemplateItem == null ? null : aHETemplateItem.name)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("arg", "measureHeightFail");
                String str4 = InitSecurityBridge.BLANK_STRING;
                linkedHashMap.put(INoCaptchaComponent.errorCode, str2 == null ? InitSecurityBridge.BLANK_STRING : str2);
                linkedHashMap.put("errorMsg", str3);
                linkedHashMap.put("dxTemplate", aHETemplateItem == null ? null : aHETemplateItem.name);
                if (aHETemplateItem == null || (string = Long.valueOf(aHETemplateItem.version).toString()) == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap.put("dxTemplateVersion", string);
                linkedHashMap.put("countryCode", e.q().g());
                linkedHashMap.put("pageId", aVar.e());
                if (str != null) {
                    str4 = str;
                }
                linkedHashMap.put("floorId", str4);
                linkedHashMap.put("eagleEyeTraceId", aVar.d());
                c cVarB = c.b();
                if (cVarB != null && (iAppConfigA = cVarB.a()) != null) {
                    string2 = Boolean.valueOf(iAppConfigA.isDebug()).toString();
                }
                linkedHashMap.put("isDebugApk", string2);
                linkedHashMap.put("isFromCache", String.valueOf(z));
                linkedHashMap.put("productsInfo", aVar.b(jSONObject, new ArrayList<>()).toString());
                ISurgeon iSurgeon2 = $surgeonFlag;
                i.u(kotlin.jvm.internal.i.l(InstrumentAPI.support(iSurgeon2, "1448560870") ? (String) iSurgeon2.surgeon$dispatch("1448560870", new Object[]{aVar}) : "diagnose", "homepage"), linkedHashMap);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                h hVar = h.a;
                if (hVar.c()) {
                    StringBuilder sb = new StringBuilder("HomeDiagnoseSystem: ");
                    long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
                    sb.append(kotlin.jvm.internal.i.l(Long.valueOf(j), "alarmHeightException cost "));
                    System.out.println((Object) sb.toString());
                    if (hVar.d()) {
                        hVar.a().add(kotlin.jvm.internal.i.l(Long.valueOf(j), "alarmHeightException cost "));
                    }
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final List<String> b(Object obj, ArrayList<String> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1039045297")) {
            return (List) iSurgeon.surgeon$dispatch("-1039045297", new Object[]{this, obj, arrayList});
        }
        boolean z = obj instanceof JSONObject;
        a aVar = a;
        if (z) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                if (entry.getValue() instanceof JSONObject) {
                    Object value = entry.getValue();
                    if (value == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                    }
                    aVar.b((JSONObject) value, arrayList);
                } else if (!(entry.getValue() instanceof JSONArray)) {
                    continue;
                } else if (kotlin.jvm.internal.i.a(((String) entry.getKey()).toString(), "products")) {
                    Object value2 = entry.getValue();
                    if (value2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.alibaba.fastjson.JSONArray");
                    }
                    arrayList.add(String.valueOf(((JSONArray) value2).size()));
                } else {
                    Object value3 = entry.getValue();
                    if (value3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.alibaba.fastjson.JSONArray");
                    }
                    aVar.b((JSONArray) value3, arrayList);
                }
            }
        } else if (obj instanceof JSONArray) {
            for (Object obj2 : (Iterable) obj) {
                kotlin.jvm.internal.i.e(obj2, "innerData");
                aVar.b(obj2, arrayList);
            }
        }
        return arrayList;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "894520574") ? (String) iSurgeon.surgeon$dispatch("894520574", new Object[]{this}) : "dxRender";
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1950346070") ? (String) iSurgeon.surgeon$dispatch("-1950346070", new Object[]{this}) : b;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-46007546") ? (String) iSurgeon.surgeon$dispatch("-46007546", new Object[]{this}) : c;
    }

    public final void f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49372660")) {
            iSurgeon.surgeon$dispatch("-49372660", new Object[]{this, str});
        } else {
            b = str;
        }
    }

    public final void g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308561768")) {
            iSurgeon.surgeon$dispatch("-1308561768", new Object[]{this, str});
        } else {
            c = str;
        }
    }
}
