package com.alibaba.android.umbrella.link;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.android.umbrella.link.export.UMTagKey;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile h f9275a;

    public static void a(@NonNull HashMap map, @Nullable Map map2) {
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            map.put(((UMTagKey) entry.getKey()).getDimKey(), entry.getValue());
        }
    }

    public static h b() {
        if (f9275a == null) {
            synchronized (k.class) {
                try {
                    if (f9275a == null) {
                        f9275a = new h();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f9275a;
    }

    public static void c(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable l lVar, @NonNull String str4, @NonNull String str5, @Nullable Map map, @Nullable bi.a aVar) {
        if (b().f9270a.c(str, str3)) {
            return;
        }
        b().b(str, str2, str3, lVar, 0, str4, str5, map, d.a(aVar));
    }

    public static void d(@NonNull String str, @NonNull String str2, @Nullable l lVar, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6, @Nullable Map map, @Nullable bi.a aVar) {
        if (b().f9270a.c(str, "Page")) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put(UMDimKey.DIM_1, str3);
        map2.put(UMDimKey.DIM_2, str4);
        a(map2, map);
        b().b(str, str2, "Page", lVar, 0, str5, str6, map2, d.a(aVar));
    }

    public static void e(@NonNull String str, @NonNull String str2, @Nullable l lVar, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6, @Nullable String str7, @Nullable Map map, @Nullable bi.a aVar) {
        if (b().f9270a.c(str, "UIEvent")) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put(UMDimKey.DIM_1, str3);
        map2.put(UMDimKey.DIM_2, str4);
        map2.put(UMDimKey.DIM_3, str5);
        map2.put(UMDimKey.DIM_4, str6);
        a(map2, map);
        h hVarB = b();
        d dVarA = d.a(aVar);
        dVarA.b(str7, "args");
        hVarB.b(str, str2, "UIEvent", lVar, 0, null, null, map2, dVarA);
    }
}
