package com.uc.webview.stats;

import com.taobao.message.kit.monitor.utim.IMUTConstant;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y1 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        long jA = h2.a(map, "tal", 0L);
        long jA2 = h2.a(map, IMUTConstant.KEY_SYNC_PHASE_SUC, 0L);
        long jA3 = h2.a(map, "neww", 0L);
        long jA4 = h2.a(map, "otal", 0L);
        long jA5 = h2.a(map, "osuc", 0L);
        long jA6 = h2.a(map, "oupd", 0L);
        String str = (String) map.get("purl");
        if (str == null) {
            str = "";
        }
        return new x1(jA, jA2, jA3, jA4, jA5, jA6, str, h2.a(map, "js", 0L), h2.a(map, "ctc", 0L), h2.a(map, "hmc", 0L), h2.a(map, "tcc", 0L), h2.a(map, "hcc", 0L), h2.a(map, "tuc", 0L), h2.a(map, "huc", 0L), h2.a(map, "ncc", 0L), h2.a(map, "hac", 0L), h2.a(map, "afl", 0L));
    }
}
