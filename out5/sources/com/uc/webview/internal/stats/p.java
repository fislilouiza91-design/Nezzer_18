package com.uc.webview.internal.stats;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p {
    public final String a;
    public final HashMap b = new HashMap();

    public p(String str, Map map) {
        this.a = str;
        for (Map.Entry entry : map.entrySet()) {
            String strConcat = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            HashMap map2 = this.b;
            if (!strConcat.startsWith("_")) {
                strConcat = "_".concat(strConcat);
            }
            map2.put(strConcat, str2);
        }
    }
}
