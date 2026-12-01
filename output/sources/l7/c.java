package l7;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SharedPreferences f60596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static SharedPreferences.Editor f60597b;

    public static SharedPreferences.Editor a() {
        if (f60597b == null) {
            b();
            f60597b = f60596a.edit();
        }
        return f60597b;
    }

    public static void b() {
        if (f60596a == null) {
            f60596a = b.f60594a.getSharedPreferences("deviceevaluator", 0);
        }
    }
}
