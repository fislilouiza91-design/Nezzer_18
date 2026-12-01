package com.uc.webview.internal.setup.component;

import com.uc.webview.base.GlobalSettings;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class h2 {
    public static final int a;

    static {
        int i = GlobalSettings.get(151, 3);
        if (i <= 0 || i >= 60) {
            a = 3;
        } else {
            a = i;
        }
    }
}
