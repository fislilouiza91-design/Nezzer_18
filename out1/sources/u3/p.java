package u3;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile SharedPreferences f16382a;

    public static SharedPreferences a(Context context) {
        if (f16382a == null) {
            synchronized (p.class) {
                try {
                    if (f16382a == null) {
                        f16382a = context.getSharedPreferences("networksdk_core", 0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f16382a;
    }
}
