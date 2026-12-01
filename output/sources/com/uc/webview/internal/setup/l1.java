package com.uc.webview.internal.setup;

import com.uc.webview.base.GlobalSettings;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f49715a;

    static {
        int i12 = com.uc.webview.internal.e.f49397a;
        int i13 = GlobalSettings.get(183, 0);
        if (i13 == 1) {
            f49715a = 2;
            return;
        }
        if (i13 == 2) {
            f49715a = 3;
        } else if (i13 != 3) {
            f49715a = 1;
        } else {
            f49715a = 4;
        }
    }
}
