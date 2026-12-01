package ir1;

import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements a {
    public static final HashMap b = new HashMap();
    public static final int c = 6;
    public String a;

    public static a d(Class cls) {
        a aVar;
        String simpleName = cls.getSimpleName();
        synchronized (b.class) {
            try {
                HashMap map = b;
                a aVar2 = (a) map.get(simpleName);
                aVar = aVar2;
                if (aVar2 == null) {
                    b bVar = new b();
                    bVar.a = simpleName;
                    map.put(simpleName, bVar);
                    aVar = bVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    @Override // ir1.a
    public final int a(String str) {
        if (c >= 5) {
            return Log.i("update_".concat(this.a), str);
        }
        return 0;
    }

    @Override // ir1.a
    public final int b(String str) {
        if (c >= 6) {
            return Log.e("update_".concat(this.a), str);
        }
        return 0;
    }

    @Override // ir1.a
    public final int c(String str) {
        if (c >= 3) {
            return Log.d("update_".concat(this.a), str);
        }
        return 0;
    }
}
