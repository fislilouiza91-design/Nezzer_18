package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public final boolean a;
    public final ExecutorService b;

    @VisibleForTesting
    public final HashMap c;
    public final ReferenceQueue<n<?>> d;
    public Engine e;
    public volatile boolean f;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0016a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        public class RunnableC0017a implements Runnable {
            public final /* synthetic */ Runnable a;

            public RunnableC0017a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Process.setThreadPriority(10);
                this.a.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new RunnableC0017a(runnable), "glide-active-resources");
        }
    }

    @VisibleForTesting
    public static final class b extends WeakReference<n<?>> {
        public final ef1.c a;
        public final boolean b;

        @Nullable
        public s<?> c;

        public b(@NonNull ef1.c cVar, @NonNull n<?> nVar, @NonNull ReferenceQueue<? super n<?>> referenceQueue, boolean z) {
            s<?> sVar;
            super(nVar, referenceQueue);
            uf1.l.c(cVar, "Argument must not be null");
            this.a = cVar;
            if (nVar.a && z) {
                sVar = nVar.c;
                uf1.l.c(sVar, "Argument must not be null");
            } else {
                sVar = null;
            }
            this.c = sVar;
            this.b = nVar.a;
        }
    }

    public a(boolean z) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC0016a());
        this.c = new HashMap();
        this.d = new ReferenceQueue<>();
        this.a = z;
        this.b = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.execute(new com.bumptech.glide.load.engine.b(this));
    }

    public final synchronized void a(ef1.c cVar, n<?> nVar) {
        b bVar = (b) this.c.put(cVar, new b(cVar, nVar, this.d, this.a));
        if (bVar != null) {
            bVar.c = null;
            bVar.clear();
        }
    }

    public final void b(@NonNull b bVar) {
        s<?> sVar;
        synchronized (this) {
            this.c.remove(bVar.a);
            if (bVar.b && (sVar = bVar.c) != null) {
                this.e.onResourceReleased(bVar.a, new n<>(sVar, true, false, bVar.a, this.e));
            }
        }
    }
}
