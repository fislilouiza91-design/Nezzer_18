package com.uc.webview.stats;

import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c0 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str = (String) map.get("h");
        if (str == null) {
            str = "";
        }
        String str2 = (String) map.get("t");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get(MtopJSBridge.MtopJSParam.V);
        return new b0(str, str2, str3 != null ? str3 : "", h2.a(map, "m", 0L), h2.a(map, "c", 0L), h2.a(map, "s", 0L), h2.a(map, "w", 0L), h2.a(map, "e", 0L));
    }
}
