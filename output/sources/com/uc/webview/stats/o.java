package com.uc.webview.stats;

import com.taobao.tao.messagekit.core.Contants.Constant;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        long jA = h2.a(map, Constant.Monitor.C_ACCS_CNT, 0L);
        String str = (String) map.get("ph");
        if (str == null) {
            str = "";
        }
        return new n(jA, str, h2.a(map, "sm", 0L), h2.a(map, "pc", 0L));
    }
}
