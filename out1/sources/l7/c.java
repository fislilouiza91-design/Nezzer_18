package l7;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SharedPreferences f14583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static SharedPreferences.Editor f14584b;

    public static SharedPreferences.Editor a() {
        if (f14584b == null) {
            b();
            f14584b = f14583a.edit();
        }
        return f14584b;
    }

    public static void b() {
        if (f14583a == null) {
            f14583a = b.f14581a.getSharedPreferences("deviceevaluator", 0);
        }
    }
}
