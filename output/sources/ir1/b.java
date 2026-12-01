package ir1;

import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f56537b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f56538c = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f56539a;

    public static a d(Class cls) {
        a aVar;
        String simpleName = cls.getSimpleName();
        synchronized (b.class) {
            try {
                HashMap map = f56537b;
                a aVar2 = (a) map.get(simpleName);
                aVar = aVar2;
                if (aVar2 == null) {
                    b bVar = new b();
                    bVar.f56539a = simpleName;
                    map.put(simpleName, bVar);
                    aVar = bVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    @Override // ir1.a
    public final int a(String str) {
        if (f56538c >= 5) {
            return Log.i("update_".concat(this.f56539a), str);
        }
        return 0;
    }

    @Override // ir1.a
    public final int b(String str) {
        if (f56538c >= 6) {
            return Log.e("update_".concat(this.f56539a), str);
        }
        return 0;
    }

    @Override // ir1.a
    public final int c(String str) {
        if (f56538c >= 3) {
            return Log.d("update_".concat(this.f56539a), str);
        }
        return 0;
    }
}
