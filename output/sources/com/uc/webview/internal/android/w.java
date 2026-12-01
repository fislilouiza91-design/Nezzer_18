package com.uc.webview.internal.android;

import android.webkit.ValueCallback;
import android.webkit.WebStorage;
import com.uc.webview.internal.interfaces.IWebStorage;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w implements IWebStorage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebStorage f49386a = WebStorage.getInstance();

    @Override // com.uc.webview.internal.interfaces.IWebStorage
    public final void deleteAllData() {
        this.f49386a.deleteAllData();
    }

    @Override // com.uc.webview.internal.interfaces.IWebStorage
    public final void deleteOrigin(String str) {
        this.f49386a.deleteOrigin(str);
    }

    @Override // com.uc.webview.internal.interfaces.IWebStorage
    public final void getOrigins(ValueCallback valueCallback) {
        this.f49386a.getOrigins(new v(valueCallback));
    }

    @Override // com.uc.webview.internal.interfaces.IWebStorage
    public final void getQuotaForOrigin(String str, ValueCallback valueCallback) {
        this.f49386a.getQuotaForOrigin(str, valueCallback);
    }

    @Override // com.uc.webview.internal.interfaces.IWebStorage
    public final void getUsageForOrigin(String str, ValueCallback valueCallback) {
        this.f49386a.getUsageForOrigin(str, valueCallback);
    }

    @Override // com.uc.webview.internal.interfaces.IWebStorage
    public final void setQuotaForOrigin(String str, long j12) {
        this.f49386a.setQuotaForOrigin(str, j12);
    }
}
