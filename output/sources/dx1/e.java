package dx1;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class e implements Runnable {
    public final void a() {
        f fVar;
        synchronized (f.f51788b) {
            try {
                if (f.f51789c == null) {
                    f fVar2 = new f();
                    try {
                        fVar2.f51790a = new ThreadPoolExecutor(10, 10, 60000L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(256), new ThreadPoolExecutor.DiscardPolicy());
                    } catch (Exception unused) {
                    }
                    f.f51789c = fVar2;
                }
                fVar = f.f51789c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        fVar.f51790a.execute(this);
    }
}
