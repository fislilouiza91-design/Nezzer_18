package uu1;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f71008a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    public static final class a implements io.reactivex.disposables.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Runnable f71009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final c f71010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public Thread f71011c;

        public a(@NonNull Runnable runnable, @NonNull c cVar) {
            this.f71009a = runnable;
            this.f71010b = cVar;
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            if (this.f71011c == Thread.currentThread()) {
                c cVar = this.f71010b;
                if (cVar instanceof io.reactivex.internal.schedulers.e) {
                    io.reactivex.internal.schedulers.e eVar = (io.reactivex.internal.schedulers.e) cVar;
                    if (eVar.f56396b) {
                        return;
                    }
                    eVar.f56396b = true;
                    eVar.f56395a.shutdown();
                    return;
                }
            }
            this.f71010b.dispose();
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return this.f71010b.isDisposed();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f71011c = Thread.currentThread();
            try {
                this.f71009a.run();
            } finally {
                dispose();
                this.f71011c = null;
            }
        }
    }

    public static final class b implements io.reactivex.disposables.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Runnable f71012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final c f71013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f71014c;

        public b(@NonNull Runnable runnable, @NonNull c cVar) {
            this.f71012a = runnable;
            this.f71013b = cVar;
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            this.f71014c = true;
            this.f71013b.dispose();
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return this.f71014c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f71014c) {
                return;
            }
            try {
                this.f71012a.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                this.f71013b.dispose();
                throw ExceptionHelper.d(th2);
            }
        }
    }

    public static abstract class c implements io.reactivex.disposables.b {

        public final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NonNull
            public final Object f71015a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NonNull
            public final SequentialDisposable f71016b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final long f71017c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f71018d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public long f71019e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public long f71020f;

            public a(@NonNull long j12, Runnable runnable, @NonNull long j13, SequentialDisposable sequentialDisposable, long j14) {
                this.f71015a = runnable;
                this.f71016b = sequentialDisposable;
                this.f71017c = j14;
                this.f71019e = j13;
                this.f71020f = j12;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.lang.Runnable] */
            @Override // java.lang.Runnable
            public final void run() {
                long j12;
                this.f71015a.run();
                SequentialDisposable sequentialDisposable = this.f71016b;
                if (sequentialDisposable.isDisposed()) {
                    return;
                }
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                c cVar = c.this;
                cVar.getClass();
                long jConvert = timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
                long j13 = r.f71008a;
                long j14 = jConvert + j13;
                long j15 = this.f71019e;
                long j16 = this.f71017c;
                if (j14 < j15 || jConvert >= j15 + j16 + j13) {
                    j12 = jConvert + j16;
                    long j17 = this.f71018d + 1;
                    this.f71018d = j17;
                    this.f71020f = j12 - (j16 * j17);
                } else {
                    long j18 = this.f71020f;
                    long j19 = this.f71018d + 1;
                    this.f71018d = j19;
                    j12 = (j19 * j16) + j18;
                }
                this.f71019e = jConvert;
                sequentialDisposable.replace(cVar.b(this, j12 - jConvert, timeUnit));
            }
        }

        @NonNull
        public io.reactivex.disposables.b a(@NonNull Runnable runnable) {
            return b(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        @NonNull
        public abstract io.reactivex.disposables.b b(@NonNull Runnable runnable, long j12, @NonNull TimeUnit timeUnit);

        @NonNull
        public final io.reactivex.disposables.b c(@NonNull Runnable runnable, long j12, long j13, @NonNull TimeUnit timeUnit) {
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            long nanos = timeUnit.toNanos(j13);
            long jConvert = TimeUnit.NANOSECONDS.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
            io.reactivex.disposables.b bVarB = b(new a(timeUnit.toNanos(j12) + jConvert, runnable, jConvert, sequentialDisposable2, nanos), j12, timeUnit);
            if (bVarB == EmptyDisposable.INSTANCE) {
                return bVarB;
            }
            sequentialDisposable.replace(bVarB);
            return sequentialDisposable2;
        }
    }

    @NonNull
    public abstract c a();

    public final long b(@NonNull TimeUnit timeUnit) {
        return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    @NonNull
    public io.reactivex.disposables.b c(@NonNull Runnable runnable) {
        return d(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    @NonNull
    public io.reactivex.disposables.b d(@NonNull Runnable runnable, long j12, @NonNull TimeUnit timeUnit) {
        c cVarA = a();
        a aVar = new a(runnable, cVarA);
        cVarA.b(aVar, j12, timeUnit);
        return aVar;
    }

    @NonNull
    public io.reactivex.disposables.b e(@NonNull Runnable runnable, long j12, long j13, @NonNull TimeUnit timeUnit) {
        c cVarA = a();
        b bVar = new b(runnable, cVarA);
        io.reactivex.disposables.b bVarC = cVarA.c(bVar, j12, j13, timeUnit);
        return bVarC == EmptyDisposable.INSTANCE ? bVarC : bVar;
    }
}
