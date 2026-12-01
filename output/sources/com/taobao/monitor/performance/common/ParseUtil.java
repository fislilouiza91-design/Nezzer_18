package com.taobao.monitor.performance.common;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ParseUtil {
    private ParseUtil() {
    }

    public static String getSafeString(Object obj, String str) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj != null ? obj.toString() : str;
    }

    public static boolean parseBoolean(Object obj, boolean z12) {
        if (obj != null) {
            try {
                if (obj instanceof Boolean) {
                    return ((Boolean) obj).booleanValue();
                }
                if ((obj instanceof String) && !TextUtils.isEmpty((String) obj)) {
                    return Boolean.parseBoolean((String) obj);
                }
                String string = obj.toString();
                if (!TextUtils.isEmpty(string)) {
                    return Boolean.parseBoolean(string);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                return z12;
            }
        }
        return z12;
    }

    public static float parseFloat(Object obj, float f12) {
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        try {
            String safeString = getSafeString(obj, null);
            if (!TextUtils.isEmpty(safeString)) {
                return Float.parseFloat(safeString);
            }
        } catch (NumberFormatException e12) {
            e12.printStackTrace();
        }
        return f12;
    }

    public static int parseInt(Object obj, int i12) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return obj == null ? i12 : parseInt(obj.toString(), i12);
    }

    public static long parseLong(Object obj, long j12) {
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        try {
            String safeString = getSafeString(obj, null);
            if (!TextUtils.isEmpty(safeString)) {
                return Long.parseLong(safeString);
            }
        } catch (NumberFormatException e12) {
            e12.printStackTrace();
        }
        return j12;
    }

    public static int parseInt(String str, int i12) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return Integer.parseInt(str);
            }
        } catch (NumberFormatException e12) {
            e12.printStackTrace();
        }
        return i12;
    }
}
