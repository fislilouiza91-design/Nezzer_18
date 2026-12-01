package com.uc.webview.stats;

import com.taobao.mtop.wvplugin.ANetBridge;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i1 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        long jA = h2.a(map, "ia", 0L);
        long jA2 = h2.a(map, "rs", 0L);
        long jA3 = h2.a(map, "fs", 0L);
        long jA4 = h2.a(map, "kim", 0L);
        String str = (String) map.get("kpd");
        if (str == null) {
            str = "";
        }
        String str2 = (String) map.get("ket");
        if (str2 == null) {
            str2 = "";
        }
        long jA5 = h2.a(map, "src", 0L);
        String str3 = (String) map.get("srd");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = str;
        long jA6 = h2.a(map, "riv", 0L);
        long jA7 = h2.a(map, "ria", 0L);
        long jA8 = h2.a(map, "rie", 0L);
        String str5 = (String) map.get(ANetBridge.RESULT_KEY);
        if (str5 == null) {
            str5 = "";
        }
        String str6 = (String) map.get("rsc");
        if (str6 == null) {
            str6 = "";
        }
        String str7 = (String) map.get("rfm");
        return new h1(jA, jA2, jA3, jA4, str4, str2, jA5, str3, jA6, jA7, jA8, str5, str6, str7 != null ? str7 : "", h2.a(map, "rrs", 0L));
    }
}
