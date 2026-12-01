package com.taobao.phenix.common;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.tcommon.log.FLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UnitedLog extends FLog {
    private static final String FIRST_TAG = "RxPhenix";

    private static void completeHttpPrefix(StringBuilder sb2, String str, boolean z12) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z12 || !str.startsWith(WVUtils.URL_SEPARATOR)) {
            sb2.append(str.replace("%", "%%"));
            return;
        }
        sb2.append("http:");
        sb2.append(str.replace("%", "%%"));
        sb2.append("?complete=prefix");
    }

    public static void d(String str, ImageRequest imageRequest, String str2, Object... objArr) {
        if (FLog.isLoggable(3)) {
            FLog.d(FIRST_TAG, standardizing(str2, imageRequest, str, true), objArr);
        }
    }

    public static void dp(String str, String str2, String str3, Object... objArr) {
        if (FLog.isLoggable(3)) {
            FLog.d(FIRST_TAG, standardizing(str, str3, str2, true), objArr);
        }
    }

    public static void e(String str, ImageRequest imageRequest, String str2, Object... objArr) {
        if (FLog.isLoggable(6)) {
            FLog.e(FIRST_TAG, standardizing(str2, imageRequest, str, false), objArr);
        }
    }

    public static void ep(String str, String str2, String str3, Object... objArr) {
        if (FLog.isLoggable(6)) {
            FLog.e(FIRST_TAG, standardizing(str, str3, str2, false), objArr);
        }
    }

    public static void i(String str, ImageRequest imageRequest, String str2, Object... objArr) {
        if (FLog.isLoggable(4)) {
            FLog.i(FIRST_TAG, standardizing(str2, imageRequest, str, true), objArr);
        }
    }

    public static void ip(String str, String str2, String str3, Object... objArr) {
        if (FLog.isLoggable(4)) {
            FLog.i(FIRST_TAG, standardizing(str, str3, str2, true), objArr);
        }
    }

    private static int predictOutputSize(String str, int i12, String str2, String str3, String str4, boolean z12) {
        int length = str != null ? 5 + str.length() : 5;
        if (str4 != null) {
            length += str4.length() + 2;
        }
        if (i12 > 0) {
            length += 11;
        }
        if (str2 != null) {
            length += str2.length() + 8;
        }
        if (str3 == null) {
            return length;
        }
        int length2 = str3.length() + 7 + length;
        return z12 ? length2 + 21 : length2;
    }

    private static String standardizing(String str, String str2) {
        return standardizing(str, -1, null, null, str2, false);
    }

    public static void v(String str, ImageRequest imageRequest, String str2, Object... objArr) {
        if (FLog.isLoggable(2)) {
            FLog.v(FIRST_TAG, standardizing(str2, imageRequest, str, true), objArr);
        }
    }

    public static void vp(String str, String str2, String str3, Object... objArr) {
        if (FLog.isLoggable(2)) {
            FLog.v(FIRST_TAG, standardizing(str, str3, str2, true), objArr);
        }
    }

    public static void w(String str, ImageRequest imageRequest, String str2, Object... objArr) {
        if (FLog.isLoggable(5)) {
            FLog.w(FIRST_TAG, standardizing(str2, imageRequest, str, false), objArr);
        }
    }

    public static void wp(String str, String str2, String str3, Object... objArr) {
        if (FLog.isLoggable(5)) {
            FLog.w(FIRST_TAG, standardizing(str, str3, str2, false), objArr);
        }
    }

    private static String standardizing(String str, ImageRequest imageRequest, String str2, boolean z12) {
        return imageRequest != null ? standardizing(str, imageRequest.getId(), imageRequest.getModuleName(), imageRequest.getPath(), str2, z12) : standardizing(str, -1, null, null, str2, false);
    }

    public static void d(String str, String str2, Object... objArr) {
        if (FLog.isLoggable(3)) {
            FLog.d(FIRST_TAG, standardizing(str2, str), objArr);
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        if (FLog.isLoggable(6)) {
            FLog.e(FIRST_TAG, standardizing(str2, str), objArr);
        }
    }

    public static void i(String str, String str2, Object... objArr) {
        if (FLog.isLoggable(4)) {
            FLog.i(FIRST_TAG, standardizing(str2, str), objArr);
        }
    }

    public static void v(String str, String str2, Object... objArr) {
        if (FLog.isLoggable(2)) {
            FLog.v(FIRST_TAG, standardizing(str2, str), objArr);
        }
    }

    public static void w(String str, String str2, Object... objArr) {
        if (FLog.isLoggable(5)) {
            FLog.w(FIRST_TAG, standardizing(str2, str), objArr);
        }
    }

    private static String standardizing(String str, int i12, String str2, String str3, String str4, boolean z12) {
        StringBuilder sb2 = new StringBuilder(predictOutputSize(str, i12, str2, str3, str4, z12));
        sb2.append('[');
        sb2.append(str4);
        sb2.append(']');
        if (i12 > 0) {
            sb2.append(" ID=");
            sb2.append(i12);
        }
        if (str2 != null) {
            sb2.append(" MODULE=");
            sb2.append(str2);
        }
        if (i12 <= 0 && str2 == null) {
            sb2.append(' ');
        } else {
            sb2.append(AVFSCacheConstants.COMMA_SEP);
        }
        sb2.append(str);
        if (str3 != null) {
            sb2.append(", PATH=");
            completeHttpPrefix(sb2, str3, z12);
        }
        return sb2.substring(0);
    }

    private static String standardizing(String str, String str2, String str3, boolean z12) {
        return standardizing(str2, -1, null, str3, str, z12);
    }
}
