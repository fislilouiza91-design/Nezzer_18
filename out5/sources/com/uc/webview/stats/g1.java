package com.uc.webview.stats;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g1 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        long jA = h2.a(map, "pvt", 0L);
        String str = (String) map.get("pvh");
        if (str == null) {
            str = "";
        }
        return new f1(jA, h2.a(map, "pvu", 0L), h2.a(map, "pvs", 0L), h2.a(map, "pvi", 0L), str);
    }
}
