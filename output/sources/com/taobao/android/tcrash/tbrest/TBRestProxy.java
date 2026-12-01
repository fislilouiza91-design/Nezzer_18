package com.taobao.android.tcrash.tbrest;

import android.content.Context;
import bl.b;
import com.taobao.android.tcrash.common.Switcher;
import com.taobao.android.tcrash.config.Configuration;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.utils.EnvUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TBRestProxy {
    private static final String TAG = "TBRestProxy";

    public static void initial(Context context, String str, String str2, String str3, String str4, String str5) {
        b.f5961m.a(context, str, str2, str3, str4, str5);
        Configuration.instance().getBoolean(Configuration.enableSecuritySDK, true);
    }

    @Deprecated
    public static void refreshAppVersion(String str) {
        Logger.e(TAG, "refreshAppVersion", str);
    }

    @Deprecated
    public static void refreshCountry(String str) {
        Logger.e(TAG, "refreshCountry", str);
    }

    public static boolean send(String str, int i12, String str2, String str3) {
        HashMap map = new HashMap();
        if (Switcher.value("btaolack", true)) {
            map.put("btaolack", String.valueOf(true ^ EnvUtils.isValidPathEnv(b.f5961m.f5962a)));
        }
        return b.f5961m.b(str, System.currentTimeMillis(), "-", i12, str2, str3, "-", map).booleanValue();
    }
}
