package uh;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public vh.c f70690a;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f70691a;

        public a(@Nullable Runnable runnable) {
            this.f70691a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            try {
                this.f70691a.run();
            } catch (Throwable th2) {
                uh.a.c(th2);
                try {
                    c.a("-50099", "error in NOExceptionRunnable", th2.getMessage() + uh.a.b(th2));
                } catch (Throwable th3) {
                    uh.a.c(th3);
                    c.a("-50099", "error in NOExceptionRunnable_2", th2.getMessage());
                }
            }
        }
    }

    public final void a(Runnable runnable) {
        this.f70690a.a(new a(runnable));
    }

    public final void b(int i12, Runnable runnable) {
        this.f70690a.b(i12, new a(runnable));
    }
}
