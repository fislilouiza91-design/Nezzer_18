package com.uc.webview.internal.stats;

import com.taobao.ju.track.param.BaseParamBuilder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f49853b = new HashMap();

    public p(String str, Map map) {
        this.f49852a = str;
        for (Map.Entry entry : map.entrySet()) {
            String strConcat = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            HashMap map2 = this.f49853b;
            if (!strConcat.startsWith(BaseParamBuilder.DIVIDER)) {
                strConcat = BaseParamBuilder.DIVIDER.concat(strConcat);
            }
            map2.put(strConcat, str2);
        }
    }
}
