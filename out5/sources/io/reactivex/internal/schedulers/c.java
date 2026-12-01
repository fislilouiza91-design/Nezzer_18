package io.reactivex.internal.schedulers;

import io.reactivex.annotations.NonNull;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends r {
    public static final RxThreadFactory c;
    public static final RxThreadFactory d;
    public static final C0080c g;
    public static final a h;
    public final AtomicReference<a> b;
    public static final TimeUnit f = TimeUnit.SECONDS;
    public static final long e = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    public static final class a implements Runnable {
        public final long a;
        public final ConcurrentLinkedQueue<C0080c> b;
        public final io.reactivex.disposables.a c;
        public final ScheduledExecutorService d;
        public final ScheduledFuture e;
        public final RxThreadFactory f;

        public a(long j, TimeUnit timeUnit, RxThreadFactory rxThreadFactory) {
            a aVar;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.a = nanos;
            this.b = new ConcurrentLinkedQueue<>();
            this.c = new io.reactivex.disposables.a();
            this.f = rxThreadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, c.d);
                aVar = this;
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(aVar, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                aVar = this;
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            aVar.d = scheduledExecutorServiceNewScheduledThreadPool;
            aVar.e = scheduledFutureScheduleWithFixedDelay;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ConcurrentLinkedQueue<C0080c> concurrentLinkedQueue = this.b;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            long jNanoTime = System.nanoTime();
            for (C0080c c0080c : concurrentLinkedQueue) {
                if (c0080c.c > jNanoTime) {
                    return;
                }
                if (concurrentLinkedQueue.remove(c0080c)) {
                    this.c.a(c0080c);
                }
            }
        }
    }

    public static final class b extends r.c {
        public final a b;
        public final C0080c c;
        public final AtomicBoolean d = new AtomicBoolean();
        public final io.reactivex.disposables.a a = new io.reactivex.disposables.a();

        public b(a aVar) {
            C0080c c0080c;
            C0080c c0080c2;
            this.b = aVar;
            if (aVar.c.b) {
                c0080c2 = c.g;
            } else {
                do {
                    if (aVar.b.isEmpty()) {
                        c0080c = new C0080c(aVar.f);
                        aVar.c.b(c0080c);
                        break;
                    }
                    c0080c = aVar.b.poll();
                } while (c0080c == null);
                c0080c2 = c0080c;
            }
            this.c = c0080c2;
        }

        @Override // uu1.r.c
        @NonNull
        public final io.reactivex.disposables.b b(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
            return this.a.b ? EmptyDisposable.INSTANCE : this.c.d(runnable, j, timeUnit, this.a);
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            if (this.d.compareAndSet(false, true)) {
                this.a.dispose();
                a aVar = this.b;
                aVar.getClass();
                long jNanoTime = System.nanoTime() + aVar.a;
                C0080c c0080c = this.c;
                c0080c.c = jNanoTime;
                aVar.b.offer(c0080c);
            }
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return this.d.get();
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.schedulers.c$c, reason: collision with other inner class name */
    public static final class C0080c extends e {
        public long c;

        public C0080c(RxThreadFactory rxThreadFactory) {
            super(rxThreadFactory);
            this.c = 0L;
        }
    }

    static {
        C0080c c0080c = new C0080c(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        g = c0080c;
        c0080c.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxCachedThreadScheduler", iMax);
        c = rxThreadFactory;
        d = new RxThreadFactory("RxCachedWorkerPoolEvictor", iMax);
        a aVar = new a(0L, null, rxThreadFactory);
        h = aVar;
        aVar.c.dispose();
        ScheduledFuture scheduledFuture = aVar.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar.d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public c() {
        AtomicReference<a> atomicReference;
        RxThreadFactory rxThreadFactory = c;
        a aVar = h;
        this.b = new AtomicReference<>(aVar);
        a aVar2 = new a(e, f, rxThreadFactory);
        do {
            atomicReference = this.b;
            if (atomicReference.compareAndSet(aVar, aVar2)) {
                return;
            }
        } while (atomicReference.get() == aVar);
        aVar2.c.dispose();
        ScheduledFuture scheduledFuture = aVar2.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar2.d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    @Override // uu1.r
    @NonNull
    public final r.c a() {
        return new b(this.b.get());
    }
}
