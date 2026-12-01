package android.taobao.windvane.webview;

import android.annotation.TargetApi;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.extra.uc.v;
import android.taobao.windvane.jsbridge.WVAppEvent;
import android.taobao.windvane.jsbridge.WVBridgeEngine;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.jsbridge.WVPluginEntryManager;
import android.taobao.windvane.view.AbstractNaviBar;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.Toast;
import c1.p;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import q0.o;
import y.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVWebView extends WebView implements Handler.Callback, h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f564n = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f566b;
    public String bizCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f567c;
    protected Context context;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f568d;
    float dx;
    float dy;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f569e;
    protected WVPluginEntryManager entryManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n0.a f571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p0.b f572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f573i;
    protected boolean isAlive;
    boolean isUser;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.taobao.windvane.view.c f574j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String[] f575k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f577m;
    SparseArray<MotionEvent> mEventSparseArray;
    protected Handler mHandler;
    protected boolean supportDownload;
    protected k webChromeClient;
    protected m webViewClient;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: android.taobao.windvane.webview.WVWebView$a$a, reason: collision with other inner class name */
        public class RunnableC0006a implements Runnable {
            public RunnableC0006a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                WVWebView.this.mHandler.sendEmptyMessage(405);
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                WVWebView wVWebView = WVWebView.this;
                c1.i.f(wVWebView.context.getApplicationContext(), wVWebView.f576l, new c1.j(wVWebView.mHandler));
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WVWebView wVWebView = WVWebView.this;
            if (wVWebView.f575k != null && wVWebView.f575k.length > 0 && wVWebView.f575k[0].equals(view.getTag())) {
                try {
                    if (Build.VERSION.SDK_INT < 30) {
                        x0.b.a aVarA = x0.b.a(wVWebView.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
                        aVarA.f16844c = new b();
                        aVarA.f16845d = new RunnableC0006a();
                        aVarA.a();
                    } else {
                        c1.i.f(wVWebView.context.getApplicationContext(), wVWebView.f576l, new c1.j(wVWebView.mHandler));
                    }
                } catch (Exception unused) {
                }
            }
            if (wVWebView.f574j != null) {
                wVWebView.f574j.a();
            }
        }
    }

    public class b implements DownloadListener {
        public b() {
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
            if (c1.n.e()) {
                c1.n.a();
            }
            WVWebView wVWebView = WVWebView.this;
            if (!wVWebView.supportDownload) {
                c1.n.h();
                return;
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(268435456);
            try {
                wVWebView.context.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(wVWebView.context, "对不起，您的设备找不到相应的程序", 1).show();
                c1.n.g();
            }
        }
    }

    public WVWebView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.bizCode = CodeInputView.EMPTY_TEXT;
        this.f565a = 1000;
        this.f566b = true;
        this.mHandler = null;
        this.f567c = null;
        this.supportDownload = true;
        this.f568d = c1.e.c();
        this.f569e = null;
        this.f570f = null;
        this.f571g = null;
        this.f572h = null;
        this.f573i = 0L;
        this.f574j = null;
        this.f575k = new String[]{c1.e.b() ? "保存到相册" : "Save picture to album"};
        this.f577m = new a();
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.context = context;
        a();
    }

    @Override // android.taobao.windvane.webview.h
    public Context _getContext() {
        return getContext();
    }

    @Override // android.taobao.windvane.webview.h
    @TargetApi(19)
    public boolean _post(Runnable runnable) {
        if (isAttachedToWindow() || Build.VERSION.SDK_INT >= 24) {
            return post(runnable);
        }
        c1.n.a();
        h.f587a0.add(runnable);
        return true;
    }

    public final void a() {
        if (c1.e.c()) {
            z0.d.c().d(3008);
        }
        this.mHandler = new Handler(Looper.getMainLooper(), this);
        m mVar = new m(this.context);
        this.webViewClient = mVar;
        super.setWebViewClient(mVar);
        k kVar = new k();
        kVar.f596a = null;
        kVar.f597b = null;
        this.webChromeClient = kVar;
        super.setWebChromeClient(kVar);
        this.webChromeClient.f597b = this;
        setVerticalScrollBarEnabled(false);
        requestFocus();
        CookieManager.getInstance().setAcceptCookie(true);
        int i10 = Build.VERSION.SDK_INT;
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(true);
        settings.setJavaScriptEnabled(true);
        String str = y.a.a().f16953c;
        String str2 = y.a.a().f16954d;
        String userAgentString = settings.getUserAgentString();
        if (userAgentString != null) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                userAgentString = userAgentString + " AliApp(" + str + "/" + str2 + ")";
            }
            if (!userAgentString.contains("TTID/") && !TextUtils.isEmpty(y.a.a().f16951a)) {
                StringBuilder sbB = v.b(userAgentString, " TTID/");
                sbB.append(y.a.a().f16951a);
                userAgentString = sbB.toString();
            }
        }
        settings.setUserAgentString(userAgentString + " WindVane/8.5.0");
        settings.setCacheMode(-1);
        settings.setDatabaseEnabled(false);
        String str3 = "/data/data/" + this.context.getPackageName() + "/databases";
        settings.setDatabasePath(str3);
        settings.setGeolocationEnabled(true);
        settings.setGeolocationDatabasePath(str3);
        settings.setDomStorageEnabled(true);
        if (i10 < 33) {
            try {
                settings.getClass().getMethod("setAppCacheEnabled", Boolean.TYPE).invoke(settings, Boolean.TRUE);
                Context context = this.context;
                if (context != null && context.getCacheDir() != null) {
                    settings.getClass().getMethod("setAppCachePath", String.class).invoke(settings, this.context.getCacheDir().getAbsolutePath());
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        settings.setTextZoom(100);
        if (c1.e.c()) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        WVJsBridge.getInstance().init();
        this.entryManager = new WVPluginEntryManager(this.context, this);
        WVAppEvent wVAppEvent = new WVAppEvent();
        wVAppEvent.initialize(this.context, this);
        addJsObject("AppEvent", wVAppEvent);
        this.f571g = new n0.a();
        z0.d.c().b(this.f571g, 1);
        this.f572h = new p0.b(this);
        z0.d.c().b(this.f572h, -1);
        try {
            ClipboardManager clipboardManager = (ClipboardManager) this.context.getSystemService("clipboard");
            if (clipboardManager != null) {
                ClipData primaryClip = clipboardManager.getPrimaryClip();
                if (primaryClip == null || "intent:#Intent;S.K_1171477665=;end".equals(primaryClip.getItemAt(0).coerceToText(this.context).toString())) {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("初始化", CodeInputView.EMPTY_TEXT));
                }
            }
        } catch (Exception unused) {
        }
        this.f567c = new j(this.context, this);
        setOnLongClickListener(new l(this));
        setDownloadListener(new b());
        this.isAlive = true;
        if (o.getPackageMonitorInterface() != null) {
            o.getPerformanceMonitor().didWebViewInitAtTime(System.currentTimeMillis());
        }
        i.a();
        addJavascriptInterface(new WVBridgeEngine(this), "__windvane__");
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object obj, String str) {
        if ("accessibility".equals(str) || "accessibilityTraversal".equals(str)) {
            return;
        }
        super.addJavascriptInterface(obj, str);
    }

    @Override // android.taobao.windvane.webview.h
    public void addJsObject(String str, Object obj) {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.addEntry(str, obj);
        }
    }

    @Override // android.taobao.windvane.webview.h
    public boolean back() {
        if (!canGoBack()) {
            return false;
        }
        goBack();
        return true;
    }

    @Override // android.webkit.WebView
    public boolean canGoBack() {
        if (z0.d.c().d(3004).f17366a) {
            return false;
        }
        return super.canGoBack();
    }

    @Override // android.taobao.windvane.webview.h
    public void clearCache() {
        super.clearCache(true);
    }

    public void closeLongPressSaveImage() {
        this.f566b = false;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        if (this.isAlive) {
            this.isAlive = false;
            InputMethodManager inputMethodManager = (InputMethodManager) this.context.getSystemService("input_method");
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(getApplicationWindowToken(), 0);
            }
            super.setWebViewClient(null);
            super.setWebChromeClient(null);
            this.webViewClient = null;
            this.webChromeClient = null;
            WVJsBridge.getInstance().tryToRunTailBridges();
            this.entryManager.onDestroy();
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.mHandler = null;
            }
            z0.d.c().d(3003);
            z0.d.c().f(this.f571g);
            z0.d.c().f(this.f572h);
            removeAllViews();
            this.f574j = null;
            this.f577m = null;
            setOnLongClickListener(null);
            ConcurrentHashMap<String, Integer> concurrentHashMap = h.U;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
            try {
                super.destroy();
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void evaluateJavascript(String str) {
        evaluateJavascript(str, null);
    }

    public void fireEvent(String str) {
        fireEvent(str, "{}");
    }

    @Override // android.webkit.WebView
    public int getContentHeight() {
        return (int) (super.getContentHeight() * super.getScale());
    }

    public String getCurrentUrl() {
        String url = super.getUrl();
        if (url == null) {
            c1.n.i();
            return this.f569e;
        }
        c1.n.i();
        return url;
    }

    @Override // android.taobao.windvane.webview.h
    public String getDataOnActive() {
        return this.f570f;
    }

    @Override // android.taobao.windvane.webview.h
    public Object getJsObject(String str) {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager == null) {
            return null;
        }
        return wVPluginEntryManager.getEntry(str);
    }

    @Override // android.webkit.WebView, android.taobao.windvane.webview.h
    public String getUrl() {
        return getCurrentUrl();
    }

    @Override // android.taobao.windvane.webview.h
    public String getUserAgentString() {
        return getSettings().getUserAgentString();
    }

    @Override // android.taobao.windvane.webview.h
    public View getView() {
        return this;
    }

    @Deprecated
    public WVCallBackContext getWVCallBackContext() {
        return new WVCallBackContext(this);
    }

    public Handler getWVHandler() {
        return this.mHandler;
    }

    public j getWvUIModel() {
        return this.f567c;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        LinearLayout linearLayout;
        switch (message.what) {
            case 400:
                j jVar = this.f567c;
                if ((jVar != null) & jVar.f594g) {
                    jVar.e();
                    AbstractNaviBar abstractNaviBar = this.f567c.f590c;
                    if (abstractNaviBar != null) {
                        abstractNaviBar.startLoading();
                    }
                }
                return true;
            case 401:
                j jVar2 = this.f567c;
                if ((jVar2 != null) & jVar2.f594g) {
                    jVar2.a();
                    AbstractNaviBar abstractNaviBar2 = this.f567c.f590c;
                    if (abstractNaviBar2 != null) {
                        abstractNaviBar2.resetState();
                    }
                }
                if (this.f573i != 0 && System.currentTimeMillis() - this.f573i > 3000 && (linearLayout = this.f567c.f591d) != null && linearLayout.getVisibility() != 8) {
                    linearLayout.setVisibility(8);
                    return true;
                }
                return true;
            case 402:
                this.f567c.b();
                this.f573i = System.currentTimeMillis();
                j jVar3 = this.f567c;
                if ((jVar3 != null) & jVar3.f594g) {
                    jVar3.a();
                    return true;
                }
                return true;
            case 403:
                j jVar4 = this.f567c;
                if ((jVar4 != null) & jVar4.f594g) {
                    jVar4.a();
                    return true;
                }
                return true;
            case AHECallBackContext.FAIL_CODE_404 /* 404 */:
                Toast.makeText(this.context, c1.e.b() ? "图片保存到相册成功" : "Success to save picture", 1).show();
                return true;
            case 405:
                Toast.makeText(this.context, c1.e.b() ? "图片保存到相册失败" : "Failed to save picture", 1).show();
                return true;
            default:
                return false;
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void hideLoadingView() {
        j jVar = this.f567c;
        if (jVar != null) {
            jVar.a();
        }
    }

    public boolean isAlive() {
        return this.isAlive;
    }

    public boolean isSupportFileSchema() {
        return this.f568d;
    }

    @Override // android.webkit.WebView
    public void loadData(String str, String str2, String str3) {
        if (this.isAlive) {
            super.loadData(str, str2, str3);
        }
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (this.isAlive) {
            if (c1.n.e()) {
                c1.n.a();
            }
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    @Override // android.webkit.WebView, android.taobao.windvane.webview.h
    public void loadUrl(String str) {
        if (p.a(str) && q.b(str)) {
            String str2 = y.l.a().f17022a;
            if (TextUtils.isEmpty(str2)) {
                HashMap map = new HashMap(2);
                map.put("cause", "GET_ACCESS_FORBIDDEN");
                map.put("url", str);
                onMessage(402, map);
                return;
            }
            try {
                super.loadUrl(str2);
                return;
            } catch (Exception e10) {
                e10.getMessage();
                c1.n.g();
                return;
            }
        }
        z0.d.c().d(3010);
        if (!this.isAlive || str == null) {
            return;
        }
        if (c1.n.e()) {
            "loadUrl: url=".concat(str);
            c1.n.a();
        }
        try {
            Map<String, Pattern> map2 = b1.a.f4461a;
            super.loadUrl(str);
        } catch (Exception e11) {
            e11.getMessage();
            c1.n.g();
        }
    }

    public void onActivityResult(int i10, int i11, Intent intent) {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onActivityResult(i10, i11, intent);
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ArrayList arrayList = h.f587a0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        arrayList.clear();
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ArrayList arrayList = h.f587a0;
        if (arrayList.size() != 0) {
            arrayList.clear();
        }
    }

    public void onMessage(int i10, Object obj) {
        if (this.mHandler != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.obj = obj;
            this.mHandler.sendMessage(messageObtain);
        }
    }

    @Override // android.webkit.WebView
    @TargetApi(11)
    public void onPause() {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onPause();
        }
        super.onPause();
        z0.d.c().d(3001);
    }

    @Override // android.webkit.WebView
    @TargetApi(11)
    public void onResume() {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onResume();
        }
        super.onResume();
        z0.d.c().e(3002, this, getUrl(), new Object[0]);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i10, int i11, int i12, int i13) {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onScrollChanged(i10, i11, i12, i13);
        }
        try {
            super.onScrollChanged(i10, i11, i12, i13);
        } catch (NullPointerException e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        if (action == 0) {
            this.dx = motionEvent.getX();
            this.dy = motionEvent.getY();
            if (!this.isUser) {
                this.mEventSparseArray.put(pointerId, MotionEvent.obtain(motionEvent));
                return true;
            }
        } else if (action == 2) {
            if (!this.isUser && Math.abs(motionEvent.getY() - this.dy) > 5.0f) {
                return true;
            }
        } else if (action == 1) {
            if (!this.isUser && Math.abs(motionEvent.getY() - this.dy) > 5.0f) {
                this.isUser = true;
                return true;
            }
            MotionEvent motionEvent2 = this.mEventSparseArray.get(pointerId);
            if (motionEvent2 != null) {
                super.onTouchEvent(motionEvent2);
                motionEvent2.recycle();
                this.mEventSparseArray.remove(pointerId);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void openLongPressSaveImage() {
        this.f566b = true;
    }

    @Override // android.webkit.WebView
    public void pauseTimers() {
        super.pauseTimers();
        if (c1.n.e()) {
            c1.n.g();
        }
    }

    @Override // android.webkit.WebView
    public void postUrl(String str, byte[] bArr) {
        if (!this.isAlive || str == null) {
            return;
        }
        if (c1.n.e()) {
            "postUrl: url=".concat(str);
            c1.n.a();
        }
        super.postUrl(str, bArr);
    }

    public void refresh() {
        reload();
    }

    @Override // android.webkit.WebView
    public void reload() {
        super.reload();
    }

    @Override // android.webkit.WebView
    public void resumeTimers() {
        super.resumeTimers();
        if (c1.n.e()) {
            c1.n.g();
        }
    }

    public void script2NativeCallback(String str, ValueCallback<String> valueCallback) {
        int i10 = this.f565a + 1;
        this.f565a = i10;
        c1.o.f4591a.put(String.valueOf(i10), valueCallback);
        loadUrl("javascript:console.log('wvNativeCallback/" + i10 + "/'+function(){var s = " + str + "; return (typeof s === 'object' ? JSON.stringify(s) : typeof s === 'string' ? '\"' + s + '\"' : s);}())");
    }

    public void setCurrentUrl(String str, String str2) {
        this.f569e = str;
        c1.n.i();
    }

    @Override // android.taobao.windvane.webview.h
    public void setDataOnActive(String str) {
        this.f570f = str;
    }

    public void setSupportDownload(boolean z10) {
        this.supportDownload = z10;
    }

    public void setSupportFileSchema(boolean z10) {
        this.f568d = z10;
    }

    @Override // android.taobao.windvane.webview.h
    public void setUserAgentString(String str) {
        getSettings().setUserAgentString(str);
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        if (webChromeClient instanceof k) {
            k kVar = (k) webChromeClient;
            this.webChromeClient = kVar;
            kVar.f597b = this;
            super.setWebChromeClient(webChromeClient);
            return;
        }
        k kVar2 = this.webChromeClient;
        if (kVar2 != null) {
            kVar2.f596a = webChromeClient;
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        if (webViewClient instanceof m) {
            this.webViewClient = (m) webViewClient;
            super.setWebViewClient(webViewClient);
        } else {
            m mVar = this.webViewClient;
            if (mVar != null) {
                mVar.f603d = webViewClient;
            }
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void showLoadingView() {
        j jVar = this.f567c;
        if (jVar != null) {
            jVar.e();
        }
    }

    public void superLoadUrl(String str) {
        if (this.isAlive) {
            super.loadUrl(str);
        }
    }

    public void supportJavascriptInterface(boolean z10) {
    }

    @Override // android.webkit.WebView, android.taobao.windvane.webview.h
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (str != null && str.length() > 10 && "javascript:".equals(str.substring(0, 11).toLowerCase())) {
            str = str.substring(11);
        }
        if (!f564n) {
            if (valueCallback != null) {
                script2NativeCallback(str, valueCallback);
                return;
            }
            loadUrl("javascript:" + str);
            return;
        }
        try {
            super.evaluateJavascript(str, valueCallback);
        } catch (IllegalStateException unused) {
            f564n = false;
            evaluateJavascript(str, valueCallback);
        } catch (NoSuchMethodError unused2) {
            f564n = false;
            evaluateJavascript(str, valueCallback);
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void fireEvent(String str, String str2) {
        getWVCallBackContext().fireEvent(str, str2);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (!this.isAlive || str == null) {
            return;
        }
        if (c1.n.e()) {
            "loadUrl with headers: url=".concat(str);
            c1.n.a();
        }
        super.loadUrl(str, map);
    }

    public WVWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.bizCode = CodeInputView.EMPTY_TEXT;
        this.f565a = 1000;
        this.f566b = true;
        this.mHandler = null;
        this.f567c = null;
        this.supportDownload = true;
        this.f568d = c1.e.c();
        this.f569e = null;
        this.f570f = null;
        this.f571g = null;
        this.f572h = null;
        this.f573i = 0L;
        this.f574j = null;
        this.f575k = new String[]{c1.e.b() ? "保存到相册" : "Save picture to album"};
        this.f577m = new a();
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.context = context;
        a();
    }

    public WVWebView(Context context) {
        super(context);
        this.bizCode = CodeInputView.EMPTY_TEXT;
        this.f565a = 1000;
        this.f566b = true;
        this.mHandler = null;
        this.f567c = null;
        this.supportDownload = true;
        this.f568d = c1.e.c();
        this.f569e = null;
        this.f570f = null;
        this.f571g = null;
        this.f572h = null;
        this.f573i = 0L;
        this.f574j = null;
        this.f575k = new String[]{c1.e.b() ? "保存到相册" : "Save picture to album"};
        this.f577m = new a();
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.context = context;
        a();
    }
}
