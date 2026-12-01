package com.alibaba.android.umbrella.link;

import androidx.annotation.Nullable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f11358a = new HashMap();

    public static d a(@Nullable bi.a aVar) {
        d dVar = new d();
        if (aVar == null) {
            dVar.b("", "userData");
            return dVar;
        }
        boolean zA = m.a("");
        HashMap map = aVar.f5945a;
        if (!zA) {
            map.put("msg", "");
        }
        dVar.b(map, "userData");
        return dVar;
    }

    public final void b(@Nullable Object obj, @Nullable String str) {
        if (m.a(str) || obj == null) {
            return;
        }
        this.f11358a.put(str, obj);
    }
}
