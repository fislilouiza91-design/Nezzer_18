package com.uc.webview.internal.android;

import android.webkit.MimeTypeMap;
import com.uc.webview.internal.interfaces.IMimeTypeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements IMimeTypeMap {
    public final MimeTypeMap a = MimeTypeMap.getSingleton();

    @Override // com.uc.webview.internal.interfaces.IMimeTypeMap
    public final String getExtensionFromMimeType(String str) {
        return this.a.getExtensionFromMimeType(str);
    }

    @Override // com.uc.webview.internal.interfaces.IMimeTypeMap
    public final String getFileExtensionFromUrlEx(String str) {
        return MimeTypeMap.getFileExtensionFromUrl(str);
    }

    @Override // com.uc.webview.internal.interfaces.IMimeTypeMap
    public final String getMimeTypeFromExtension(String str) {
        return this.a.getMimeTypeFromExtension(str);
    }

    @Override // com.uc.webview.internal.interfaces.IMimeTypeMap
    public final boolean hasExtension(String str) {
        return this.a.hasExtension(str);
    }

    @Override // com.uc.webview.internal.interfaces.IMimeTypeMap
    public final boolean hasMimeType(String str) {
        return this.a.hasMimeType(str);
    }
}
