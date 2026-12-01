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

    public ObservableTakeLastTimed$TakeLastTimedObserver(uu1.q<? super T> qVar, long j12, long j13, TimeUnit timeUnit, uu1.r rVar, int i12, boolean z12) {
        this.downstream = qVar;
        this.count = j12;
        this.time = j13;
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
        if (compareAndSet(false, true)) {
            this.queue.clear();
        }
    }

    public void drain() {
        Throwable th2;
        if (compareAndSet(false, true)) {
            uu1.q<? super T> qVar = this.downstream;
            io.reactivex.internal.queue.a<Object> aVar = this.queue;
            boolean z12 = this.delayError;
            while (!this.cancelled) {
                if (!z12 && (th2 = this.error) != null) {
                    aVar.clear();
                    qVar.onError(th2);
                    return;
                }
                Object objPoll = aVar.poll();
                if (objPoll == null) {
                    Throwable th3 = this.error;
                    if (th3 != null) {
                        qVar.onError(th3);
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
    public void onError(Throwable th2) {
        this.error = th2;
        drain();
    }

    @Override // uu1.q
    public void onNext(T t7) {
        long j12;
        long j13;
        io.reactivex.internal.queue.a<Object> aVar = this.queue;
        long jB = this.scheduler.b(this.unit);
        long j14 = this.time;
        long j15 = this.count;
        boolean z12 = j15 == Long.MAX_VALUE;
        aVar.a(Long.valueOf(jB), t7);
        while (!aVar.isEmpty()) {
            if (((Long) aVar.peek()).longValue() > jB - j14) {
                if (z12) {
                    return;
                }
                AtomicLong atomicLong = aVar.f56351h;
                long j16 = atomicLong.get();
                while (true) {
                    j12 = aVar.f56344a.get();
                    j13 = atomicLong.get();
                    if (j16 == j13) {
                        break;
                    } else {
                        j16 = j13;
                    }
                }
                if ((((int) (j12 - j13)) >> 1) <= j15) {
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
