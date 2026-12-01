package com.uc.webview.internal.android;

import com.uc.webview.export.GeolocationPermissions;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m implements GeolocationPermissions.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.webkit.GeolocationPermissions.Callback f49377a;

    public m(android.webkit.GeolocationPermissions.Callback callback) {
        this.f49377a = callback;
    }

    @Override // com.uc.webview.export.GeolocationPermissions.Callback
    public final void invoke(String str, boolean z12, boolean z13) {
        android.webkit.GeolocationPermissions.Callback callback = this.f49377a;
        if (callback != null) {
            callback.invoke(str, z12, z13);
        }
    }
}
