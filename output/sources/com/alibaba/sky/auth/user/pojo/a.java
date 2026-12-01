package com.alibaba.sky.auth.user.pojo;

import aj1.j;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import java.util.Map;
import ys0.b;
import zg0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements c {
    public static String a(Throwable th2, StringBuilder sb2, StringBuilder sb3) {
        sb2.append(th2.getMessage());
        sb3.append(sb2.toString());
        return sb3.toString();
    }

    public static StringBuilder b(String str, String str2, String str3, Object[] objArr) {
        l.e(str, str2, objArr);
        return new StringBuilder(str3);
    }

    public static HashMap c(String str, String str2, Object[] objArr) {
        l.c(str, str2, objArr);
        return new HashMap();
    }

    public static void d(Throwable th2, HashMap map, String str, String str2, HashMap map2) {
        map.put(str, th2.getMessage());
        j.g(str2, map2);
    }

    @Override // zg0.c
    public void onConfigUpdate(String str, Map map) {
        b.a(str, map);
    }
}
