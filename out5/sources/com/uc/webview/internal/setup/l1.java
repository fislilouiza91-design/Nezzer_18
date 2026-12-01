package com.uc.webview.internal.setup;

import com.uc.webview.base.GlobalSettings;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l1 {
    public static final int a;

    static {
        int i = com.uc.webview.internal.e.a;
        int i2 = GlobalSettings.get(183, 0);
        if (i2 == 1) {
            a = 2;
            return;
        }
        if (i2 == 2) {
            a = 3;
        } else if (i2 != 3) {
            a = 1;
        } else {
            a = 4;
        }
    }
}
