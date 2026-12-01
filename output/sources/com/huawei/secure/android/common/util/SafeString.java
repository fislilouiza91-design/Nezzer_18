package com.huawei.secure.android.common.util;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SafeString {
    public static String replace(String str, CharSequence charSequence, CharSequence charSequence2) {
        if (str != null && charSequence != null && charSequence2 != null) {
            try {
                return str.replace(charSequence, charSequence2);
            } catch (Exception e12) {
                e12.getMessage();
            }
        }
        return str;
    }

    public static String substring(String str, int i12) {
        if (str != null && str.length() >= i12 && i12 >= 0) {
            try {
                return str.substring(i12);
            } catch (Exception e12) {
                e12.getMessage();
            }
        }
        return "";
    }

    public static String substring(String str, int i12, int i13) {
        if (str != null && i12 >= 0 && i13 <= str.length() && i13 >= i12) {
            try {
                return str.substring(i12, i13);
            } catch (Exception e12) {
                e12.getMessage();
            }
        }
        return "";
    }
}
