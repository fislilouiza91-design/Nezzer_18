package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SchedulerWhen extends r implements io.reactivex.disposables.b {
    public static final b b = new b();
    public static final EmptyDisposable c = EmptyDisposable.INSTANCE;

    public static class DelayedAction extends ScheduledAction {
        private final Runnable action;
        private final long delayTime;
        private final TimeUnit unit;

        public DelayedAction(Runnable runnable, long j, TimeUnit timeUnit) {
            this.action = runnable;
            this.delayTime = j;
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
            super(SchedulerWhen.b);
        }

        public void call(r.c cVar, uu1.b bVar) {
            b bVar2;
            io.reactivex.disposables.b bVar3 = get();
            if (bVar3 != SchedulerWhen.c && bVar3 == (bVar2 = SchedulerWhen.b)) {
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
            EmptyDisposable emptyDisposable = SchedulerWhen.c;
            do {
                bVar = get();
                if (bVar == SchedulerWhen.c) {
                    return;
                }
            } while (!compareAndSet(bVar, emptyDisposable));
            if (bVar != SchedulerWhen.b) {
                bVar.dispose();
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get().isDisposed();
        }
    }

    public static class a implements Runnable {
        public final uu1.b a;
        public final Runnable b;

        public a(Runnable runnable, uu1.b bVar) {
            this.b = runnable;
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            uu1.b bVar = this.a;
            try {
                this.b.run();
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
