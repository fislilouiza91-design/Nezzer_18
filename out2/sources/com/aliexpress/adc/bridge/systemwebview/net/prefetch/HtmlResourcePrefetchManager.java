package com.aliexpress.adc.bridge.systemwebview.net.prefetch;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.w;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.concurrent.ConcurrentHashMap;
import k0.g;
import kotlin.collections.r;
import kotlin.e;
import kotlin.f;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xp.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HtmlResourcePrefetchManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final HtmlResourcePrefetchManager a = new HtmlResourcePrefetchManager();

    @NotNull
    public static final b b = new b("(function(f){try{if(f.__windvane__.nativeCall){var h=f.__windvane__||(f.__windvane__={});var c=\"wvapi:\"+(Math.floor(Math.random()*(1<<16))),a=0,b={},g=function(j){if(j&&typeof j==\"string\"){try{return JSON.parse(j)}catch(i){return{ret:\"HY_RESULT_PARSE_ERROR\"}}}else{return j||{}}};h.call=function(i,m,l,e,k){if(typeof l!=\"function\"){l=null}if(typeof e!=\"function\"){e=null}var j=c+(a++);b[j]={s:l,f:e,};if(k>0){b[j].t=setTimeout(function(){h.onFailure(j,{ret:\"HY_TIMEOUT\"})},k)}if(!m){m={}}if(typeof m!=\"string\"){m=JSON.stringify(m)}f.__windvane__.nativeCall(i,m,j,location.href)};h.find=function(i,j){var e=b[i]||{};if(e.t){clearTimeout(e.t);delete e.t}if(!j){delete b[i]}return e};h.onSuccess=function(j,e,k){var i=h.find(j,k).s;if(i){i(g(e))}};h.onFailure=function(j,e){var i=h.find(j,false).f;if(i){i(g(e))}}}}catch(d){}})(window);");

    @NotNull
    public static final ConcurrentHashMap<String, com.aliexpress.adc.bridge.systemwebview.net.adapter.b> c = new ConcurrentHashMap<>();

    @NotNull
    public static final e d = f.b(new a<aq.b>() { // from class: com.aliexpress.adc.bridge.systemwebview.net.prefetch.HtmlResourcePrefetchManager$mNetService$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final aq.b m9invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "410839800") ? (aq.b) iSurgeon.surgeon$dispatch("410839800", new Object[]{this}) : new aq.b();
        }
    });

    @NotNull
    public static final e e = f.b(new a<aq.a>() { // from class: com.aliexpress.adc.bridge.systemwebview.net.prefetch.HtmlResourcePrefetchManager$mAliNetService$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final aq.a m8invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "592614079") ? (aq.a) iSurgeon.surgeon$dispatch("592614079", new Object[]{this}) : new aq.a();
        }
    });

    public final String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-747791100") ? (String) iSurgeon.surgeon$dispatch("-747791100", new Object[]{this, str}) : w.a.c(str, r.i(new String[]{"_launchTID"}), true);
    }

    @Nullable
    public final com.aliexpress.adc.bridge.systemwebview.net.adapter.b b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189453868")) {
            return (com.aliexpress.adc.bridge.systemwebview.net.adapter.b) iSurgeon.surgeon$dispatch("-1189453868", new Object[]{this, str});
        }
        String strA = a(str);
        d.A("HtmlResourcePrefetchManager getPrefetchData " + strA + ' ');
        return c.remove(strA);
    }

    public final void c(@NotNull String str, boolean z) {
        com.aliexpress.adc.bridge.systemwebview.net.adapter.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "825811385")) {
            iSurgeon.surgeon$dispatch("825811385", new Object[]{this, str, null, "ADC", Boolean.valueOf(z)});
            return;
        }
        String strA = a(str);
        ConcurrentHashMap<String, com.aliexpress.adc.bridge.systemwebview.net.adapter.b> concurrentHashMap = c;
        if (concurrentHashMap.contains(strA)) {
            return;
        }
        zp.a aVar2 = new zp.a(z ? b.b(str) : InitSecurityBridge.BLANK_STRING, "ADC", new g());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "21742514")) {
            aVar = (com.aliexpress.adc.bridge.systemwebview.net.adapter.a) iSurgeon2.surgeon$dispatch("21742514", new Object[]{this, str});
        } else if (er.a.O(str)) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            aVar = InstrumentAPI.support(iSurgeon3, "538796933") ? (com.aliexpress.adc.bridge.systemwebview.net.adapter.a) iSurgeon3.surgeon$dispatch("538796933", new Object[]{this}) : (com.aliexpress.adc.bridge.systemwebview.net.adapter.a) d.getValue();
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            aVar = InstrumentAPI.support(iSurgeon4, "-2065080307") ? (com.aliexpress.adc.bridge.systemwebview.net.adapter.a) iSurgeon4.surgeon$dispatch("-2065080307", new Object[]{this}) : (com.aliexpress.adc.bridge.systemwebview.net.adapter.a) e.getValue();
        }
        com.aliexpress.adc.bridge.systemwebview.net.adapter.b bVarB = aVar.b(str, null, aVar2);
        d.A("HtmlResourcePrefetchManager save " + strA);
        concurrentHashMap.put(strA, bVarB);
    }
}
