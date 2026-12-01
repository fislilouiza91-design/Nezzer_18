package xq1;

import com.aliexpress.app.AEApp;
import ir1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static AEApp a;
    public static final ir1.a b = b.d(a.class);

    public static synchronized void a(AEApp aEApp) {
        try {
            ir1.a aVar = b;
            aVar.c(">>>> getInstance");
            if (a == null) {
                aVar.c(">>>> new UpdateInitializer().initTaoUpdate()");
                a = aEApp;
            }
            new a();
        } catch (Throwable th) {
            throw th;
        }
    }
}
