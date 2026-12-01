package android.taobao.windvane.extra.uc;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.taobao.windvane.extra.jsbridge.WVUCBase;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVAppEvent;
import android.taobao.windvane.jsbridge.WVBridgeEngine;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.jsbridge.WVPluginEntryManager;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.util.log.ILog$LogLevelEnum;
import android.taobao.windvane.view.AbstractNaviBar;
import android.taobao.windvane.webview.WindVaneError;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.p004work.WorkRequest;
import aq0.a0;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.uc.UCSoSettings;
import com.taobao.weaver.prefetch.WMLPrefetch;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.export.WebChromeClient;
import com.uc.webview.export.WebResourceRequest;
import com.uc.webview.export.WebResourceResponse;
import com.uc.webview.export.WebSettings;
import com.uc.webview.export.WebView;
import com.uc.webview.export.WebViewClient;
import com.uc.webview.export.extension.INetworkHostingService;
import com.uc.webview.export.extension.IRunningCoreInfo;
import com.uc.webview.export.extension.StorageUtils;
import com.uc.webview.export.extension.UCExtension;
import com.uc.webview.export.extension.WpkUtils;
import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class WVUCWebView extends WebView implements Handler.Callback, android.taobao.windvane.webview.h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String STATIC_WEBVIEW_URL = "about:blank?static";
    private static final String TAG = "WVUCWebView";
    public static final String WINDVANE = "windvane";
    public static String bizId = "windvane";
    private static int fromType = 70;
    public static boolean isStop = false;
    private static String mCore7ZFilePath = null;
    private static boolean needDownLoad = false;
    private static boolean openUCDebug = false;
    private static Pattern pattern;
    public static boolean sInitUCCoreWhenUseSystemWebview;
    private static WVUCWebView sStaticUCWebView;
    public String bizCode;
    protected Context context;
    private String currentUrl;
    private String dataOnActive;
    float dx;
    float dy;
    protected WVPluginEntryManager entryManager;
    private boolean flag4commit;
    StringBuilder injectJs;
    private boolean isLive;
    private boolean isRealDestroyed;
    boolean isUser;
    private p0.b jsPatchListener;
    private boolean longPressSaveImage;
    SparseArray<MotionEvent> mEventSparseArray;
    private Hashtable<String, Hashtable<String, String>> mH5MonitorCache;
    protected Handler mHandler;
    private String mImageUrl;
    private boolean mIsCoreDestroy;
    private boolean mIsStaticWebView;
    private View.OnLongClickListener mLongClickListener;
    public long mPageStart;
    private android.taobao.windvane.view.c mPopupController;
    private String[] mPopupMenuTags;
    private int mWvNativeCallbackId;
    private long onErrorTime;
    private android.taobao.windvane.extra.performance2.b performanceDelegate;
    private View.OnClickListener popupClickListener;
    protected boolean supportDownload;
    private String ucParam;
    protected t webChromeClient;
    protected w webViewClient;

    @Nullable
    private k0.g wvPerformance;
    private n0.a wvSecurityFilter;
    private android.taobao.windvane.webview.j wvUIModel;
    private static final AtomicBoolean sCoreInitialized = new AtomicBoolean(false);
    private static final AtomicBoolean shouldUCLibInit = new AtomicBoolean(false);
    private static final AtomicBoolean sUCSetupServiceInit = new AtomicBoolean(false);
    private static volatile boolean sCoreFailed = false;
    private static volatile int sCoreFailedCode = -1;
    private static volatile String sCoreFailedMsg = null;
    public static boolean INNER = false;
    public static String UC_CORE_URL = CodeInputView.EMPTY_TEXT;
    private static String UC_PLAYER_URL = UCSoSettings.getInstance().UC_PLAYER_URL;
    private static boolean mUseAliNetwork = true;
    private static boolean mUseSystemWebView = false;
    private static boolean mDegradeAliNetwork = false;
    private static boolean evaluateJavascriptSupported = true;
    private static android.taobao.windvane.webview.b coreEventCallback = null;
    private static int coreCode = -1;

    public static final class Builder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @CoreType
        public int f314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Context f315b;

        public @interface CoreType {
            public static final int System = 2;
            public static final int U4 = 3;
        }

        public final void a(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-628192149")) {
            } else {
                this.f315b = context;
            }
        }

        public final void b(@CoreType int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "399711884")) {
            } else {
                this.f314a = i10;
            }
        }

        public final void c(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-695684463")) {
            }
        }
    }

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: android.taobao.windvane.extra.uc.WVUCWebView$a$a, reason: collision with other inner class name */
        public class RunnableC0003a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public RunnableC0003a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-134607006")) {
                    iSurgeon.surgeon$dispatch("-134607006", new Object[]{this});
                } else {
                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                }
            }
        }

        public class b implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1942061469")) {
                    iSurgeon.surgeon$dispatch("-1942061469", new Object[]{this});
                    return;
                }
                WVUCWebView wVUCWebView = WVUCWebView.this;
                Context context = wVUCWebView.context;
                if (context == null) {
                    return;
                }
                c1.i.f(context.getApplicationContext(), wVUCWebView.mImageUrl, new c1.j(wVUCWebView.mHandler));
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "744965051")) {
                iSurgeon.surgeon$dispatch("744965051", new Object[]{this, view});
                return;
            }
            WVUCWebView wVUCWebView = WVUCWebView.this;
            if (wVUCWebView.mPopupMenuTags != null && wVUCWebView.mPopupMenuTags.length > 0 && wVUCWebView.mPopupMenuTags[0].equals(view.getTag())) {
                try {
                    if (Build.VERSION.SDK_INT < 30) {
                        x0.b.a aVarA = x0.b.a(wVUCWebView.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
                        aVarA.f16844c = new b();
                        aVarA.f16845d = new RunnableC0003a();
                        aVarA.a();
                    } else {
                        c1.i.f(wVUCWebView.context.getApplicationContext(), wVUCWebView.mImageUrl, new c1.j(wVUCWebView.mHandler));
                    }
                } catch (Exception unused) {
                }
            }
            if (wVUCWebView.mPopupController != null) {
                wVUCWebView.mPopupController.a();
            }
        }
    }

    public class b implements ValueCallback<String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.webkit.ValueCallback
        public final void onReceiveValue(String str) {
            String str2 = str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "650941867")) {
                iSurgeon.surgeon$dispatch("650941867", new Object[]{this, str2});
            }
        }
    }

    public static final class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f319a;

        public c(Context context) {
            this.f319a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "156370262")) {
                iSurgeon.surgeon$dispatch("156370262", new Object[]{this});
            } else {
                WVUCWebView.createStaticWebViewOnMainThread(this.f319a);
            }
        }
    }

    public static final class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1651084201")) {
                iSurgeon.surgeon$dispatch("-1651084201", new Object[]{this});
            } else {
                WVUCWebView.destroyStaticWebViewOnMainThread();
            }
        }
    }

    public class e implements ValueCallback<Long> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.webkit.ValueCallback
        public final void onReceiveValue(Long l10) {
            Long l11 = l10;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-465669703")) {
                iSurgeon.surgeon$dispatch("-465669703", new Object[]{this, l11});
                return;
            }
            Object[] objArr = {"GetHttpCacheSize:" + l11};
            if (c1.n.e()) {
                d1.a aVar = c1.n.f4590b;
                ILog$LogLevelEnum.INFO.getLogLevel();
                aVar.getClass();
                if (c1.n.f4590b != null) {
                    c1.n.d("WindVane/Cache", objArr);
                }
            }
        }
    }

    public class f implements View.OnLongClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [android.taobao.windvane.extra.uc.WVUCWebView, android.view.View, com.uc.webview.export.WebView] */
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            ?? r6 = WVUCWebView.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1667256801")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1667256801", new Object[]{this, view})).booleanValue();
            }
            try {
                WebView.HitTestResult hitTestResult = r6.getHitTestResult();
                if (hitTestResult != null && ((WVUCWebView) r6).longPressSaveImage) {
                    if (c1.n.e()) {
                        hitTestResult.getExtra();
                        c1.n.a();
                    }
                    if (hitTestResult.getType() == 8 || hitTestResult.getType() == 5) {
                        ((WVUCWebView) r6).mImageUrl = hitTestResult.getExtra();
                        ((WVUCWebView) r6).mPopupController = new android.taobao.windvane.view.c(r6.context, r6, ((WVUCWebView) r6).mPopupMenuTags, ((WVUCWebView) r6).popupClickListener);
                        ((WVUCWebView) r6).mPopupController.b();
                        return true;
                    }
                }
            } catch (Exception e10) {
                e10.getMessage();
                c1.n.g();
            }
            return false;
        }
    }

    public class g implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f321a;

        public g(View view) {
            this.f321a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1516487002")) {
                iSurgeon.surgeon$dispatch("1516487002", new Object[]{this});
            } else {
                this.f321a.requestLayout();
            }
        }
    }

    public class h implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-290967461")) {
                iSurgeon.surgeon$dispatch("-290967461", new Object[]{this});
            } else {
                WVUCWebView.super.coreDestroy();
            }
        }
    }

    public class i implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public i() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2098421924")) {
                iSurgeon.surgeon$dispatch("-2098421924", new Object[]{this});
            } else {
                WVUCWebView.super.coreDestroy();
            }
        }
    }

    public class j implements UCExtension.InjectJSProvider {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public j() {
        }

        public final String getJS(int i10, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "76007996") ? (String) iSurgeon.surgeon$dispatch("76007996", new Object[]{this, Integer.valueOf(i10), str}) : WVUCWebView.this.injectJs.toString();
        }
    }

    public static class k implements ValueCallback<String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-195278239")) {
                iSurgeon.surgeon$dispatch("-195278239", new Object[]{this, str});
                return;
            }
            b0.a.a().c();
            c1.n.f();
            try {
                q0.b.commitEvent(q0.b.EVENTID_PA_UCSDK, String.valueOf(b0.a.a().c()), String.valueOf(WVUCWebView.getUseTaobaoNetwork()), str);
            } catch (Throwable th2) {
                th2.getMessage();
                c1.n.g();
            }
        }
    }

    public interface l {
    }

    static {
        c1.n.a();
        if (!y.a.a().f16957g) {
            c1.n.g();
            initUCCore();
        }
        mCore7ZFilePath = null;
        sInitUCCoreWhenUseSystemWebview = false;
        needDownLoad = false;
    }

    public WVUCWebView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, isUseSystemWebView(context));
        this.bizCode = CodeInputView.EMPTY_TEXT;
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = CodeInputView.EMPTY_TEXT;
        this.currentUrl = null;
        this.mPopupMenuTags = new String[]{c1.e.b() ? "保存到相册" : "Save to album"};
        this.mLongClickListener = null;
        this.popupClickListener = new a();
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.mIsStaticWebView = false;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.context = context;
        init(isUseSystemWebView(context));
    }

    private static boolean checkOldCoreVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-696482553")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-696482553", new Object[]{str})).booleanValue();
        }
        return false;
    }

    private void configSettings() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2130618350")) {
            iSurgeon.surgeon$dispatch("-2130618350", new Object[]{this});
            return;
        }
        WebSettings settings = getSettings();
        if (getCurrentViewCoreType() == 2 && settings != null) {
            settings.setMixedContentMode(0);
        }
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(false);
        settings.setDatabasePath(this.context.getApplicationInfo().dataDir + "/localstorage");
        settings.setGeolocationEnabled(true);
        String str = y.a.a().f16953c;
        String str2 = y.a.a().f16954d;
        String userAgentString = settings.getUserAgentString();
        if (userAgentString != null) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                userAgentString = userAgentString + " AliApp(" + str + "/" + str2 + ")";
            }
            if (!userAgentString.contains("UCBS/") && getCurrentViewCoreType() == 3) {
                userAgentString = userAgentString.concat(" UCBS/2.11.1.1");
            }
            if (!userAgentString.contains("TTID/") && !TextUtils.isEmpty(y.a.a().f16951a)) {
                StringBuilder sbB = v.b(userAgentString, " TTID/");
                sbB.append(y.a.a().f16951a);
                userAgentString = sbB.toString();
            }
        }
        settings.setUserAgentString(userAgentString + " WindVane/8.5.0");
        settings.setCacheMode(-1);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setTextZoom(WebSettings.TextSize.NORMAL.value);
    }

    public static void createStaticWebViewIfNeeded(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014306230")) {
            iSurgeon.surgeon$dispatch("2014306230", new Object[]{context});
        } else if (isWebViewMultiProcessEnabled() && !y.f.f16985a.D) {
            new Handler(Looper.getMainLooper()).post(new c(context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void createStaticWebViewOnMainThread(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1148075930")) {
            iSurgeon.surgeon$dispatch("-1148075930", new Object[]{context});
            return;
        }
        c1.n.f();
        if (sStaticUCWebView == null) {
            WVUCWebView wVUCWebView = new WVUCWebView(context.getApplicationContext(), true);
            sStaticUCWebView = wVUCWebView;
            wVUCWebView.loadUrl(STATIC_WEBVIEW_URL);
        }
    }

    public static void destroyStaticWebViewIfNeeded() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2105414892")) {
            iSurgeon.surgeon$dispatch("-2105414892", new Object[0]);
        } else if (isWebViewMultiProcessEnabled()) {
            new Handler(Looper.getMainLooper()).post(new d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void destroyStaticWebViewOnMainThread() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1097141404")) {
            iSurgeon.surgeon$dispatch("-1097141404", new Object[0]);
            return;
        }
        c1.n.f();
        WVUCWebView wVUCWebView = sStaticUCWebView;
        if (wVUCWebView != null) {
            wVUCWebView.destroy();
            sStaticUCWebView = null;
        }
    }

    public static boolean getDegradeAliNetwork() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1451553195") ? ((Boolean) iSurgeon.surgeon$dispatch("1451553195", new Object[0])).booleanValue() : mDegradeAliNetwork;
    }

    public static int getFromType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615560020")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-615560020", new Object[0])).intValue();
        }
        fromType = 70;
        if (b0.a.a().c()) {
            fromType = getUseTaobaoNetwork() ? 6 : 5;
        } else if (!mUseSystemWebView) {
            fromType = 71;
        }
        return fromType;
    }

    private static String getMultiProcessPrivateDataDirectorySuffix() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459756458")) {
            return (String) iSurgeon.surgeon$dispatch("1459756458", new Object[0]);
        }
        if (isMainProcess()) {
            return SplashScreen.track.spmD;
        }
        String strSubstring = c1.a.a(y.a.f16949n).substring(y.a.f16949n.getPackageName().length() + 1);
        if (strSubstring == null || strSubstring.length() <= 0) {
            throw new RuntimeException(android.taobao.windvane.extra.uc.i.b("WVUCWebView getMultiProcessPrivateDataDirectorySuffix failure!Subprocess name: ", c1.a.a(y.a.f16949n), " illegal."));
        }
        return strSubstring;
    }

    private static String getOld7zDecompressPath(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340833715")) {
            return (String) iSurgeon.surgeon$dispatch("1340833715", new Object[]{context});
        }
        String strD = c1.b.d("WindVane", "UC_PATH");
        c1.n.f();
        return strD;
    }

    @Deprecated
    public static boolean getUCSDKSupport() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2040979682") ? ((Boolean) iSurgeon.surgeon$dispatch("-2040979682", new Object[0])).booleanValue() : b0.a.a().c();
    }

    public static boolean getUseTaobaoNetwork() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2132127800")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2132127800", new Object[0])).booleanValue();
        }
        return b0.a.a().c() && mUseAliNetwork;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void init(boolean z10) {
        String str;
        boolean z11 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-947582835")) {
            iSurgeon.surgeon$dispatch("-947582835", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        boolean z12 = !z10 || sInitUCCoreWhenUseSystemWebview;
        if (!sCoreInitialized.get() && z12) {
            c1.n.a();
            Context context = y.a.f16949n;
            if (context == null) {
                context = this.context;
            }
            String strUcCore7ZFilePath = ucCore7ZFilePath(context);
            if (!TextUtils.isEmpty(strUcCore7ZFilePath) && u.c(strUcCore7ZFilePath)) {
                c1.n.g();
                initUCCore();
            }
        }
        if (q0.o.getWvMonitorInterface() != null) {
            q0.o.getWvMonitorInterface().WebViewWrapType(this.context.getClass().getSimpleName());
        }
        this.mIsCoreDestroy = false;
        c1.n.f();
        setContentDescription(TAG);
        this.mHandler = new Handler(Looper.getMainLooper(), this);
        if (c1.e.a() && isCoreTypeU4()) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        this.isLive = true;
        y.f.a();
        y.g gVar = y.f.f16985a;
        double d10 = gVar.f16991e;
        if (!mDegradeAliNetwork && d10 > Math.random()) {
            z11 = true;
        }
        setUseTaobaoNetwork(z11);
        getUseTaobaoNetwork();
        c1.n.a();
        try {
            y.f.a();
            if (!TextUtils.isEmpty(gVar.f16994h)) {
                pattern = Pattern.compile(gVar.f16994h);
            }
        } catch (Exception e10) {
            e10.getMessage();
            c1.n.g();
        }
        configSettings();
        if (getCurrentViewCoreType() == 3) {
            c1.n.g();
            b0.a.a().f4460a = true;
            android.taobao.windvane.extra.uc.j.a();
            if (c1.e.a()) {
                StorageUtils.computeHttpCacheSize(new e());
            }
            q0.a.commitSuccess(q0.a.MONITOR_POINT_WEB_CORE_TYPE, null);
        } else {
            c1.n.g();
            if (y.f.f16985a.f16993g) {
                str = "forceSystem";
            } else if (!sCoreInitialized.get()) {
                str = "coreNotInit";
            } else if (b0.a.a().c()) {
                str = "successInit";
            } else {
                str = "core_" + coreCode;
            }
            int currentViewCoreType = getCurrentViewCoreType();
            c1.n.g();
            q0.a.commitFail(q0.a.MONITOR_POINT_WEB_CORE_TYPE, currentViewCoreType, str, c1.a.a(this.context));
        }
        setWebViewClient(new w(this.context));
        setWebChromeClient(new t(this.context));
        UCExtension uCExtension = getUCExtension();
        if (uCExtension != null) {
            uCExtension.setClient(new q(this));
        }
        this.wvUIModel = new android.taobao.windvane.webview.j(this.context, this);
        WVJsBridge.getInstance().init();
        this.entryManager = new WVPluginEntryManager(this.context, this);
        WVAppEvent wVAppEvent = new WVAppEvent();
        wVAppEvent.initialize(this.context, this);
        addJsObject("AppEvent", wVAppEvent);
        WVPluginManager.registerPlugin("WVUCBase", (Class<? extends WVApiPlugin>) WVUCBase.class);
        this.wvSecurityFilter = new n0.a();
        z0.d.c().b(this.wvSecurityFilter, 1);
        this.jsPatchListener = new p0.b(this);
        z0.d.c().b(this.jsPatchListener, -1);
        f fVar = new f();
        this.mLongClickListener = fVar;
        setOnLongClickListener(fVar);
        if (q0.o.getPackageMonitorInterface() != null) {
            q0.o.getPerformanceMonitor().didWebViewInitAtTime(System.currentTimeMillis());
        }
        android.taobao.windvane.webview.i.a();
        try {
            CookieManager.getInstance().setAcceptCookie(true);
        } catch (Throwable unused) {
        }
        setAcceptThirdPartyCookies();
        addJavascriptInterface(new WVBridgeEngine(this), "__windvane__");
        injectJsEarly(WVBridgeEngine.WINDVANE_CORE_JS);
    }

    @Keep
    @Deprecated
    public static void initUCCore() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "105376570")) {
            iSurgeon.surgeon$dispatch("105376570", new Object[0]);
        } else {
            n.d(y.a.f16949n);
        }
    }

    public static synchronized void initUCCoreAgainForAppBundle(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2134711534")) {
            iSurgeon.surgeon$dispatch("-2134711534", new Object[]{context});
            return;
        }
        if (b0.a.a().c()) {
            return;
        }
        String str = y.a.a().f16956f;
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            if (sUCSetupServiceInit.get()) {
                System.err.println("==bug, initUCCoreAgainForAppBundle, sUCSetupServiceInit true, return");
                return;
            }
            System.out.println("==bug, initUCCoreAgainForAppBundle, will invoke initUCLIb");
            try {
                shouldUCLibInit.set(true);
                c1.n.g();
                y.a aVarA = y.a.a();
                if (aVarA != null) {
                    initUCLIb(aVarA.f16958h, y.a.f16949n);
                } else {
                    initUCLIb(null, y.a.f16949n);
                }
            } catch (Throwable th2) {
                th2.getMessage();
                c1.n.g();
            }
        }
    }

    @Deprecated
    public static boolean initUCLIb(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-39698720")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-39698720", new Object[]{context})).booleanValue();
        }
        if (shouldUCLibInit.get()) {
            if (context == null) {
                return false;
            }
            return initUCLIb(y.a.a().f16958h, context.getApplicationContext());
        }
        RuntimeException runtimeException = new RuntimeException("init uclib outer");
        runtimeException.fillInStackTrace();
        runtimeException.getStackTrace()[0].toString();
        runtimeException.getStackTrace()[1].toString();
        runtimeException.getStackTrace()[2].toString();
        c1.n.g();
        return false;
    }

    private boolean isCoreTypeAndroid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1134761397")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1134761397", new Object[]{this})).booleanValue();
        }
        return getCurrentViewCoreType() == 2;
    }

    private boolean isCoreTypeU3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1058387994")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1058387994", new Object[]{this})).booleanValue();
        }
        return getCurrentViewCoreType() == 1;
    }

    private boolean isCoreTypeU4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1058417785")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1058417785", new Object[]{this})).booleanValue();
        }
        return getCurrentViewCoreType() == 3;
    }

    private static boolean isMainProcess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-802205557")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-802205557", new Object[0])).booleanValue();
        }
        boolean zB = c1.a.b(y.a.f16949n);
        c1.n.f();
        return zB;
    }

    public static boolean isNeedCookie(String str) {
        Matcher matcher;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1814320799")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1814320799", new Object[]{str})).booleanValue();
        }
        try {
            Pattern pattern2 = pattern;
            return pattern2 == null || (matcher = pattern2.matcher(str)) == null || !matcher.matches();
        } catch (Exception e10) {
            e10.getMessage();
            c1.n.g();
        }
    }

    public static boolean isNeedDownLoad() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "521854227") ? ((Boolean) iSurgeon.surgeon$dispatch("521854227", new Object[0])).booleanValue() : needDownLoad;
    }

    private static boolean isUseSystemWebView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-616243870")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-616243870", new Object[]{context})).booleanValue();
        }
        boolean z10 = mUseSystemWebView;
        if (!z10) {
            try {
                String config = OrangeConfig.getInstance().getConfig("WindVane", "useSysWebViewBizList", CodeInputView.EMPTY_TEXT);
                if (!TextUtils.isEmpty(config)) {
                    String[] strArrSplit = config.split(";");
                    String name = context.getClass().getName();
                    for (String str : strArrSplit) {
                        if (name.equals(str)) {
                            z10 = true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return z10;
    }

    public static boolean isWebViewMultiProcessEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1087330465")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1087330465", new Object[0])).booleanValue();
        }
        return y.f.f16985a.f17007u > 0;
    }

    public static void onUCMCoreInitFailed(UCKnownException uCKnownException, IRunningCoreInfo iRunningCoreInfo) {
        String message;
        Throwable rootCause;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-236349871")) {
            iSurgeon.surgeon$dispatch("-236349871", new Object[]{uCKnownException, iRunningCoreInfo});
            return;
        }
        sCoreFailed = true;
        if (uCKnownException != null) {
            sCoreFailedCode = uCKnownException.errCode();
            sCoreFailedMsg = uCKnownException.getMessage();
            message = sCoreFailedMsg;
            if (TextUtils.isEmpty(message) && (rootCause = uCKnownException.getRootCause()) != null) {
                message = rootCause.getMessage();
            }
        } else {
            message = CodeInputView.EMPTY_TEXT;
        }
        android.taobao.windvane.webview.d.a aVar = new android.taobao.windvane.webview.d.a();
        aVar.f585a = "other";
        aVar.f586b = -1;
        if (iRunningCoreInfo != null) {
            try {
                if (iRunningCoreInfo.failedInfo() != null) {
                    IRunningCoreInfo.FailedInfo failedInfo = iRunningCoreInfo.failedInfo();
                    aVar.f586b = failedInfo.errorCode();
                    aVar.f585a = failedInfo.reason();
                }
            } catch (Throwable unused) {
            }
        }
        c1.n.g();
        o.b().c(new android.taobao.windvane.webview.d(3, "uc core init failed, code:" + sCoreFailedCode + ", msg:" + message, aVar));
    }

    public static void onUCMCoreSwitched(Context context, long j10, IRunningCoreInfo iRunningCoreInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "36484039")) {
            iSurgeon.surgeon$dispatch("36484039", new Object[]{context, Long.valueOf(j10), iRunningCoreInfo});
            return;
        }
        WebView.getCoreType();
        c1.n.f();
        if (b0.a.a().c() || WebView.getCoreType() != 3) {
            return;
        }
        c1.n.f();
        b0.a.a().f4460a = true;
        coreCode = 0;
        sCoreFailed = false;
        sCoreFailedCode = 0;
        sCoreFailedMsg = null;
        if (coreEventCallback != null) {
            o.b().g(coreEventCallback);
        }
        if (o.b().f397a != null) {
            Iterator it = o.b().f397a.iterator();
            while (it.hasNext()) {
                ((android.taobao.windvane.webview.b) it.next()).a();
            }
        }
        o.b().d();
        y.c cVar = y.a.a().f16960j;
        if (!c0.a.f4573a) {
            c0.a.f4573a = true;
            if (!TextUtils.isEmpty(cVar.f16962a)) {
                String str = cVar.f16962a;
                c1.n.a();
                HashMap map = new HashMap();
                map.put("context", y.a.f16949n.getApplicationContext());
                map.put("appid", str);
                map.put("app_secret", cVar.f16963b);
                map.put("log_upload_mode", 0);
                map.put("config_update_mode", 0);
                map.put("debug", Boolean.FALSE);
                WpkUtils.initWpk(map);
            }
        }
        q0.o.getWvMonitorInterface().commitCoreInitTime(System.currentTimeMillis() - j10, String.valueOf(y.f.f16985a.f17006t));
        z0.d.c().d(3016);
        if (mUseAliNetwork) {
            INetworkHostingService.Instance.set(new android.taobao.windvane.extra.uc.d(context));
            System.out.println("WVUCWebViewsetDelegateNetwork");
        }
    }

    private static void saveUCCoeDexDirPath(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "552610196")) {
            iSurgeon.surgeon$dispatch("552610196", new Object[]{str});
        } else {
            c1.n.f();
            c1.b.h("WindVane", "UC_PATH", str);
        }
    }

    private void setAcceptThirdPartyCookies() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "851881489")) {
            iSurgeon.surgeon$dispatch("851881489", new Object[]{this});
            return;
        }
        if (isCoreTypeU3() || isCoreTypeU4()) {
            return;
        }
        try {
            View view = getView();
            if (view == null || !(view instanceof android.webkit.WebView)) {
                return;
            }
            CookieManager.getInstance().setAcceptThirdPartyCookies((android.webkit.WebView) view, true);
        } catch (Throwable unused) {
        }
    }

    public static void setBizCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140368547")) {
            iSurgeon.surgeon$dispatch("2140368547", new Object[]{str});
        } else {
            bizId = str;
        }
    }

    @Deprecated
    public static void setCoreEventCallback(android.taobao.windvane.webview.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2115023714")) {
            iSurgeon.surgeon$dispatch("2115023714", new Object[]{bVar});
        } else {
            coreEventCallback = bVar;
        }
    }

    public static void setDegradeAliNetwork(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1244440705")) {
            iSurgeon.surgeon$dispatch("1244440705", new Object[]{Boolean.valueOf(z10)});
        } else {
            mDegradeAliNetwork = z10;
        }
    }

    public static void setInitUCCoreWhenUseSystemWebview(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1999468515")) {
            iSurgeon.surgeon$dispatch("-1999468515", new Object[]{Boolean.valueOf(z10)});
        } else {
            sInitUCCoreWhenUseSystemWebview = z10;
        }
    }

    public static void setUcCoreUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "347264417")) {
            iSurgeon.surgeon$dispatch("347264417", new Object[]{str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            UC_CORE_URL = str;
        }
    }

    public static void setUseSystemWebView(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-139622554")) {
            iSurgeon.surgeon$dispatch("-139622554", new Object[]{Boolean.valueOf(z10)});
        } else {
            mUseSystemWebView = z10;
            fromType = 70;
        }
    }

    public static void setUseTaobaoNetwork(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380865180")) {
            iSurgeon.surgeon$dispatch("380865180", new Object[]{Boolean.valueOf(z10)});
        } else {
            mUseAliNetwork = z10;
        }
    }

    private void tryPrcacheDocument(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-941104127")) {
            iSurgeon.surgeon$dispatch("-941104127", new Object[]{this, str});
            return;
        }
        boolean z10 = y.r.f17039b;
        y.r.a.f17051a.getClass();
        if (!y.f.f16985a.f17005s || TextUtils.isEmpty(str)) {
            return;
        }
        if (!y.r.f17048k.isEmpty()) {
            Iterator<String> it = y.r.f17048k.iterator();
            while (it.hasNext()) {
                if (str.startsWith(it.next())) {
                    return;
                }
            }
        }
        if (this.webViewClient == null) {
            return;
        }
        WebResourceResponse webResourceResponseShouldInterceptRequest = this.webViewClient.shouldInterceptRequest(this, new WebResourceRequest(str, new HashMap()));
        if (webResourceResponseShouldInterceptRequest != null) {
            HashMap map = new HashMap();
            map.put(str, webResourceResponseShouldInterceptRequest);
            HashMap map2 = new HashMap();
            map2.put("maxAge", q0.q.SECURITY_FAILED);
            map2.put("ignoreQuery", SplashScreen.track.spmD);
            StorageUtils.precacheResources(map, map2);
            return;
        }
        y.r rVar = y.r.a.f17051a;
        rVar.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.indexOf(Constants.Prefix.COLOR_PREFIX) > 0) {
            str = str.substring(0, str.indexOf(Constants.Prefix.COLOR_PREFIX));
        }
        HashSet<String> hashSet = y.r.f17049l;
        hashSet.add(str);
        if (hashSet.size() <= 0) {
            return;
        }
        if (rVar.f17050a == null) {
            rVar.f17050a = new Handler();
        }
        rVar.f17050a.postDelayed(new gy1.e(rVar, str, 1), WorkRequest.MIN_BACKOFF_MILLIS);
    }

    private static String ucCore7ZFilePath(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-271407874")) {
            return (String) iSurgeon.surgeon$dispatch("-271407874", new Object[]{context});
        }
        String str = y.a.a().f16956f;
        return (TextUtils.isEmpty(str) || !u.c(str)) ? a0.b(new StringBuilder(), context.getApplicationInfo().nativeLibraryDir, "/libkernelu4_7z_uc.so") : str;
    }

    public void OnScrollChanged(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "341061195")) {
            iSurgeon.surgeon$dispatch("341061195", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onScrollChanged(i10, i11, i12, i13);
        }
        try {
            onScrollChanged(i10, i11, i12, i13);
        } catch (NullPointerException e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.taobao.windvane.webview.h
    public Context _getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1775086163")) {
            return (Context) iSurgeon.surgeon$dispatch("1775086163", new Object[]{this});
        }
        Context context = getCoreView().getContext();
        return context instanceof MutableContextWrapper ? ((ContextWrapper) context).getBaseContext() : context;
    }

    @Override // android.taobao.windvane.webview.h
    @TargetApi(19)
    public boolean _post(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1249565802")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1249565802", new Object[]{this, runnable})).booleanValue();
        }
        if (isAttachedToWindow() || Build.VERSION.SDK_INT >= 24) {
            return post(runnable);
        }
        c1.n.a();
        android.taobao.windvane.webview.h.f587a0.add(runnable);
        return true;
    }

    public void addJavascriptInterface(Object obj, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112822930")) {
            iSurgeon.surgeon$dispatch("112822930", new Object[]{this, obj, str});
        } else {
            if ("accessibility".equals(str) || "accessibilityTraversal".equals(str)) {
                return;
            }
            super.addJavascriptInterface(obj, str);
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void addJsObject(String str, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1426792016")) {
            iSurgeon.surgeon$dispatch("1426792016", new Object[]{this, str, obj});
            return;
        }
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.addEntry(str, obj);
        }
    }

    @Override // android.taobao.windvane.webview.h
    public boolean back() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1968851956")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1968851956", new Object[]{this})).booleanValue();
        }
        if (!canGoBack()) {
            return false;
        }
        goBack();
        return true;
    }

    public boolean canGoBack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662335416")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("662335416", new Object[]{this})).booleanValue();
        }
        if (z0.d.c().d(3004).f17366a) {
            return false;
        }
        return super.canGoBack();
    }

    @Override // android.taobao.windvane.webview.h
    public void clearCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-729760926")) {
            iSurgeon.surgeon$dispatch("-729760926", new Object[]{this});
        } else {
            super.clearCache(true);
        }
    }

    public void clearH5MonitorData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1098349229")) {
            iSurgeon.surgeon$dispatch("1098349229", new Object[]{this});
            return;
        }
        Hashtable<String, Hashtable<String, String>> hashtable = this.mH5MonitorCache;
        if (hashtable != null) {
            hashtable.clear();
        }
    }

    public boolean containsH5MonitorData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "475535817")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("475535817", new Object[]{this, str})).booleanValue();
        }
        Hashtable<String, Hashtable<String, String>> hashtable = this.mH5MonitorCache;
        if (hashtable == null) {
            return false;
        }
        return hashtable.containsKey(str);
    }

    public void coreDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-310533832")) {
            iSurgeon.surgeon$dispatch("-310533832", new Object[]{this});
            return;
        }
        try {
            if (this.mIsCoreDestroy) {
                return;
            }
            this.mIsCoreDestroy = true;
            c1.n.g();
            InputMethodManager inputMethodManager = (InputMethodManager) this.context.getSystemService("input_method");
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(getApplicationWindowToken(), 0);
            }
            super.setWebViewClient((WebViewClient) null);
            super.setWebChromeClient((WebChromeClient) null);
            this.webViewClient = null;
            this.webChromeClient = null;
            this.context = null;
            WVJsBridge.getInstance().tryToRunTailBridges();
            this.entryManager.onDestroy();
            setOnLongClickListener((View.OnLongClickListener) null);
            this.mLongClickListener = null;
            z0.d.c().d(3003);
            z0.d.c().f(this.wvSecurityFilter);
            z0.d.c().f(this.jsPatchListener);
            removeAllViews();
            ConcurrentHashMap<String, Integer> concurrentHashMap = android.taobao.windvane.webview.h.U;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
            this.isLive = false;
            if (getParent() == null || !(getParent() instanceof ViewGroup)) {
                return;
            }
            ((ViewGroup) getParent()).removeView(this);
        } catch (Throwable th2) {
            th2.getMessage();
            c1.n.f();
        }
    }

    public boolean coreDispatchTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "863354076")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("863354076", new Object[]{this, motionEvent})).booleanValue();
        }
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
                super.coreDispatchTouchEvent(motionEvent2);
                motionEvent2.recycle();
                this.mEventSparseArray.remove(pointerId);
            }
        }
        return super.coreDispatchTouchEvent(motionEvent);
    }

    public void coreOnScrollChanged(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-273211990")) {
            iSurgeon.surgeon$dispatch("-273211990", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            OnScrollChanged(i10, i11, i12, i13);
            super.coreOnScrollChanged(i10, i11, i12, i13);
        }
    }

    public void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1930690759")) {
            iSurgeon.surgeon$dispatch("-1930690759", new Object[]{this});
            return;
        }
        if (isDestroied()) {
            return;
        }
        try {
            if (isCoreTypeAndroid()) {
                getSettings().setJavaScriptEnabled(false);
                new Handler().postDelayed(new i(), 50L);
            } else {
                super.coreDestroy();
                super.destroy();
            }
        } catch (Throwable unused) {
        }
        this.isRealDestroyed = true;
    }

    @Override // android.taobao.windvane.webview.h
    public void evaluateJavascript(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2074701413")) {
            iSurgeon.surgeon$dispatch("-2074701413", new Object[]{this, str});
        } else {
            evaluateJavascript(str, null);
        }
    }

    public void fireEvent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "708522361")) {
            iSurgeon.surgeon$dispatch("708522361", new Object[]{this, str});
        } else {
            getWVCallBackContext().fireEvent(str, "{}");
        }
    }

    public int getContentHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-83521632") ? ((Integer) iSurgeon.surgeon$dispatch("-83521632", new Object[]{this})).intValue() : (int) (super.getContentHeight() * super.getScale());
    }

    public Context getCurrentContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1687421823") ? (Context) iSurgeon.surgeon$dispatch("1687421823", new Object[]{this}) : this.context;
    }

    public String getCurrentUrl() {
        String url;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-683388615")) {
            return (String) iSurgeon.surgeon$dispatch("-683388615", new Object[]{this});
        }
        try {
            url = super.getUrl();
        } catch (Exception unused) {
            c1.n.h();
            url = null;
        }
        if (url == null) {
            c1.n.i();
            return this.currentUrl;
        }
        c1.n.i();
        return url;
    }

    @Override // android.taobao.windvane.webview.h
    public String getDataOnActive() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "902507282") ? (String) iSurgeon.surgeon$dispatch("902507282", new Object[]{this}) : this.dataOnActive;
    }

    public String getH5MonitorData(String str, String str2) {
        Hashtable<String, String> hashtable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "390657430")) {
            return (String) iSurgeon.surgeon$dispatch("390657430", new Object[]{this, str, str2});
        }
        Hashtable<String, Hashtable<String, String>> hashtable2 = this.mH5MonitorCache;
        if (hashtable2 == null || (hashtable = hashtable2.get(str)) == null) {
            return null;
        }
        return hashtable.get(str2);
    }

    public JSONObject getH5MonitorDatas() throws JSONException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1582239249")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1582239249", new Object[]{this});
        }
        if (this.mH5MonitorCache == null) {
            return new JSONObject();
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.mH5MonitorCache.keySet().iterator();
        while (it.hasNext()) {
            Hashtable<String, String> hashtable = this.mH5MonitorCache.get(it.next());
            JSONObject jSONObject = new JSONObject();
            Enumeration<String> enumerationKeys = hashtable.keys();
            while (enumerationKeys.hasMoreElements()) {
                String strNextElement = enumerationKeys.nextElement();
                jSONObject.put(strNextElement, hashtable.get(strNextElement));
            }
            jSONArray.put(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("resources", jSONArray);
        return jSONObject2;
    }

    public String getInjectJS() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "726320797") ? (String) iSurgeon.surgeon$dispatch("726320797", new Object[]{this}) : this.injectJs.toString();
    }

    @Override // android.taobao.windvane.webview.h
    public Object getJsObject(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228729395")) {
            return iSurgeon.surgeon$dispatch("1228729395", new Object[]{this, str});
        }
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager == null) {
            return null;
        }
        return wVPluginEntryManager.getEntry(str);
    }

    public android.taobao.windvane.extra.performance2.b getPerformanceDelegate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1338430842") ? (android.taobao.windvane.extra.performance2.b) iSurgeon.surgeon$dispatch("-1338430842", new Object[]{this}) : this.performanceDelegate;
    }

    @Override // android.taobao.windvane.webview.h
    public String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1578814590") ? (String) iSurgeon.surgeon$dispatch("-1578814590", new Object[]{this}) : getCurrentUrl();
    }

    @Override // android.taobao.windvane.webview.h
    public String getUserAgentString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1596228286") ? (String) iSurgeon.surgeon$dispatch("1596228286", new Object[]{this}) : getSettings().getUserAgentString();
    }

    @Override // android.taobao.windvane.webview.h
    public View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-91060550") ? (View) iSurgeon.surgeon$dispatch("-91060550", new Object[]{this}) : super.getCoreView();
    }

    public WVCallBackContext getWVCallBackContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-175488815") ? (WVCallBackContext) iSurgeon.surgeon$dispatch("-175488815", new Object[]{this}) : new WVCallBackContext(this);
    }

    @Nullable
    public k0.g getWvPerformance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1387290427") ? (k0.g) iSurgeon.surgeon$dispatch("-1387290427", new Object[]{this}) : this.wvPerformance;
    }

    public android.taobao.windvane.webview.j getWvUIModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-674108980") ? (android.taobao.windvane.webview.j) iSurgeon.surgeon$dispatch("-674108980", new Object[]{this}) : this.wvUIModel;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        LinearLayout linearLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-997275349")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-997275349", new Object[]{this, message})).booleanValue();
        }
        switch (message.what) {
            case 400:
                android.taobao.windvane.webview.j jVar = this.wvUIModel;
                if ((jVar != null) & jVar.f594g) {
                    jVar.e();
                    AbstractNaviBar abstractNaviBar = this.wvUIModel.f590c;
                    if (abstractNaviBar != null) {
                        abstractNaviBar.startLoading();
                    }
                }
                return true;
            case 401:
                android.taobao.windvane.webview.j jVar2 = this.wvUIModel;
                if ((jVar2 != null) & jVar2.f594g) {
                    jVar2.a();
                    AbstractNaviBar abstractNaviBar2 = this.wvUIModel.f590c;
                    if (abstractNaviBar2 != null) {
                        abstractNaviBar2.resetState();
                    }
                }
                if (this.onErrorTime != 0 && System.currentTimeMillis() - this.onErrorTime > 3000 && (linearLayout = this.wvUIModel.f591d) != null && linearLayout.getVisibility() != 8) {
                    linearLayout.setVisibility(8);
                    return true;
                }
                return true;
            case 402:
                this.wvUIModel.b();
                this.onErrorTime = System.currentTimeMillis();
                android.taobao.windvane.webview.j jVar3 = this.wvUIModel;
                if ((jVar3 != null) & jVar3.f594g) {
                    jVar3.a();
                    return true;
                }
                return true;
            case 403:
                android.taobao.windvane.webview.j jVar4 = this.wvUIModel;
                if ((jVar4 != null) & jVar4.f594g) {
                    jVar4.a();
                    return true;
                }
                return true;
            case AHECallBackContext.FAIL_CODE_404 /* 404 */:
                try {
                    Toast.makeText(this.context, c1.e.b() ? "图片保存到相册成功" : "Success to save picture", 1).show();
                    return true;
                } catch (Exception e10) {
                    e10.getMessage();
                    c1.n.g();
                }
                break;
            case 405:
                try {
                    Toast.makeText(this.context, c1.e.b() ? "图片保存到相册失败" : "Failed to save picture", 1).show();
                    return true;
                } catch (Exception e11) {
                    e11.getMessage();
                    c1.n.g();
                }
                break;
            default:
                return false;
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void hideLoadingView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1643277236")) {
            iSurgeon.surgeon$dispatch("1643277236", new Object[]{this});
            return;
        }
        android.taobao.windvane.webview.j jVar = this.wvUIModel;
        if (jVar != null) {
            jVar.a();
        }
    }

    public void injectJsEarly(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1653548244")) {
            iSurgeon.surgeon$dispatch("1653548244", new Object[]{this, str});
            return;
        }
        if (str.startsWith("javascript:")) {
            str = str.replace("javascript:", CodeInputView.EMPTY_TEXT);
        }
        StringBuilder sb2 = this.injectJs;
        sb2.append(str);
        sb2.append(";\n");
        if (getUCExtension() != null) {
            getUCExtension().setInjectJSProvider(new j(), 1);
        }
    }

    public void insertH5MonitorData(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1664853773")) {
            iSurgeon.surgeon$dispatch("-1664853773", new Object[]{this, str, str2, str3});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mH5MonitorCache == null) {
            this.mH5MonitorCache = new Hashtable<>();
        }
        Hashtable<String, String> hashtable = this.mH5MonitorCache.get(str);
        if (hashtable == null) {
            hashtable = new Hashtable<>();
            this.mH5MonitorCache.put(str, hashtable);
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = CodeInputView.EMPTY_TEXT;
        }
        hashtable.put(str2, str3);
    }

    public boolean isLive() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "603456709") ? ((Boolean) iSurgeon.surgeon$dispatch("603456709", new Object[]{this})).booleanValue() : this.isLive;
    }

    public void isPageEmpty(l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "498830762")) {
            iSurgeon.surgeon$dispatch("498830762", new Object[]{this, lVar});
        } else {
            evaluateJavascript("(function(d){var filteredTagNames={'IFRAME':1,'STYLE':1,'HTML':1,'BODY':1,'HEAD':1,'SCRIPT':1,'TITLE':1};if(d.body){for(var nodes=d.body.childNodes,i=0;i<nodes.length;i++){var node=nodes[i];if(node!=undefined){if(node.nodeType==1&&filteredTagNames[node.tagName]!=1&&node.style.display!='none'){return'0'}else if(node.nodeType==3&&node.nodeValue.trim().length>0){return'0'}}}}return'1'}(document))", new b());
        }
    }

    public boolean isStaticWebView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "63168278") ? ((Boolean) iSurgeon.surgeon$dispatch("63168278", new Object[]{this})).booleanValue() : this.mIsStaticWebView;
    }

    @Override // android.taobao.windvane.webview.h
    public void loadUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "709003636")) {
            iSurgeon.surgeon$dispatch("709003636", new Object[]{this, str});
            return;
        }
        if (str == null) {
            return;
        }
        boolean zA = c1.p.a(str);
        if (zA && y.q.b(str)) {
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
        if (zA) {
            try {
                HashMap map2 = new HashMap();
                map2.put("userAgent", getUserAgentString());
                String strPrefetchData = WMLPrefetch.getInstance().prefetchData(str, map2);
                if (!TextUtils.isEmpty(strPrefetchData)) {
                    str = strPrefetchData;
                }
            } catch (Throwable th2) {
                th2.getMessage();
                c1.n.g();
                th2.getStackTrace();
            }
        }
        if (zA && isCoreTypeU4()) {
            tryPrcacheDocument(str);
        }
        try {
            android.taobao.windvane.extra.uc.h.d().g(this, str);
            c1.n.f();
            super.loadUrl(str);
        } catch (Exception e11) {
            e11.getMessage();
            c1.n.g();
        }
    }

    public void onActivityResult(int i10, int i11, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1032932521")) {
            iSurgeon.surgeon$dispatch("1032932521", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), intent});
            return;
        }
        if (i10 == 15 && this.webChromeClient.f442c != null) {
            this.webChromeClient.f442c.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(i11, intent));
            this.webChromeClient.f442c = null;
        }
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onActivityResult(i10, i11, intent);
        }
    }

    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117775337")) {
            iSurgeon.surgeon$dispatch("2117775337", new Object[]{this});
            return;
        }
        c1.n.a();
        ArrayList arrayList = android.taobao.windvane.webview.h.f587a0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        arrayList.clear();
        super.onAttachedToWindow();
    }

    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1541951284")) {
            iSurgeon.surgeon$dispatch("-1541951284", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        android.taobao.windvane.extra.uc.h.d().h(this);
        ArrayList arrayList = android.taobao.windvane.webview.h.f587a0;
        if (arrayList.size() != 0) {
            arrayList.clear();
        }
        if (!this.mIsCoreDestroy || this.isRealDestroyed) {
            return;
        }
        c1.n.f();
        try {
            if (isCoreTypeAndroid()) {
                getSettings().setJavaScriptEnabled(false);
                new Handler().postDelayed(new h(), 50L);
            } else {
                super.coreDestroy();
                super.destroy();
            }
        } catch (Throwable unused) {
        }
        this.isRealDestroyed = true;
    }

    public void onLowMemory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-526956451")) {
            iSurgeon.surgeon$dispatch("-526956451", new Object[]{this});
        }
    }

    public void onMessage(int i10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "801834612")) {
            iSurgeon.surgeon$dispatch("801834612", new Object[]{this, Integer.valueOf(i10), obj});
        } else if (this.mHandler != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.obj = obj;
            this.mHandler.sendMessage(messageObtain);
        }
    }

    @TargetApi(11)
    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "652872380")) {
            iSurgeon.surgeon$dispatch("652872380", new Object[]{this});
            return;
        }
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onPause();
        }
        super.onPause();
        z0.d.c().d(3001);
    }

    @TargetApi(11)
    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "411993803")) {
            iSurgeon.surgeon$dispatch("411993803", new Object[]{this});
            return;
        }
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onResume();
        }
        try {
            super.onResume();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        z0.d.c().e(3002, this, getUrl(), new Object[0]);
        this.isLive = true;
    }

    public void onWindowVisibilityChanged(int i10) {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919304771")) {
            iSurgeon.surgeon$dispatch("919304771", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 == 0) {
            Context context_getContext = _getContext();
            if ((context_getContext instanceof Activity) && (window = ((Activity) context_getContext).getWindow()) != null) {
                View decorView = window.getDecorView();
                decorView.postDelayed(new g(decorView), 100L);
            }
        }
        super.onWindowVisibilityChanged(i10);
    }

    public void postUrl(String str, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "710062197")) {
            iSurgeon.surgeon$dispatch("710062197", new Object[]{this, str, bArr});
            return;
        }
        if (str == null) {
            return;
        }
        if (!c1.p.a(str) || !y.q.b(str)) {
            try {
                android.taobao.windvane.extra.uc.h.d().g(this, str);
                c1.n.f();
                super.postUrl(str, bArr);
                return;
            } catch (Exception e10) {
                e10.getMessage();
                c1.n.g();
                return;
            }
        }
        String str2 = y.l.a().f17022a;
        if (TextUtils.isEmpty(str2)) {
            HashMap map = new HashMap(2);
            map.put("cause", "POST_ACCESS_FORBIDDEN");
            map.put("url", str);
            onMessage(402, map);
            return;
        }
        try {
            loadUrl(str2);
        } catch (Exception e11) {
            e11.getMessage();
            c1.n.g();
        }
    }

    public void refresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "582358200")) {
            iSurgeon.surgeon$dispatch("582358200", new Object[]{this});
        } else {
            reload();
        }
    }

    public void reload() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374392702")) {
            iSurgeon.surgeon$dispatch("1374392702", new Object[]{this});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("userAgent", getUserAgentString());
            WMLPrefetch.getInstance().prefetchData(getCurrentUrl(), map);
        } catch (Throwable th2) {
            th2.getMessage();
            c1.n.g();
            th2.printStackTrace();
        }
        super.reload();
    }

    public void script2NativeCallback(String str, ValueCallback<String> valueCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1687820288")) {
            iSurgeon.surgeon$dispatch("-1687820288", new Object[]{this, str, valueCallback});
            return;
        }
        int i10 = this.mWvNativeCallbackId + 1;
        this.mWvNativeCallbackId = i10;
        c1.o.f4591a.put(String.valueOf(i10), valueCallback);
        loadUrl("javascript:console.log('wvNativeCallback/" + i10 + "/'+function(){var s = " + str + "; return (typeof s === 'object' ? JSON.stringify(s) : typeof s === 'string' ? '\"' + s + '\"' : s);}())");
    }

    public void setCurrentUrl(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "553890895")) {
            iSurgeon.surgeon$dispatch("553890895", new Object[]{this, str, str2});
        } else {
            this.currentUrl = str;
            c1.n.i();
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void setDataOnActive(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1689164276")) {
            iSurgeon.surgeon$dispatch("-1689164276", new Object[]{this, str});
        } else {
            this.dataOnActive = str;
        }
    }

    public void setOnErrorTime(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074770943")) {
            iSurgeon.surgeon$dispatch("-1074770943", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.onErrorTime = j10;
        }
    }

    public void setOuterContext(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1607189739")) {
            iSurgeon.surgeon$dispatch("1607189739", new Object[]{this, context});
            return;
        }
        Context context2 = this.context;
        if (context2 instanceof MutableContextWrapper) {
            ((MutableContextWrapper) context2).setBaseContext(context);
        } else {
            this.context = context;
        }
        if (b0.a.a().c() && (getContext() instanceof MutableContextWrapper)) {
            ((MutableContextWrapper) getContext()).setBaseContext(context);
        }
    }

    public void setPageCacheCapacity(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1848154615")) {
            iSurgeon.surgeon$dispatch("1848154615", new Object[]{this, Integer.valueOf(i10)});
        } else {
            getUCExtension();
        }
    }

    public void setPerformanceDelegate(android.taobao.windvane.extra.performance2.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1763220308")) {
            iSurgeon.surgeon$dispatch("-1763220308", new Object[]{this, bVar});
        } else {
            this.performanceDelegate = bVar;
        }
    }

    public void setSupportDownload(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390957262")) {
            iSurgeon.surgeon$dispatch("-1390957262", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.supportDownload = z10;
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void setUserAgentString(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774717320")) {
            iSurgeon.surgeon$dispatch("-1774717320", new Object[]{this, str});
        } else {
            getSettings().setUserAgentString(str);
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290408806")) {
            iSurgeon.surgeon$dispatch("-290408806", new Object[]{this, webChromeClient});
        } else {
            if (!(webChromeClient instanceof t)) {
                throw new WindVaneError("Your WebChromeClient must be extended from WVUCWebChromeClient");
            }
            t tVar = (t) webChromeClient;
            this.webChromeClient = tVar;
            tVar.f441b = this;
            super.setWebChromeClient(webChromeClient);
        }
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1687430790")) {
            iSurgeon.surgeon$dispatch("-1687430790", new Object[]{this, webViewClient});
        } else {
            if (!(webViewClient instanceof w)) {
                throw new WindVaneError("Your WebViewClient must be extended from WVUCWebViewClient");
            }
            this.webViewClient = (w) webViewClient;
            super.setWebViewClient(webViewClient);
        }
    }

    public void setWvPerformance(@Nullable k0.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1478148365")) {
            iSurgeon.surgeon$dispatch("-1478148365", new Object[]{this, gVar});
        } else {
            this.wvPerformance = gVar;
        }
    }

    public void setWvUIModel(android.taobao.windvane.webview.j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189025022")) {
            iSurgeon.surgeon$dispatch("-1189025022", new Object[]{this, jVar});
        } else {
            this.wvUIModel = jVar;
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void showLoadingView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2042673617")) {
            iSurgeon.surgeon$dispatch("-2042673617", new Object[]{this});
            return;
        }
        android.taobao.windvane.webview.j jVar = this.wvUIModel;
        if (jVar != null) {
            jVar.e();
        }
    }

    public void stopLoading() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1007339175")) {
            iSurgeon.surgeon$dispatch("-1007339175", new Object[]{this});
        } else {
            isStop = true;
            super.stopLoading();
        }
    }

    public static void initUCCore(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "886166990")) {
            iSurgeon.surgeon$dispatch("886166990", new Object[]{context});
            return;
        }
        if (y.a.a().f16958h == null) {
            new AndroidRuntimeException("WVUCWebView: can not init uc core for uc key is null").printStackTrace();
            return;
        }
        if (y.a.f16949n == null) {
            new AndroidRuntimeException("WVUCWebView: can not init uc core for context is nulll").printStackTrace();
            return;
        }
        AtomicBoolean atomicBoolean = sCoreInitialized;
        if (!atomicBoolean.compareAndSet(false, true)) {
            c1.n.a();
            return;
        }
        try {
            if (!s.c() && s.d()) {
                c1.n.f();
                atomicBoolean.set(true);
                return;
            }
            if (c1.e.a() && TextUtils.equals("true", UCSoSettings.getInstance().UC_CORE_THICK) && y.a.a().f16959i) {
                openUCDebug = true;
            }
            c1.n.f();
            System.out.println("==bug, initUCCore, will invoke initUCLIb");
            try {
                shouldUCLibInit.set(true);
                c1.n.g();
                y.a aVarA = y.a.a();
                if (aVarA != null) {
                    initUCLIb(aVarA.f16958h, y.a.f16949n);
                } else {
                    initUCLIb(null, y.a.f16949n);
                }
            } catch (Throwable unused) {
                initUCLIb(y.a.f16949n);
            }
        } catch (Exception unused2) {
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752234017")) {
            iSurgeon.surgeon$dispatch("1752234017", new Object[]{this, str, valueCallback});
            return;
        }
        c1.n.a();
        if (this.isLive) {
            if (str.length() > 10 && "javascript:".equals(str.substring(0, 11).toLowerCase())) {
                str = str.substring(11);
            }
            if (!evaluateJavascriptSupported && getCurrentViewCoreType() != 3) {
                if (valueCallback != null) {
                    script2NativeCallback(str, valueCallback);
                    return;
                }
                loadUrl("javascript:" + str);
                return;
            }
            try {
                super.evaluateJavascript(str, valueCallback);
            } catch (Exception unused) {
                if (getCurrentViewCoreType() != 3) {
                    evaluateJavascriptSupported = false;
                    evaluateJavascript(str, valueCallback);
                    q0.a.commitUCWebviewError("2", str, "exception");
                }
            } catch (NoSuchMethodError unused2) {
                if (getCurrentViewCoreType() != 3) {
                    evaluateJavascriptSupported = false;
                    evaluateJavascript(str, valueCallback);
                }
            }
        }
    }

    @Override // android.taobao.windvane.webview.h
    public void fireEvent(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038542589")) {
            iSurgeon.surgeon$dispatch("-2038542589", new Object[]{this, str, str2});
        } else {
            getWVCallBackContext().fireEvent(str, str2);
        }
    }

    private static boolean initUCLIb(String[] strArr, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "93201401")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("93201401", new Object[]{strArr, context})).booleanValue();
        }
        c1.n.a();
        y.g gVar = y.f.f16985a;
        setUseSystemWebView(gVar.f16993g);
        c1.n.a();
        if (b0.a.a().c()) {
            return true;
        }
        try {
            setUcCoreUrl(gVar.f16995i);
            if (android.taobao.windvane.extra.uc.j.g(context)) {
                c1.n.f();
                return false;
            }
            android.taobao.windvane.extra.uc.j.b(context);
            String str = "type:" + UCSoSettings.getInstance().UC_CORE_TYPE + ", " + ("true".equals(UCSoSettings.getInstance().UC_DEBUGGABLE) ? CodeInputView.EMPTY_TEXT : "no") + "  debuggable uc kernel";
            PrintStream printStream = System.out;
            StringBuilder sb2 = new StringBuilder("==bug, initUCLIb, innerSo ");
            b0.a.a().getClass();
            sb2.append(b0.a.b(context));
            printStream.println(sb2.toString());
            b0.a.a().getClass();
            if (b0.a.b(context)) {
                INNER = true;
                "current:".concat(str);
                c1.n.f();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                android.taobao.windvane.extra.uc.j.d(context, android.taobao.windvane.extra.uc.g.a(context), strArr);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                System.out.println("==bug, initUCLIb, initU4ByCompressedLib cost: " + jElapsedRealtime2);
                sUCSetupServiceInit.set(true);
                return !mUseSystemWebView;
            }
            String str2 = y.a.a().f16955e;
            if (!TextUtils.isEmpty(str2)) {
                "当前已解压".concat(str);
                c1.n.f();
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                android.taobao.windvane.extra.uc.j.e(context, str2, strArr);
                long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
                System.out.println("==bug, initUCLIb, initU4ByExtractedDir cost: " + jElapsedRealtime4);
                sUCSetupServiceInit.set(true);
                return !mUseSystemWebView;
            }
            return false;
        } catch (Exception e10) {
            e10.getMessage();
            c1.n.g();
        }
    }

    public WVUCWebView(Context context, AttributeSet attributeSet, boolean z10) {
        super(context, attributeSet, z10);
        this.bizCode = CodeInputView.EMPTY_TEXT;
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = CodeInputView.EMPTY_TEXT;
        this.currentUrl = null;
        this.mPopupMenuTags = new String[]{c1.e.b() ? "保存到相册" : "Save to album"};
        this.mLongClickListener = null;
        this.popupClickListener = new a();
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.mIsStaticWebView = false;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.context = context;
        init(z10);
    }

    public WVUCWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, isUseSystemWebView(context));
        this.bizCode = CodeInputView.EMPTY_TEXT;
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = CodeInputView.EMPTY_TEXT;
        this.currentUrl = null;
        this.mPopupMenuTags = new String[]{c1.e.b() ? "保存到相册" : "Save to album"};
        this.mLongClickListener = null;
        this.popupClickListener = new a();
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.mIsStaticWebView = false;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        boolean zIsUseSystemWebView = isUseSystemWebView(context);
        this.context = context;
        init(zIsUseSystemWebView);
    }

    public WVUCWebView(Context context) {
        super(context, isUseSystemWebView(context));
        this.bizCode = CodeInputView.EMPTY_TEXT;
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = CodeInputView.EMPTY_TEXT;
        this.currentUrl = null;
        this.mPopupMenuTags = new String[]{c1.e.b() ? "保存到相册" : "Save to album"};
        this.mLongClickListener = null;
        this.popupClickListener = new a();
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.mIsStaticWebView = false;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.context = context;
        init(isUseSystemWebView(context));
    }

    public WVUCWebView(Context context, boolean z10) {
        super(context, isUseSystemWebView(context));
        this.bizCode = CodeInputView.EMPTY_TEXT;
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = CodeInputView.EMPTY_TEXT;
        this.currentUrl = null;
        this.mPopupMenuTags = new String[]{c1.e.b() ? "保存到相册" : "Save to album"};
        this.mLongClickListener = null;
        this.popupClickListener = new a();
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.mIsStaticWebView = false;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.context = context;
        this.mIsStaticWebView = z10;
        if (q0.o.getWvMonitorInterface() != null) {
            q0.o.getWvMonitorInterface().WebViewWrapType(context.getClass().getSimpleName());
        }
        init(z10);
    }

    public WVUCWebView(Builder builder) {
        super(builder.f315b, builder.f314a == 2);
        this.bizCode = CodeInputView.EMPTY_TEXT;
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = CodeInputView.EMPTY_TEXT;
        this.currentUrl = null;
        this.mPopupMenuTags = new String[]{c1.e.b() ? "保存到相册" : "Save to album"};
        this.mLongClickListener = null;
        this.popupClickListener = new a();
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.mIsStaticWebView = false;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        boolean z10 = builder.f314a == 2;
        this.context = builder.f315b;
        init(z10);
    }
}
