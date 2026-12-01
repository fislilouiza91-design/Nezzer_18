package nh1;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f63048a;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f63049a;

        public a(Runnable runnable) {
            this.f63049a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f63049a.run();
            } catch (Exception unused) {
                qh1.a.b("Executor");
            }
        }
    }

    public q(ExecutorService executorService) {
        this.f63048a = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f63048a.execute(new a(runnable));
    }
}
