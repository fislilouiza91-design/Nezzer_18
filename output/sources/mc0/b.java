package mc0;

import android.net.Uri;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.config.IAppConfig;
import java.util.HashMap;
import java.util.Map;
import ke.i;
import y51.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f61787a;

    static {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zIsDebug = false;
        if (InstrumentAPI.support(iSurgeon, "-1436275742")) {
            zIsDebug = ((Boolean) iSurgeon.surgeon$dispatch("-1436275742", new Object[0])).booleanValue();
        } else {
            IAppConfig iAppConfigA = c.b().a();
            if (iAppConfigA != null) {
                zIsDebug = iAppConfigA.isDebug();
            }
        }
        f61787a = zIsDebug;
    }

    public static void a(h hVar, final long j12, final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-963016182")) {
            iSurgeon.surgeon$dispatch("-963016182", new Object[]{hVar, Long.valueOf(j12), str});
            return;
        }
        if (hVar == null) {
            return;
        }
        final HashMap map = new HashMap();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "665503341")) {
            iSurgeon2.surgeon$dispatch("665503341", new Object[]{map, hVar});
        } else {
            map.put("deviceId", ne.a.c(com.aidc.immortal.a.f8351a));
            String url = hVar.getUrl();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-294103836")) {
                url = (String) iSurgeon3.surgeon$dispatch("-294103836", new Object[]{url});
            } else if (!TextUtils.isEmpty(url)) {
                try {
                    url = Uri.parse(url).buildUpon().clearQuery().build().toString();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            map.put("simpleUrl", url);
            map.put("url", hVar.getUrl());
            map.put("adid", i.f57705i);
            map.put("ua", hVar.getUserAgentString());
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        hVar.evaluateJavascript("(function(){function detectWhiteScreen(containerQuerySelector){try{const domResult=detectDom(containerQuerySelector);const rectResult=detectRect(containerQuerySelector);const timing=window.performance.timing;const performanceTiming=!!timing?timing.toJSON():{};for(var key in performanceTiming){performanceTiming[key]=performanceTiming[key].toString()}var htmlDownloadPeriod=0;var domReadyPeriod=0;var pageLoadPeriod=0;if(!!timing){if(timing.responseEnd>0&&timing.fetchStart>0){htmlDownloadPeriod=timing.responseEnd-timing.fetchStart}if(timing.domContentLoadedEventStart>0&&timing.navigationStart>0){domReadyPeriod=timing.domContentLoadedEventEnd-timing.navigationStart}if(timing.loadEventEnd>0&&timing.navigationStart>0){pageLoadPeriod=timing.loadEventEnd-timing.navigationStart}}return{...rectResult,...domResult,isWhite:domResult.isWhite||rectResult.isWhite,...performanceTiming,htmlDownloadPeriod,domReadyPeriod,pageLoadPeriod}}catch(e){return{c1:'EXCEPTION',c2:containerQuerySelector,c3:e.toString()}}}function detectDom(containerQuerySelector){const containerNode=document.querySelector(containerQuerySelector);const domArr=containerNode!=null?containerNode.querySelectorAll('*:not(script):not(noscript):not(link):not(style)'):[];if(Array.from(domArr).length<=5){return{isWhite:true,c1:'DOM',c2:containerQuerySelector,c3:Array.from(domArr).length,c4:'',c5:'',}}else{return{isWhite:false,}}}function detectRect(containerQuerySelector){const containerNode=document.querySelector(containerQuerySelector);const rect=containerNode!=null?containerNode.getBoundingClientRect():{height:0,width:0,};if(rect.height<50||rect.width<50){return{isWhite:true,c1:'RECT',c2:containerQuerySelector,c3:`${rect.height}*${rect.width}`,c4:'',c5:'',}}else{return{isWhite:false,}}}return detectWhiteScreen('body')})();", new ValueCallback() { // from class: mc0.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                HashMap map2 = map;
                try {
                    for (Map.Entry<String, Object> entry : JSON.parseObject((String) obj).entrySet()) {
                        if (entry != null && entry.getKey() != null) {
                            map2.put(entry.getKey(), entry.getValue().toString());
                        }
                    }
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
                long j13 = j12;
                map2.put("pageStayTime", String.valueOf(j13 > 0 ? System.currentTimeMillis() - j13 : 0L));
                map2.put("evaluateJSTime", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                String str2 = str;
                if (!TextUtils.isEmpty(str2)) {
                    map2.put("h5bizType", str2);
                }
                if (b.f61787a) {
                    map2.toString();
                }
                i.u("event_detect_performance_and_white_screen", map2);
            }
        });
    }
}
