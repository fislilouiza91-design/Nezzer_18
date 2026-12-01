package android.taobao.windvane.extra.uc;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.weaver.prefetch.WMLPrefetch;
import com.uc.webview.export.SslErrorHandler;
import com.uc.webview.export.WebResourceRequest;
import com.uc.webview.export.WebResourceResponse;
import com.uc.webview.export.WebView;
import com.uc.webview.export.WebViewClient;
import com.uc.webview.export.extension.RenderProcessGoneDetail;
import com.uc.webview.export.extension.StorageUtils;
import com.uc.webview.export.extension.UCExtension;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"LongLogTag"})
public class w extends WebViewClient {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String SANDBOX_TAG = "WVUCWebViewClient.sandbox";
    public static final String SCHEME_GEO = "geo:0,0?q=";
    public static final String SCHEME_MAILTO = "mailto:";
    public static final String SCHEME_SMS = "sms:";
    public static final String SCHEME_TEL = "tel:";
    private static final String TAG = "WVUCWebViewClient";
    boolean isError;
    protected WeakReference<Context> mContext;
    private Handler mRenderProcessHandler;
    public int crashCount = 0;
    private boolean useOldBridge = false;
    private Runnable mCrashCountReseter = new c();

    public class a implements ValueCallback<String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f455b;

        public a(String str, long j10) {
            this.f454a = str;
            this.f455b = j10;
        }

