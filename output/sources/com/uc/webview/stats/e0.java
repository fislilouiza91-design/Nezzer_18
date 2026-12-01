package com.uc.webview.stats;

import com.taobao.mtop.wvplugin.ANetBridge;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e0 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str;
        String str2;
        long jA = h2.a(map, ANetBridge.RESULT_KEY, 0L);
        String str3 = (String) map.get("ver");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) map.get("fmt");
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) map.get("ext");
        if (str5 == null) {
            str5 = "";
        }
        String str6 = (String) map.get("mime");
        if (str6 == null) {
            String str7 = str5;
            str2 = "";
            str = str7;
        } else {
            str = str5;
            str2 = str6;
        }
        return new d0(str3, str4, str, str2, jA);
    }
}
