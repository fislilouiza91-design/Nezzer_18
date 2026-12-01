package com.uc.webview.internal.setup.component;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s extends t {
    public s(ArrayList arrayList, HashMap map, boolean z, int i) {
        StringBuilder sb = new StringBuilder("PkgNames: ");
        sb.append(k2.a(arrayList));
        sb.append(", settings: ");
        StringBuilder sb2 = new StringBuilder();
        if (map.isEmpty()) {
            sb2.append("null");
        } else {
            sb2.append("{");
            for (Object obj : map.keySet()) {
                sb2.append("" + obj);
                sb2.append(": ");
                sb2.append(map.get(obj));
                sb2.append(", ");
            }
            if (sb2.length() > 2) {
                sb2.setLength(sb2.length() - 2);
            }
            sb2.append("}");
        }
        sb.append(sb2.toString());
        super(sb.toString(), Integer.toString(z ? 1 : 0));
        this.a[1] = Long.toString(i);
        this.a[2] = Long.toString(k.a < 0 ? 1L : 0L);
        this.a[4] = Long.toString(1L);
    }
}
