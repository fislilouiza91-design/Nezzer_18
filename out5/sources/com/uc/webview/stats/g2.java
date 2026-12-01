package com.uc.webview.stats;

import com.taobao.mtop.wvplugin.ANetBridge;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g2 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str = (String) map.get(ANetBridge.KEY_URL);
        if (str == null) {
            str = "";
        }
        return new f2(str, h2.a(map, "src", 0L), h2.a(map, "pt", 0L), h2.a(map, "nt", 0L), h2.a(map, "t0", 0L), h2.a(map, "mct", 0L));
    }
}
