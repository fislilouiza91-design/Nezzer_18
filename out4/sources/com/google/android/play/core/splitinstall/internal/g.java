package com.google.android.play.core.splitinstall.internal;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class g {
    public static TreeMap a(String str, boolean z) {
        TreeMap treeMap = new TreeMap();
        if (str != null) {
            for (String str2 : str.split(ContainerUtils.FIELD_DELIMITER)) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length == 2) {
                    if (z) {
                        treeMap.put(c(strArrSplit[0]), c(strArrSplit[1]));
                    } else {
                        treeMap.put(strArrSplit[0], strArrSplit[1]);
                    }
                } else if (!TextUtils.isEmpty(strArrSplit[0])) {
                    if (z) {
                        treeMap.put(c(strArrSplit[0]), "");
                    } else {
                        treeMap.put(strArrSplit[0], "");
                    }
                }
            }
        }
        return treeMap;
    }

    public static String b(String str) {
        int i;
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        String strD = d(str);
        int length = strD.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = strD.charAt(i2);
            if (cCharAt == '*') {
                sb.append("%2A");
            } else if (cCharAt == '+') {
                sb.append("%20");
            } else if (cCharAt == '%' && (i = i2 + 2) < length && strD.charAt(i2 + 1) == '7' && strD.charAt(i) == 'E') {
                sb.append('~');
                i2 = i;
            } else {
                sb.append(cCharAt);
            }
            i2++;
        }
        return sb.toString();
    }

    public static String c(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public static String d(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLEncoder.encode(str, "UTF8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
