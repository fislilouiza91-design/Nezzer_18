package dm1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SharedPreferences f51403a;

    public static synchronized SharedPreferences a(Context context) {
        try {
            if (f51403a == null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    f51403a = context.createDeviceProtectedStorageContext().getSharedPreferences("aegis", 0);
                } else {
                    f51403a = context.getApplicationContext().getSharedPreferences("aegis", 0);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f51403a;
    }
}
