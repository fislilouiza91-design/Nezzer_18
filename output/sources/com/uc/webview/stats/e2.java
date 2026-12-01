package com.uc.webview.stats;

import com.taobao.agoo.control.data.BaseDO;
import com.taobao.tao.messagekit.core.Contants.Constant;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e2 implements com.uc.webview.internal.stats.k {
    @Override // com.uc.webview.internal.stats.k
    public final com.uc.webview.internal.stats.l a(Map map) {
        String str = (String) map.get("ph");
        if (str == null) {
            str = "";
        }
        return new d2(str, h2.a(map, "cv", 0L), h2.a(map, "ca", 0L), h2.a(map, BaseDO.JSON_CMD, 0L), h2.a(map, "d1", 0L), h2.a(map, "d2", 0L), h2.a(map, "d3", 0L), h2.a(map, "d4", 0L), h2.a(map, "d5", 0L), h2.a(map, "cp", 0L), h2.a(map, Constant.Monitor.C_CONSUME_DUPLICATE, 0L));
    }
}
