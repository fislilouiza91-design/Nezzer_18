package rp;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.pojo.JSServiceResult;
import com.aliexpress.adc.config.AdcConfigManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // rp.c
    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1510400181")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1510400181", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // rp.c
    @Nullable
    public final h e(@NotNull com.aliexpress.adc.cache.upr.config.b bVar, @NotNull com.aliexpress.adc.cache.upr.config.c cVar, @Nullable e eVar) {
        String jsContent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1193598874")) {
            return (h) iSurgeon.surgeon$dispatch("1193598874", new Object[]{this, bVar, cVar, eVar});
        }
        kotlin.jvm.internal.i.f(cVar, "requestPage");
        JSServiceResult jSServiceResultB = bVar.b(cVar);
        if (jSServiceResultB == null || (jsContent = jSServiceResultB.getJsContent()) == null || TextUtils.isEmpty(jsContent) || !jSServiceResultB.isValid()) {
            return null;
        }
        StringBuilder sb = new StringBuilder("window.preloadPerf={};function reportPerformanceData(key){window.preloadPerf[key]=new Date().getTime()};window.addEventListener('load',function(){if(window.WindVane&&Object.keys(window.preloadPerf).length!==0){window.WindVane.call('AEWVAdcPerformance','update',window.preloadPerf,function(e){},function(e){})}});");
        if (AdcConfigManager.a.e("enable_cache_cookie", false)) {
            sb.append("const originalCookieDescriptor=Object.getOwnPropertyDescriptor(Document.prototype,'cookie');const originalGetter=originalCookieDescriptor.get;const originalSetter=originalCookieDescriptor.set;var ae_adc_cache_cookie=document.cookie;var cache_times=0;Object.defineProperty(document,'cookie',{ get:function(){if(ae_adc_cache_cookie==undefined||ae_adc_cache_cookie===''){return originalGetter.call(document)}else{return ae_adc_cache_cookie}}, set:function(value){return originalSetter.call(document,value)}});window.addEventListener('load',function(){var intervalId=this.setInterval(()=>{if(cache_times<=2){ae_adc_cache_cookie=document.cookie}else{this.clearInterval(intervalId);ae_adc_cache_cookie=''}cache_times++},2000)});");
        }
        a("cfServiceStart", sb);
        sb.append(jsContent);
        sb.append("console.log('[inject js service] success');");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1103990618")) {
            iSurgeon2.surgeon$dispatch("1103990618", new Object[]{this, sb, jSServiceResultB});
        } else {
            JSONArray jSONArray = new JSONArray();
            jSONArray.addAll(jSServiceResultB.getModulePaths());
            sb.append("window.adc.config.defineJsModules=" + jSONArray.toJSONString() + ';');
            sb.append("window.page_cache_modules=window.adc.config.defineJsModules;");
        }
        a("cfServiceEnd", sb);
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "builder.toString()");
        return new h(string, jSServiceResultB.getModulePaths(), jSServiceResultB.getNames(), 8);
    }
}
