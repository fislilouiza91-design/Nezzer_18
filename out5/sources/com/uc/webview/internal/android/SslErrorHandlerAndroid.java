package com.uc.webview.internal.android;

import com.uc.webview.base.annotations.Interface;
import com.uc.webview.export.SslErrorHandler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
class SslErrorHandlerAndroid extends SslErrorHandler {
    public SslErrorHandlerAndroid(android.webkit.SslErrorHandler sslErrorHandler) {
        this.mHandler = sslErrorHandler;
    }
}
