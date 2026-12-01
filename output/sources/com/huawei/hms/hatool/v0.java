package com.huawei.hms.hatool;

import android.util.Pair;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class v0 {
    public static long a(String str, long j12) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.getDefault());
            return simpleDateFormat.parse(simpleDateFormat.format(Long.valueOf(j12))).getTime();
        } catch (ParseException unused) {
            z.f("hmsSdk/stringUtil", "getMillisOfDate(): Time conversion Exception !");
            return 0L;
        }
    }

    public static Pair<String, String> a(String str) {
        String strSubstring;
        String str2;
        if ("_default_config_tag".equals(str)) {
            return new Pair<>(str, "");
        }
        String[] strArrSplit = str.split("-");
        if (strArrSplit.length > 2) {
            str2 = strArrSplit[strArrSplit.length - 1];
            strSubstring = str.substring(0, (str.length() - str2.length()) - 1);
        } else {
            strSubstring = strArrSplit[0];
            str2 = strArrSplit[1];
        }
        return new Pair<>(strSubstring, str2);
    }

    public static String a(int i12) {
        if (i12 == 0) {
            return "oper";
        }
        if (i12 == 1) {
            return "maint";
        }
        if (i12 != 2) {
            return i12 != 3 ? "alltype" : "diffprivacy";
        }
        return "preins";
    }

    public static String a(String str, String str2) {
        return "_default_config_tag".equals(str) ? str : com.aliexpress.framework.base.a.a(str, "-", str2);
    }

    public static String a(String str, String str2, String str3) {
        if ("_default_config_tag".equals(str)) {
            return android.taobao.windvane.embed.a.c("_default_config_tag#", str3);
        }
        return str + "-" + str2 + "#" + str3;
    }

    public static Set<String> a(Set<String> set) {
        if (set == null || set.size() == 0) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        for (String str : set) {
            if ("_default_config_tag".equals(str)) {
                hashSet.add("_default_config_tag");
            } else {
                String strB = android.taobao.windvane.jsbridge.api.d.b(str, "-oper");
                String strB2 = android.taobao.windvane.jsbridge.api.d.b(str, "-maint");
                hashSet.add(strB);
                hashSet.add(strB2);
                hashSet.add(str + "-diffprivacy");
            }
        }
        return hashSet;
    }
}
