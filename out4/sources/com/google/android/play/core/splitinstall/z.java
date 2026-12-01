package com.google.android.play.core.splitinstall;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z {
    public final HashMap a = new HashMap();

    public final void a(String str, String str2, String str3) {
        HashMap map = this.a;
        if (!map.containsKey(str2)) {
            map.put(str2, new HashMap());
        }
        ((Map) map.get(str2)).put(str, str3);
    }

    public final a0 b() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.a.entrySet()) {
            map.put((String) entry.getKey(), Collections.unmodifiableMap(new HashMap((Map) entry.getValue())));
        }
        return new a0(Collections.unmodifiableMap(map));
    }
}
