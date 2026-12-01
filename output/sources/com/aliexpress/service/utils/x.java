package com.aliexpress.service.utils;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f39323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f39324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f39325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f39326d;

    static {
        "0123456789ABCDEF".toCharArray();
        f39323a = Pattern.compile("^\\s*[\\w\\-\\.]+@[a-zA-Z0-9]+(?:[-.][a-zA-Z0-9]+)*\\.[a-zA-Z]+\\s*$");
        f39324b = WVUtils.URL_DATA_CHAR;
        f39325c = "=";
        f39326d = ContainerUtils.FIELD_DELIMITER;
        Pattern.compile("[a-zA-Z\\.\\s\\-]{1,128}");
    }

    public static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        return charSequence.equals(charSequence2);
    }

    public static HashMap<String, String> b(String str) {
        if (str == null) {
            return null;
        }
        String str2 = f39324b;
        boolean zContains = str.contains(str2);
        String str3 = f39325c;
        String str4 = f39326d;
        if (zContains) {
            String[] strArrSplit = str.substring(str.indexOf(str2) + 1, str.length()).split(str4);
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return null;
            }
            HashMap<String, String> map = new HashMap<>(strArrSplit.length);
            for (String str5 : strArrSplit) {
                String[] strArrSplit2 = str5.split(str3);
                if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                    map.put(strArrSplit2[0], strArrSplit2[1]);
                }
            }
            return map;
        }
        String[] strArrSplit3 = str.split(str4);
        if (strArrSplit3 == null || strArrSplit3.length <= 0) {
            return null;
        }
        HashMap<String, String> map2 = new HashMap<>(strArrSplit3.length);
        for (String str6 : strArrSplit3) {
            String[] strArrSplit4 = str6.split(str3);
            if (strArrSplit4 != null && strArrSplit4.length >= 2) {
                map2.put(strArrSplit4[0], strArrSplit4[1]);
            }
        }
        return map2;
    }

    public static boolean c(String str) {
        return str == null || "".equals(str.trim());
    }

    public static boolean d(String str) {
        return f39323a.matcher(str).matches();
    }

    public static boolean e(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean f(String str) {
        return !c(str);
    }

    public static String g(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (it == null) {
            return null;
        }
        if (!it.hasNext()) {
            return "";
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return next == null ? "" : next.toString();
        }
        StringBuffer stringBuffer = new StringBuffer(256);
        if (next != null) {
            stringBuffer.append(next);
        }
        while (it.hasNext()) {
            stringBuffer.append(",");
            Object next2 = it.next();
            if (next2 != null) {
                stringBuffer.append(next2);
            }
        }
        return stringBuffer.toString();
    }

    public static String h(Object... objArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < objArr.length; i12++) {
            if (i12 > 0) {
                stringBuffer.append("|");
            }
            stringBuffer.append(objArr[i12]);
        }
        return stringBuffer.toString();
    }

    public static String i(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (it == null) {
            return null;
        }
        if (!it.hasNext()) {
            return "";
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return next == null ? "" : next.toString();
        }
        StringBuffer stringBuffer = new StringBuffer(256);
        if (next != null) {
            stringBuffer.append(next);
        }
        while (it.hasNext()) {
            stringBuffer.append(',');
            Object next2 = it.next();
            if (next2 != null) {
                stringBuffer.append(next2);
            }
        }
        return stringBuffer.toString();
    }
}
