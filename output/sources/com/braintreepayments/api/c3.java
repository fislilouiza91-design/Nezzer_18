package com.braintreepayments.api;

import com.aliexpress.module.navigation.service.pojo.WeexUrlConvertRule;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c3 {
    public static String a(String str, String str2) {
        if (c(str) || c(str2)) {
            return null;
        }
        return str.trim() + WeexUrlConvertRule.KEY_QUERY_PATH_VALUE + str2.trim();
    }

    public static String b(String str, String str2) {
        if (c(str) || c(str2)) {
            return null;
        }
        return (str.trim() + WeexUrlConvertRule.KEY_QUERY_PATH_VALUE + str2.trim()).toLowerCase(Locale.US);
    }

    public static boolean c(String str) {
        int length;
        if (str != null && (length = str.length()) != 0) {
            for (int i12 = 0; i12 < length; i12++) {
                if (!Character.isWhitespace(str.charAt(i12))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean d(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean e(String str) {
        return !c(str);
    }

    public static String[] f(String str, String str2) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (c(str2)) {
            return new String[]{str2};
        }
        try {
            return str.split(str2);
        } catch (Throwable unused) {
            return new String[]{str};
        }
    }
}
