package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableCombineLatest$CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R> {
    private static final long serialVersionUID = -5082275438355852221L;
    volatile boolean cancelled;
    final yu1.h<? super Object[], ? extends R> combiner;
    int completedSources;
    final boolean delayErrors;
    volatile boolean done;
    final oz1.c<? super R> downstream;
    final AtomicReference<Throwable> error;
    final Object[] latest;
    int nonEmptySources;
    boolean outputFused;
    final io.reactivex.internal.queue.a<Object> queue;
    final AtomicLong requested;
    final FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] subscribers;

    public FlowableCombineLatest$CombineLatestCoordinator(oz1.c<? super R> cVar, yu1.h<? super Object[], ? extends R> hVar, int i12, int i13, boolean z12) {
        this.downstream = cVar;
        this.combiner = hVar;
        FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] flowableCombineLatest$CombineLatestInnerSubscriberArr = new FlowableCombineLatest$CombineLatestInnerSubscriber[i12];
        for (int i14 = 0; i14 < i12; i14++) {
            flowableCombineLatest$CombineLatestInnerSubscriberArr[i14] = new FlowableCombineLatest$CombineLatestInnerSubscriber<>(this, i14, i13);
        }
        this.subscribers = flowableCombineLatest$CombineLatestInnerSubscriberArr;
        this.latest = new Object[i12];
        this.queue = new io.reactivex.internal.queue.a<>(i13);
        this.requested = new AtomicLong();
        this.error = new AtomicReference<>();
        this.delayErrors = z12;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, oz1.d
    public void cancel() {
        this.cancelled = true;
        cancelAll();
    }

    public void cancelAll() {
        for (FlowableCombineLatest$CombineLatestInnerSubscriber<T> flowableCombineLatest$CombineLatestInnerSubscriber : this.subscribers) {
            flowableCombineLatest$CombineLatestInnerSubscriber.cancel();
        }
    }

    public boolean checkTerminated(boolean z12, boolean z13, oz1.c<?> cVar, io.reactivex.internal.queue.a<?> aVar) {
        if (this.cancelled) {
            cancelAll();
            aVar.clear();
            return true;
        }
        if (!z12) {
            return false;
        }
        if (this.delayErrors) {
            if (!z13) {
                return false;
            }
            cancelAll();
            Throwable thB = ExceptionHelper.b(this.error);
            if (thB == null || thB == ExceptionHelper.f56431a) {
                cVar.onComplete();
            } else {
                cVar.onError(thB);
            }
            return true;
        }
        Throwable thB2 = ExceptionHelper.b(this.error);
        if (thB2 != null && thB2 != ExceptionHelper.f56431a) {
            cancelAll();
            aVar.clear();
            cVar.onError(thB2);
            return true;
        }
        if (!z13) {
            return false;
        }
        cancelAll();
        cVar.onComplete();
        return true;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.g
    public void clear() {
        this.queue.clear();
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        if (this.outputFused) {
            drainOutput();
        } else {
            drainAsync();
        }
    }

    public void drainAsync() {
        oz1.c<? super R> cVar = this.downstream;
        io.reactivex.internal.queue.a<?> aVar = this.queue;
        int iAddAndGet = 1;
        do {
            long j12 = this.requested.get();
            long j13 = 0;
            while (j13 != j12) {
                boolean z12 = this.done;
                Object objPoll = aVar.poll();
                boolean z13 = objPoll == null;
                if (checkTerminated(z12, z13, cVar, aVar)) {
                    return;
                }
                if (z13) {
                    break;
                }
                try {
                    R rApply = this.combiner.apply((Object[]) aVar.poll());
                    io.reactivex.internal.functions.a.b(rApply, "The combiner returned a null value");
                    cVar.onNext(rApply);
                    ((FlowableCombineLatest$CombineLatestInnerSubscriber) objPoll).requestOne();
                    j13++;
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.a(th2);
                    cancelAll();
                    ExceptionHelper.a(this.error, th2);
                    cVar.onError(ExceptionHelper.b(this.error));
                    return;
                }
            }
            if (j13 == j12 && checkTerminated(this.done, aVar.isEmpty(), cVar, aVar)) {
                return;
            }
            if (j13 != 0 && j12 != Long.MAX_VALUE) {
                this.requested.addAndGet(-j13);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public void drainOutput() {
        oz1.c<? super R> cVar = this.downstream;
        io.reactivex.internal.queue.a<Object> aVar = this.queue;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            Throwable th2 = this.error.get();
            if (th2 != null) {
                aVar.clear();
                cVar.onError(th2);
                return;
            }
            boolean z12 = this.done;
            boolean zIsEmpty = aVar.isEmpty();
            if (!zIsEmpty) {
                cVar.onNext(null);
            }
            if (z12 && zIsEmpty) {
                cVar.onComplete();
                return;
            } else {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        aVar.clear();
    }

    public void innerComplete(int i12) {
        int i13;
        synchronized (this) {
            try {
                Object[] objArr = this.latest;
                if (objArr[i12] != null && (i13 = this.completedSources + 1) != objArr.length) {
                    this.completedSources = i13;
                } else {
                    this.done = true;
                    drain();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void innerError(int i12, Throwable th2) {
        if (!ExceptionHelper.a(this.error, th2)) {
            bv1.a.b(th2);
        } else {
            if (this.delayErrors) {
                innerComplete(i12);
                return;
            }
            cancelAll();
            this.done = true;
            drain();
        }
    }

    public void innerValue(int i12, T t7) {
        boolean z12;
        synchronized (this) {
            try {
                Object[] objArr = this.latest;
                int i13 = this.nonEmptySources;
                if (objArr[i12] == null) {
                    i13++;
                    this.nonEmptySources = i13;
                }
                objArr[i12] = t7;
                if (objArr.length == i13) {
                    this.queue.a(this.subscribers[i12], objArr.clone());
                    z12 = false;
                } else {
                    z12 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z12) {
            this.subscribers[i12].requestOne();
        } else {
            drain();
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.g
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.g
    @Nullable
    public R poll() throws Exception {
        Object objPoll = this.queue.poll();
        if (objPoll == null) {
            return null;
        }
        R rApply = this.combiner.apply((Object[]) this.queue.poll());
        io.reactivex.internal.functions.a.b(rApply, "The combiner returned a null value");
        ((FlowableCombineLatest$CombineLatestInnerSubscriber) objPoll).requestOne();
        return rApply;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, oz1.d
    public void request(long j12) {
        if (SubscriptionHelper.validate(j12)) {
            io.reactivex.internal.util.b.a(this.requested, j12);
            drain();
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.c
    public int requestFusion(int i12) {
        if ((i12 & 4) != 0) {
            return 0;
        }
        int i13 = i12 & 2;
        this.outputFused = i13 != 0;
        return i13;
    }

    public void subscribe(oz1.b<? extends T>[] bVarArr, int i12) {
        FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] flowableCombineLatest$CombineLatestInnerSubscriberArr = this.subscribers;
        for (int i13 = 0; i13 < i12 && !this.done && !this.cancelled; i13++) {
            bVarArr[i13].subscribe(flowableCombineLatest$CombineLatestInnerSubscriberArr[i13]);
        }
    }
}
