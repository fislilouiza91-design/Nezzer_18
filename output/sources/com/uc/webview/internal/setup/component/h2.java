package com.uc.webview.internal.setup.component;

import com.uc.webview.base.GlobalSettings;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f49508a;

    static {
        int i12 = GlobalSettings.get(151, 3);
        if (i12 <= 0 || i12 >= 60) {
            f49508a = 3;
        } else {
            f49508a = i12;
        }
    }
}
