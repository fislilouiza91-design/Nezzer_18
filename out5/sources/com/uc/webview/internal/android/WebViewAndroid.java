package com.uc.webview.internal.android;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.print.PrintDocumentAdapter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.ValueCallback;
import android.webkit.WebMessagePort;
import android.webkit.WebView;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.annotations.Interface;
import com.uc.webview.export.DownloadListener;
import com.uc.webview.export.WebBackForwardList;
import com.uc.webview.export.WebChromeClient;
import com.uc.webview.export.WebMessage;
import com.uc.webview.export.WebSettings;
import com.uc.webview.export.WebViewClient;
import com.uc.webview.internal.interfaces.IWebView;
import com.uc.webview.internal.interfaces.IWebViewExtension;
import com.uc.webview.internal.interfaces.IWebViewOverride;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public class WebViewAndroid extends WebView implements IWebView {
    private static boolean sFirstCreate = false;
    private IWebViewOverride mOverrideObject;
    private com.uc.webview.export.WebView mWebViewExport;

    public WebViewAndroid(Context context, AttributeSet attributeSet, com.uc.webview.export.WebView webView) {
        super(context, attributeSet);
        this.mWebViewExport = webView;
        setWebViewClient(new c0(webView, new WebViewClient()));
        getSettings().setSavePassword(false);
    }

    public static WebViewAndroid create(Context context, AttributeSet attributeSet, com.uc.webview.export.WebView webView) {
        if (!sFirstCreate) {
            String stringValue = GlobalSettings.getStringValue(237);
            if (Build.VERSION.SDK_INT >= 28 && !TextUtils.isEmpty(stringValue)) {
                Class[] clsArr = {String.class};
                Object[] objArr = {stringValue};
                ClassLoader classLoader = com.uc.webview.base.t.a;
                try {
                    com.uc.webview.base.t.a(null, Class.forName("android.webkit.WebView", true, com.uc.webview.base.t.a), "setDataDirectorySuffix", clsArr, objArr);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            sFirstCreate = true;
        }
        return new WebViewAndroid(context, attributeSet, webView);
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreComputeScroll();
        } else {
            super.computeScroll();
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public WebBackForwardList copyBackForwardListInner() {
        android.webkit.WebBackForwardList webBackForwardListCopyBackForwardList = super.copyBackForwardList();
        if (webBackForwardListCopyBackForwardList != null) {
            return new h(webBackForwardListCopyBackForwardList);
        }
        return null;
    }

    @Override // android.webkit.WebView
    @TargetApi(19)
    public PrintDocumentAdapter createPrintDocumentAdapter(String str) {
        return super.createPrintDocumentAdapter(str);
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    @TargetApi(23)
    public Object createWebMessageChannelInner() {
        WebMessagePort[] webMessagePortArrCreateWebMessageChannel = super.createWebMessageChannel();
        if (webMessagePortArrCreateWebMessageChannel == null) {
            return null;
        }
        t[] tVarArr = new t[webMessagePortArrCreateWebMessageChannel.length];
        for (int i = 0; i < webMessagePortArrCreateWebMessageChannel.length; i++) {
            tVarArr[i] = new t(webMessagePortArrCreateWebMessageChannel[i]);
        }
        return tVarArr;
    }

    @Override // android.webkit.WebView, com.uc.webview.internal.interfaces.IWebView
    public void destroy() {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreDestroy();
        } else {
            super.destroy();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        return iWebViewOverride != null ? iWebViewOverride.coreDispatchTouchEvent(motionEvent) : super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.webkit.WebView, com.uc.webview.internal.interfaces.IWebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        super.evaluateJavascript(str, valueCallback);
    }

    @Override // android.webkit.WebView, com.uc.webview.internal.interfaces.IWebView
    public void findAllAsync(String str) {
        super.findAllAsync(str);
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public IWebViewExtension getExtension() {
        return null;
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public IWebView.IHitTestResult getHitTestResultInner() {
        WebView.HitTestResult hitTestResult = super.getHitTestResult();
        if (hitTestResult != null) {
            return new z(hitTestResult);
        }
        return null;
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public IWebViewOverride getOverrideObject() {
        return this.mOverrideObject;
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public WebSettings getSettingsInner() {
        return new u(super.getSettings());
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public View getView() {
        return this;
    }

    @Override // android.webkit.WebView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnConfigurationChanged(configuration);
        } else {
            super.onConfigurationChanged(configuration);
        }
    }

    @Override // android.webkit.WebView, android.view.View, com.uc.webview.internal.interfaces.IWebView
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return super.onCreateInputConnection(editorInfo);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnScrollChanged(i, i2, i3, i4);
        } else {
            super.onScrollChanged(i, i2, i3, i4);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnVisibilityChanged(view, i);
        } else {
            super.onVisibilityChanged(view, i);
        }
    }

    @Override // android.view.View
    @TargetApi(9)
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        return iWebViewOverride != null ? iWebViewOverride.coreOverScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z) : super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void postVisualStateCallback(long j, com.uc.webview.export.WebView.VisualStateCallback visualStateCallback) {
        if (Build.VERSION.SDK_INT >= 23) {
            super.postVisualStateCallback(j, new y(visualStateCallback));
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    @TargetApi(23)
    public void postWebMessageInner(WebMessage webMessage, Uri uri) {
        super.postWebMessage(new r(webMessage), uri);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreRequestLayout();
        } else {
            super.requestLayout();
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public WebBackForwardList restoreStateInner(Bundle bundle) {
        android.webkit.WebBackForwardList webBackForwardListRestoreState = super.restoreState(bundle);
        if (webBackForwardListRestoreState == null) {
            return null;
        }
        return new h(webBackForwardListRestoreState);
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public WebBackForwardList saveStateInner(Bundle bundle) {
        android.webkit.WebBackForwardList webBackForwardListSaveState = super.saveState(bundle);
        if (webBackForwardListSaveState == null) {
            return null;
        }
        return new h(webBackForwardListSaveState);
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void setDownloadListener(DownloadListener downloadListener) {
        if (downloadListener == null) {
            super.setDownloadListener((android.webkit.DownloadListener) null);
        } else {
            super.setDownloadListener(new a(downloadListener));
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void setFindListener(com.uc.webview.export.WebView.FindListener findListener) {
        super.setFindListener(findListener == null ? null : new x(findListener));
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void setOverrideObject(IWebViewOverride iWebViewOverride) {
        this.mOverrideObject = iWebViewOverride;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreSetVisibility(i);
        } else {
            super.setVisibility(i);
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        if (webChromeClient == null) {
            super.setWebChromeClient((android.webkit.WebChromeClient) null);
        } else {
            super.setWebChromeClient(new o(this.mWebViewExport, webChromeClient));
        }
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void setWebViewClient(WebViewClient webViewClient) {
        if (webViewClient == null) {
            webViewClient = new WebViewClient();
        }
        setWebViewClient(new c0(this.mWebViewExport, webViewClient));
    }

    public int superComputeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    public int superComputeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    public int superComputeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void superComputeScroll() {
        super.computeScroll();
    }

    public int superComputeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    public int superComputeVerticalScrollOffset() {
        return super.computeVerticalScrollOffset();
    }

    public int superComputeVerticalScrollRange() {
        return super.computeVerticalScrollRange();
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void superDestroy() {
        super.destroy();
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public boolean superDispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void superDraw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void superOnConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void superOnInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnInitializeAccessibilityEvent(accessibilityEvent);
        } else {
            onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    public void superOnInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        } else {
            onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        }
    }

    public void superOnOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void superOnScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void superOnVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public boolean superOverScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }

    public boolean superPerformAccessibilityAction(int i, Bundle bundle) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            return iWebViewOverride.corePerformAccessibilityAction(i, bundle);
        }
        return false;
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void superRequestLayout() {
        super.requestLayout();
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void superSetVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // com.uc.webview.internal.interfaces.IWebView
    public void updateContext(Context context) {
    }
}
