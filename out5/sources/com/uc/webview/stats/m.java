package com.uc.webview.stats;

import com.taobao.mtop.wvplugin.ANetBridge;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str = (String) map.get("rule");
        String str2 = str == null ? "" : str;
        String str3 = (String) map.get(ANetBridge.KEY_URL);
        String str4 = str3 == null ? "" : str3;
        String str5 = (String) map.get("suf");
        String str6 = str5 == null ? "" : str5;
        String str7 = (String) map.get("mt");
        String str8 = str7 == null ? "" : str7;
        String str9 = (String) map.get("rf");
        String str10 = str9 == null ? "" : str9;
        String str11 = (String) map.get("dt");
        return new l(h2.a(map, "sz", 0L), h2.a(map, "am", 0L), str2, str4, str6, str8, str10, str11 == null ? "" : str11);
    }
}
