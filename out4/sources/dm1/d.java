package dm1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    public static SharedPreferences a;

    public static synchronized SharedPreferences a(Context context) {
        try {
            if (a == null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    a = androidx.profileinstaller.a.a(context).getSharedPreferences("aegis", 0);
                } else {
                    a = context.getApplicationContext().getSharedPreferences("aegis", 0);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
