package zq1;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static b b;
    public Object a;

    public static synchronized b a() {
        try {
            if (b == null) {
                b bVar = new b();
                bVar.a = new ArrayList();
                b = bVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }
}
