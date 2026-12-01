package com.uc.webview.internal.android;

import android.webkit.ValueCallback;
import android.webkit.WebStorage;
import com.uc.webview.internal.interfaces.IWebStorage;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w implements IWebStorage {
    public final WebStorage a = WebStorage.getInstance();

    @Override // com.uc.webview.internal.interfaces.IWebStorage
    public final void deleteAllData() {
        this.a.deleteAllData();
    }

    @Override // com.uc.webview.internal.interfaces.IWebStorage
    public final void deleteOrigin(String str) {
        this.a.deleteOrigin(str);
    }

    @Override // com.uc.webview.internal.interfaces.IWebStorage
    public final void getOrigins(ValueCallback valueCallback) {
        this.a.getOrigins(new v(valueCallback));
    }

    @Override // com.uc.webview.internal.interfaces.IWebStorage
    public final void getQuotaForOrigin(String str, ValueCallback valueCallback) {
        this.a.getQuotaForOrigin(str, valueCallback);
    }

    @Override // com.uc.webview.internal.interfaces.IWebStorage
    public final void getUsageForOrigin(String str, ValueCallback valueCallback) {
        this.a.getUsageForOrigin(str, valueCallback);
    }

    @Override // com.uc.webview.internal.interfaces.IWebStorage
    public final void setQuotaForOrigin(String str, long j) {
        this.a.setQuotaForOrigin(str, j);
    }
}
