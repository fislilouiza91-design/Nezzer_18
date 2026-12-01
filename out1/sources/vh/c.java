package vh;

import com.taobao.android.task.Coordinator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f16683a;

    public static class a extends Coordinator.TaggedRunnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f16684a;

        public a(Runnable runnable) {
            super("PrefetchXTask");
            this.f16684a = runnable;
        }
    }

    static {
        try {
            Class.forName("com.taobao.android.task.Coordinator");
        } catch (ClassNotFoundException unused) {
            f16683a = false;
            uh.d.b();
        }
    }

    public final void a(Runnable runnable) {
        if (f16683a) {
            Coordinator.execute(new a(runnable), 20);
        } else if (uh.d.b()) {
            throw new RuntimeException("ski sdk not found!");
        }
    }

    public final void b(int i10, Runnable runnable) {
        if (f16683a) {
            Coordinator.execute(new a(runnable), 35, i10);
        } else if (uh.d.b()) {
            throw new RuntimeException("ski sdk not found");
        }
    }
}
