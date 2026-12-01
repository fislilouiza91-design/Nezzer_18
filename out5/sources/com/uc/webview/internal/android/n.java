package com.uc.webview.internal.android;

import android.net.Uri;
import com.uc.webview.export.PermissionRequest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n extends PermissionRequest {
    public final android.webkit.PermissionRequest a;

    public n(android.webkit.PermissionRequest permissionRequest) {
        this.a = permissionRequest;
    }

    @Override // com.uc.webview.export.PermissionRequest
    public final void deny() {
        this.a.deny();
    }

    @Override // com.uc.webview.export.PermissionRequest
    public final Uri getOrigin() {
        return this.a.getOrigin();
    }

    @Override // com.uc.webview.export.PermissionRequest
    public final String[] getResources() {
        return this.a.getResources();
    }

    @Override // com.uc.webview.export.PermissionRequest
    public final void grant(String[] strArr) {
        this.a.grant(strArr);
    }

    @Override // com.uc.webview.export.PermissionRequest
    public final void deny(boolean z) {
        this.a.deny();
    }
}
