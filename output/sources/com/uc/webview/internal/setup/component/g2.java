package com.uc.webview.internal.setup.component;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract /* synthetic */ class g2 {
    public static /* synthetic */ int a(int i12) {
        if (i12 == 1) {
            return -1;
        }
        if (i12 == 2) {
            return 0;
        }
        if (i12 == 3) {
            return 1;
        }
        if (i12 == 4) {
            return 2;
        }
        throw null;
    }

    public static /* synthetic */ String b(int i12) {
        if (i12 == 1) {
            return GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
        if (i12 == 2) {
            return "USE_PATCH0";
        }
        if (i12 != 3) {
            return i12 != 4 ? "null" : "USE_CHROME_EXTENSION_PATCH";
        }
        return "USE_PATCH1";
    }
}
