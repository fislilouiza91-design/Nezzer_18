package com.uc.webview.internal.android;

import com.uc.webview.export.GeolocationPermissions;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m implements GeolocationPermissions.Callback {
    public final android.webkit.GeolocationPermissions.Callback a;

    public m(android.webkit.GeolocationPermissions.Callback callback) {
        this.a = callback;
    }

    @Override // com.uc.webview.export.GeolocationPermissions.Callback
    public final void invoke(String str, boolean z, boolean z2) {
        android.webkit.GeolocationPermissions.Callback callback = this.a;
        if (callback != null) {
            callback.invoke(str, z, z2);
        }
    }
}
