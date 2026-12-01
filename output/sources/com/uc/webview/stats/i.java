package com.uc.webview.stats;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        long jA = h2.a(map, "c", 0L);
        long jA2 = h2.a(map, "m", 0L);
        String str = (String) map.get("h");
        if (str == null) {
            str = "";
        }
        return new h(str, jA, jA2);
    }
}
