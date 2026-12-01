package sp;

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
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rp.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nReactJSModuleInjector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReactJSModuleInjector.kt\ncom/aliexpress/adc/adapter/inject/preload/react/ReactJSModuleInjector\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,122:1\n215#2,2:123\n215#2,2:125\n*S KotlinDebug\n*F\n+ 1 ReactJSModuleInjector.kt\ncom/aliexpress/adc/adapter/inject/preload/react/ReactJSModuleInjector\n*L\n70#1:123,2\n74#1:125,2\n*E\n"})
public final class a extends rp.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // rp.c
    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "26987282")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("26987282", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // rp.c
    @Nullable
    public final h e(@NotNull com.aliexpress.adc.cache.upr.config.b bVar, @NotNull com.aliexpress.adc.cache.upr.config.c cVar, @Nullable rp.e eVar) {
        rp.e eVar2;
        List<String> listB;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-731991647")) {
            return (h) iSurgeon.surgeon$dispatch("-731991647", new Object[]{this, bVar, cVar, eVar});
        }
        i.f(cVar, "requestPage");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-162109754")) {
            eVar2 = (rp.e) iSurgeon2.surgeon$dispatch("-162109754", new Object[]{this, cVar, bVar, eVar});
        } else if (eVar != null) {
            eVar2 = eVar;
        } else {
            JSServiceResult jSServiceResultB = bVar.b(cVar);
            eVar2 = (jSServiceResultB == null || !jSServiceResultB.isValid()) ? null : new rp.e(jSServiceResultB.getModulePaths(), jSServiceResultB.getNames(), jSServiceResultB.getDefineJsModulesMap());
        }
        if (eVar2 != null) {
            if (eVar == null || (listB = eVar.b()) == null) {
                listB = EmptyList.INSTANCE;
            }
            PageConfigResult pageConfigResultA = bVar.a(cVar, listB, eVar2.c(), false);
            if (pageConfigResultA != null && pageConfigResultA.isValid()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(eVar2.b());
                arrayList.addAll(pageConfigResultA.getModuleUrlPaths());
                String jsContent = pageConfigResultA.getJsContent();
                boolean fullJsModules = pageConfigResultA.getFullJsModules();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "842321651")) {
                    string = (String) iSurgeon3.surgeon$dispatch("842321651", new Object[]{this, arrayList, jsContent, Boolean.valueOf(fullJsModules)});
                } else {
                    StringBuilder sb = new StringBuilder();
                    a("cfModuleStart", sb);
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.addAll(arrayList);
                    String jSONString = jSONArray.toJSONString();
                    sb.append("window.adc.config.defineJsModules=" + jSONString + ';');
                    sb.append("window.page_cache_modules=window.adc.config.defineJsModules;");
                    a("cfModuleEnd", sb);
                    a("cfRequireStart", sb);
                    sb.append("window.adc.config.enablePreRequire=" + AdcConfigManager.a.e("enable_react_require_preload", false) + ';');
                    a("cfRequireEnd", sb);
                    sb.append("window.adc.config.isJsModulesFull=" + fullJsModules + ';');
                    StringBuilder sb2 = new StringBuilder("inject modules: ");
                    sb2.append(jSONString);
                    d(sb2.toString());
                    string = sb.toString();
                    i.e(string, "result.toString()");
                }
                StringBuilder sb3 = new StringBuilder(string);
                Map<String, String> mapA = eVar2.a();
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-578073519")) {
                    iSurgeon4.surgeon$dispatch("-578073519", new Object[]{this, sb3, pageConfigResultA, mapA});
                } else {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, String> entry : pageConfigResultA.getDefineJsModulesMap().entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    for (Map.Entry<String, String> entry2 : mapA.entrySet()) {
                        jSONObject.put(entry2.getKey(), entry2.getValue());
                    }
                    sb3.append(";window.adc.config.defineJsModulesMap=" + JSON.toJSONString(jSONObject) + ';');
                }
                sb3.append(";console.log('[inject js module] success');");
                String string2 = sb3.toString();
                i.e(string2, "contentBuilder.toString()");
                return new h(string2, (List<String>) arrayList, (List<String>) EmptyList.INSTANCE, pageConfigResultA.getModuleUrlPaths());
            }
        }
        return null;
    }
}
