package com.uc.webview.stats;

import com.taobao.tao.messagekit.core.Contants.Constant;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c2 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str = (String) map.get("purl");
        if (str == null) {
            str = "";
        }
        String str2 = (String) map.get("jurl");
        return new b2(str, str2 != null ? str2 : "", h2.a(map, "js", 0L), h2.a(map, "ctc", 0L), h2.a(map, "hmc", 0L), h2.a(map, "tcc", 0L), h2.a(map, "hcc", 0L), h2.a(map, "tuc", 0L), h2.a(map, "huc", 0L), h2.a(map, "ncc", 0L), h2.a(map, "hac", 0L), h2.a(map, "afl", 0L), h2.a(map, "ccs", 0L), h2.a(map, "ucs", 0L), h2.a(map, "pp", 0L), h2.a(map, "cc", 0L), h2.a(map, "ccc", 0L), h2.a(map, "ccu", 0L), h2.a(map, "ccp", 0L), h2.a(map, "ct", 0L), h2.a(map, Constant.Monitor.C_CONSUME_OTHERS, 0L), h2.a(map, "con", 0L), h2.a(map, "rs", 0L), h2.a(map, "rc", 0L), h2.a(map, "rc_o", 0L), h2.a(map, "mt", 0L), h2.a(map, "mt_o", 0L), h2.a(map, "mg", 0L), h2.a(map, "mgn", 0L), h2.a(map, "cwt", 0L), h2.a(map, "cin", 0L));
    }
}
