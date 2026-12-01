package com.taobao.mtop;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SsrFilter {
    private static final String LOG_TAG = "SsrFilter";
    private static final String MODE_BLACK_LIST = "2";
    private static final String MODE_WHITE_LIST = "1";
    private static final String SPLIT = ",";

    public static boolean validate(String str) {
        int i12;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String config = SsrOrange.getConfigInstance().getConfig("mode", "1");
            String config2 = SsrOrange.getConfigInstance().getConfig("list", "");
            if (TextUtils.isEmpty(config2) || config2.split(",").length == 0) {
                if (TextUtils.equals(config, "2")) {
                    return str.contains(SsrConstants.X_SSR_TRUE);
                }
                if (TextUtils.equals(config, "1")) {
                    return false;
                }
            } else {
                if (str.startsWith(WVUtils.URL_SEPARATOR)) {
                    i12 = 2;
                } else {
                    int iIndexOf = str.indexOf("://");
                    i12 = iIndexOf < 0 ? 0 : iIndexOf + 3;
                }
                if (i12 >= str.length()) {
                    return false;
                }
                String strSubstring = str.substring(i12);
                String[] strArrSplit = config2.split(",");
                if (TextUtils.equals(config, "2")) {
                    for (String str2 : strArrSplit) {
                        if (!TextUtils.isEmpty(str2) && strSubstring.startsWith(str2)) {
                            return false;
                        }
                    }
                } else if (TextUtils.equals(config, "1")) {
                    for (String str3 : strArrSplit) {
                        if (TextUtils.isEmpty(str3) || !strSubstring.startsWith(str3)) {
                        }
                    }
                    return false;
                }
            }
            return str.contains(SsrConstants.X_SSR_TRUE);
        } catch (Throwable unused) {
            return false;
        }
    }
}
