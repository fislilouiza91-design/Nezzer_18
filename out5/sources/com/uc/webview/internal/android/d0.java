package com.uc.webview.internal.android;

import android.content.Context;
import android.webkit.WebViewDatabase;
import com.uc.webview.internal.interfaces.IWebViewDatabase;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d0 implements IWebViewDatabase {
    public final WebViewDatabase a;

    public d0(Context context) {
        this.a = WebViewDatabase.getInstance(context);
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewDatabase
    public final void clearFormData() {
        this.a.clearFormData();
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewDatabase
    public final void clearHttpAuthUsernamePassword() {
        this.a.clearHttpAuthUsernamePassword();
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewDatabase
    public final void clearUsernamePassword() {
        this.a.clearUsernamePassword();
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewDatabase
    public final boolean hasFormData() {
        return this.a.hasFormData();
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewDatabase
    public final boolean hasHttpAuthUsernamePassword() {
        return this.a.hasHttpAuthUsernamePassword();
    }

    @Override // com.uc.webview.internal.interfaces.IWebViewDatabase
    public final boolean hasUsernamePassword() {
        return this.a.hasUsernamePassword();
    }
}
