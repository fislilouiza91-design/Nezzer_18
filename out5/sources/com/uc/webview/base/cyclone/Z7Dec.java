package com.uc.webview.base.cyclone;

import com.uc.webview.base.cyclone.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Z7Dec {
    @Api
    public static int dec(String str, String str2) {
        int i = Cyclone.sLibLoadResult;
        return i != -1000 ? i : decImpl(str, str2);
    }

    private static native int decImpl(String str, String str2);
}
