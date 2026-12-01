package com.uc.webview.stats;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str = (String) map.get("n");
        if (str == null) {
            str = "";
        }
        String str2 = (String) map.get("f");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get("d");
        return new v(str, str2, str3 != null ? str3 : "", h2.a(map, "r", 0L));
    }
}
