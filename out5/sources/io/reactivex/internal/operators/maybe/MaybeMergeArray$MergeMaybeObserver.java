package io.reactivex.internal.operators.maybe;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicLong;
import uu1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class MaybeMergeArray$MergeMaybeObserver<T> extends BasicIntQueueSubscription<T> implements i<T> {
    private static final long serialVersionUID = -660395290758764731L;
    volatile boolean cancelled;
    long consumed;
    final oz1.c<? super T> downstream;
    boolean outputFused;
    final c<Object> queue;
    final int sourceCount;
    final io.reactivex.disposables.a set = new io.reactivex.disposables.a();
    final AtomicLong requested = new AtomicLong();
    final AtomicThrowable error = new AtomicThrowable();

    public MaybeMergeArray$MergeMaybeObserver(oz1.c<? super T> cVar, int i, c<Object> cVar2) {
        this.downstream = cVar;
        this.sourceCount = i;
        this.queue = cVar2;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, oz1.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.set.dispose();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.g
    public void clear() {
        this.queue.clear();
    }

    public void drain() throws Exception {
        if (getAndIncrement() != 0) {
            return;
        }
        if (this.outputFused) {
            drainFused();
        } else {
            drainNormal();
        }
    }

    public void drainFused() {
        oz1.c<? super T> cVar = this.downstream;
        c<Object> cVar2 = this.queue;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            Throwable th = this.error.get();
            if (th != null) {
                cVar2.clear();
                cVar.onError(th);
                return;
            }
            boolean z = cVar2.producerIndex() == this.sourceCount;
            if (!cVar2.isEmpty()) {
                cVar.onNext(null);
            }
            if (z) {
                cVar.onComplete();
                return;
            } else {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        cVar2.clear();
    }

    public void drainNormal() throws Exception {
        oz1.c<? super T> cVar = this.downstream;
        c<Object> cVar2 = this.queue;
        long j = this.consumed;
        int iAddAndGet = 1;
        do {
            long j2 = this.requested.get();
            while (j != j2) {
                if (this.cancelled) {
                    cVar2.clear();
                    return;
                }
                if (this.error.get() != null) {
                    cVar2.clear();
                    cVar.onError(this.error.terminate());
                    return;
                } else {
                    if (cVar2.consumerIndex() == this.sourceCount) {
                        cVar.onComplete();
                        return;
                    }
                    Object objPoll = cVar2.poll();
                    if (objPoll == null) {
                        break;
                    } else if (objPoll != NotificationLite.COMPLETE) {
                        cVar.onNext(objPoll);
                        j++;
                    }
                }
            }
            if (j == j2) {
                if (this.error.get() != null) {
                    cVar2.clear();
                    cVar.onError(this.error.terminate());
                    return;
                } else {
                    while (cVar2.peek() == NotificationLite.COMPLETE) {
                        cVar2.drop();
                    }
                    if (cVar2.consumerIndex() == this.sourceCount) {
                        cVar.onComplete();
                        return;
                    }
                }
            }
            this.consumed = j;
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.g
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override // uu1.i
    public void onComplete() throws Exception {
        this.queue.offer(NotificationLite.COMPLETE);
        drain();
    }

    @Override // uu1.i
    public void onError(Throwable th) throws Exception {
        if (!this.error.addThrowable(th)) {
            bv1.a.b(th);
            return;
        }
        this.set.dispose();
        this.queue.offer(NotificationLite.COMPLETE);
        drain();
    }

    @Override // uu1.i
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        this.set.b(bVar);
    }

    @Override // uu1.i
    public void onSuccess(T t) throws Exception {
        this.queue.offer(t);
        drain();
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.g
    @Nullable
    public T poll() throws Exception {
        T t;
        do {
            t = (T) this.queue.poll();
        } while (t == NotificationLite.COMPLETE);
        return t;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, oz1.d
    public void request(long j) throws Exception {
        if (SubscriptionHelper.validate(j)) {
            io.reactivex.internal.util.b.a(this.requested, j);
            drain();
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, av1.c
    public int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }
}
