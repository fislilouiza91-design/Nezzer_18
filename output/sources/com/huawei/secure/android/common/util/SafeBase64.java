package com.huawei.secure.android.common.util;

import android.util.Base64;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SafeBase64 {
    public static byte[] decode(byte[] bArr, int i12) {
        try {
            return Base64.decode(bArr, i12);
        } catch (Exception e12) {
            e12.getMessage();
            return new byte[0];
        }
    }

    public static byte[] encode(byte[] bArr, int i12) {
        try {
            return Base64.encode(bArr, i12);
        } catch (Exception e12) {
            e12.getMessage();
            return new byte[0];
        }
    }

    public static String encodeToString(byte[] bArr, int i12) {
        try {
            return Base64.encodeToString(bArr, i12);
        } catch (Exception e12) {
            e12.getMessage();
            return "";
        }
    }

    public static String encodeToString(byte[] bArr, int i12, int i13, int i14) {
        try {
            return Base64.encodeToString(bArr, i12, i13, i14);
        } catch (Exception e12) {
            e12.getMessage();
            return "";
        }
    }

    public static byte[] decode(byte[] bArr, int i12, int i13, int i14) {
        try {
            return Base64.decode(bArr, i12, i13, i14);
        } catch (Exception e12) {
            e12.getMessage();
            return new byte[0];
        }
    }

    public static byte[] encode(byte[] bArr, int i12, int i13, int i14) {
        try {
            return Base64.encode(bArr, i12, i13, i14);
        } catch (Exception e12) {
            e12.getMessage();
            return new byte[0];
        }
    }

    public static byte[] decode(String str, int i12) {
        try {
            return Base64.decode(str, i12);
        } catch (Exception e12) {
            e12.getMessage();
            return new byte[0];
        }
    }
}
