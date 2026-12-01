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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f41520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f41521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    public final HashMap f41522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ReferenceQueue<n<?>> f41523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Engine f41524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f41525f;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0361a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        public class RunnableC0362a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Runnable f41526a;

            public RunnableC0362a(Runnable runnable) {
                this.f41526a = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Process.setThreadPriority(10);
                this.f41526a.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new RunnableC0362a(runnable), "glide-active-resources");
        }
    }

    @VisibleForTesting
    public static final class b extends WeakReference<n<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ef1.c f41527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f41528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public s<?> f41529c;

        public b(@NonNull ef1.c cVar, @NonNull n<?> nVar, @NonNull ReferenceQueue<? super n<?>> referenceQueue, boolean z12) {
            s<?> sVar;
            super(nVar, referenceQueue);
            uf1.l.c(cVar, "Argument must not be null");
            this.f41527a = cVar;
            if (nVar.f41648a && z12) {
                sVar = nVar.f41650c;
                uf1.l.c(sVar, "Argument must not be null");
            } else {
                sVar = null;
            }
            this.f41529c = sVar;
            this.f41528b = nVar.f41648a;
        }
    }

    public a(boolean z12) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC0361a());
        this.f41522c = new HashMap();
        this.f41523d = new ReferenceQueue<>();
        this.f41520a = z12;
        this.f41521b = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.execute(new com.bumptech.glide.load.engine.b(this));
    }

    public final synchronized void a(ef1.c cVar, n<?> nVar) {
        b bVar = (b) this.f41522c.put(cVar, new b(cVar, nVar, this.f41523d, this.f41520a));
        if (bVar != null) {
            bVar.f41529c = null;
            bVar.clear();
        }
    }

    public final void b(@NonNull b bVar) {
        s<?> sVar;
        synchronized (this) {
            this.f41522c.remove(bVar.f41527a);
            if (bVar.f41528b && (sVar = bVar.f41529c) != null) {
                this.f41524e.onResourceReleased(bVar.f41527a, new n<>(sVar, true, false, bVar.f41527a, this.f41524e));
            }
        }
    }
}
