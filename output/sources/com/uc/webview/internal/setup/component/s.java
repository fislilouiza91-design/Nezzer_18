package com.uc.webview.internal.setup.component;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s extends t {
    public s(ArrayList arrayList, HashMap map, boolean z12, int i12) {
        StringBuilder sb2 = new StringBuilder("PkgNames: ");
        sb2.append(k2.a(arrayList));
        sb2.append(", settings: ");
        StringBuilder sb3 = new StringBuilder();
        if (map.isEmpty()) {
            sb3.append("null");
        } else {
            sb3.append("{");
            for (Object obj : map.keySet()) {
                sb3.append("" + obj);
                sb3.append(": ");
                sb3.append(map.get(obj));
                sb3.append(AVFSCacheConstants.COMMA_SEP);
            }
            if (sb3.length() > 2) {
                sb3.setLength(sb3.length() - 2);
            }
            sb3.append("}");
        }
        sb2.append(sb3.toString());
        super(sb2.toString(), Integer.toString(z12 ? 1 : 0));
        this.f49630a[1] = Long.toString(i12);
        this.f49630a[2] = Long.toString(k.f49544a < 0 ? 1L : 0L);
        this.f49630a[4] = Long.toString(1L);
    }
}
