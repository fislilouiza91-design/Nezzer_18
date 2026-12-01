package com.uc.webview.stats;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i0 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str = (String) map.get("ebd");
        String str2 = str == null ? "" : str;
        String str3 = (String) map.get("prc");
        String str4 = str3 == null ? "" : str3;
        String str5 = (String) map.get("thr");
        String str6 = str5 == null ? "" : str5;
        long jA = h2.a(map, "jpv", 0L);
        String str7 = (String) map.get("jsv");
        if (str7 == null) {
            str7 = "";
        }
        long jA2 = h2.a(map, "jsvi", 0L);
        String str8 = (String) map.get("jsid");
        if (str8 == null) {
            str8 = "";
        }
        String str9 = (String) map.get("aver");
        return new h0(jA, jA2, str2, str4, str6, str7, str8, str9 == null ? "" : str9);
    }
}
