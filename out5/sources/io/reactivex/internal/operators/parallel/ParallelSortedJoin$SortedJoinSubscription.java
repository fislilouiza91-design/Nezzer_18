package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oz1.c;
import oz1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ParallelSortedJoin$SortedJoinSubscription<T> extends AtomicInteger implements d {
    private static final long serialVersionUID = 3481980673745556697L;
    volatile boolean cancelled;
    final Comparator<? super T> comparator;
    final c<? super T> downstream;
    final int[] indexes;
    final List<T>[] lists;
    final ParallelSortedJoin$SortedJoinInnerSubscriber<T>[] subscribers;
    final AtomicLong requested = new AtomicLong();
    final AtomicInteger remaining = new AtomicInteger();
    final AtomicReference<Throwable> error = new AtomicReference<>();

    public ParallelSortedJoin$SortedJoinSubscription(c<? super T> cVar, int i, Comparator<? super T> comparator) {
        this.downstream = cVar;
        this.comparator = comparator;
        ParallelSortedJoin$SortedJoinInnerSubscriber<T>[] parallelSortedJoin$SortedJoinInnerSubscriberArr = new ParallelSortedJoin$SortedJoinInnerSubscriber[i];
        for (int i2 = 0; i2 < i; i2++) {
            parallelSortedJoin$SortedJoinInnerSubscriberArr[i2] = new ParallelSortedJoin$SortedJoinInnerSubscriber<>(this, i2);
        }
        this.subscribers = parallelSortedJoin$SortedJoinInnerSubscriberArr;
        this.lists = new List[i];
        this.indexes = new int[i];
        this.remaining.lazySet(i);
    }

    @Override // oz1.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        cancelAll();
        if (getAndIncrement() == 0) {
            Arrays.fill(this.lists, (Object) null);
        }
    }

    public void cancelAll() {
        for (ParallelSortedJoin$SortedJoinInnerSubscriber<T> parallelSortedJoin$SortedJoinInnerSubscriber : this.subscribers) {
            parallelSortedJoin$SortedJoinInnerSubscriber.cancel();
        }
    }

    public void drain() {
        int i;
        if (getAndIncrement() != 0) {
            return;
        }
        c<? super T> cVar = this.downstream;
        List<T>[] listArr = this.lists;
        int[] iArr = this.indexes;
        int length = iArr.length;
        int i2 = 1;
        while (true) {
            long j = this.requested.get();
            long j2 = 0;
            while (true) {
                i = 0;
                if (j2 != j) {
                    if (this.cancelled) {
                        Arrays.fill(listArr, (Object) null);
                        return;
                    }
                    Throwable th = this.error.get();
                    if (th != null) {
                        cancelAll();
                        Arrays.fill(listArr, (Object) null);
                        cVar.onError(th);
                        return;
                    }
                    int i3 = -1;
                    T t = null;
                    while (i < length) {
                        List<T> list = listArr[i];
                        int i4 = iArr[i];
                        if (list.size() != i4) {
                            if (t == null) {
                                t = list.get(i4);
                            } else {
                                T t2 = list.get(i4);
                                try {
                                    if (this.comparator.compare(t, t2) > 0) {
                                        t = t2;
                                    }
                                } catch (Throwable th2) {
                                    a.a(th2);
                                    cancelAll();
                                    Arrays.fill(listArr, (Object) null);
                                    AtomicReference<Throwable> atomicReference = this.error;
                                    for (Throwable th3 = null; !atomicReference.compareAndSet(th3, th2); th3 = null) {
                                        if (atomicReference.get() != null) {
                                            bv1.a.b(th2);
                                            break;
                                        }
                                    }
                                    cVar.onError(this.error.get());
                                    return;
                                }
                            }
                            i3 = i;
                        }
                        i++;
                    }
                    if (t == null) {
                        Arrays.fill(listArr, (Object) null);
                        cVar.onComplete();
                        return;
                    } else {
                        cVar.onNext(t);
                        iArr[i3] = iArr[i3] + 1;
                        j2++;
                    }
                }
            }
            if (j2 == j) {
                if (this.cancelled) {
                    Arrays.fill(listArr, (Object) null);
                    return;
                }
                Throwable th4 = this.error.get();
                if (th4 != null) {
                    cancelAll();
                    Arrays.fill(listArr, (Object) null);
                    cVar.onError(th4);
                    return;
                } else {
                    while (true) {
                        if (i >= length) {
                            Arrays.fill(listArr, (Object) null);
                            cVar.onComplete();
                            return;
                        } else if (iArr[i] != listArr[i].size()) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            if (j2 != 0 && j != Long.MAX_VALUE) {
                this.requested.addAndGet(-j2);
            }
            int iAddAndGet = get();
            if (iAddAndGet == i2 && (iAddAndGet = addAndGet(-i2)) == 0) {
                return;
            } else {
                i2 = iAddAndGet;
            }
        }
    }

    public void innerError(Throwable th) {
        AtomicReference<Throwable> atomicReference = this.error;
        while (!atomicReference.compareAndSet(null, th)) {
            if (atomicReference.get() != null) {
                if (th != this.error.get()) {
                    bv1.a.b(th);
                    return;
                }
                return;
            }
        }
        drain();
    }

    public void innerNext(List<T> list, int i) {
        this.lists[i] = list;
        if (this.remaining.decrementAndGet() == 0) {
            drain();
        }
    }

    @Override // oz1.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b.a(this.requested, j);
            if (this.remaining.get() == 0) {
                drain();
            }
        }
    }
}
