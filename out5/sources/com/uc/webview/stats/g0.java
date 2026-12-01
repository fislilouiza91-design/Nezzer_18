package com.uc.webview.stats;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g0 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str = (String) map.get("h");
        if (str == null) {
            str = "";
        }
        String str2 = (String) map.get("u");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get("r");
        return new f0(str, str2, str3 != null ? str3 : "");
    }
}
