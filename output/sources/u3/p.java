package u3;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile SharedPreferences f70309a;

    public static SharedPreferences a(Context context) {
        if (f70309a == null) {
            synchronized (p.class) {
                try {
                    if (f70309a == null) {
                        f70309a = context.getSharedPreferences("networksdk_core", 0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f70309a;
    }
}
