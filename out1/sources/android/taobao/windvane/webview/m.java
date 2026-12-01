package android.taobao.windvane.webview;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.taobao.windvane.extra.uc.w;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import c1.p;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import q0.o;
import q0.r;
import y.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class m extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f602c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WebViewClient f603d = null;

    public class a implements ValueCallback<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f604a;

        public a(String str) {
            this.f604a = str;
        }

        @Override // android.webkit.ValueCallback
        public final void onReceiveValue(String str) {
            String str2 = str;
            if (o.getPerformanceMonitor() != null) {
                r performanceMonitor = o.getPerformanceMonitor();
                String str3 = this.f604a;
                performanceMonitor.didPagePerformanceInfo(str3, str2);
                o.getPerformanceMonitor().didPageFinishLoadAtTime(str3, m.this.f602c);
            }
        }
    }

    public class b implements ValueCallback<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVWebView f606a;

        public b(WVWebView wVWebView) {
            this.f606a = wVWebView;
        }

        @Override // android.webkit.ValueCallback
        public final void onReceiveValue(String str) {
            c1.n.f();
            if ("false".equals(str)) {
                this.f606a.loadUrl("javascript:(function(f){try{if(f.__windvane__.nativeCall){var h=f.__windvane__||(f.__windvane__={});var c=\"wvapi:\"+(Math.floor(Math.random()*(1<<16))),a=0,b={},g=function(j){if(j&&typeof j==\"string\"){try{return JSON.parse(j)}catch(i){return{ret:\"HY_RESULT_PARSE_ERROR\"}}}else{return j||{}}};h.call=function(i,m,l,e,k){if(typeof l!=\"function\"){l=null}if(typeof e!=\"function\"){e=null}var j=c+(a++);b[j]={s:l,f:e,};if(k>0){b[j].t=setTimeout(function(){h.onFailure(j,{ret:\"HY_TIMEOUT\"})},k)}if(!m){m={}}if(typeof m!=\"string\"){m=JSON.stringify(m)}f.__windvane__.nativeCall(i,m,j,location.href)};h.find=function(i,j){var e=b[i]||{};if(e.t){clearTimeout(e.t);delete e.t}if(!j){delete b[i]}return e};h.onSuccess=function(j,e,k){var i=h.find(j,k).s;if(i){i(g(e))}};h.onFailure=function(j,e){var i=h.find(j,false).f;if(i){i(g(e))}}}}catch(d){}})(window);");
            }
        }
    }

    public m(Context context) {
        this.f600a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        c1.n.f();
        this.f602c = System.currentTimeMillis();
        if (!this.f601b && webView.getVisibility() == 4) {
            this.f601b = false;
            webView.setVisibility(0);
        }
        super.onPageFinished(webView, str);
        if (webView instanceof WVWebView) {
            ((WVWebView) webView).setCurrentUrl(str, "onPageFinished");
        }
        if (webView instanceof h) {
            h hVar = (h) webView;
            z0.d.c().e(1002, hVar, str, new Object[0]);
            p0.a.b().a(hVar, str);
        }
        WVWebView wVWebView = (WVWebView) webView;
        if (c1.n.e()) {
            c1.n.i();
        }
        wVWebView.onMessage(401, null);
        wVWebView.fireEvent("WindVaneReady", "{'version':'8.5.0'}");
        wVWebView.evaluateJavascript("(function(p){if(!p||!p.timing)return;var t=p.timing,s=t.navigationStart,sc=t.secureConnectionStart,dc=t.domComplete,lee=t.loadEventEnd;return JSON.stringify({dns:t.domainLookupEnd-t.domainLookupStart,c:t.connectEnd-t.connectStart,scs:sc>0?sc-s:0,req:t.requestStart-s,rps:t.responseStart-s,rpe:t.responseEnd-s,dl:t.domLoading-s,dcl:t.domContentLoadedEventEnd-s,dc:dc>0?dc-s:0,lee:lee>0?lee-s:0})})(window.performance)", new a(str));
        wVWebView.evaluateJavascript("javascript:(function(f){if(f.__windvane__.call) return true; else return false})(window)", new b(wVWebView));
        WebViewClient webViewClient = this.f603d;
        if (webViewClient != null) {
            webViewClient.onPageFinished(webView, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f601b = false;
        if (webView instanceof h) {
            z0.d.c().e(1001, (h) webView, str, bitmap);
        }
        if (c1.n.e()) {
            c1.n.f();
        }
        ((WVWebView) webView).onMessage(400, null);
        if (o.getPerformanceMonitor() != null) {
            o.getPerformanceMonitor().didPageStartLoadAtTime(str, System.currentTimeMillis());
        }
        WVJsBridge.getInstance().tryToRunTailBridges();
        WebViewClient webViewClient = this.f603d;
        if (webViewClient != null) {
            webViewClient.onPageStarted(webView, str, bitmap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        if (c1.n.e()) {
            c1.n.g();
        }
        if ((webView instanceof h) && z0.d.c().e(GdmRequestException.CODE_IO_EXCEPTION, (h) webView, str2, Integer.valueOf(i10), str, str2).f17366a) {
            return;
        }
        String url = webView.getUrl();
        if (url == null || url.equals(str2)) {
            HashMap map = new HashMap(2);
            map.put("cause", str + " [" + i10 + "]");
            map.put("url", str2);
            ((WVWebView) webView).onMessage(402, map);
            this.f601b = true;
            webView.setVisibility(4);
        }
        if (o.getErrorMonitor() != null) {
            q0.d errorMonitor = o.getErrorMonitor();
            if (url == null) {
                url = str2;
            }
            errorMonitor.didOccurNativeError(url, i10, str);
        }
        WebViewClient webViewClient = this.f603d;
        if (webViewClient != null) {
            webViewClient.onReceivedError(webView, i10, str, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    @SuppressLint({"NewApi"})
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String string = sslError.toString();
        if (c1.n.e()) {
            sslError.getUrl();
            c1.n.g();
        }
        String url = webView.getUrl();
        if (webView instanceof h) {
            z0.d.c().e(1006, (h) webView, url, string);
        }
        if (o.getErrorMonitor() != null) {
            o.getErrorMonitor().didOccurNativeError(url, 1006, string);
        }
        WebViewClient webViewClient = this.f603d;
        if (webViewClient != null) {
            webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
        } else {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fb  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    @TargetApi(11)
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        String str2;
        n nVar;
        if (webView instanceof h) {
            z0.c cVarE = z0.d.c().e(GdmRequestException.CODE_JSONPROCESS_EXCEPTION, (h) webView, str, new Object[0]);
            if (cVarE.f17366a && (nVar = cVarE.f17367b) != null) {
                if (c1.n.e()) {
                    c1.n.a();
                }
                WebResourceResponse webResourceResponse = new WebResourceResponse(nVar.f607a, nVar.f608b, nVar.f609c);
                Map<String, String> map = nVar.f610d;
                if (map != null) {
                    try {
                        if (!q.a(str) || map.containsKey("Access-Control-Allow-Origin")) {
                            webResourceResponse.setResponseHeaders(map);
                            return webResourceResponse;
                        }
                        HashMap map2 = new HashMap();
                        map2.putAll(map);
                        map2.put("Access-Control-Allow-Origin", "*");
                        webResourceResponse.setResponseHeaders(map2);
                        c1.n.h();
                        return webResourceResponse;
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                } else if (q.a(str)) {
                    HashMap map3 = new HashMap();
                    map3.put("Access-Control-Allow-Origin", "*");
                    webResourceResponse.setResponseHeaders(map3);
                }
                return webResourceResponse;
            }
        }
        android.taobao.windvane.cache.a.b().getClass();
        if (android.taobao.windvane.cache.a.d(str)) {
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(new File(android.taobao.windvane.cache.a.b().a(true) + File.separator + c1.d.b(p.d(str))));
                try {
                    WebResourceResponse webResourceResponse2 = new WebResourceResponse("image/png", "UTF-8", fileInputStream2);
                    HashMap map4 = new HashMap();
                    map4.put("Access-Control-Allow-Origin", "*");
                    webResourceResponse2.setResponseHeaders(map4);
                    return webResourceResponse2;
                } catch (Exception unused) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    android.taobao.windvane.cache.e.a().getClass();
                    "shouldInterceptRequest : ".concat(str);
                    c1.n.f();
                    if (o.getPerformanceMonitor() != null) {
                        str2 = str;
                        o.getPerformanceMonitor().didGetResourceStatusCode(str2, 0, 1, null, null);
                    } else {
                        str2 = str;
                    }
                    WebViewClient webViewClient = this.f603d;
                    return webViewClient != null ? webViewClient.shouldInterceptRequest(webView, str2) : super.shouldInterceptRequest(webView, str2);
                }
            } catch (Exception unused3) {
            }
        }
        android.taobao.windvane.cache.e.a().getClass();
        "shouldInterceptRequest : ".concat(str);
        c1.n.f();
        if (o.getPerformanceMonitor() != null) {
            str2 = str;
            o.getPerformanceMonitor().didGetResourceStatusCode(str2, 0, 1, null, null);
        } else {
            str2 = str;
        }
        WebViewClient webViewClient2 = this.f603d;
        if (webViewClient2 != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (p.a(str) && q.b(str)) {
            String str2 = y.l.a().f17022a;
            if (!TextUtils.isEmpty(str2)) {
                webView.loadUrl(str2);
                return true;
            }
            HashMap map = new HashMap(2);
            map.put("cause", "ACCESS_FORBIDDEN");
            map.put("url", str);
            ((WVWebView) webView).onMessage(402, map);
            return true;
        }
        if (c1.n.e()) {
            c1.n.i();
        }
        if (!(webView instanceof h) || !z0.d.c().e(1003, (h) webView, str, new Object[0]).f17366a) {
            if (!str.startsWith(w.SCHEME_MAILTO) && !str.startsWith(w.SCHEME_TEL)) {
                try {
                    if (webView instanceof h) {
                        Map<String, Pattern> map2 = b1.a.f4461a;
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                    c1.n.g();
                }
                Map<String, Pattern> map3 = b1.a.f4461a;
                if (webView instanceof WVWebView) {
                    ((WVWebView) webView).setCurrentUrl(str, "shouldOverrideUrlLoading");
                }
                "shouldOverrideUrlLoading : ".concat(str);
                c1.n.f();
                WebViewClient webViewClient = this.f603d;
                if (webViewClient != null) {
                    return webViewClient.shouldOverrideUrlLoading(webView, str);
                }
                return false;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                this.f600a.startActivity(intent);
                return true;
            } catch (ActivityNotFoundException unused) {
                "shouldOverrideUrlLoading: ActivityNotFoundException, url=".concat(str);
                c1.n.g();
            }
        }
        return true;
    }
}
