package com.uc.webview.export;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.Rect;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.print.PrintDocumentAdapter;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import com.taobao.orange.OConstant;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.base.t;
import com.uc.webview.base.task.k;
import com.uc.webview.base.task.l;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.base.timing.TraceEvent;
import com.uc.webview.export.extension.JSInterface;
import com.uc.webview.export.extension.Sdk2CoreHost;
import com.uc.webview.export.extension.StorageUtils;
import com.uc.webview.export.extension.UCExtension;
import com.uc.webview.internal.android.WebViewAndroid;
import com.uc.webview.internal.h;
import com.uc.webview.internal.i;
import com.uc.webview.internal.interfaces.IPlatformPort;
import com.uc.webview.internal.interfaces.IWebView;
import com.uc.webview.internal.interfaces.IWebViewOverride;
import com.uc.webview.internal.m;
import com.uc.webview.internal.stats.v;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class WebView extends FrameLayout implements IWebViewOverride {
    public static final int CORE_TYPE_ANDROID = 2;
    public static final int CORE_TYPE_INVALID = 0;
    public static final int CORE_TYPE_U3 = 1;
    public static final int CORE_TYPE_U4 = 3;
    public static final int CREATE_FLAG_FORCE_USING_SYSTEM = 2;
    public static final int CREATE_FLAG_QUICK = 1;

    @Deprecated
    public static final int CREATE_FLAG_USE_BACKUP_RENDER = 1024;

    @Deprecated
    public static final int CREATE_FLAG_USE_BACKUP_RENDER_IF_READY = 2048;

    @Deprecated
    public static final int CREATE_FLAG_USE_ISOLATE_RENDER = 4096;
    public static final int DEFAULT_CORE_TYPE = 1;
    public static final String SCHEME_GEO = "geo:0,0?q=";
    public static final String SCHEME_MAILTO = "mailto:";
    public static final String SCHEME_TEL = "tel:";
    private static final String TAG = "WebView";
    private static final int UPLOAD_SAMPLING_RATE = 1;
    private static boolean sIsFirstU4Created = false;
    private static Boolean sIsSupportWebViewCoreDraw;
    private static final Random sRandom = new Random();
    private int mCoreType;
    private boolean mDestroied;
    private RuntimeException mDestroyException;
    private boolean mIsDraw;
    private BackgroundInjector mLastInjector;
    private WebSettings mSettings;
    private m mStatusMonitor;
    private UCExtension mUCExtension;
    protected IWebView mWebView;
    private final Looper mWebViewThread;

    @Api
    public class BackgroundInjector {
        private int mProcId;
        private int mRoutingId;

        public /* synthetic */ BackgroundInjector(WebView webView, int i, int i2, a aVar) {
            this(i, i2);
        }

        public void evaluateJavascript(String str, ValueCallback<Map<String, Object>> valueCallback) {
            Sdk2CoreHost.impl().invoke(62121061, new Object[]{str, Integer.valueOf(this.mProcId), Integer.valueOf(this.mRoutingId), valueCallback});
        }

        public int getProcId() {
            return this.mProcId;
        }

        public int getRoutingId() {
            return this.mRoutingId;
        }

        private BackgroundInjector(int i, int i2) {
            this.mProcId = i;
            this.mRoutingId = i2;
        }
    }

    @Api
    public interface FindListener {
        void onFindResultReceived(int i, int i2, boolean z);
    }

    @Api
    public class HitTestResult {

        @Deprecated
        public static final int ANCHOR_TYPE = 1;
        public static final int EDIT_TEXT_TYPE = 9;
        public static final int EMAIL_TYPE = 4;
        public static final int GEO_TYPE = 3;

        @Deprecated
        public static final int IMAGE_ANCHOR_TYPE = 6;
        public static final int IMAGE_TYPE = 5;
        public static final int PHONE_TYPE = 2;
        public static final int SRC_ANCHOR_TYPE = 7;
        public static final int SRC_IMAGE_ANCHOR_TYPE = 8;
        public static final int UNKNOWN_TYPE = 0;
        private IWebView.IHitTestResult mHitTestResult;

        public /* synthetic */ HitTestResult(WebView webView, IWebView.IHitTestResult iHitTestResult, a aVar) {
            this(iHitTestResult);
        }

        public String getExtra() {
            return this.mHitTestResult.getExtra();
        }

        public int getType() {
            return this.mHitTestResult.getType();
        }

        public IWebView.IHitTestResult innerResult() {
            return this.mHitTestResult;
        }

        public HitTestResult() {
        }

        private HitTestResult(IWebView.IHitTestResult iHitTestResult) {
            this.mHitTestResult = iHitTestResult;
        }
    }

    @Api
    public static abstract class VisualStateCallback {
        public abstract void onComplete(long j);
    }

    @Api
    public class WebViewTransport {
        private WebView mWebview;

        public WebViewTransport() {
        }

        public synchronized WebView getWebView() {
            return this.mWebview;
        }

        public synchronized void setWebView(WebView webView) {
            this.mWebview = webView;
        }
    }

    public WebView(Context context) throws RuntimeException {
        this(context, null, R.attr.webViewStyle, false, false, false);
    }

    public static <T extends WebView> void asyncNew(Class<T> cls, Class<?>[] clsArr, Object[] objArr, ValueCallback<Pair<T, Throwable>> valueCallback) {
        l.a("asyncNew", new e(cls, clsArr, objArr, valueCallback));
    }

    private void checkIfDestroyed() {
        if (this.mWebView == null) {
            if (this.mDestroyException == null) {
                throw new IllegalStateException("WebView had destroyed,forbid it's interfaces to be called.");
            }
            throw new IllegalStateException("WebView had destroyed,forbid it's interfaces to be called.", this.mDestroyException);
        }
    }

    private void checkThread() {
        if (GlobalSettings.getBoolValue(97) && this.mWebViewThread != null && Looper.myLooper() != this.mWebViewThread && sRandom.nextInt(100) < 1) {
            l.a(new k("wvcit", new f(new Throwable("WebView Method was called on invalid thread"))), 2000L);
        }
    }

    public static void clearClientCertPreferences(Runnable runnable) {
        if (getCoreType() != 2) {
            Sdk2CoreHost.impl().clearClientCertPreferences(runnable);
            return;
        }
        try {
            android.webkit.WebView.clearClientCertPreferences(runnable);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int createAdditionFlags(boolean z, boolean z2, int i) {
        if (z) {
            i |= 2;
        }
        return z2 ? i | 1 : i;
    }

    private Map<String, Object> createAdditionalParams(int i) {
        int i2;
        HashMap map = new HashMap();
        map.put("createFlags", Integer.valueOf(i));
        if ((i & 2048) != 0) {
            i2 = 3;
        } else {
            i2 = (i & 1024) != 0 ? 2 : 0;
        }
        if ((i & 4096) != 0) {
            i2 |= 256;
        }
        map.put("renderProcStrategy", Integer.valueOf(i2));
        return map;
    }

    private static void dumpChildTree(View view, String str) {
        Objects.toString(view);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            try {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    dumpChildTree(viewGroup.getChildAt(i), "  " + str);
                }
            } catch (Throwable th) {
                th.toString();
            }
        }
    }

    public static void enableSlowWholeDocumentDraw() {
        try {
            t.a(h.c() ? "android.webkit.WebView" : "com.uc.aosp.android.webkit.WebView", "enableSlowWholeDocumentDraw", (Class[]) null, (Object[]) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int getCoreType() {
        h.a();
        return h.b.get();
    }

    private void printStackTraceIfInDraw() {
        if (this.mIsDraw) {
            new RuntimeException("add or remove view in export.WebView.draw").printStackTrace();
        }
    }

    private void releasesharedHandles(JSInterface.SharedMemoryHandle[] sharedMemoryHandleArr) {
        for (JSInterface.SharedMemoryHandle sharedMemoryHandle : sharedMemoryHandleArr) {
            sharedMemoryHandle.release();
        }
    }

    public static void setWebContentsDebuggingEnabled(boolean z) {
        if (getCoreType() != 2) {
            Sdk2CoreHost.impl().setWebContentsDebuggingEnabled(z);
            return;
        }
        try {
            android.webkit.WebView.setWebContentsDebuggingEnabled(z);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateContext(Context context) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.updateContext(context);
        }
    }

    public void addJavascriptInterface(Object obj, String str) {
        checkIfDestroyed();
        this.mWebView.addJavascriptInterface(obj, str);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        printStackTraceIfInDraw();
        super.addView(view, layoutParams);
    }

    public boolean canGoBack() {
        checkIfDestroyed();
        return this.mWebView.canGoBack();
    }

    public boolean canGoBackOrForward(int i) {
        checkIfDestroyed();
        return this.mWebView.canGoBackOrForward(i);
    }

    public boolean canGoForward() {
        checkIfDestroyed();
        return this.mWebView.canGoForward();
    }

    @Deprecated
    public boolean canZoomIn() {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.canZoomIn();
        }
        return false;
    }

    @Deprecated
    public boolean canZoomOut() {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.canZoomOut();
        }
        return false;
    }

    @Deprecated
    public Picture capturePicture() {
        checkIfDestroyed();
        return this.mWebView.capturePicture();
    }

    public void clearCache(boolean z) {
        checkIfDestroyed();
        this.mWebView.clearCache(z);
    }

    public void clearFormData() {
        checkIfDestroyed();
        this.mWebView.clearFormData();
    }

    public void clearHistory() {
        checkIfDestroyed();
        this.mWebView.clearHistory();
    }

    public void clearMatches() {
        checkIfDestroyed();
        this.mWebView.clearMatches();
    }

    public void clearSslPreferences() {
        checkIfDestroyed();
        this.mWebView.clearSslPreferences();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        try {
            UCExtension uCExtension = this.mUCExtension;
            if (uCExtension != null) {
                Integer num = (Integer) uCExtension.impl().invoke(920343247, null);
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            }
            IWebView iWebView = this.mWebView;
            if (iWebView instanceof WebViewAndroid) {
                return ((WebViewAndroid) iWebView).superComputeHorizontalScrollExtent();
            }
            return 0;
        } catch (Throwable th) {
            Log.d(TAG, "computeHorizontalScrollExtent failed", th);
            return 0;
        }
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        try {
            UCExtension uCExtension = this.mUCExtension;
            if (uCExtension != null) {
                Integer num = (Integer) uCExtension.impl().invoke(1189607480, null);
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            }
            IWebView iWebView = this.mWebView;
            if (iWebView instanceof WebViewAndroid) {
                return ((WebViewAndroid) iWebView).superComputeHorizontalScrollOffset();
            }
            return 0;
        } catch (Throwable th) {
            Log.d(TAG, "computeHorizontalScrollOffset failed", th);
            return 0;
        }
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        try {
            UCExtension uCExtension = this.mUCExtension;
            if (uCExtension != null) {
                Integer num = (Integer) uCExtension.impl().invoke(-97543976, null);
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            }
            IWebView iWebView = this.mWebView;
            if (iWebView instanceof WebViewAndroid) {
                return ((WebViewAndroid) iWebView).superComputeHorizontalScrollRange();
            }
            return 0;
        } catch (Throwable th) {
            Log.d(TAG, "computeHorizontalScrollRange failed", th);
            return 0;
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        try {
            UCExtension uCExtension = this.mUCExtension;
            if (uCExtension != null) {
                Integer num = (Integer) uCExtension.impl().invoke(-1795795423, null);
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            }
            IWebView iWebView = this.mWebView;
            if (iWebView instanceof WebViewAndroid) {
                return ((WebViewAndroid) iWebView).superComputeVerticalScrollExtent();
            }
            return 0;
        } catch (Throwable th) {
            Log.d(TAG, "computeVerticalScrollExtent failed", th);
            return 0;
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        try {
            UCExtension uCExtension = this.mUCExtension;
            if (uCExtension != null) {
                Integer num = (Integer) uCExtension.impl().invoke(-1526531190, null);
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            }
            IWebView iWebView = this.mWebView;
            if (iWebView instanceof WebViewAndroid) {
                return ((WebViewAndroid) iWebView).superComputeVerticalScrollOffset();
            }
            return 0;
        } catch (Throwable th) {
            Log.d(TAG, "computeVerticalScrollOffset failed", th);
            return 0;
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        try {
            UCExtension uCExtension = this.mUCExtension;
            if (uCExtension != null) {
                Integer num = (Integer) uCExtension.impl().invoke(-1847729338, null);
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            }
            IWebView iWebView = this.mWebView;
            if (iWebView instanceof WebViewAndroid) {
                return ((WebViewAndroid) iWebView).superComputeVerticalScrollRange();
            }
            return 0;
        } catch (Throwable th) {
            Log.d(TAG, "computeVerticalScrollRange failed", th);
            return 0;
        }
    }

    public WebBackForwardList copyBackForwardList() {
        checkIfDestroyed();
        return this.mWebView.copyBackForwardListInner();
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewOverride
    public void coreComputeScroll() {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superComputeScroll();
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewOverride
    public void coreDestroy() {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superDestroy();
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewOverride
    public boolean coreDispatchTouchEvent(MotionEvent motionEvent) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.superDispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewOverride
    public void coreDraw(Canvas canvas) {
        IWebView iWebView;
        if (sIsSupportWebViewCoreDraw != Boolean.FALSE || (iWebView = this.mWebView) == null) {
            return;
        }
        iWebView.superDraw(canvas);
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewOverride
    public void coreOnConfigurationChanged(Configuration configuration) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superOnConfigurationChanged(configuration);
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewOverride
    public void coreOnInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewOverride
    public void coreOnInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        }
    }

    public boolean coreOnInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            UCExtension uCExtension = this.mUCExtension;
            if (uCExtension != null) {
                return ((Boolean) uCExtension.impl().invoke(-1388607357, new Object[]{motionEvent})).booleanValue();
            }
            IWebView iWebView = this.mWebView;
            if (iWebView instanceof WebViewAndroid) {
                return ((WebViewAndroid) iWebView).onInterceptTouchEvent(motionEvent);
            }
            return false;
        } catch (Throwable th) {
            Log.d(TAG, "coreOnInterceptTouchEvent failed", th);
        }
    }

    public void coreOnOverScrolled(int i, int i2, boolean z, boolean z2) {
        try {
            UCExtension uCExtension = this.mUCExtension;
            if (uCExtension != null) {
                uCExtension.impl().invoke(1106731133, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2)});
                return;
            }
            IWebView iWebView = this.mWebView;
            if (iWebView instanceof WebViewAndroid) {
                ((WebViewAndroid) iWebView).superOnOverScrolled(i, i2, z, z2);
            }
        } catch (Throwable th) {
            Log.d(TAG, "coreOnOverScrolled failed", th);
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewOverride
    public void coreOnScrollChanged(int i, int i2, int i3, int i4) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superOnScrollChanged(i, i2, i3, i4);
        }
    }

    public boolean coreOnTouchEvent(MotionEvent motionEvent) {
        try {
            UCExtension uCExtension = this.mUCExtension;
            if (uCExtension != null) {
                return ((Boolean) uCExtension.impl().invoke(561716256, new Object[]{motionEvent})).booleanValue();
            }
            IWebView iWebView = this.mWebView;
            if (iWebView instanceof WebViewAndroid) {
                return ((WebViewAndroid) iWebView).onTouchEvent(motionEvent);
            }
            return false;
        } catch (Throwable th) {
            Log.d(TAG, "coreOnTouchEvent failed", th);
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewOverride
    public void coreOnVisibilityChanged(View view, int i) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superOnVisibilityChanged(view, i);
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewOverride
    public boolean coreOverScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.superOverScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
        return false;
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewOverride
    public boolean corePerformAccessibilityAction(int i, Bundle bundle) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.performAccessibilityAction(i, bundle);
        }
        return false;
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewOverride
    public void coreRequestLayout() {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superRequestLayout();
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewOverride
    public void coreSetVisibility(int i) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superSetVisibility(i);
        }
    }

    public BackgroundInjector createBackgroundInjector() {
        checkIfDestroyed();
        int[] renderPidAndRouteId = getUCExtension().getRenderPidAndRouteId();
        a aVar = null;
        if (renderPidAndRouteId == null) {
            return null;
        }
        int i = renderPidAndRouteId[0];
        int i2 = renderPidAndRouteId[1];
        BackgroundInjector backgroundInjector = this.mLastInjector;
        if (backgroundInjector != null && backgroundInjector.getProcId() == i && this.mLastInjector.getRoutingId() == i2) {
            return this.mLastInjector;
        }
        BackgroundInjector backgroundInjector2 = new BackgroundInjector(this, i, i2, aVar);
        this.mLastInjector = backgroundInjector2;
        return backgroundInjector2;
    }

    @TargetApi(19)
    public PrintDocumentAdapter createPrintDocumentAdapter(String str) {
        UCExtension uCExtension;
        if (!h.b() || (uCExtension = this.mUCExtension) == null) {
            return null;
        }
        return uCExtension.impl().createPrintDocumentAdapter(str);
    }

    public WebMessagePort[] createWebMessageChannel() {
        checkIfDestroyed();
        Object objCreateWebMessageChannelInner = this.mWebView.createWebMessageChannelInner();
        if (objCreateWebMessageChannelInner instanceof WebMessagePort[]) {
            return (WebMessagePort[]) objCreateWebMessageChannelInner;
        }
        return null;
    }

    public void destroy() {
        synchronized (this) {
            try {
                if (this.mDestroied) {
                    new RuntimeException("Webview.destroy() already called.");
                    return;
                }
                this.mDestroied = true;
                this.mDestroyException = new RuntimeException(androidx.work.impl.utils.d.a("This is the stack of destroying WebView, isAttachedToWindow:", isAttachedToWindow()));
                m mVar = this.mStatusMonitor;
                IWebView iWebView = this.mWebView;
                mVar.getClass();
                Log.d("WebViewStatusMonitor", "onDestroy webview: " + m.b(iWebView));
                (mVar.a ? m.g : m.f).decrementAndGet();
                int i = m.g.get();
                int i2 = m.f.get();
                l.b("addHeaderInfo", new com.uc.webview.base.d("wk_exportWebview", String.format(Locale.CHINA, "total:%d, u4:%d, system:%d", Integer.valueOf(i + i2), Integer.valueOf(i), Integer.valueOf(i2))));
                this.mStatusMonitor = null;
                this.mWebView.destroy();
                this.mWebView = null;
                this.mSettings = null;
                this.mUCExtension = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        checkIfDestroyed();
        return this.mWebView.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public void documentHasImages(Message message) {
        checkIfDestroyed();
        this.mWebView.documentHasImages(message);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isDestroied()) {
            return;
        }
        try {
            if (sIsSupportWebViewCoreDraw == Boolean.TRUE) {
                coreDraw(canvas);
            }
            this.mIsDraw = true;
            super.draw(canvas);
            this.mIsDraw = false;
        } catch (Throwable th) {
            try {
                String str = "" + th.getMessage();
                if ((th instanceof NullPointerException) && str.contains("android.view.View.mViewFlags")) {
                    dumpChildTree(this, "");
                }
                throw th;
            } catch (Throwable th2) {
                this.mIsDraw = false;
                throw th2;
            }
        }
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        checkIfDestroyed();
        this.mWebView.evaluateJavascript(str, valueCallback);
    }

    public void evaluateJavascriptWithSharedMemory(String str, JSInterface.SharedMemoryHandle[] sharedMemoryHandleArr, ValueCallback<String> valueCallback) {
        try {
            checkIfDestroyed();
            if (getUCExtension() == null) {
                Log.e("js_shared_memory", "evaluateJavascriptWithSharedMemory, getUCExtension() returns null");
                releasesharedHandles(sharedMemoryHandleArr);
            } else {
                if (getUCExtension().evaluateJavascriptWithSharedMemory(str, sharedMemoryHandleArr, valueCallback)) {
                    return;
                }
                releasesharedHandles(sharedMemoryHandleArr);
            }
        } catch (Exception e) {
            e.printStackTrace();
            releasesharedHandles(sharedMemoryHandleArr);
        }
    }

    public void findAllAsync(String str) {
        checkIfDestroyed();
        this.mWebView.findAllAsync(str);
    }

    public void findNext(boolean z) {
        checkIfDestroyed();
        this.mWebView.findNext(z);
    }

    public void flingScroll(int i, int i2) {
        checkIfDestroyed();
        this.mWebView.flingScroll(i, i2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return WebView.class.getName();
    }

    public SslCertificate getCertificate() {
        checkIfDestroyed();
        return this.mWebView.getCertificate();
    }

    public int getContentHeight() {
        checkIfDestroyed();
        return this.mWebView.getContentHeight();
    }

    public View getCoreView() {
        checkIfDestroyed();
        return this.mWebView.getView();
    }

    public int getCurrentViewCoreType() {
        return this.mCoreType;
    }

    public Bitmap getFavicon() {
        checkIfDestroyed();
        return this.mWebView.getFavicon();
    }

    public HitTestResult getHitTestResult() {
        checkIfDestroyed();
        a aVar = null;
        if (this.mWebView.getHitTestResultInner() != null) {
            return new HitTestResult(this, this.mWebView.getHitTestResultInner(), aVar);
        }
        return null;
    }

    public String[] getHttpAuthUsernamePassword(String str, String str2) {
        checkIfDestroyed();
        return this.mWebView.getHttpAuthUsernamePassword(str, str2);
    }

    public String getOriginalUrl() {
        checkIfDestroyed();
        return this.mWebView.getOriginalUrl();
    }

    public int getProgress() {
        checkIfDestroyed();
        return this.mWebView.getProgress();
    }

    @Deprecated
    public float getScale() {
        checkIfDestroyed();
        return this.mWebView.getScale();
    }

    public WebSettings getSettings() {
        checkIfDestroyed();
        return this.mSettings;
    }

    public String getTitle() {
        checkIfDestroyed();
        return this.mWebView.getTitle();
    }

    public UCExtension getUCExtension() {
        return this.mUCExtension;
    }

    public String getUrl() {
        checkIfDestroyed();
        checkThread();
        return this.mWebView.getUrl();
    }

    public void goBack() {
        checkIfDestroyed();
        this.mWebView.goBack();
    }

    public void goBackOrForward(int i) {
        checkIfDestroyed();
        this.mWebView.goBackOrForward(i);
    }

    public void goForward() {
        checkIfDestroyed();
        this.mWebView.goForward();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        invalidate();
        return super.invalidateChildInParent(iArr, rect);
    }

    public void invokeZoomPicker() {
        checkIfDestroyed();
        this.mWebView.invokeZoomPicker();
    }

    public boolean isDestroied() {
        return this.mDestroied || this.mWebView == null;
    }

    @Override // android.view.View
    public boolean isHorizontalScrollBarEnabled() {
        checkIfDestroyed();
        return this.mWebView.isHorizontalScrollBarEnabled();
    }

    public boolean isPrivateBrowsingEnabled() {
        return false;
    }

    @Override // android.view.View
    public boolean isVerticalScrollBarEnabled() {
        checkIfDestroyed();
        return this.mWebView.isVerticalScrollBarEnabled();
    }

    public void loadData(String str, String str2, String str3) {
        TraceEvent traceEventScoped = TraceEvent.scoped("export.WebView.loadData");
        try {
            checkIfDestroyed();
            this.mWebView.loadData(str, str2, str3);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
        } catch (Throwable th) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        TraceEvent traceEventScoped = TraceEvent.scoped("export.WebView.loadDataWithBaseURL");
        try {
            checkIfDestroyed();
            this.mWebView.loadDataWithBaseURL(str, str2, str3, str4, str5);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
        } catch (Throwable th) {
            if (traceEventScoped == null) {
                throw th;
            }
            try {
                traceEventScoped.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public void loadHtmlData(String str, String str2) {
        if (str2 == null || str == null || str2.isEmpty() || str.isEmpty()) {
            return;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("text/html", OConstant.UTF_8, new ByteArrayInputStream(str.getBytes()));
        HashMap map = new HashMap();
        map.put(str2, webResourceResponse);
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("maxAge", "3600", "isMainRes", "1");
        mapA.put("ignoreQuery", "2");
        mapA.put("useOnce", "1");
        StorageUtils.precacheResources(map, mapA);
        HashMap map2 = new HashMap();
        map2.put("ignoreWebviewCache", "1");
        loadUrl(str2, map2);
    }

    public void loadUrl(String str) {
        TraceEvent traceEventScoped = TraceEvent.scoped("export.WebView.loadUrl");
        try {
            checkIfDestroyed();
            checkThread();
            this.mWebView.loadUrl(str);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
        } catch (Throwable th) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mStatusMonitor != null) {
            IWebView iWebView = this.mWebView;
            Log.d("WebViewStatusMonitor", "onAttachedToWindow webview: " + m.b(iWebView));
            m.e.add(iWebView);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.onCreateInputConnection(editorInfo);
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
        invalidate();
        super.onDescendantInvalidated(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mStatusMonitor != null) {
            IWebView iWebView = this.mWebView;
            Log.d("WebViewStatusMonitor", "onDetachedFromWindow webview: " + m.b(iWebView));
            LinkedHashSet linkedHashSet = m.e;
            linkedHashSet.remove(iWebView);
            if (linkedHashSet.isEmpty()) {
                v.a.a(false);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (motionEvent == null || (motionEvent.getSource() & 8194) != 8194) {
            return zOnInterceptTouchEvent;
        }
        return false;
    }

    public void onPause() {
        checkIfDestroyed();
        this.mWebView.onPause();
    }

    public void onResume() {
        checkIfDestroyed();
        this.mWebView.onResume();
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        IPlatformPort iPlatformPort;
        super.onSizeChanged(i, i2, i3, i4);
        m mVar = this.mStatusMonitor;
        if (mVar != null) {
            IWebView iWebView = this.mWebView;
            if (mVar.b == i && mVar.c == i2) {
                return;
            }
            Log.d("WebViewStatusMonitor", "onSizeChanged webview: " + m.b(iWebView));
            mVar.b = i;
            mVar.c = i2;
            if (!mVar.a || (iPlatformPort = IPlatformPort.Instance.get()) == null) {
                return;
            }
            iPlatformPort.onWindowSizeChanged();
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.mStatusMonitor != null) {
            IWebView iWebView = this.mWebView;
            Log.d("WebViewStatusMonitor", "onWindowVisibilityChanged webview: " + m.b(iWebView) + ", visibility: " + i);
            if (i != 0) {
                if (m.h) {
                    Handler handler = m.d;
                    i iVar = m.j;
                    handler.removeCallbacks(iVar);
                    handler.post(iVar);
                    return;
                }
                return;
            }
            if (m.h) {
                return;
            }
            m.h = true;
            Log.d("WebViewStatusMonitor", "onResume, " + m.b(iWebView));
            IPlatformPort iPlatformPort = IPlatformPort.Instance.get();
            if (iPlatformPort != null) {
                iPlatformPort.onResume();
            }
        }
    }

    @Override // android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }

    public boolean pageDown(boolean z) {
        checkIfDestroyed();
        return this.mWebView.pageDown(z);
    }

    public boolean pageUp(boolean z) {
        checkIfDestroyed();
        return this.mWebView.pageUp(z);
    }

    public void pauseTimers() {
        checkIfDestroyed();
        this.mWebView.pauseTimers();
    }

    public void postUrl(String str, byte[] bArr) {
        checkIfDestroyed();
        this.mWebView.postUrl(str, bArr);
    }

    public void postVisualStateCallback(long j, VisualStateCallback visualStateCallback) {
        this.mWebView.postVisualStateCallback(j, visualStateCallback);
    }

    public void postWebMessage(WebMessage webMessage, Uri uri) {
        checkIfDestroyed();
        this.mWebView.postWebMessageInner(webMessage, uri);
    }

    public void reload() {
        checkIfDestroyed();
        this.mWebView.reload();
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        printStackTraceIfInDraw();
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        printStackTraceIfInDraw();
        super.removeAllViewsInLayout();
    }

    public void removeJavascriptInterface(String str) {
        checkIfDestroyed();
        try {
            this.mWebView.removeJavascriptInterface(str);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        printStackTraceIfInDraw();
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        printStackTraceIfInDraw();
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        printStackTraceIfInDraw();
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i, int i2) {
        printStackTraceIfInDraw();
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i, int i2) {
        printStackTraceIfInDraw();
        super.removeViewsInLayout(i, i2);
    }

    public void requestFocusNodeHref(Message message) {
        checkIfDestroyed();
        this.mWebView.requestFocusNodeHref(message);
    }

    public void requestImageRef(Message message) {
        checkIfDestroyed();
        this.mWebView.requestImageRef(message);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
    }

    public WebBackForwardList restoreState(Bundle bundle) {
        checkIfDestroyed();
        return this.mWebView.restoreStateInner(bundle);
    }

    public void resumeTimers() {
        checkIfDestroyed();
        this.mWebView.resumeTimers();
    }

    public WebBackForwardList saveState(Bundle bundle) {
        checkIfDestroyed();
        return this.mWebView.saveStateInner(bundle);
    }

    public void saveWebArchive(String str) {
        checkIfDestroyed();
        this.mWebView.saveWebArchive(str);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.setBackgroundColor(i);
        }
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        checkIfDestroyed();
        this.mWebView.setDownloadListener(downloadListener);
    }

    public void setFindListener(FindListener findListener) {
        checkIfDestroyed();
        this.mWebView.setFindListener(findListener);
    }

    @Override // android.view.View
    public void setHorizontalScrollBarEnabled(boolean z) {
        checkIfDestroyed();
        this.mWebView.setHorizontalScrollBarEnabled(z);
    }

    public void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        checkIfDestroyed();
        this.mWebView.setHttpAuthUsernamePassword(str, str2, str3, str4);
    }

    public void setInitialScale(int i) {
        checkIfDestroyed();
        this.mWebView.setInitialScale(i);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (getCoreView() == null || layoutParams.height >= 0) {
            return;
        }
        getCoreView().setLayoutParams(new FrameLayout.LayoutParams(layoutParams));
    }

    public void setNetworkAvailable(boolean z) {
        checkIfDestroyed();
        this.mWebView.setNetworkAvailable(z);
    }

    @Override // android.view.View
    public void setOnKeyListener(View.OnKeyListener onKeyListener) {
        checkIfDestroyed();
        if (onKeyListener != null) {
            this.mWebView.setOnKeyListener(new c(this, onKeyListener));
        } else {
            this.mWebView.setOnKeyListener(null);
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        checkIfDestroyed();
        if (onLongClickListener != null) {
            this.mWebView.setOnLongClickListener(new a(this, onLongClickListener));
        } else {
            this.mWebView.setOnLongClickListener(null);
        }
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        checkIfDestroyed();
        if (onTouchListener != null) {
            this.mWebView.setOnTouchListener(new b(this, onTouchListener));
        } else {
            this.mWebView.setOnTouchListener(null);
        }
    }

    @Override // android.view.View
    public final void setOverScrollMode(int i) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.setOverScrollMode(i);
        }
    }

    @Override // android.view.View
    public void setScrollBarStyle(int i) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.setScrollBarStyle(i);
        }
        super.setScrollBarStyle(i);
    }

    @Override // android.view.View
    public void setVerticalScrollBarEnabled(boolean z) {
        checkIfDestroyed();
        this.mWebView.setVerticalScrollBarEnabled(z);
    }

    public void setVerticalScrollbarOverlay(boolean z) {
        checkIfDestroyed();
        this.mWebView.setVerticalScrollbarOverlay(z);
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        checkIfDestroyed();
        this.mWebView.setWebChromeClient(webChromeClient);
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        checkIfDestroyed();
        this.mWebView.setWebViewClient(webViewClient);
    }

    public void stopLoading() {
        checkIfDestroyed();
        this.mWebView.stopLoading();
    }

    public void zoomBy(float f) {
        checkIfDestroyed();
        double d = f;
        if (d < 0.01d) {
            throw new IllegalArgumentException("zoomFactor must be greater than 0.01.");
        }
        if (d > 100.0d) {
            throw new IllegalArgumentException("zoomFactor must be less than 100.");
        }
        if (getCurrentViewCoreType() != 2) {
            this.mWebView.zoomBy(f);
            return;
        }
        try {
            t.a(getCoreView(), "zoomBy", new Class[]{Float.TYPE}, new Object[]{Float.valueOf(f)});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean zoomIn() {
        checkIfDestroyed();
        return this.mWebView.zoomIn();
    }

    public boolean zoomOut() {
        checkIfDestroyed();
        return this.mWebView.zoomOut();
    }

    public WebView(Context context, boolean z) throws RuntimeException {
        this(context, null, R.attr.webViewStyle, false, z, false);
    }

    public static int createAdditionFlags(boolean z, boolean z2) {
        return createAdditionFlags(z, z2, 0);
    }

    public WebView(Context context, int i) {
        this(context, null, R.attr.webViewStyle, false, i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        printStackTraceIfInDraw();
        super.addView(view, i);
    }

    public void saveWebArchive(String str, boolean z, ValueCallback<String> valueCallback) {
        checkIfDestroyed();
        this.mWebView.saveWebArchive(str, z, valueCallback);
    }

    public WebView(Context context, AttributeSet attributeSet) throws RuntimeException {
        this(context, attributeSet, R.attr.webViewStyle, false, false, false);
    }

    public WebView(Context context, AttributeSet attributeSet, boolean z) throws RuntimeException {
        this(context, attributeSet, R.attr.webViewStyle, false, z, false);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        printStackTraceIfInDraw();
        super.addView(view, i, layoutParams);
    }

    public WebView(Context context, AttributeSet attributeSet, int i) throws RuntimeException {
        this(context, attributeSet, i, false, false, false);
    }

    public WebView(Context context, AttributeSet attributeSet, boolean z, int i) throws RuntimeException {
        this(context, attributeSet, i, false, z, false);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        printStackTraceIfInDraw();
        super.addView(view);
    }

    public void loadUrl(String str, Map<String, String> map) {
        TraceEvent traceEventScoped = TraceEvent.scoped("export.WebView.loadUrlWithHeaders");
        try {
            checkIfDestroyed();
            this.mWebView.loadUrl(str, map);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
        } catch (Throwable th) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Deprecated
    public WebView(Context context, AttributeSet attributeSet, int i, boolean z) throws RuntimeException {
        this(context, attributeSet, i, false, false, false);
    }

    private WebView(Context context, AttributeSet attributeSet, int i, boolean z, boolean z2, boolean z3) throws RuntimeException {
        this(context, attributeSet, i, z, createAdditionFlags(z2, z3));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        printStackTraceIfInDraw();
        super.addView(view, i, i2);
    }

    private WebView(Context context, AttributeSet attributeSet, int i, boolean z, int i2) throws RuntimeException {
        com.uc.webview.base.timing.c cVar;
        super(context, attributeSet, i);
        this.mDestroied = false;
        this.mWebViewThread = Looper.myLooper();
        this.mDestroyException = null;
        this.mLastInjector = null;
        this.mIsDraw = false;
        TraceEvent traceEventScoped = TraceEvent.scoped("export.WebView.<init>");
        try {
            if (sIsFirstU4Created) {
                cVar = null;
            } else {
                Log.rInfo("startup", "FIRST_EXPORT_WEBVIEW start");
                com.uc.webview.base.timing.c cVar2 = new com.uc.webview.base.timing.c();
                synchronized (cVar2) {
                    if (cVar2.a == null) {
                        cVar2.a = new com.uc.webview.base.timing.b();
                    }
                }
                cVar = cVar2;
            }
            boolean z2 = (i2 & 2) != 0;
            boolean z3 = (i2 & 1) != 0;
            if (context != null) {
                com.uc.webview.internal.g gVarA = h.a(context, this, attributeSet, z2, z3, createAdditionalParams(i2));
                this.mWebView = gVarA.b;
                this.mSettings = gVarA.d;
                this.mStatusMonitor = gVarA.c;
                UCExtension uCExtension = gVarA.e;
                this.mUCExtension = uCExtension;
                this.mCoreType = gVarA.a;
                if (sIsSupportWebViewCoreDraw == null) {
                    if (uCExtension != null) {
                        Boolean bool = (Boolean) uCExtension.impl().invoke(3, null);
                        sIsSupportWebViewCoreDraw = bool;
                        if (bool == null) {
                            sIsSupportWebViewCoreDraw = Boolean.FALSE;
                        }
                    } else {
                        sIsSupportWebViewCoreDraw = Boolean.TRUE;
                    }
                }
                if (attributeSet == null) {
                    addView(this.mWebView.getView(), new FrameLayout.LayoutParams(-1, -1));
                } else {
                    addView(this.mWebView.getView());
                }
                UCExtension uCExtension2 = this.mUCExtension;
                if (uCExtension2 != null) {
                    uCExtension2.impl().placeRenderView(this);
                    this.mUCExtension.getUCSettings().setExportWebViewHashCode(hashCode());
                }
                if (GlobalSettings.getBoolValue(14)) {
                    setWillNotDraw(false);
                }
                this.mStatusMonitor.a(this.mWebView);
                if (!sIsFirstU4Created) {
                    boolean z4 = 3 == this.mCoreType;
                    if (z4) {
                        sIsFirstU4Created = true;
                        if (cVar != null) {
                            com.uc.webview.base.timing.c cVarA = cVar.a();
                            com.uc.webview.base.timing.d dVar = com.uc.webview.base.timing.a.a;
                            ConcurrentHashMap concurrentHashMap = dVar.a;
                            if (concurrentHashMap != null && !concurrentHashMap.containsKey(Integer.valueOf(StartupTimingKeys.FIRST_EXPORT_WEBVIEW))) {
                                dVar.a.put(Integer.valueOf(StartupTimingKeys.FIRST_EXPORT_WEBVIEW), cVarA);
                            }
                        }
                    }
                    Log.rInfo("startup", "FIRST_EXPORT_WEBVIEW finish ".concat(z4 ? "u4" : "sys"));
                }
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("Invalid context argument");
        } catch (Throwable th) {
            if (traceEventScoped == null) {
                throw th;
            }
            try {
                traceEventScoped.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
