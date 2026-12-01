package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableSkipLastTimed$SkipLastTimedObserver<T> extends AtomicInteger implements uu1.q<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    final uu1.q<? super T> downstream;
    Throwable error;
    final io.reactivex.internal.queue.a<Object> queue;
    final uu1.r scheduler;
    final long time;
    final TimeUnit unit;
    io.reactivex.disposables.b upstream;

    public ObservableSkipLastTimed$SkipLastTimedObserver(uu1.q<? super T> qVar, long j12, TimeUnit timeUnit, uu1.r rVar, int i12, boolean z12) {
        this.downstream = qVar;
        this.time = j12;
        this.unit = timeUnit;
        this.scheduler = rVar;
        this.queue = new io.reactivex.internal.queue.a<>(i12);
        this.delayError = z12;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.dispose();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        uu1.q<? super T> qVar = this.downstream;
        io.reactivex.internal.queue.a<Object> aVar = this.queue;
        boolean z12 = this.delayError;
        TimeUnit timeUnit = this.unit;
        uu1.r rVar = this.scheduler;
        long j12 = this.time;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            boolean z13 = this.done;
            Long l12 = (Long) aVar.peek();
            boolean z14 = l12 == null;
            long jB = rVar.b(timeUnit);
            if (!z14 && l12.longValue() > jB - j12) {
                z14 = true;
            }
            if (z13) {
                if (!z12) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.queue.clear();
                        qVar.onError(th2);
                        return;
                    } else if (z14) {
                        qVar.onComplete();
                        return;
                    }
                } else if (z14) {
                    Throwable th3 = this.error;
                    if (th3 != null) {
                        qVar.onError(th3);
                        return;
                    } else {
                        qVar.onComplete();
                        return;
                    }
                }
            }
            if (z14) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                aVar.poll();
                qVar.onNext(aVar.poll());
            }
        }
        this.queue.clear();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // uu1.q
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        this.error = th2;
        this.done = true;
        drain();
    }

    @Override // uu1.q
    public void onNext(T t7) {
        this.queue.a(Long.valueOf(this.scheduler.b(this.unit)), t7);
        drain();
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
