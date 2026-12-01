package com.uc.webview.internal.setup.verify;

import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends Exception {
    public a(String str) {
        super(str);
    }

    public a(IOException iOException) {
        super("Failed to memory-map APK", iOException);
    }
}
