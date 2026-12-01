package com.uc.webview.internal.android;

import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import com.uc.webview.internal.interfaces.IGeolocationPermissions;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements IGeolocationPermissions {
    public final GeolocationPermissions a = GeolocationPermissions.getInstance();

    @Override // com.uc.webview.internal.interfaces.IGeolocationPermissions
    public final void allow(String str) {
        this.a.allow(str);
    }

    @Override // com.uc.webview.internal.interfaces.IGeolocationPermissions
    public final void clear(String str) {
        this.a.clear(str);
    }

    @Override // com.uc.webview.internal.interfaces.IGeolocationPermissions
    public final void clearAll() {
        this.a.clearAll();
    }

    @Override // com.uc.webview.internal.interfaces.IGeolocationPermissions
    public final void getAllowed(String str, ValueCallback valueCallback) {
        this.a.getAllowed(str, valueCallback);
    }

    @Override // com.uc.webview.internal.interfaces.IGeolocationPermissions
    public final void getOrigins(ValueCallback valueCallback) {
        this.a.getOrigins(valueCallback);
    }
}
