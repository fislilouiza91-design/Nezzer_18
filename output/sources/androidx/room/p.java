package androidx.room;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f3882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<Runnable> f3883b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f3884c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f3885a;

        public a(Runnable runnable) {
            this.f3885a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            p pVar = p.this;
            try {
                this.f3885a.run();
            } finally {
                pVar.a();
            }
        }
    }

    public p(@NonNull Executor executor) {
        this.f3882a = executor;
    }

    public final synchronized void a() {
        Runnable runnablePoll = this.f3883b.poll();
        this.f3884c = runnablePoll;
        if (runnablePoll != null) {
            this.f3882a.execute(runnablePoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        this.f3883b.offer(new a(runnable));
        if (this.f3884c == null) {
            a();
        }
    }
}
