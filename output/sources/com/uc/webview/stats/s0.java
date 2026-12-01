package com.uc.webview.stats;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s0 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        long jA = h2.a(map, "r", 0L);
        long jA2 = h2.a(map, "o", 0L);
        long jA3 = h2.a(map, "s", 0L);
        long jA4 = h2.a(map, "n", 0L);
        String str = (String) map.get("m");
        if (str == null) {
            str = "";
        }
        return new r0(jA, jA2, jA3, jA4, str);
    }
}
