package com.uc.webview.internal.setup.component;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class k {
    public static final int a;

    static {
        com.uc.webview.base.v vVarA;
        int days = -1;
        if (EnvInfo.getContext() != null) {
            long j = -1;
            try {
                SharedPreferences sharedPreferencesB = com.uc.webview.base.w.b();
                if (sharedPreferencesB != null) {
                    j = sharedPreferencesB.getLong("cpnCreateTime", -1L);
                }
            } catch (Throwable unused) {
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (j >= 0) {
                days = j > jCurrentTimeMillis ? 0 : (int) TimeUnit.MILLISECONDS.toDays(jCurrentTimeMillis - j);
            }
            if ((j < 0 || j > jCurrentTimeMillis) && (vVarA = com.uc.webview.base.w.a()) != null) {
                try {
                    if (!TextUtils.isEmpty("cpnCreateTime")) {
                        vVarA.a.put("cpnCreateTime", Long.valueOf(jCurrentTimeMillis));
                    }
                    vVarA.a();
                } catch (Throwable unused2) {
                }
            }
        }
        a = days;
    }
}
