package com.uc.webview.internal.setup.component;

import com.uc.webview.base.GlobalSettings;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l {
    public static final boolean a;

    static {
        int i;
        boolean z = false;
        int i2 = GlobalSettings.get(152, 0);
        if (i2 > 0 && (i = k.a) < 0 && i < i2) {
            z = true;
        }
        a = z;
    }
}
