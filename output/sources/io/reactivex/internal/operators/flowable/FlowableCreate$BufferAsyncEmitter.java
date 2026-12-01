package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableCreate$BufferAsyncEmitter<T> extends FlowableCreate$BaseEmitter<T> {
    private static final long serialVersionUID = 2427151001689639875L;
    volatile boolean done;
    Throwable error;
    final io.reactivex.internal.queue.a<T> queue;
    final AtomicInteger wip;

    public FlowableCreate$BufferAsyncEmitter(oz1.c<? super T> cVar, int i12) {
        super(cVar);
        this.queue = new io.reactivex.internal.queue.a<>(i12);
        this.wip = new AtomicInteger();
    }

    public void drain() {
        if (this.wip.getAndIncrement() != 0) {
            return;
        }
        oz1.c<? super T> cVar = this.downstream;
        io.reactivex.internal.queue.a<T> aVar = this.queue;
        int iAddAndGet = 1;
        do {
            long j12 = get();
            long j13 = 0;
            while (j13 != j12) {
                if (isCancelled()) {
                    aVar.clear();
                    return;
                }
                boolean z12 = this.done;
                T tPoll = aVar.poll();
                boolean z13 = tPoll == null;
                if (z12 && z13) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        error(th2);
                        return;
                    } else {
                        complete();
                        return;
                    }
                }
                if (z13) {
                    break;
                }
                cVar.onNext(tPoll);
                j13++;
            }
            if (j13 == j12) {
                if (isCancelled()) {
                    aVar.clear();
                    return;
                }
                boolean z14 = this.done;
                boolean zIsEmpty = aVar.isEmpty();
                if (z14 && zIsEmpty) {
                    Throwable th3 = this.error;
                    if (th3 != null) {
                        error(th3);
                        return;
                    } else {
                        complete();
                        return;
                    }
                }
            }
            if (j13 != 0) {
                io.reactivex.internal.util.b.g(this, j13);
            }
            iAddAndGet = this.wip.addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter, uu1.d
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter, uu1.d
    public void onNext(T t7) {
        if (this.done || isCancelled()) {
            return;
        }
        if (t7 == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        } else {
            this.queue.offer(t7);
            drain();
        }
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
    public void onRequested() {
        drain();
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
    public void onUnsubscribed() {
        if (this.wip.getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    @Override // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
    public boolean tryOnError(Throwable th2) {
        if (this.done || isCancelled()) {
            return false;
        }
        if (th2 == null) {
            th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        this.error = th2;
        this.done = true;
        drain();
        return true;
    }
}