        @Override // android.webkit.ValueCallback
        public final void onReceiveValue(String str) {
            String str2 = str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "427633244")) {
                iSurgeon.surgeon$dispatch("427633244", new Object[]{this, str2});
            } else if (q0.o.getPerformanceMonitor() != null) {
                q0.r performanceMonitor = q0.o.getPerformanceMonitor();
                String str3 = this.f454a;
                performanceMonitor.didPagePerformanceInfo(str3, str2);
                q0.o.getPerformanceMonitor().didPageFinishLoadAtTime(str3, this.f455b);
            }
        }
    }

    public class b implements ValueCallback<String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WebView f456a;

        public b(WebView webView) {
            this.f456a = webView;
        }

        @Override // android.webkit.ValueCallback
        public final void onReceiveValue(String str) {
            String str2 = str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2060437243")) {
                iSurgeon.surgeon$dispatch("2060437243", new Object[]{this, str2});
                return;
            }
            c1.n.f();
            if ("false".equals(str2)) {
                this.f456a.loadUrl("javascript:(function(f){try{if(f.__windvane__.nativeCall){var h=f.__windvane__||(f.__windvane__={});var c=\"wvapi:\"+(Math.floor(Math.random()*(1<<16))),a=0,b={},g=function(j){if(j&&typeof j==\"string\"){try{return JSON.parse(j)}catch(i){return{ret:\"HY_RESULT_PARSE_ERROR\"}}}else{return j||{}}};h.call=function(i,m,l,e,k){if(typeof l!=\"function\"){l=null}if(typeof e!=\"function\"){e=null}var j=c+(a++);b[j]={s:l,f:e,};if(k>0){b[j].t=setTimeout(function(){h.onFailure(j,{ret:\"HY_TIMEOUT\"})},k)}if(!m){m={}}if(typeof m!=\"string\"){m=JSON.stringify(m)}f.__windvane__.nativeCall(i,m,j,location.href)};h.find=function(i,j){var e=b[i]||{};if(e.t){clearTimeout(e.t);delete e.t}if(!j){delete b[i]}return e};h.onSuccess=function(j,e,k){var i=h.find(j,k).s;if(i){i(g(e))}};h.onFailure=function(j,e){var i=h.find(j,false).f;if(i){i(g(e))}}}}catch(d){}})(window);");
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-70705982")) {
                iSurgeon.surgeon$dispatch("-70705982", new Object[]{this});
                return;
            }
            w wVar = w.this;
            c1.n.g();
            wVar.crashCount = 0;
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WebView f458a;

        public d(WebView webView) {
            this.f458a = webView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1878160445")) {
                iSurgeon.surgeon$dispatch("-1878160445", new Object[]{this});
                return;
            }
            WebView webView = this.f458a;
            if (webView.isDestroied()) {
                return;
            }
            webView.reload();
        }
    }

    public w(Context context) {
        this.mContext = new WeakReference<>(context);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    private WebResourceResponse shouldInterceptRequestInternal(WebView webView, String str, z0.c cVar) {
        String str2;
        android.taobao.windvane.webview.n nVar;
        WebResourceResponse webResourceResponseC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1211957390")) {
            return (WebResourceResponse) iSurgeon.surgeon$dispatch("-1211957390", new Object[]{this, webView, str, cVar});
        }
        if (webView != null && webView.getCurrentViewCoreType() != 3 && (webResourceResponseC = j0.b.b().c(webView, str)) != null) {
            c1.n.f();
            return webResourceResponseC;
        }
        if (y.f.f16985a.F && webView != null && webView.getCurrentViewCoreType() != 3 && k0.f.b(str)) {
            c1.n.f();
            WebResourceResponse webResourceResponseA = j0.b.b().a(webView, new j0.c.a().d(str).c().a());
            if (webResourceResponseA != null) {
                c1.n.f();
                return webResourceResponseA;
            }
            c1.n.f();
        }
        if (cVar.f17366a && (nVar = cVar.f17367b) != null) {
            if (c1.n.e()) {
                c1.n.g();
            }
            WebResourceResponse webResourceResponse = new WebResourceResponse(nVar.f607a, nVar.f608b, nVar.f609c);
            Map<String, String> map = nVar.f610d;
            try {
                if (map != null) {
                    try {
                        if (!y.q.a(str) || map.containsKey("Access-Control-Allow-Origin")) {
                            webResourceResponse.setResponseHeaders(map);
                        } else {
                            HashMap map2 = new HashMap();
                            map2.putAll(map);
                            map2.put("Access-Control-Allow-Origin", "*");
                            webResourceResponse.setResponseHeaders(map2);
                            c1.n.h();
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                } else if (y.q.a(str)) {
                    HashMap map3 = new HashMap();
                    map3.put("Access-Control-Allow-Origin", "*");
                    webResourceResponse.setResponseHeaders(map3);
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            return webResourceResponse;
        }
        if (q0.o.getPerformanceMonitor() != null) {
            str2 = str;
            q0.o.getPerformanceMonitor().didGetResourceStatusCode(str2, 0, WVUCWebView.getFromType(), null, null);
        } else {
            str2 = str;
        }
        android.taobao.windvane.cache.a.b().getClass();
        if (android.taobao.windvane.cache.a.d(str2)) {
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(new File(android.taobao.windvane.cache.a.b().a(true) + File.separator + c1.d.b(c1.p.d(str2))));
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
                    if (c1.n.e()) {
                        "shouldInterceptRequest : ".concat(str2);
                        c1.n.a();
                    }
                    return super.shouldInterceptRequest(webView, str2);
                }
            } catch (Exception unused3) {
            }
        }
        android.taobao.windvane.cache.e.a().getClass();
        if (c1.n.e()) {
            "shouldInterceptRequest : ".concat(str2);
            c1.n.a();
        }
        return super.shouldInterceptRequest(webView, str2);
    }

    private void tryPreCacheResources(WebView webView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-843947847")) {
            iSurgeon.surgeon$dispatch("-843947847", new Object[]{this, webView});
            return;
        }
        if (y.r.f17040c && (y.r.f17041d || y.r.f17042e || (y.r.f17047j > 0 && System.currentTimeMillis() - y.r.f17047j > FelinCountDownView.HOURS_MILL))) {
            y.r.f17041d = false;
            y.r.f17042e = false;
            StorageUtils.clearPrecacheResources((String[]) null);
            y.r.f17040c = false;
            y.r.f17047j = -1L;
        }
        if (!y.f.f16985a.f17003q || TextUtils.isEmpty(y.r.f17046i)) {
            return;
        }
        if (!y.r.f17039b) {
            y.r.f17039b = true;
            y.r.a();
        }
        HashSet<String> hashSet = y.r.f17048k;
        if (hashSet == null || hashSet.size() <= 0) {
            return;
        }
        if (y.r.f17043f || y.r.f17044g || !y.r.f17040c) {
            y.r.f17041d = false;
            y.r.f17042e = false;
            y.r.f17043f = false;
            y.r.f17044g = false;
            HashSet<String> hashSet2 = y.r.f17048k;
            if (hashSet2 != null) {
                HashMap map = new HashMap();
                for (String str : hashSet2) {
                    WebResourceResponse webResourceResponseShouldInterceptRequest = shouldInterceptRequest(webView, new WebResourceRequest(str, new HashMap()));
                    if (webResourceResponseShouldInterceptRequest != null) {
                        map.put(str, webResourceResponseShouldInterceptRequest);
                    }
                }
                if (map.size() > 0) {
                    HashMap map2 = new HashMap();
                    map2.put("maxAge", "3600");
                    map2.put("ignoreQuery", "1");
                    StorageUtils.precacheResources(map, map2);
                    y.r.f17040c = true;
                    y.r.f17047j = System.currentTimeMillis();
                }
            }
        }
    }

    public void onPageFinished(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1507943000")) {
            iSurgeon.surgeon$dispatch("1507943000", new Object[]{this, webView, str});
            return;
        }
        c1.n.f();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.isError && webView.getVisibility() == 4) {
            this.isError = false;
            webView.setVisibility(0);
        }
        super.onPageFinished(webView, str);
        if (webView instanceof WVUCWebView) {
            WVUCWebView wVUCWebView = (WVUCWebView) webView;
            wVUCWebView.setCurrentUrl(str, "onPageFinished");
            wVUCWebView.onMessage(401, null);
        }
        if (webView instanceof android.taobao.windvane.webview.h) {
            android.taobao.windvane.webview.h hVar = (android.taobao.windvane.webview.h) webView;
            z0.d.c().e(1002, hVar, str, new Object[0]);
            p0.a.b().a(hVar, str);
            hVar.fireEvent("WindVaneReady", "{'version':'8.5.0'}");
        }
        if (q0.o.getPerformanceMonitor() != null) {
            UCExtension uCExtension = webView.getUCExtension();
            q0.o.getPerformanceMonitor().didGetPageStatusCode(str, -1, uCExtension != null ? uCExtension.isLoadFromCachedPage() : false ? 72 : WVUCWebView.getFromType(), null, null, null, null, null);
        }
        webView.evaluateJavascript("(function(p){if(!p||!p.timing)return;var t=p.timing,s=t.navigationStart,sc=t.secureConnectionStart,dc=t.domComplete,les=t.loadEventStart,lee=t.loadEventEnd;return JSON.stringify({dns:t.domainLookupEnd-t.domainLookupStart,c:t.connectEnd-t.connectStart,scs:sc>0?sc-s:0,req:t.requestStart-s,rps:t.responseStart-s,rpe:t.responseEnd-s,dl:t.domLoading-s,dcl:t.domContentLoadedEventEnd-s,dc:dc>0?dc-s:0,les:les>0?les-s:0,lee:lee>0?lee-s:0})})(window.performance)", new a(str, jCurrentTimeMillis));
        webView.getLayerType();
        c1.n.f();
        int currentViewCoreType = webView.getCurrentViewCoreType();
        if (currentViewCoreType == 2) {
            webView.evaluateJavascript("javascript:(function(f){if(f.__windvane__.call) return true; else return false})(window)", new b(webView));
        }
        if (currentViewCoreType == 1 || currentViewCoreType == 3) {
            c1.n.a();
            q0.a.commitSuccess(q0.a.MONITOR_POINT_WEB_CORE_TYPE_BY_PV, null);
            if (q0.o.getWvMonitorInterface() != null) {
                q0.o.getWvMonitorInterface().commitCoreTypeByPV(String.valueOf(y.f.f16985a.f17006t), "U4");
            }
        } else {
            q0.a.commitFail(q0.a.MONITOR_POINT_WEB_CORE_TYPE_BY_PV, currentViewCoreType, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT);
            if (q0.o.getWvMonitorInterface() != null) {
                q0.o.getWvMonitorInterface().commitCoreTypeByPV(String.valueOf(y.f.f16985a.f17006t), "Android");
            }
        }
        if (currentViewCoreType == 3) {
            if (webView.getContext() != null) {
                y.a.a().getClass();
                WVUCWebView.createStaticWebViewIfNeeded(webView.getContext());
            }
            tryPreCacheResources(webView);
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-850006027")) {
            iSurgeon.surgeon$dispatch("-850006027", new Object[]{this, webView, str, bitmap});
            return;
        }
        this.isError = false;
        if (q0.o.getPerformanceMonitor() != null) {
            q0.o.getPerformanceMonitor().didPageStartLoadAtTime(str, System.currentTimeMillis());
        }
        if (webView instanceof WVUCWebView) {
            z0.d.c().e(1001, (android.taobao.windvane.webview.h) webView, str, bitmap);
            WVUCWebView wVUCWebView = (WVUCWebView) webView;
            wVUCWebView.onMessage(400, null);
            wVUCWebView.mPageStart = System.currentTimeMillis();
        }
        WVJsBridge.getInstance().tryToRunTailBridges();
        c1.n.g();
    }

    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1053277779")) {
            iSurgeon.surgeon$dispatch("1053277779", new Object[]{this, webView, Integer.valueOf(i10), str, str2});
            return;
        }
        if (c1.n.e()) {
            c1.n.g();
        }
        if ((webView instanceof android.taobao.windvane.webview.h) && z0.d.c().e(GdmRequestException.CODE_IO_EXCEPTION, (android.taobao.windvane.webview.h) webView, str2, Integer.valueOf(i10), str, str2).f17366a) {
            return;
        }
        String url = webView.getUrl();
        if (((i10 > -16 && i10 < 0) || i10 == -80 || i10 == -50) && (webView instanceof WVUCWebView) && (url == null || url.equals(str2))) {
            HashMap map = new HashMap(2);
            map.put("cause", str + " [" + i10 + "]");
            map.put("url", str2);
            this.isError = true;
            webView.setVisibility(4);
            ((WVUCWebView) webView).onMessage(402, map);
        }
        if (q0.o.getErrorMonitor() != null) {
            q0.d errorMonitor = q0.o.getErrorMonitor();
            if (url != null) {
                str2 = url;
            }
            errorMonitor.didOccurNativeError(str2, i10, str);
        }
    }

    @SuppressLint({"NewApi"})
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919182261")) {
            iSurgeon.surgeon$dispatch("1919182261", new Object[]{this, webView, sslErrorHandler, sslError});
            return;
        }
        String string = sslError.toString();
        if (c1.n.e()) {
            sslError.getUrl();
            c1.n.g();
        }
        String url = webView.getUrl();
        if (webView instanceof WVUCWebView) {
            HashMap map = new HashMap(2);
            map.put("cause", "SSL_ERROR");
            map.put("url", url);
            ((WVUCWebView) webView).onMessage(402, map);
        }
        if (webView instanceof android.taobao.windvane.webview.h) {
            z0.d.c().e(1006, (android.taobao.windvane.webview.h) webView, url, string);
        }
        if (q0.o.getErrorMonitor() != null) {
            q0.o.getErrorMonitor().didOccurNativeError(url, 1006, string);
        }
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "972162217")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("972162217", new Object[]{this, webView, renderProcessGoneDetail})).booleanValue();
        }
        Objects.toString(webView);
        renderProcessGoneDetail.didCrash();
        renderProcessGoneDetail.rendererPriorityAtExit();
        c1.n.g();
        int i10 = this.crashCount;
        if (i10 >= 5) {
            if (q0.o.getWvMonitorInterface() != null) {
                q0.o.getWvMonitorInterface().commitRenderType(webView.getUrl(), "R_Fail", y.f.f16985a.f17007u);
            }
            this.crashCount = 0;
            webView.getClass();
            renderProcessGoneDetail.didCrash();
            new Throwable();
            return false;
        }
        if (webView == null) {
            return false;
        }
        this.crashCount = i10 + 1;
        if (this.mRenderProcessHandler == null) {
            this.mRenderProcessHandler = new Handler(Looper.getMainLooper());
        }
        this.mRenderProcessHandler.postDelayed(new d(webView), 200L);
        this.mRenderProcessHandler.removeCallbacks(this.mCrashCountReseter);
        this.mRenderProcessHandler.postDelayed(this.mCrashCountReseter, 20000L);
        return true;
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1732118722")) {
            return (WebResourceResponse) iSurgeon.surgeon$dispatch("-1732118722", new Object[]{this, webView, webResourceRequest});
        }
        if (webView.getCurrentViewCoreType() != 3) {
            c1.n.g();
            return null;
        }
        if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
            c1.n.g();
            return null;
        }
        String string = webResourceRequest.getUrl().toString();
        boolean z10 = y.r.f17039b;
        y.r.a.f17051a.getClass();
        if (!y.r.f17049l.contains(string.indexOf(Constants.Prefix.COLOR_PREFIX) > 0 ? string.substring(0, string.indexOf(Constants.Prefix.COLOR_PREFIX)) : string)) {
            if (webView instanceof android.taobao.windvane.webview.h) {
                return shouldInterceptRequestInternal(webView, string, z0.d.c().e(1008, (android.taobao.windvane.webview.h) webView, string, webResourceRequest.getRequestHeaders(), Integer.valueOf((!(webView instanceof WVUCWebView) || ((WVUCWebView) webView).getUCExtension() == null) ? 2 : 3)));
            }
            return null;
        }
        if (string.indexOf(Constants.Prefix.COLOR_PREFIX) > 0) {
            string = string.substring(0, string.indexOf(Constants.Prefix.COLOR_PREFIX));
        }
        y.r.f17049l.remove(string);
        return null;
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1572171336")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1572171336", new Object[]{this, webView, str})).booleanValue();
        }
        if (c1.p.a(str) && y.q.b(str)) {
            String str2 = y.l.a().f17022a;
            if (!TextUtils.isEmpty(str2)) {
                webView.loadUrl(str2);
                return true;
            }
            HashMap map = new HashMap(2);
            map.put("cause", "ACCESS_FORBIDDEN");
            map.put("url", str);
            ((WVUCWebView) webView).onMessage(402, map);
            return true;
        }
        if (!(webView instanceof android.taobao.windvane.webview.h) || !z0.d.c().e(1003, (android.taobao.windvane.webview.h) webView, str, new Object[0]).f17366a) {
            Context context = this.mContext.get();
            if (!str.startsWith(SCHEME_MAILTO) && !str.startsWith(SCHEME_TEL) && !str.startsWith(SCHEME_SMS)) {
                try {
                    if (webView instanceof android.taobao.windvane.webview.h) {
                        Map<String, Pattern> map2 = b1.a.f4461a;
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                    c1.n.g();
                }
                if (webView instanceof WVUCWebView) {
                    h.d().g((WVUCWebView) webView, str);
                }
                "shouldOverrideUrlLoading : ".concat(str);
                c1.n.f();
                try {
                    HashMap map3 = new HashMap();
                    map3.put("userAgent", webView.getSettings().getUserAgentString());
                    WMLPrefetch.getInstance().prefetchData(str, map3);
                } catch (Throwable th2) {
                    th2.getMessage();
                    c1.n.g();
                    th2.printStackTrace();
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                context.startActivity(intent);
                return true;
            } catch (ActivityNotFoundException unused) {
                "shouldOverrideUrlLoading: ActivityNotFoundException, url=".concat(str);
                c1.n.g();
            }
        }
        return true;
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        int i10 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290913800")) {
            return (WebResourceResponse) iSurgeon.surgeon$dispatch("-290913800", new Object[]{this, webView, str});
        }
        if (webView.getCurrentViewCoreType() == 3) {
            c1.n.g();
            return null;
        }
        if (!(webView instanceof android.taobao.windvane.webview.h)) {
            return null;
        }
        if ((webView instanceof WVUCWebView) && ((WVUCWebView) webView).getUCExtension() != null) {
            i10 = 3;
        }
        return shouldInterceptRequestInternal(webView, str, z0.d.c().e(GdmRequestException.CODE_JSONPROCESS_EXCEPTION, (android.taobao.windvane.webview.h) webView, str, Integer.valueOf(i10)));
    }
}
