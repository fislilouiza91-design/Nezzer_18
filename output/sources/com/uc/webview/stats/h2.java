package com.uc.webview.stats;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class h2 {
    public static int a(long j12) {
        if (j12 < 100000) {
            if (j12 < 100) {
                return j12 < 10 ? 1 : 2;
            }
            if (j12 < 1000) {
                return 3;
            }
            return j12 < 10000 ? 4 : 5;
        }
        if (j12 < 10000000) {
            return j12 < 1000000 ? 6 : 7;
        }
        if (j12 < 100000000) {
            return 8;
        }
        return j12 < 1000000000 ? 9 : 10;
    }

    public static long a(Map map, String str, long j12) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            try {
                return Long.valueOf(str2).longValue();
            } catch (Throwable unused) {
            }
        }
        return j12;
    }

    public static int a(String str) {
        if (str != null) {
            return str.length();
        }
        return 0;
    }
}
