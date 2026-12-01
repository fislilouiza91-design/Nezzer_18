package bh1;

import android.app.ActivityManager;
import com.facebook.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (dh1.a.b(b.class)) {
            return;
        }
        try {
            Object systemService = p.a().getSystemService("activity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
            }
            b.a((ActivityManager) systemService);
        } catch (Exception unused) {
        } catch (Throwable th) {
            dh1.a.a(b.class, th);
        }
    }
}
