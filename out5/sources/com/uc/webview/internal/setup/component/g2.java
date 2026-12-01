package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract /* synthetic */ class g2 {
    public static /* synthetic */ int a(int i) {
        if (i == 1) {
            return -1;
        }
        if (i == 2) {
            return 0;
        }
        if (i == 3) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        throw null;
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1) {
            return "UNKNOWN";
        }
        if (i == 2) {
            return "USE_PATCH0";
        }
        if (i != 3) {
            return i != 4 ? "null" : "USE_CHROME_EXTENSION_PATCH";
        }
        return "USE_PATCH1";
    }
}
