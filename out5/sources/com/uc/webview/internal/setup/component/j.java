package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.uc.webview.base.GlobalSettings;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class j {
    public static final boolean[] a;

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    static {
        int i;
        boolean[] zArr = new boolean[24];
        a = zArr;
        Arrays.fill(zArr, false);
        String str = GlobalSettings.get(215, "");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : str.split(",")) {
            if (str2 == null) {
                i = -1;
            } else {
                String strTrim = str2.trim();
                if (strTrim.isEmpty()) {
                    i = -1;
                } else {
                    try {
                        i = Integer.parseInt(strTrim);
                        if (i < 0 || i > 23) {
                            i = -1;
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            if (i != -1) {
                a[i] = true;
            }
        }
    }
}
