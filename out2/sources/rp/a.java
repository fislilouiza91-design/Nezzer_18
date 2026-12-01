package rp;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.pojo.PageCSSConfig;
import com.aliexpress.adc.config.AdcConfigManager;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nCSSPreloadInjector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSSPreloadInjector.kt\ncom/aliexpress/adc/adapter/inject/preload/CSSPreloadInjector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1855#2,2:91\n*S KotlinDebug\n*F\n+ 1 CSSPreloadInjector.kt\ncom/aliexpress/adc/adapter/inject/preload/CSSPreloadInjector\n*L\n76#1:91,2\n*E\n"})
public final class a extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // rp.c
    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1778691643") ? ((Boolean) iSurgeon.surgeon$dispatch("-1778691643", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_css_preload", true);
    }

    @Override // rp.c
    @Nullable
    public final h e(@NotNull com.aliexpress.adc.cache.upr.config.b bVar, @NotNull com.aliexpress.adc.cache.upr.config.c cVar, @Nullable e eVar) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879787116")) {
            return (h) iSurgeon.surgeon$dispatch("-879787116", new Object[]{this, bVar, cVar, eVar});
        }
        kotlin.jvm.internal.i.f(cVar, "requestPage");
        PageCSSConfig pageCSSConfigC = bVar.c(cVar);
        com.aliexpress.adc.utils.d.c("CSSPreloadInjector", "pageCssConfig:: " + pageCSSConfigC);
        if (pageCSSConfigC == null || !pageCSSConfigC.isValid()) {
            d("[inject css]: pageCssConfig == null");
            return null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "839208317")) {
            string = (String) iSurgeon2.surgeon$dispatch("839208317", new Object[]{this, pageCSSConfigC});
        } else {
            List<PageCSSConfig.ModuleConfigResult> modules = pageCSSConfigC.getModules();
            JSONObject jSONObject = new JSONObject();
            for (PageCSSConfig.ModuleConfigResult moduleConfigResult : modules) {
                if (!TextUtils.isEmpty(moduleConfigResult.getModulePath()) && !TextUtils.isEmpty(moduleConfigResult.getContent())) {
                    jSONObject.put(moduleConfigResult.getModulePath(), moduleConfigResult.getContent());
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("\n        !function(cssList, cssObj) {\n            window.addEventListener(\"onRenderStart\", function() {\n                console.log(\"[inject css]: process onRenderStart start\");\n                reportPerformanceData('cfCssLoadStart');\n        \n                const fragment=document.createDocumentFragment();\n                for(const id of cssList) {\n                    const style=document.createElement('style');\n                    style.id=id;\n                    style.innerHTML=cssObj[id];\n                    fragment.appendChild(style);\n                }\n                const head=document.head||document.getElementsByTagName('head')[0];\n                head.appendChild(fragment);\n\n                window.adc.config.defineCssModules=cssList;\n                window.css_cache_modules=window.adc.config.defineCssModules;\n                \n                reportPerformanceData('cfCssLoadEnd');\n                console.log(\"[inject css]: process onRenderStart end\");\n            })\n        }\n    (" + pageCSSConfigC.getModuleArray().toJSONString() + ", " + jSONObject.toJSONString() + ");");
            sb.append("console.log('[inject css] success');");
            string = sb.toString();
            kotlin.jvm.internal.i.e(string, "StringBuilder().apply {\n…);\")\n        }.toString()");
            d("[inject css]: cssObj = " + jSONObject);
            d("[inject css]: cssFunctionScript = ".concat(string));
        }
        d("[inject css]: evaluate start");
        h hVar = new h(string, pageCSSConfigC.getModuleUrlPaths(), (List) null, 12);
        d("[inject css]: evaluate end");
        return hVar;
    }
}
