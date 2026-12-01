package com.uc.webview.internal.android;

import android.net.Uri;
import com.uc.webview.export.PermissionRequest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n extends PermissionRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.webkit.PermissionRequest f49378a;

    public n(android.webkit.PermissionRequest permissionRequest) {
        this.f49378a = permissionRequest;
    }

    @Override // com.uc.webview.export.PermissionRequest
    public final void deny() {
        this.f49378a.deny();
    }

    @Override // com.uc.webview.export.PermissionRequest
    public final Uri getOrigin() {
        return this.f49378a.getOrigin();
    }

    @Override // com.uc.webview.export.PermissionRequest
    public final String[] getResources() {
        return this.f49378a.getResources();
    }

    @Override // com.uc.webview.export.PermissionRequest
    public final void grant(String[] strArr) {
        this.f49378a.grant(strArr);
    }

    @Override // com.uc.webview.export.PermissionRequest
    public final void deny(boolean z12) {
        this.f49378a.deny();
    }
}
