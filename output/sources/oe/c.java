package oe;

import android.webkit.WebSettings;
import android.webkit.WebView;
import com.aliexpress.service.utils.x;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.DataflowMonitorModel;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    public static void a(WebView webView, HashMap<String, String> map) {
        WebSettings settings = webView.getSettings();
        String str = map.get("useragent");
        if (x.f(str)) {
            settings.setUserAgentString(str);
        }
        if (x.f(map.get("javascript"))) {
            settings.setJavaScriptEnabled(true);
        }
        String str2 = map.get("zoomdensity");
        if (x.f(str2)) {
            if (str2.equalsIgnoreCase("far")) {
                settings.setDefaultZoom(WebSettings.ZoomDensity.FAR);
            } else if (str2.equalsIgnoreCase("medium")) {
                settings.setDefaultZoom(WebSettings.ZoomDensity.MEDIUM);
            } else if (str2.equalsIgnoreCase(DataflowMonitorModel.METHOD_NAME_CLOSE)) {
                settings.setDefaultZoom(WebSettings.ZoomDensity.CLOSE);
            }
        }
        String str3 = map.get("domstorage");
        if (x.f(str3) && str3.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            settings.setDomStorageEnabled(true);
        }
        String str4 = map.get("cachemode");
        if (x.f(str4)) {
            if (str4.equalsIgnoreCase("default")) {
                settings.setCacheMode(-1);
            } else if (str4.equalsIgnoreCase("normal")) {
                settings.setCacheMode(0);
            } else if (str4.equalsIgnoreCase("nocacheelsenetwork")) {
                settings.setCacheMode(1);
            } else if (str4.equalsIgnoreCase("nocache")) {
                settings.setCacheMode(2);
            } else if (str4.equalsIgnoreCase("cacheonly")) {
                settings.setCacheMode(3);
            }
        }
        String str5 = map.get("supportzoom");
        if (x.f(str5) && str5.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            settings.setSupportZoom(true);
        }
        String str6 = map.get("usewideviewport");
        if (x.f(str6) && str6.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            settings.setUseWideViewPort(true);
        }
        String str7 = map.get("overviewmode");
        if (x.f(str7) && str7.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            settings.setLoadWithOverviewMode(true);
        }
        map.get("appcache");
    }
}
