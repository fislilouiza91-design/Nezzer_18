package com.uc.webview.export;

import android.content.Context;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.internal.android.d0;
import com.uc.webview.internal.h;
import com.uc.webview.internal.interfaces.IWebViewDatabase;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class WebViewDatabase {
    private static HashMap<Integer, WebViewDatabase> sInstances;
    private IWebViewDatabase mWebViewDatabase;

    private WebViewDatabase(IWebViewDatabase iWebViewDatabase) {
        this.mWebViewDatabase = iWebViewDatabase;
    }

    public static WebViewDatabase getInstance(Context context, WebView webView) throws RuntimeException {
        return getInstance(context, webView.getCurrentViewCoreType());
    }

    public void clearFormData() {
        this.mWebViewDatabase.clearFormData();
    }

    public void clearHttpAuthUsernamePassword() {
        this.mWebViewDatabase.clearHttpAuthUsernamePassword();
    }

    @Deprecated
    public void clearUsernamePassword() {
        this.mWebViewDatabase.clearUsernamePassword();
    }

    public boolean hasFormData() {
        return this.mWebViewDatabase.hasFormData();
    }

    public boolean hasHttpAuthUsernamePassword() {
        return this.mWebViewDatabase.hasHttpAuthUsernamePassword();
    }

    @Deprecated
    public boolean hasUsernamePassword() {
        return this.mWebViewDatabase.hasUsernamePassword();
    }

    private static synchronized WebViewDatabase getInstance(Context context, int i) throws RuntimeException {
        try {
            if (sInstances == null) {
                sInstances = new HashMap<>();
            }
            WebViewDatabase webViewDatabase = sInstances.get(Integer.valueOf(i));
            if (webViewDatabase == null) {
                IWebViewDatabase d0Var = com.uc.webview.internal.c.a(i) ? new d0(context) : com.uc.webview.internal.c.a().getWebViewDatabase(context);
                if (d0Var == null) {
                    return null;
                }
                WebViewDatabase webViewDatabase2 = new WebViewDatabase(d0Var);
                sInstances.put(Integer.valueOf(i), webViewDatabase2);
                webViewDatabase = webViewDatabase2;
            }
            return webViewDatabase;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static WebViewDatabase getInstance(Context context) throws RuntimeException {
        h.a();
        return getInstance(context, h.b.get());
    }
}
