package com.google.android.play.core.appupdate;

import com.alibaba.fastjson.JSON;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements kl1.c {
    public static r a;

    public static HashMap b(String str) {
        Map map = (Map) JSON.parseObject(str, Map.class);
        HashMap map2 = new HashMap();
        for (String str2 : map.keySet()) {
            map2.put(str2, map.get(str2).toString());
        }
        return map2;
    }

    @Override // kl1.c
    public void a(kl1.d dVar) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (dVar.b()) {
            sb.append(dVar.a());
            int i = dVar.f + 1;
            dVar.f = i;
            if (fy1.a.g(dVar.a, i, 5) != 5) {
                dVar.g = 0;
                break;
            }
        }
        int length = sb.length() - 1;
        StringBuilder sb2 = dVar.e;
        int length2 = sb2.length() + length + 1;
        dVar.c(length2);
        boolean z = dVar.h.b - length2 > 0;
        if (dVar.b() || z) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
                }
                sb.setCharAt(0, (char) ((length / 250) + 249));
                sb.insert(1, (char) (length % 250));
            }
        }
        int length3 = sb.length();
        for (int i2 = 0; i2 < length3; i2++) {
            int length4 = (((sb2.length() + 1) * 149) % 255) + 1 + sb.charAt(i2);
            if (length4 > 255) {
                length4 -= 256;
            }
            dVar.d((char) length4);
        }
    }
}
