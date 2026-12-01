package d7;

import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f50956a = new d();

    public static void a() {
        f50956a.getClass();
    }

    public static void b(String str) {
        f50956a.getClass();
        HashSet hashSet = d.f50955a;
        if (hashSet.contains(str)) {
            return;
        }
        hashSet.add(str);
    }
}
