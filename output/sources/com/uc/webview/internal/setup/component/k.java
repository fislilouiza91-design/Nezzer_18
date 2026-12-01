package com.uc.webview.internal.setup.component;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f49544a;

    static {
        com.uc.webview.base.v vVarA;
        int days = -1;
        if (EnvInfo.getContext() != null) {
            long j12 = -1;
            try {
                SharedPreferences sharedPreferencesB = com.uc.webview.base.w.b();
                if (sharedPreferencesB != null) {
                    j12 = sharedPreferencesB.getLong("cpnCreateTime", -1L);
                }
            } catch (Throwable unused) {
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (j12 >= 0) {
                days = j12 > jCurrentTimeMillis ? 0 : (int) TimeUnit.MILLISECONDS.toDays(jCurrentTimeMillis - j12);
            }
            if ((j12 < 0 || j12 > jCurrentTimeMillis) && (vVarA = com.uc.webview.base.w.a()) != null) {
                try {
                    if (!TextUtils.isEmpty("cpnCreateTime")) {
                        vVarA.f49274a.put("cpnCreateTime", Long.valueOf(jCurrentTimeMillis));
                    }
                    vVarA.a();
                } catch (Throwable unused2) {
                }
            }
        }
        f49544a = days;
    }
}
