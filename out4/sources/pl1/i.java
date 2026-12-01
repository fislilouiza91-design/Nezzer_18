package pl1;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {
    public static final i d = new i();
    public volatile a a;
    public volatile ThreadPoolExecutor b;
    public final Object c = new Object();

    public static class a implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public static Executor a() {
        i iVar = d;
        if (iVar.a == null) {
            synchronized (iVar.c) {
                try {
                    if (iVar.a == null) {
                        iVar.a = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return iVar.a;
    }

    public static void b(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            ((a) a()).execute(runnable);
        }
    }
}
