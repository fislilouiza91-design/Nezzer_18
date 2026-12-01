package d7;

import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f12826a = new d();

    public static void a() {
        f12826a.getClass();
    }

    public static void b(String str) {
        f12826a.getClass();
        HashSet hashSet = d.f12825a;
        if (hashSet.contains(str)) {
            return;
        }
        hashSet.add(str);
    }
}
