package com.taobao.accs.utl;

import com.taobao.accs.connection.ConnectionServiceManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Base62Utils {
    private static final int BASE = 62;
    private static final String digitsChar = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public static String encode(long j) {
        if (j < 0 || j == 0) {
            return ConnectionServiceManager.TYPE_NONE;
        }
        StringBuilder sb = new StringBuilder();
        while (j != 0) {
            int i = BASE;
            sb.append(digitsChar.charAt((int) (j % ((long) i))));
            j /= (long) i;
        }
        return sb.reverse().toString();
    }
}
