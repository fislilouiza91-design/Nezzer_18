package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SchedulerWhen extends r implements io.reactivex.disposables.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f56352b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EmptyDisposable f56353c = EmptyDisposable.INSTANCE;

    public static class DelayedAction extends ScheduledAction {
        private final Runnable action;
        private final long delayTime;
        private final TimeUnit unit;

        public DelayedAction(Runnable runnable, long j12, TimeUnit timeUnit) {
            this.action = runnable;
            this.delayTime = j12;
            this.unit = timeUnit;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        public io.reactivex.disposables.b callActual(r.c cVar, uu1.b bVar) {
            return cVar.b(new a(this.action, bVar), this.delayTime, this.unit);
        }
    }

    public static class ImmediateAction extends ScheduledAction {
        private final Runnable action;

        public ImmediateAction(Runnable runnable) {
            this.action = runnable;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        public io.reactivex.disposables.b callActual(r.c cVar, uu1.b bVar) {
            return cVar.a(new a(this.action, bVar));
        }
    }

    public static abstract class ScheduledAction extends AtomicReference<io.reactivex.disposables.b> implements io.reactivex.disposables.b {
        public ScheduledAction() {
            super(SchedulerWhen.f56352b);
        }

        public void call(r.c cVar, uu1.b bVar) {
            b bVar2;
            io.reactivex.disposables.b bVar3 = get();
            if (bVar3 != SchedulerWhen.f56353c && bVar3 == (bVar2 = SchedulerWhen.f56352b)) {
                io.reactivex.disposables.b bVarCallActual = callActual(cVar, bVar);
                if (compareAndSet(bVar2, bVarCallActual)) {
                    return;
                }
                bVarCallActual.dispose();
            }
        }

        public abstract io.reactivex.disposables.b callActual(r.c cVar, uu1.b bVar);

        @Override // io.reactivex.disposables.b
        public void dispose() {
            io.reactivex.disposables.b bVar;
            EmptyDisposable emptyDisposable = SchedulerWhen.f56353c;
            do {
                bVar = get();
                if (bVar == SchedulerWhen.f56353c) {
                    return;
                }
            } while (!compareAndSet(bVar, emptyDisposable));
            if (bVar != SchedulerWhen.f56352b) {
                bVar.dispose();
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get().isDisposed();
        }
    }

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final uu1.b f56354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Runnable f56355b;

        public a(Runnable runnable, uu1.b bVar) {
            this.f56355b = runnable;
            this.f56354a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            uu1.b bVar = this.f56354a;
            try {
                this.f56355b.run();
            } finally {
                bVar.onComplete();
            }
        }
    }

    public static final class b implements io.reactivex.disposables.b {
        @Override // io.reactivex.disposables.b
        public final void dispose() {
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return false;
        }
    }
}
