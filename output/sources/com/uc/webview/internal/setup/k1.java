package com.uc.webview.internal.setup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract /* synthetic */ class k1 {
    public static /* synthetic */ String a(int i12) {
        if (i12 == 1) {
            return "DISABLE";
        }
        if (i12 == 2) {
            return "DOWNLOAD_BASE";
        }
        if (i12 != 3) {
            return i12 != 4 ? "null" : "DEBUG_CORE";
        }
        return "UPGRADE";
    }
}
