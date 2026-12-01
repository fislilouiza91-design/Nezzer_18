package com.aidc.immortal;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.module.launcher.BaseInitApplication;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t {
    public static Uri a(BaseInitApplication baseInitApplication, String str) {
        return Uri.parse("content://" + baseInitApplication.getPackageName() + ":com.aidc.immortal." + str);
    }

    public static boolean b(BaseInitApplication baseInitApplication) {
        try {
            String string = "honor;huawei;samsung;29;31;32";
            try {
                try {
                    string = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getString("work_black_list", "honor;huawei;samsung;29;31;32");
                } catch (Exception e10) {
                    KLog.d("RemoteConfig", "getConfigFromSP fail:", e10, "key", "work_black_list");
                }
            } catch (Throwable th2) {
                KLog.d("RemoteConfig", "[getWorkBlackList] error.", th2, new Object[0]);
                string = CodeInputView.EMPTY_TEXT;
            }
            return !TextUtils.isEmpty(string) && string.contains(Build.BRAND.toLowerCase()) && string.contains(String.valueOf(Build.VERSION.SDK_INT));
        } catch (Exception unused) {
        }
        return false;
    }
}
