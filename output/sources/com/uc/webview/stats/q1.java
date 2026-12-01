package com.uc.webview.stats;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q1 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str = (String) map.get("key");
        if (str == null) {
            str = "";
        }
        return new p1(h2.a(map, "ssiz", 0L), h2.a(map, "siti", 0L), h2.a(map, "sire", 0L), h2.a(map, "sibd", 0L), str);
    }
}
