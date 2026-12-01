package com.uc.webview.stats;

import com.taobao.mtop.wvplugin.ANetBridge;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k0 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str = (String) map.get(ANetBridge.KEY_URL);
        if (str == null) {
            str = "";
        }
        String str2 = (String) map.get("txt");
        return new j0(str, str2 != null ? str2 : "");
    }
}
