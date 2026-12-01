package com.huawei.secure.android.common.webview;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Message;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.huawei.secure.android.common.util.LogsUtil;
import com.taobao.ju.track.impl.TrackImpl;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SafeWebView extends WebView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f47760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f47761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f47762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f47763d;

    public static class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SslErrorHandler f47764a;

        public a(SslErrorHandler sslErrorHandler) {
            this.f47764a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i12) {
            this.f47764a.cancel();
        }
    }

    public static class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SslErrorHandler f47765a;

        public b(SslErrorHandler sslErrorHandler) {
            this.f47765a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i12) {
            this.f47765a.proceed();
        }
    }

    public SafeWebView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        removeJavascriptInterface("searchBoxJavaBridge_");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        settings.setGeolocationEnabled(false);
        settings.setMixedContentMode(1);
        settings.setAllowContentAccess(false);
        setWebViewClient(null);
    }

    public String getDefaultErrorPage() {
        return this.f47760a;
    }

    public WebViewLoadCallBack getWebViewLoadCallBack() {
        return null;
    }

    @TargetApi(9)
    @Deprecated
    public String[] getWhitelist() {
        String[] strArr = this.f47761b;
        if (strArr == null) {
            return null;
        }
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    public String[] getWhitelistNotMatchSubDomain() {
        String[] strArr = this.f47762c;
        if (strArr == null) {
            return null;
        }
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    @Deprecated
    public String[] getWhitelistNotMathcSubDomain() {
        String[] strArr = this.f47762c;
        if (strArr == null) {
            return null;
        }
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    @TargetApi(9)
    public String[] getWhitelistWithPath() {
        String[] strArr = this.f47763d;
        if (strArr == null) {
            return null;
        }
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01a3 A[LOOP:2: B:84:0x0101->B:123:0x01a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x007d  */
    @TargetApi(9)
    public boolean isWhiteListUrl(String str) {
        boolean zMatches;
        boolean zEquals;
        boolean zStartsWith;
        if (TextUtils.isEmpty(str)) {
            LogsUtil.a("url is null");
            return false;
        }
        if (URLUtil.isNetworkUrl(str)) {
            String[] whitelistWithPath = getWhitelistWithPath();
            String[] whitelistNotMatchSubDomain = getWhitelistNotMatchSubDomain();
            String[] whitelist = getWhitelist();
            if (whitelistWithPath != null && whitelistWithPath.length != 0) {
                if (whitelistWithPath.length == 0) {
                    LogsUtil.a("whitelist is null");
                    return false;
                }
                for (String str2 : whitelistWithPath) {
                    if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.contains("..") || str.contains("@")) {
                        zStartsWith = false;
                    } else if (str2.equals(str) || str.startsWith(str2.concat(WVUtils.URL_DATA_CHAR)) || str.startsWith(str2.concat("#"))) {
                        zStartsWith = true;
                    } else if (str2.endsWith(MMYYInputEditText.Separator)) {
                        if (Uri.parse(str).getPathSegments().size() - Uri.parse(str2).getPathSegments().size() != 1) {
                            zStartsWith = false;
                        } else {
                            zStartsWith = str.startsWith(str2);
                        }
                    } else {
                        zStartsWith = false;
                    }
                    if (!zStartsWith) {
                    }
                }
                return false;
            }
            if (whitelistNotMatchSubDomain != null && whitelistNotMatchSubDomain.length != 0) {
                if (whitelistNotMatchSubDomain.length == 0) {
                    LogsUtil.a("whitelist is null");
                    return false;
                }
                for (String strA : whitelistNotMatchSubDomain) {
                    if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strA)) {
                        zEquals = false;
                    } else {
                        String strA2 = em1.a.a(str);
                        if (TextUtils.isEmpty(strA)) {
                            Pattern pattern = LogsUtil.f47752a;
                            if (!TextUtils.isEmpty("whiteListUrl is null")) {
                                TextUtils.isEmpty("whiteListUrl is null");
                            }
                            strA = null;
                        } else if (URLUtil.isNetworkUrl(strA)) {
                            strA = em1.a.a(strA);
                        }
                        zEquals = TextUtils.equals(strA2, strA);
                    }
                    if (!zEquals) {
                    }
                }
                return false;
            }
            if (whitelist == null || whitelist.length == 0) {
                LogsUtil.a("whitelist is null");
                return false;
            }
            int length = whitelist.length;
            for (int i12 = 0; i12 < length; i12++) {
                String strA3 = whitelist[i12];
                String strA4 = em1.a.a(str);
                if (TextUtils.isEmpty(strA4) || TextUtils.isEmpty(strA3)) {
                    LogsUtil.a("url or whitelist is null");
                } else {
                    if (TextUtils.isEmpty(strA3)) {
                        Pattern pattern2 = LogsUtil.f47752a;
                        if (!TextUtils.isEmpty("whiteListUrl is null")) {
                            TextUtils.isEmpty("whiteListUrl is null");
                        }
                        strA3 = null;
                    } else if (URLUtil.isNetworkUrl(strA3)) {
                        strA3 = em1.a.a(strA3);
                    }
                    if (!TextUtils.isEmpty(strA3)) {
                        if (strA3.equals(strA4)) {
                            zMatches = true;
                        } else if (strA4.endsWith(strA3)) {
                            try {
                                String strSubstring = strA4.substring(0, strA4.length() - strA3.length());
                                if (strSubstring.endsWith(TrackImpl.PARAM_INTERNAL_SPM_SPLIT)) {
                                    zMatches = strSubstring.matches("^[A-Za-z0-9.-]+$");
                                }
                            } catch (IndexOutOfBoundsException e12) {
                                LogsUtil.a("IndexOutOfBoundsException" + e12.getMessage());
                            } catch (Exception e13) {
                                LogsUtil.a("Exception : " + e13.getMessage());
                            }
                        }
                    }
                    if (zMatches) {
                        return true;
                    }
                }
                zMatches = false;
                if (zMatches) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!URLUtil.isHttpUrl(str)) {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else if (TextUtils.isEmpty(this.f47760a)) {
            getWebViewLoadCallBack();
        } else {
            super.loadDataWithBaseURL(this.f47760a, str2, str3, str4, str5);
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (!URLUtil.isHttpUrl(str)) {
            super.loadUrl(str);
        } else if (TextUtils.isEmpty(this.f47760a)) {
            getWebViewLoadCallBack();
        } else {
            super.loadUrl(this.f47760a);
        }
    }

    public final void onCheckError(WebView webView, String str) {
        Pattern pattern = LogsUtil.f47752a;
        if (!TextUtils.isEmpty("onCheckError url is not in white list ") || !TextUtils.isEmpty(str)) {
            TextUtils.isEmpty("onCheckError url is not in white list ");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str)) {
                int length = str.length();
                if (1 == length) {
                    String.valueOf('*');
                } else {
                    StringBuilder sb2 = new StringBuilder(length);
                    int i12 = 1;
                    for (int i13 = 0; i13 < length; i13++) {
                        char cCharAt = str.charAt(i13);
                        if (LogsUtil.f47752a.matcher(String.valueOf(cCharAt)).matches()) {
                            if (i12 % 2 == 0) {
                                cCharAt = '*';
                            }
                            i12++;
                        }
                        sb2.append(cCharAt);
                    }
                }
            }
        }
        webView.stopLoading();
        String defaultErrorPage = getDefaultErrorPage();
        if (TextUtils.isEmpty(defaultErrorPage)) {
            getWebViewLoadCallBack();
        } else {
            webView.loadUrl(defaultErrorPage);
        }
    }

    @Override // android.webkit.WebView
    public void postUrl(String str, byte[] bArr) {
        if (!URLUtil.isHttpUrl(str)) {
            super.postUrl(str, bArr);
        } else if (TextUtils.isEmpty(this.f47760a)) {
            getWebViewLoadCallBack();
        } else {
            super.postUrl(this.f47760a, bArr);
        }
    }

    public void setDefaultErrorPage(String str) {
        this.f47760a = str;
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(new c(webViewClient, true));
    }

    public void setWebViewLoadCallBack(WebViewLoadCallBack webViewLoadCallBack) {
    }

    @TargetApi(9)
    @Deprecated
    public void setWhitelist(String[] strArr) {
        this.f47761b = strArr == null ? null : (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    public void setWhitelistNotMatchSubDomain(String[] strArr) {
        this.f47762c = strArr == null ? null : (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    @Deprecated
    public void setWhitelistNotMathcSubDomain(String[] strArr) {
        this.f47762c = strArr == null ? null : (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    @TargetApi(9)
    public void setWhitelistWithPath(String[] strArr) {
        this.f47763d = strArr == null ? null : (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    @Deprecated
    public final void showNoticeWhenSSLErrorOccurred(String str, String str2, String str3, String str4, SslErrorHandler sslErrorHandler) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        if (!TextUtils.isEmpty(str)) {
            builder.setTitle(str);
        }
        b bVar = new b(sslErrorHandler);
        a aVar = new a(sslErrorHandler);
        builder.setMessage(str2);
        builder.setPositiveButton(str3, bVar);
        builder.setNegativeButton(str4, aVar);
        builder.create().show();
    }

    public void setWebViewClient(WebViewClient webViewClient, boolean z12) {
        super.setWebViewClient(new c(webViewClient, z12));
    }

    public final class c extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WebViewClient f47766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f47767b;

        public c(WebViewClient webViewClient, boolean z12) {
            this.f47766a = webViewClient;
            this.f47767b = z12;
        }

        @Override // android.webkit.WebViewClient
        public final void doUpdateVisitedHistory(WebView webView, String str, boolean z12) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.doUpdateVisitedHistory(webView, str, z12);
            } else {
                super.doUpdateVisitedHistory(webView, str, z12);
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onFormResubmission(WebView webView, Message message, Message message2) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onFormResubmission(webView, message, message2);
            } else {
                super.onFormResubmission(webView, message, message2);
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onLoadResource(WebView webView, String str) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onLoadResource(webView, str);
            } else {
                super.onLoadResource(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(23)
        public final void onPageCommitVisible(WebView webView, String str) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onPageCommitVisible(webView, str);
            } else {
                super.onPageCommitVisible(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onPageFinished(webView, str);
            } else {
                super.onPageFinished(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null && !this.f47767b) {
                webViewClient.onPageStarted(webView, str, bitmap);
                return;
            }
            SafeWebView safeWebView = SafeWebView.this;
            if (safeWebView.isWhiteListUrl(str)) {
                super.onPageStarted(webView, str, bitmap);
            } else {
                safeWebView.onCheckError(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
            } else {
                super.onReceivedClientCertRequest(webView, clientCertRequest);
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, int i12, String str, String str2) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onReceivedError(webView, i12, str, str2);
            } else {
                super.onReceivedError(webView, i12, str, str2);
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            } else {
                super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(23)
        public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            } else {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(12)
        public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
            } else {
                super.onReceivedLoginRequest(webView, str, str2, str3);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(8)
        public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
            } else {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }
        }

        @Override // android.webkit.WebViewClient
        @SuppressLint({"NewApi"})
        public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            WebViewClient webViewClient = this.f47766a;
            return webViewClient != null ? webViewClient.onRenderProcessGone(webView, renderProcessGoneDetail) : super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }

        @Override // android.webkit.WebViewClient
        @SuppressLint({"NewApi"})
        public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i12, SafeBrowsingResponse safeBrowsingResponse) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onSafeBrowsingHit(webView, webResourceRequest, i12, safeBrowsingResponse);
            } else {
                super.onSafeBrowsingHit(webView, webResourceRequest, i12, safeBrowsingResponse);
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onScaleChanged(WebView webView, float f12, float f13) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onScaleChanged(webView, f12, f13);
            } else {
                super.onScaleChanged(webView, f12, f13);
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onTooManyRedirects(WebView webView, Message message, Message message2) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onTooManyRedirects(webView, message, message2);
            } else {
                super.onTooManyRedirects(webView, message, message2);
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onUnhandledKeyEvent(webView, keyEvent);
            } else {
                super.onUnhandledKeyEvent(webView, keyEvent);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            WebViewClient webViewClient = this.f47766a;
            return webViewClient != null ? webViewClient.shouldInterceptRequest(webView, webResourceRequest) : super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
            WebViewClient webViewClient = this.f47766a;
            return webViewClient != null ? webViewClient.shouldOverrideKeyEvent(webView, keyEvent) : super.shouldOverrideKeyEvent(webView, keyEvent);
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            WebViewClient webViewClient = this.f47766a;
            return webViewClient != null ? webViewClient.shouldOverrideUrlLoading(webView, str) : super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(23)
        public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
            } else {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(11)
        public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                return webViewClient.shouldInterceptRequest(webView, str);
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(24)
        public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            WebViewClient webViewClient = this.f47766a;
            if (webViewClient != null) {
                return webViewClient.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    public SafeWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public SafeWebView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a();
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (URLUtil.isHttpUrl(str)) {
            if (!TextUtils.isEmpty(this.f47760a)) {
                super.loadUrl(this.f47760a, map);
                return;
            } else {
                getWebViewLoadCallBack();
                return;
            }
        }
        super.loadUrl(str, map);
    }

    @TargetApi(21)
    public SafeWebView(Context context, AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
        a();
    }
}
