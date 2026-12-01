package pl1;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f65814d = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile a f65815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile ThreadPoolExecutor f65816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f65817c = new Object();

    public static class a implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public static Executor a() {
        i iVar = f65814d;
        if (iVar.f65815a == null) {
            synchronized (iVar.f65817c) {
                try {
                    if (iVar.f65815a == null) {
                        iVar.f65815a = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return iVar.f65815a;
    }

    public static void b(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            ((a) a()).execute(runnable);
        }
    }
}
