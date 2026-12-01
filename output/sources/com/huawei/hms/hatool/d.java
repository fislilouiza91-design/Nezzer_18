package com.huawei.hms.hatool;

import android.util.Pair;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f47190a = Charset.forName("UTF-8");

    public static Pair<byte[], String> a(String str) {
        if (str == null || str.length() < 32) {
            return new Pair<>(new byte[0], str);
        }
        String strSubstring = str.substring(0, 32);
        return new Pair<>(am1.d.d(strSubstring), str.substring(32));
    }

    public static String b(String str, String str2) {
        byte[] bytes = str.getBytes(f47190a);
        byte[] bArrD = am1.d.d(str2);
        byte[] bArrA = am1.c.a(16);
        byte[] bArrD2 = aq0.e.d(bytes, bArrD, bArrA);
        byte[] bArr = new byte[bArrA.length + bArrD2.length];
        System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
        System.arraycopy(bArrD2, 0, bArr, bArrA.length, bArrD2.length);
        return am1.d.b(bArr);
    }

    public static String a(String str, String str2) {
        Pair<byte[], String> pairA = a(str);
        return new String(aq0.e.b(am1.d.d((String) pairA.second), am1.d.d(str2), (byte[]) pairA.first), f47190a);
    }

    public static String a(byte[] bArr, String str) {
        if (bArr == null || bArr.length == 0 || str == null) {
            z.b("AesCipher", "cbc encrypt(byte) param is not right");
            return "";
        }
        byte[] bArrD = am1.d.d(str);
        if (bArrD.length < 16) {
            z.b("AesCipher", "key length is not right");
            return "";
        }
        byte[] bArrA = am1.c.a(16);
        byte[] bArrD2 = aq0.e.d(bArr, bArrD, bArrA);
        byte[] bArr2 = new byte[bArrA.length + bArrD2.length];
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        System.arraycopy(bArrD2, 0, bArr2, bArrA.length, bArrD2.length);
        return am1.d.b(bArr2);
    }
}
