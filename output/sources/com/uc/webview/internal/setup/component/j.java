package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.uc.webview.base.GlobalSettings;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean[] f49541a;

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    static {
        int i12;
        boolean[] zArr = new boolean[24];
        f49541a = zArr;
        Arrays.fill(zArr, false);
        String str = GlobalSettings.get(215, "");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : str.split(",")) {
            if (str2 == null) {
                i12 = -1;
            } else {
                String strTrim = str2.trim();
                if (strTrim.isEmpty()) {
                    i12 = -1;
                } else {
                    try {
                        i12 = Integer.parseInt(strTrim);
                        if (i12 < 0 || i12 > 23) {
                            i12 = -1;
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            if (i12 != -1) {
                f49541a[i12] = true;
            }
        }
    }
}
