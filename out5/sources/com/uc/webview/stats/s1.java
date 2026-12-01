package com.uc.webview.stats;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s1 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str = (String) map.get("skey");
        if (str == null) {
            str = "";
        }
        String str2 = (String) map.get("surl");
        return new r1(str, str2 != null ? str2 : "", h2.a(map, "slre", 0L));
    }
}
