package com.uc.webview.internal.setup.component;

import com.uc.webview.base.GlobalSettings;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f49547a;

    static {
        int i12;
        boolean z12 = false;
        int i13 = GlobalSettings.get(152, 0);
        if (i13 > 0 && (i12 = k.f49544a) < 0 && i12 < i13) {
            z12 = true;
        }
        f49547a = z12;
    }
}
