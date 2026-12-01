package uh;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public vh.c f16529a;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f16530a;

        public a(@Nullable Runnable runnable) {
            this.f16530a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            try {
                this.f16530a.run();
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
        this.f16529a.a(new a(runnable));
    }

    public final void b(int i10, Runnable runnable) {
        this.f16529a.b(i10, new a(runnable));
    }
}
