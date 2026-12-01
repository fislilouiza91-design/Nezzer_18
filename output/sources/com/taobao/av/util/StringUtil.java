package com.taobao.av.util;

import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class StringUtil {
    public static String getQueryValue(Uri uri, String str) {
        if (uri != null && !TextUtils.isEmpty(str)) {
            String strTrim = str.trim();
            String encodedQuery = uri.getEncodedQuery();
            if (TextUtils.isEmpty(encodedQuery)) {
                return "";
            }
            String[] strArrSplit = encodedQuery.split(ContainerUtils.FIELD_DELIMITER);
            if (strArrSplit == null) {
                getQueryValue(encodedQuery, strTrim);
            } else {
                for (String str2 : strArrSplit) {
                    String queryValue = getQueryValue(str2, strTrim);
                    if (!TextUtils.isEmpty(queryValue)) {
                        return queryValue;
                    }
                }
            }
        }
        return "";
    }

    public static boolean isEmpty(String str) {
        return str == null || "".equals(str);
    }

    public static int parserInt(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static long parserLong(String str) {
        if (str == null) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    private static String getQueryValue(String str, String str2) {
        String[] strArrSplit = str.split("=");
        if (strArrSplit == null || strArrSplit.length < 2 || !strArrSplit[0].equals(str2)) {
            return "";
        }
        return Uri.decode(strArrSplit[1]);
    }
}
