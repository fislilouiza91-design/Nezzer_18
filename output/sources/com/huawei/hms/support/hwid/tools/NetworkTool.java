package com.huawei.hms.support.hwid.tools;

import android.text.TextUtils;
import b.b;
import com.taobao.orange.OConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class NetworkTool {
    private static boolean a(Boolean bool) {
        return bool != null && bool.booleanValue();
    }

    public static String buildNetworkCookie(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Long l12) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append("=");
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(str2);
        }
        if (a(bool)) {
            sb2.append(";HttpOnly");
        }
        if (a(bool2)) {
            sb2.append(";Secure");
        }
        if (!TextUtils.isEmpty(str3)) {
            sb2.append(";Domain=");
            sb2.append(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb2.append(";Path=");
            sb2.append(str4);
        }
        if (l12 != null && l12.longValue() > 0) {
            sb2.append(";Max-Age=");
            sb2.append(l12);
        }
        return sb2.toString();
    }

    public static String buildNetworkUrl(String str, Boolean bool) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
        String str2 = a(bool) ? OConstant.HTTPS : OConstant.HTTP;
        return b.a(str2, "://", str, new StringBuilder(String.valueOf(str).length() + str2.length() + 3));
    }
}
