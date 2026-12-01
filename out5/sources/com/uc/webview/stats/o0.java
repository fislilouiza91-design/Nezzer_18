package com.uc.webview.stats;

import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.tao.messagekit.core.Contants.Constant;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o0 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str = (String) map.get("ver");
        if (str == null) {
            str = "";
        }
        String str2 = (String) map.get("sv");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get(ANetBridge.KEY_URL);
        return new n0(str, str2, str3 != null ? str3 : "", h2.a(map, "jl", 0L), h2.a(map, "js", 0L), h2.a(map, "ja", 0L), h2.a(map, "al", 0L), h2.a(map, "bs", 0L), h2.a(map, "dd", 0L), h2.a(map, "id", 0L), h2.a(map, "fd", 0L), h2.a(map, "ff", 0L), h2.a(map, "t2", 0L), h2.a(map, "fr", 0L), h2.a(map, "ex", 0L), h2.a(map, Constant.Monitor.C_ACCS_CNT, 0L), h2.a(map, "rr", 0L));
    }
}
