package com.taobao.android.tcrash;

import android.app.Application;
import android.text.TextUtils;
import com.taobao.android.tcrash.tbrest.TBRestProxy;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TBEnvAdapter {
    public static void init(Application application, String str, String str2, String str3, String str4, Map<String, Object> map) {
        String str5;
        String str6;
        if (TextUtils.isEmpty(str) || "12278902".equals(str) || "21646297".equals(str)) {
            str5 = "12278902@android";
            str6 = "21646297";
        } else {
            str5 = "";
            str6 = str;
        }
        init(application, str5, str6, str2, str3, str4, map);
    }

    public static void init(Application application, String str, String str2, String str3, String str4, String str5, Map<String, Object> map) {
        TBRestProxy.initial(application, str, str2, str3, str4, str5);
    }
}
