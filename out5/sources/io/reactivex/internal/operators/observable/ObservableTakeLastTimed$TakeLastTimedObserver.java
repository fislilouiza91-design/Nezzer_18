package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableTakeLastTimed$TakeLastTimedObserver<T> extends AtomicBoolean implements uu1.q<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final long count;
    final boolean delayError;
    final uu1.q<? super T> downstream;
    Throwable error;
    final io.reactivex.internal.queue.a<Object> queue;
    final uu1.r scheduler;
    final long time;
    final TimeUnit unit;
    io.reactivex.disposables.b upstream;

    public ObservableTakeLastTimed$TakeLastTimedObserver(uu1.q<? super T> qVar, long j, long j2, TimeUnit timeUnit, uu1.r rVar, int i, boolean z) {
        this.downstream = qVar;
        this.count = j;
        this.time = j2;
        this.unit = timeUnit;
        this.scheduler = rVar;
        this.queue = new io.reactivex.internal.queue.a<>(i);
        this.delayError = z;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.dispose();
        if (compareAndSet(false, true)) {
            this.queue.clear();
        }
    }

    public void drain() {
        Throwable th;
        if (compareAndSet(false, true)) {
            uu1.q<? super T> qVar = this.downstream;
            io.reactivex.internal.queue.a<Object> aVar = this.queue;
            boolean z = this.delayError;
            while (!this.cancelled) {
                if (!z && (th = this.error) != null) {
                    aVar.clear();
                    qVar.onError(th);
                    return;
                }
                Object objPoll = aVar.poll();
                if (objPoll == null) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        qVar.onError(th2);
                        return;
                    } else {
                        qVar.onComplete();
                        return;
                    }
                }
                Object objPoll2 = aVar.poll();
                if (((Long) objPoll).longValue() >= this.scheduler.b(this.unit) - this.time) {
                    qVar.onNext(objPoll2);
                }
            }
            aVar.clear();
        }
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // uu1.q
    public void onComplete() {
        drain();
    }

    @Override // uu1.q
    public void onError(Throwable th) {
        this.error = th;
        drain();
    }

    @Override // uu1.q
    public void onNext(T t) {
        long j;
        long j2;
        io.reactivex.internal.queue.a<Object> aVar = this.queue;
        long jB = this.scheduler.b(this.unit);
        long j3 = this.time;
        long j4 = this.count;
        boolean z = j4 == Long.MAX_VALUE;
        aVar.a(Long.valueOf(jB), t);
        while (!aVar.isEmpty()) {
            if (((Long) aVar.peek()).longValue() > jB - j3) {
                if (z) {
                    return;
                }
                AtomicLong atomicLong = aVar.h;
                long j5 = atomicLong.get();
                while (true) {
                    j = aVar.a.get();
                    j2 = atomicLong.get();
                    if (j5 == j2) {
                        break;
                    } else {
                        j5 = j2;
                    }
                }
                if ((((int) (j - j2)) >> 1) <= j4) {
                    return;
                }
            }
            aVar.poll();
            aVar.poll();
        }
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
