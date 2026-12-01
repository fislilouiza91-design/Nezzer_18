package com.uc.webview.stats;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o1 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        long j;
        long j2;
        String str;
        String str2 = (String) map.get("key");
        if (str2 == null) {
            str2 = "";
        }
        long jA = h2.a(map, "usnap", 0L);
        long jA2 = h2.a(map, "ccti", 0L);
        long jA3 = h2.a(map, "ccre", 0L);
        String str3 = (String) map.get("surl");
        if (str3 == null) {
            str = "";
            j = jA;
            j2 = jA2;
        } else {
            j = jA;
            j2 = jA2;
            str = str3;
        }
        return new n1(str2, j, j2, jA3, str);
    }
}
