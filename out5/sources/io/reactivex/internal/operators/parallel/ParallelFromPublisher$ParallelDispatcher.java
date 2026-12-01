package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.b;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import oz1.c;
import oz1.d;
import uu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ParallelFromPublisher$ParallelDispatcher<T> extends AtomicInteger implements g<T> {
    private static final long serialVersionUID = -4470634016609963609L;
    volatile boolean cancelled;
    volatile boolean done;
    final long[] emissions;
    Throwable error;
    int index;
    final int limit;
    final int prefetch;
    int produced;
    av1.g<T> queue;
    final AtomicLongArray requests;
    int sourceMode;
    final AtomicInteger subscriberCount = new AtomicInteger();
    final c<? super T>[] subscribers;
    d upstream;

    public final class a implements d {
        public final int a;
        public final int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // oz1.d
        public final void cancel() {
            ParallelFromPublisher$ParallelDispatcher parallelFromPublisher$ParallelDispatcher = ParallelFromPublisher$ParallelDispatcher.this;
            AtomicLongArray atomicLongArray = parallelFromPublisher$ParallelDispatcher.requests;
            int i = this.a;
            int i2 = this.b;
            if (atomicLongArray.compareAndSet(i + i2, 0L, 1L)) {
                parallelFromPublisher$ParallelDispatcher.cancel(i2 + i2);
            }
        }

        @Override // oz1.d
        public final void request(long j) {
            long j2;
            if (SubscriptionHelper.validate(j)) {
                ParallelFromPublisher$ParallelDispatcher parallelFromPublisher$ParallelDispatcher = ParallelFromPublisher$ParallelDispatcher.this;
                AtomicLongArray atomicLongArray = parallelFromPublisher$ParallelDispatcher.requests;
                do {
                    j2 = atomicLongArray.get(this.a);
                    if (j2 == Long.MAX_VALUE) {
                        return;
                    }
                } while (!atomicLongArray.compareAndSet(this.a, j2, b.c(j2, j)));
                if (parallelFromPublisher$ParallelDispatcher.subscriberCount.get() == this.b) {
                    parallelFromPublisher$ParallelDispatcher.drain();
                }
            }
        }
    }

    public ParallelFromPublisher$ParallelDispatcher(c<? super T>[] cVarArr, int i) {
        this.subscribers = cVarArr;
        this.prefetch = i;
        this.limit = i - (i >> 2);
        int length = cVarArr.length;
        int i2 = length + length;
        AtomicLongArray atomicLongArray = new AtomicLongArray(i2 + 1);
        this.requests = atomicLongArray;
        atomicLongArray.lazySet(i2, length);
        this.emissions = new long[length];
    }

    public void cancel(int i) {
        if (this.requests.decrementAndGet(i) == 0) {
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        if (this.sourceMode == 1) {
            drainSync();
        } else {
            drainAsync();
        }
    }

    public void drainAsync() {
        Throwable th;
        av1.g<T> gVar = this.queue;
        c<? super T>[] cVarArr = this.subscribers;
        AtomicLongArray atomicLongArray = this.requests;
        long[] jArr = this.emissions;
        int length = jArr.length;
        int i = this.index;
        int i2 = this.produced;
        int iAddAndGet = 1;
        while (true) {
            int i3 = 0;
            int i4 = 0;
            do {
                if (this.cancelled) {
                    gVar.clear();
                    return;
                }
                boolean z = this.done;
                if (z && (th = this.error) != null) {
                    gVar.clear();
                    int length2 = cVarArr.length;
                    while (i3 < length2) {
                        cVarArr[i3].onError(th);
                        i3++;
                    }
                    return;
                }
                boolean zIsEmpty = gVar.isEmpty();
                if (z && zIsEmpty) {
                    int length3 = cVarArr.length;
                    while (i3 < length3) {
                        cVarArr[i3].onComplete();
                        i3++;
                    }
                    return;
                }
                if (zIsEmpty) {
                    break;
                }
                long j = atomicLongArray.get(i);
                long j2 = jArr[i];
                if (j == j2 || atomicLongArray.get(length + i) != 0) {
                    i4++;
                } else {
                    try {
                        T tPoll = gVar.poll();
                        if (tPoll == null) {
                            break;
                        }
                        cVarArr[i].onNext(tPoll);
                        jArr[i] = j2 + 1;
                        i2++;
                        if (i2 == this.limit) {
                            this.upstream.request(i2);
                            i2 = 0;
                        }
                        i4 = 0;
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.a(th2);
                        this.upstream.cancel();
                        int length4 = cVarArr.length;
                        while (i3 < length4) {
                            cVarArr[i3].onError(th2);
                            i3++;
                        }
                        return;
                    }
                }
                i++;
                if (i == length) {
                    i = 0;
                }
            } while (i4 != length);
            int i5 = get();
            if (i5 == iAddAndGet) {
                this.index = i;
                this.produced = i2;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                iAddAndGet = i5;
            }
        }
    }

    public void drainSync() {
        av1.g<T> gVar = this.queue;
        c<? super T>[] cVarArr = this.subscribers;
        AtomicLongArray atomicLongArray = this.requests;
        long[] jArr = this.emissions;
        int length = jArr.length;
        int i = this.index;
        int iAddAndGet = 1;
        while (true) {
            int i2 = 0;
            int i3 = 0;
            do {
                if (this.cancelled) {
                    gVar.clear();
                    return;
                }
                if (gVar.isEmpty()) {
                    int length2 = cVarArr.length;
                    while (i2 < length2) {
                        cVarArr[i2].onComplete();
                        i2++;
                    }
                    return;
                }
                long j = atomicLongArray.get(i);
                long j2 = jArr[i];
                if (j == j2 || atomicLongArray.get(length + i) != 0) {
                    i3++;
                } else {
                    try {
                        T tPoll = gVar.poll();
                        if (tPoll == null) {
                            int length3 = cVarArr.length;
                            while (i2 < length3) {
                                cVarArr[i2].onComplete();
                                i2++;
                            }
                            return;
                        }
                        cVarArr[i].onNext(tPoll);
                        jArr[i] = j2 + 1;
                        i3 = 0;
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.a(th);
                        this.upstream.cancel();
                        int length4 = cVarArr.length;
                        while (i2 < length4) {
                            cVarArr[i2].onError(th);
                            i2++;
                        }
                        return;
                    }
                }
                i++;
                if (i == length) {
                    i = 0;
                }
            } while (i3 != length);
            int i4 = get();
            if (i4 == iAddAndGet) {
                this.index = i;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                iAddAndGet = i4;
            }
        }
    }

    @Override // oz1.c
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // oz1.c
    public void onNext(T t) {
        if (this.sourceMode != 0 || this.queue.offer(t)) {
            drain();
        } else {
            this.upstream.cancel();
            onError(new MissingBackpressureException("Queue is full?"));
        }
    }

    @Override // oz1.c
    public void onSubscribe(d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            if (dVar instanceof av1.d) {
                av1.d dVar2 = (av1.d) dVar;
                int iRequestFusion = dVar2.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.sourceMode = iRequestFusion;
                    this.queue = dVar2;
                    this.done = true;
                    setupSubscribers();
                    drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = dVar2;
                    setupSubscribers();
                    dVar.request(this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            setupSubscribers();
            dVar.request(this.prefetch);
        }
    }

    public void setupSubscribers() {
        c<? super T>[] cVarArr = this.subscribers;
        int length = cVarArr.length;
        int i = 0;
        while (i < length && !this.cancelled) {
            int i2 = i + 1;
            this.subscriberCount.lazySet(i2);
            cVarArr[i].onSubscribe(new a(i, length));
            i = i2;
        }
    }
}
