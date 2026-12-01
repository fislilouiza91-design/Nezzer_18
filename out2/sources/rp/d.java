package rp;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.pojo.JSServiceResult;
import com.aliexpress.adc.cache.upr.pojo.PageConfigResult;
import com.aliexpress.adc.config.AdcConfigManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nJSModuleInjector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JSModuleInjector.kt\ncom/aliexpress/adc/adapter/inject/preload/JSModuleInjector\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,117:1\n215#2,2:118\n215#2,2:120\n*S KotlinDebug\n*F\n+ 1 JSModuleInjector.kt\ncom/aliexpress/adc/adapter/inject/preload/JSModuleInjector\n*L\n65#1:118,2\n69#1:120,2\n*E\n"})
public final class d extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // rp.c
    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-700775050")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-700775050", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // rp.c
    @Nullable
    public final h e(@NotNull com.aliexpress.adc.cache.upr.config.b bVar, @NotNull com.aliexpress.adc.cache.upr.config.c cVar, @Nullable e eVar) {
        e eVar2;
        PageConfigResult pageConfigResultA;
        char c;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-937233659")) {
            return (h) iSurgeon.surgeon$dispatch("-937233659", new Object[]{this, bVar, cVar, eVar});
        }
        kotlin.jvm.internal.i.f(cVar, "requestPage");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1703241942")) {
            eVar2 = (e) iSurgeon2.surgeon$dispatch("-1703241942", new Object[]{this, cVar, bVar, eVar});
        } else if (eVar != null) {
            eVar2 = eVar;
        } else {
            JSServiceResult jSServiceResultB = bVar.b(cVar);
            eVar2 = (jSServiceResultB == null || !jSServiceResultB.isValid()) ? null : new e(jSServiceResultB.getModulePaths(), jSServiceResultB.getNames(), jSServiceResultB.getDefineJsModulesMap());
        }
        if (eVar2 == null || (pageConfigResultA = bVar.a(cVar, eVar2.b(), eVar2.c(), true)) == null || !pageConfigResultA.isValid()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(eVar2.b());
        arrayList.addAll(pageConfigResultA.getModuleUrlPaths());
        String jsContent = pageConfigResultA.getJsContent();
        boolean fullJsModules = pageConfigResultA.getFullJsModules();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1067675407")) {
            string = (String) iSurgeon3.surgeon$dispatch("1067675407", new Object[]{this, arrayList, jsContent, Boolean.valueOf(fullJsModules)});
            c = 3;
        } else {
            StringBuilder sb = new StringBuilder();
            a("cfModuleStart", sb);
            sb.append(jsContent + ';');
            JSONArray jSONArray = new JSONArray();
            jSONArray.addAll(arrayList);
            String jSONString = jSONArray.toJSONString();
            sb.append("window.adc.config.defineJsModules=" + jSONString + ';');
            sb.append("window.page_cache_modules=window.adc.config.defineJsModules;");
            a("cfModuleEnd", sb);
            a("cfRequireStart", sb);
            StringBuilder sb2 = new StringBuilder("window.adc.config.enablePreRequire=");
            c = 3;
            sb2.append(AdcConfigManager.a.e("enable_require_preload", true));
            sb2.append(';');
            sb.append(sb2.toString());
            a("cfRequireEnd", sb);
            sb.append("window.adc.config.isJsModulesFull=" + fullJsModules + ';');
            StringBuilder sb3 = new StringBuilder("inject modules: ");
            sb3.append(jSONString);
            d(sb3.toString());
            string = sb.toString();
            kotlin.jvm.internal.i.e(string, "result.toString()");
        }
        StringBuilder sb4 = new StringBuilder(string);
        Map<String, String> mapA = eVar2.a();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1246601035")) {
            Object[] objArr = new Object[4];
            objArr[0] = this;
            objArr[1] = sb4;
            objArr[2] = pageConfigResultA;
            objArr[c] = mapA;
            iSurgeon4.surgeon$dispatch("-1246601035", objArr);
        } else {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : pageConfigResultA.getDefineJsModulesMap().entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, String> entry2 : mapA.entrySet()) {
                jSONObject.put(entry2.getKey(), entry2.getValue());
            }
            sb4.append(";window.adc.config.defineJsModulesMap=" + JSON.toJSONString(jSONObject) + ';');
        }
        String string2 = sb4.toString();
        kotlin.jvm.internal.i.e(string2, "contentBuilder.toString()");
        return new h(string2, arrayList, (List) null, 12);
    }
}
