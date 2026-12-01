package com.uc.webview.stats;

import com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        long jA = h2.a(map, "fs", 0L);
        long jA2 = h2.a(map, "pdf", 0L);
        long jA3 = h2.a(map, "dom", 0L);
        long jA4 = h2.a(map, "bf", 0L);
        long jA5 = h2.a(map, SearchPageParams.KEY_ST, 0L);
        long jA6 = h2.a(map, "ct", 0L);
        long jA7 = h2.a(map, "dl", 0L);
        String str = (String) map.get("ph");
        if (str == null) {
            str = "";
        }
        return new p(jA, jA2, jA3, jA4, jA5, jA6, jA7, str);
    }
}
