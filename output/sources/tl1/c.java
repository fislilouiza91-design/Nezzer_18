package tl1;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends rl1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f69440a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f69441b = new Object();

    public static void a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            throw new IllegalArgumentException("packageName can not be empty");
        }
        synchronized (f69441b) {
            try {
                HashMap map = f69440a;
                if (((rl1.c) map.get(packageName)) == null) {
                    c cVar = new c();
                    sl1.a.c(context, packageName);
                    map.put(packageName, cVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
