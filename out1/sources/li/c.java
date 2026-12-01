package li;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, String> f14613a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList<com.alibaba.droid.ripper.a> f14614b = new ArrayList<>();

    public static void a(Context context) {
        if (context != null) {
            if (b.f14612a == null) {
                synchronized (b.class) {
                    try {
                        if (b.f14612a == null) {
                            b.f14612a = new b(context);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            b.f14612a.getClass();
        }
    }
}
