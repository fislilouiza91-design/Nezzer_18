package com.google.android.play.core.splitinstall.internal;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class g {
    public static TreeMap a(String str, boolean z12) {
        TreeMap treeMap = new TreeMap();
        if (str != null) {
            for (String str2 : str.split(ContainerUtils.FIELD_DELIMITER)) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length == 2) {
                    if (z12) {
                        treeMap.put(c(strArrSplit[0]), c(strArrSplit[1]));
                    } else {
                        treeMap.put(strArrSplit[0], strArrSplit[1]);
                    }
                } else if (!TextUtils.isEmpty(strArrSplit[0])) {
                    if (z12) {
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
        int i12;
        if (str == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        String strD = d(str);
        int length = strD.length();
        int i13 = 0;
        while (i13 < length) {
            char cCharAt = strD.charAt(i13);
            if (cCharAt == '*') {
                sb2.append("%2A");
            } else if (cCharAt == '+') {
                sb2.append("%20");
            } else if (cCharAt == '%' && (i12 = i13 + 2) < length && strD.charAt(i13 + 1) == '7' && strD.charAt(i12) == 'E') {
                sb2.append('~');
                i13 = i12;
            } else {
                sb2.append(cCharAt);
            }
            i13++;
        }
        return sb2.toString();
    }

    public static String c(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e12) {
            throw new RuntimeException(e12.getMessage(), e12);
        }
    }

    public static String d(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLEncoder.encode(str, "UTF8");
        } catch (UnsupportedEncodingException e12) {
            throw new RuntimeException(e12.getMessage(), e12);
        }
    }
}
