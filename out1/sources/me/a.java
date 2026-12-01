package me;

import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.aliexpress.service.utils.x;
import com.uc.webview.export.WebSettings;
import com.uc.webview.export.WebView;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static void a(WebView webView, HashMap<String, String> map) {
        WebSettings settings = webView.getSettings();
        String str = map.get("useragent");
        if (x.f(str)) {
            settings.setUserAgentString(str);
        }
        if (x.f(map.get("javascript"))) {
            settings.setJavaScriptEnabled(true);
        }
        String str2 = map.get("domstorage");
        if (x.f(str2) && str2.equalsIgnoreCase("true")) {
            settings.setDomStorageEnabled(true);
        }
        String str3 = map.get("cachemode");
        if (x.f(str3)) {
            if (str3.equalsIgnoreCase("default")) {
                settings.setCacheMode(-1);
            } else if (str3.equalsIgnoreCase(AHETabItemWidgetNode.TYPE_NORMAL)) {
                settings.setCacheMode(0);
            } else if (str3.equalsIgnoreCase("nocacheelsenetwork")) {
                settings.setCacheMode(1);
            } else if (str3.equalsIgnoreCase("nocache")) {
                settings.setCacheMode(2);
            } else if (str3.equalsIgnoreCase("cacheonly")) {
                settings.setCacheMode(3);
            }
        }
        String str4 = map.get("supportzoom");
        if (x.f(str4) && str4.equalsIgnoreCase("true")) {
            settings.setSupportZoom(true);
        }
        String str5 = map.get("usewideviewport");
        if (x.f(str5) && str5.equalsIgnoreCase("true")) {
            settings.setUseWideViewPort(true);
        }
        String str6 = map.get("overviewmode");
        if (x.f(str6) && str6.equalsIgnoreCase("true")) {
            settings.setLoadWithOverviewMode(true);
        }
        String str7 = map.get("appcache");
        if (x.f(str7)) {
            if (str7.equalsIgnoreCase("true")) {
                settings.setAppCacheEnabled(true);
            } else if (str7.equalsIgnoreCase("false")) {
                settings.setAppCacheEnabled(false);
            }
        }
        String str8 = map.get("appcachepath");
        if (x.f(str8)) {
            settings.setAppCachePath(str8);
        }
    }
}
