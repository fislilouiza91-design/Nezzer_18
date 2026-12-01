package com.taobao.accs.utl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Base62Utils {
    private static final int BASE = 62;
    private static final String digitsChar = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public static String encode(long j12) {
        if (j12 < 0 || j12 == 0) {
            return "0";
        }
        StringBuilder sb2 = new StringBuilder();
        while (j12 != 0) {
            int i12 = BASE;
            sb2.append(digitsChar.charAt((int) (j12 % ((long) i12))));
            j12 /= (long) i12;
        }
        return sb2.reverse().toString();
    }
}
