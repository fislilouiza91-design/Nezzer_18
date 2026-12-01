package wg1;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class d implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (dh1.a.b(e.class)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = e.f72065b;
            if (atomicBoolean.get()) {
                return;
            }
            atomicBoolean.set(true);
            e.f72064a.b();
        } catch (Throwable th2) {
            dh1.a.a(e.class, th2);
        }
    }
}
