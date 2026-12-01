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

    public ParallelSortedJoin$SortedJoinSubscription(c<? super T> cVar, int i12, Comparator<? super T> comparator) {
        this.downstream = cVar;
        this.comparator = comparator;
        ParallelSortedJoin$SortedJoinInnerSubscriber<T>[] parallelSortedJoin$SortedJoinInnerSubscriberArr = new ParallelSortedJoin$SortedJoinInnerSubscriber[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            parallelSortedJoin$SortedJoinInnerSubscriberArr[i13] = new ParallelSortedJoin$SortedJoinInnerSubscriber<>(this, i13);
        }
        this.subscribers = parallelSortedJoin$SortedJoinInnerSubscriberArr;
        this.lists = new List[i12];
        this.indexes = new int[i12];
        this.remaining.lazySet(i12);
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
        int i12;
        if (getAndIncrement() != 0) {
            return;
        }
        c<? super T> cVar = this.downstream;
        List<T>[] listArr = this.lists;
        int[] iArr = this.indexes;
        int length = iArr.length;
        int i13 = 1;
        while (true) {
            long j12 = this.requested.get();
            long j13 = 0;
            while (true) {
                i12 = 0;
                if (j13 != j12) {
                    if (this.cancelled) {
                        Arrays.fill(listArr, (Object) null);
                        return;
                    }
                    Throwable th2 = this.error.get();
                    if (th2 != null) {
                        cancelAll();
                        Arrays.fill(listArr, (Object) null);
                        cVar.onError(th2);
                        return;
                    }
                    int i14 = -1;
                    T t7 = null;
                    while (i12 < length) {
                        List<T> list = listArr[i12];
                        int i15 = iArr[i12];
                        if (list.size() != i15) {
                            if (t7 == null) {
                                t7 = list.get(i15);
                            } else {
                                T t12 = list.get(i15);
                                try {
                                    if (this.comparator.compare(t7, t12) > 0) {
                                        t7 = t12;
                                    }
                                } catch (Throwable th3) {
                                    a.a(th3);
                                    cancelAll();
                                    Arrays.fill(listArr, (Object) null);
                                    AtomicReference<Throwable> atomicReference = this.error;
                                    for (Throwable th4 = null; !atomicReference.compareAndSet(th4, th3); th4 = null) {
                                        if (atomicReference.get() != null) {
                                            bv1.a.b(th3);
                                            break;
                                        }
                                    }
                                    cVar.onError(this.error.get());
                                    return;
                                }
                            }
                            i14 = i12;
                        }
                        i12++;
                    }
                    if (t7 == null) {
                        Arrays.fill(listArr, (Object) null);
                        cVar.onComplete();
                        return;
                    } else {
                        cVar.onNext(t7);
                        iArr[i14] = iArr[i14] + 1;
                        j13++;
                    }
                }
            }
            if (j13 == j12) {
                if (this.cancelled) {
                    Arrays.fill(listArr, (Object) null);
                    return;
                }
                Throwable th5 = this.error.get();
                if (th5 != null) {
                    cancelAll();
                    Arrays.fill(listArr, (Object) null);
                    cVar.onError(th5);
                    return;
                } else {
                    while (true) {
                        if (i12 >= length) {
                            Arrays.fill(listArr, (Object) null);
                            cVar.onComplete();
                            return;
                        } else if (iArr[i12] != listArr[i12].size()) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                }
            }
            if (j13 != 0 && j12 != Long.MAX_VALUE) {
                this.requested.addAndGet(-j13);
            }
            int iAddAndGet = get();
            if (iAddAndGet == i13 && (iAddAndGet = addAndGet(-i13)) == 0) {
                return;
            } else {
                i13 = iAddAndGet;
            }
        }
    }

    public void innerError(Throwable th2) {
        AtomicReference<Throwable> atomicReference = this.error;
        while (!atomicReference.compareAndSet(null, th2)) {
            if (atomicReference.get() != null) {
                if (th2 != this.error.get()) {
                    bv1.a.b(th2);
                    return;
                }
                return;
            }
        }
        drain();
    }

    public void innerNext(List<T> list, int i12) {
        this.lists[i12] = list;
        if (this.remaining.decrementAndGet() == 0) {
            drain();
        }
    }

    @Override // oz1.d
    public void request(long j12) {
        if (SubscriptionHelper.validate(j12)) {
            b.a(this.requested, j12);
            if (this.remaining.get() == 0) {
                drain();
            }
        }
    }
}
