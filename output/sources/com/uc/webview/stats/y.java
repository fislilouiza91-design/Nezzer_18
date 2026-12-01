package com.uc.webview.stats;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        long jA = h2.a(map, "t", 0L);
        long jA2 = h2.a(map, "u", 0L);
        String str = (String) map.get("h");
        if (str == null) {
            str = "";
        }
        return new x(str, jA, jA2);
    }
}
