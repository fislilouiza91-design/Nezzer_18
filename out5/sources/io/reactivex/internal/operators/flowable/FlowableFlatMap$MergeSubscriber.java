package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableFlatMap$MergeSubscriber<T, U> extends AtomicInteger implements uu1.g<T>, oz1.d {
    private static final long serialVersionUID = -2117620485640801370L;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final oz1.c<? super U> downstream;
    final AtomicThrowable errs = new AtomicThrowable();
    long lastId;
    int lastIndex;
    final yu1.h<? super T, ? extends oz1.b<? extends U>> mapper;
    final int maxConcurrency;
    volatile av1.f<U> queue;
    final AtomicLong requested;
    int scalarEmitted;
    final int scalarLimit;
    final AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> subscribers;
    long uniqueId;
    oz1.d upstream;
    static final FlowableFlatMap$InnerSubscriber<?, ?>[] EMPTY = new FlowableFlatMap$InnerSubscriber[0];
    static final FlowableFlatMap$InnerSubscriber<?, ?>[] CANCELLED = new FlowableFlatMap$InnerSubscriber[0];

    public FlowableFlatMap$MergeSubscriber(oz1.c<? super U> cVar, yu1.h<? super T, ? extends oz1.b<? extends U>> hVar, boolean z, int i, int i2) {
        AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> atomicReference = new AtomicReference<>();
        this.subscribers = atomicReference;
        this.requested = new AtomicLong();
        this.downstream = cVar;
        this.mapper = hVar;
        this.delayErrors = z;
        this.maxConcurrency = i;
        this.bufferSize = i2;
        this.scalarLimit = Math.max(1, i >> 1);
        atomicReference.lazySet(EMPTY);
    }

    public boolean addInner(FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber) {
        while (true) {
            FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr = this.subscribers.get();
            if (flowableFlatMap$InnerSubscriberArr == CANCELLED) {
                flowableFlatMap$InnerSubscriber.dispose();
                return false;
            }
            int length = flowableFlatMap$InnerSubscriberArr.length;
            FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr2 = new FlowableFlatMap$InnerSubscriber[length + 1];
            System.arraycopy(flowableFlatMap$InnerSubscriberArr, 0, flowableFlatMap$InnerSubscriberArr2, 0, length);
            flowableFlatMap$InnerSubscriberArr2[length] = flowableFlatMap$InnerSubscriber;
            AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> atomicReference = this.subscribers;
            while (!atomicReference.compareAndSet(flowableFlatMap$InnerSubscriberArr, (FlowableFlatMap$InnerSubscriber<?, ?>[]) flowableFlatMap$InnerSubscriberArr2)) {
                if (atomicReference.get() != flowableFlatMap$InnerSubscriberArr) {
                }
            }
            return true;
        }
    }

    @Override // oz1.d
    public void cancel() {
        av1.f<U> fVar;
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        disposeAll();
        if (getAndIncrement() != 0 || (fVar = this.queue) == null) {
            return;
        }
        fVar.clear();
    }

    public boolean checkTerminate() {
        if (this.cancelled) {
            clearScalarQueue();
            return true;
        }
        if (this.delayErrors || this.errs.get() == null) {
            return false;
        }
        clearScalarQueue();
        Throwable thTerminate = this.errs.terminate();
        if (thTerminate != ExceptionHelper.a) {
            this.downstream.onError(thTerminate);
        }
        return true;
    }

    public void clearScalarQueue() {
        av1.f<U> fVar = this.queue;
        if (fVar != null) {
            fVar.clear();
        }
    }

    public void disposeAll() {
        FlowableFlatMap$InnerSubscriber<?, ?>[] andSet;
        FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr = this.subscribers.get();
        FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr2 = CANCELLED;
        if (flowableFlatMap$InnerSubscriberArr == flowableFlatMap$InnerSubscriberArr2 || (andSet = this.subscribers.getAndSet(flowableFlatMap$InnerSubscriberArr2)) == flowableFlatMap$InnerSubscriberArr2) {
            return;
        }
        for (FlowableFlatMap$InnerSubscriber<?, ?> flowableFlatMap$InnerSubscriber : andSet) {
            flowableFlatMap$InnerSubscriber.dispose();
        }
        Throwable thTerminate = this.errs.terminate();
        if (thTerminate == null || thTerminate == ExceptionHelper.a) {
            return;
        }
        bv1.a.b(thTerminate);
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0170  */
    /* JADX WARN: Code duplicated, block: B:117:0x0179  */
    /* JADX WARN: Code duplicated, block: B:119:0x017d  */
    /* JADX WARN: Code duplicated, block: B:135:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x0177 A[EDGE_INSN: B:155:0x0177->B:116:0x0177 BREAK  A[LOOP:3: B:65:0x00db->B:120:0x017e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0138 A[EDGE_INSN: B:162:0x0138->B:94:0x0138 BREAK  A[LOOP:5: B:77:0x00f9->B:85:0x010f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:85:0x010f A[LOOP:5: B:77:0x00f9->B:85:0x010f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x013e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0146  */
    /* JADX WARN: Multi-variable type inference failed */
    public void drainLoop() throws Exception {
        long j;
        long j2;
        boolean z;
        long j3;
        int i;
        boolean z2;
        int i2;
        FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber;
        U uPoll;
        av1.g<U> gVar;
        boolean z3;
        Object obj;
        oz1.c<? super U> cVar = this.downstream;
        int iAddAndGet = 1;
        while (!checkTerminate()) {
            av1.f<U> fVar = this.queue;
            long jAddAndGet = this.requested.get();
            boolean z4 = jAddAndGet == Long.MAX_VALUE;
            long j4 = 0;
            if (fVar != null) {
                j = 0;
                do {
                    long j5 = 0;
                    obj = null;
                    while (jAddAndGet != 0) {
                        U uPoll2 = fVar.poll();
                        if (checkTerminate()) {
                            return;
                        }
                        if (uPoll2 == null) {
                            obj = uPoll2;
                            break;
                        }
                        cVar.onNext(uPoll2);
                        j++;
                        j5++;
                        jAddAndGet--;
                        obj = uPoll2;
                    }
                    if (j5 != 0) {
                        jAddAndGet = z4 ? Long.MAX_VALUE : this.requested.addAndGet(-j5);
                    }
                    if (jAddAndGet == 0) {
                        break;
                    }
                } while (obj != null);
            } else {
                j = 0;
            }
            boolean z5 = this.done;
            av1.f<U> fVar2 = this.queue;
            FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr = this.subscribers.get();
            int length = flowableFlatMap$InnerSubscriberArr.length;
            if (z5 && ((fVar2 == null || fVar2.isEmpty()) && length == 0)) {
                Throwable thTerminate = this.errs.terminate();
                if (thTerminate != ExceptionHelper.a) {
                    if (thTerminate == null) {
                        cVar.onComplete();
                        return;
                    } else {
                        cVar.onError(thTerminate);
                        return;
                    }
                }
                return;
            }
            if (length != 0) {
                boolean z6 = z4;
                long j6 = this.lastId;
                int i3 = this.lastIndex;
                if (length > i3) {
                    j3 = 1;
                    if (flowableFlatMap$InnerSubscriberArr[i3].id != j6) {
                    }
                    i = i3;
                    z2 = false;
                    i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            j2 = j4;
                            break;
                        }
                        if (checkTerminate()) {
                            return;
                        }
                        flowableFlatMap$InnerSubscriber = flowableFlatMap$InnerSubscriberArr[i];
                        uPoll = null;
                        while (!checkTerminate()) {
                            gVar = flowableFlatMap$InnerSubscriber.queue;
                            if (gVar == null) {
                                j2 = j4;
                            } else {
                                j2 = j4;
                                while (jAddAndGet != j2) {
                                    try {
                                        uPoll = gVar.poll();
                                        if (uPoll == null) {
                                            break;
                                        }
                                        cVar.onNext(uPoll);
                                        if (checkTerminate()) {
                                            return;
                                        }
                                        jAddAndGet -= j3;
                                        j4 += j3;
                                    } catch (Throwable th) {
                                        io.reactivex.exceptions.a.a(th);
                                        flowableFlatMap$InnerSubscriber.dispose();
                                        this.errs.addThrowable(th);
                                        if (!this.delayErrors) {
                                            this.upstream.cancel();
                                        }
                                        if (checkTerminate()) {
                                            return;
                                        }
                                        removeInner(flowableFlatMap$InnerSubscriber);
                                        i2++;
                                        z2 = true;
                                    }
                                }
                                if (j4 != j2) {
                                    if (z6) {
                                        jAddAndGet = Long.MAX_VALUE;
                                    } else {
                                        jAddAndGet = this.requested.addAndGet(-j4);
                                    }
                                    flowableFlatMap$InnerSubscriber.requestMore(j4);
                                }
                                if (jAddAndGet == j2 && uPoll != null) {
                                    j4 = j2;
                                }
                            }
                            z3 = flowableFlatMap$InnerSubscriber.done;
                            av1.g<U> gVar2 = flowableFlatMap$InnerSubscriber.queue;
                            if (z3 && (gVar2 == null || gVar2.isEmpty())) {
                                removeInner(flowableFlatMap$InnerSubscriber);
                                if (checkTerminate()) {
                                    return;
                                }
                                j += j3;
                                z2 = true;
                            }
                            if (jAddAndGet == j2) {
                                break;
                            }
                            i++;
                            if (i == length) {
                                i = 0;
                            }
                            i2++;
                            j4 = j2;
                        }
                        return;
                    }
                    z = z2;
                    this.lastIndex = i;
                    this.lastId = flowableFlatMap$InnerSubscriberArr[i].id;
                } else {
                    j3 = 1;
                }
                if (length <= i3) {
                    i3 = 0;
                }
                for (int i4 = 0; i4 < length && flowableFlatMap$InnerSubscriberArr[i3].id != j6; i4++) {
                    i3++;
                    if (i3 == length) {
                        i3 = 0;
                    }
                }
                this.lastIndex = i3;
                this.lastId = flowableFlatMap$InnerSubscriberArr[i3].id;
                i = i3;
                z2 = false;
                i2 = 0;
                while (true) {
                    if (i2 < length) {
                        j2 = j4;
                        break;
                    }
                    if (checkTerminate()) {
                        return;
                    }
                    flowableFlatMap$InnerSubscriber = flowableFlatMap$InnerSubscriberArr[i];
                    uPoll = null;
                    while (!checkTerminate()) {
                        gVar = flowableFlatMap$InnerSubscriber.queue;
                        if (gVar == null) {
                            j2 = j4;
                        } else {
                            j2 = j4;
                            while (jAddAndGet != j2) {
                                uPoll = gVar.poll();
                                if (uPoll == null) {
                                    break;
                                    break;
                                }
                                cVar.onNext(uPoll);
                                if (checkTerminate()) {
                                    return;
                                }
                                jAddAndGet -= j3;
                                j4 += j3;
                            }
                            if (j4 != j2) {
                                if (z6) {
                                    jAddAndGet = this.requested.addAndGet(-j4);
                                } else {
                                    jAddAndGet = Long.MAX_VALUE;
                                }
                                flowableFlatMap$InnerSubscriber.requestMore(j4);
                            }
                            if (jAddAndGet == j2) {
                            }
                        }
                        z3 = flowableFlatMap$InnerSubscriber.done;
                        av1.g<U> gVar3 = flowableFlatMap$InnerSubscriber.queue;
                        if (z3) {
                            removeInner(flowableFlatMap$InnerSubscriber);
                            if (checkTerminate()) {
                                return;
                            }
                            j += j3;
                            z2 = true;
                        }
                        if (jAddAndGet == j2) {
                            break;
                            break;
                        }
                        i++;
                        if (i == length) {
                            i = 0;
                        }
                        i2++;
                        j4 = j2;
                    }
                    return;
                }
                z = z2;
                this.lastIndex = i;
                this.lastId = flowableFlatMap$InnerSubscriberArr[i].id;
            } else {
                j2 = 0;
                z = false;
            }
            long j7 = j;
            if (j7 != j2 && !this.cancelled) {
                this.upstream.request(j7);
            }
            if (!z && (iAddAndGet = addAndGet(-iAddAndGet)) == 0) {
                return;
            }
        }
    }

    public av1.g<U> getInnerQueue(FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber) {
        av1.g<U> gVar = flowableFlatMap$InnerSubscriber.queue;
        if (gVar != null) {
            return gVar;
        }
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.bufferSize);
        flowableFlatMap$InnerSubscriber.queue = spscArrayQueue;
        return spscArrayQueue;
    }

    public av1.g<U> getMainQueue() {
        av1.f<U> aVar = this.queue;
        if (aVar == null) {
            aVar = this.maxConcurrency == Integer.MAX_VALUE ? new io.reactivex.internal.queue.a<>(this.bufferSize) : new SpscArrayQueue<>(this.maxConcurrency);
            this.queue = aVar;
        }
        return aVar;
    }

    public void innerError(FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber, Throwable th) {
        if (!this.errs.addThrowable(th)) {
            bv1.a.b(th);
            return;
        }
        flowableFlatMap$InnerSubscriber.done = true;
        if (!this.delayErrors) {
            this.upstream.cancel();
            for (FlowableFlatMap$InnerSubscriber<?, ?> flowableFlatMap$InnerSubscriber2 : this.subscribers.getAndSet(CANCELLED)) {
                flowableFlatMap$InnerSubscriber2.dispose();
            }
        }
        drain();
    }

    @Override // oz1.c
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        drain();
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        if (this.done) {
            bv1.a.b(th);
        } else if (!this.errs.addThrowable(th)) {
            bv1.a.b(th);
        } else {
            this.done = true;
            drain();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // oz1.c
    public void onNext(T t) throws Exception {
        if (this.done) {
            return;
        }
        try {
            oz1.b<? extends U> bVarApply = this.mapper.apply(t);
            io.reactivex.internal.functions.a.b(bVarApply, "The mapper returned a null Publisher");
            oz1.b<? extends U> bVar = bVarApply;
            if (!(bVar instanceof Callable)) {
                long j = this.uniqueId;
                this.uniqueId = 1 + j;
                FlowableFlatMap$InnerSubscriber flowableFlatMap$InnerSubscriber = new FlowableFlatMap$InnerSubscriber(this, j);
                if (addInner(flowableFlatMap$InnerSubscriber)) {
                    bVar.subscribe(flowableFlatMap$InnerSubscriber);
                    return;
                }
                return;
            }
            try {
                Object objCall = ((Callable) bVar).call();
                if (objCall != null) {
                    tryEmitScalar(objCall);
                    return;
                }
                if (this.maxConcurrency == Integer.MAX_VALUE || this.cancelled) {
                    return;
                }
                int i = this.scalarEmitted + 1;
                this.scalarEmitted = i;
                int i2 = this.scalarLimit;
                if (i == i2) {
                    this.scalarEmitted = 0;
                    this.upstream.request(i2);
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                this.errs.addThrowable(th);
                drain();
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            this.upstream.cancel();
            onError(th2);
        }
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            if (this.cancelled) {
                return;
            }
            int i = this.maxConcurrency;
            if (i == Integer.MAX_VALUE) {
                dVar.request(Long.MAX_VALUE);
            } else {
                dVar.request(i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void removeInner(FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber) {
        FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr;
        while (true) {
            FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr2 = this.subscribers.get();
            int length = flowableFlatMap$InnerSubscriberArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (flowableFlatMap$InnerSubscriberArr2[i] == flowableFlatMap$InnerSubscriber) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                flowableFlatMap$InnerSubscriberArr = EMPTY;
            } else {
                FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr3 = new FlowableFlatMap$InnerSubscriber[length - 1];
                System.arraycopy(flowableFlatMap$InnerSubscriberArr2, 0, flowableFlatMap$InnerSubscriberArr3, 0, i);
                System.arraycopy(flowableFlatMap$InnerSubscriberArr2, i + 1, flowableFlatMap$InnerSubscriberArr3, i, (length - i) - 1);
                flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr3;
            }
            AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> atomicReference = this.subscribers;
            while (!atomicReference.compareAndSet(flowableFlatMap$InnerSubscriberArr2, flowableFlatMap$InnerSubscriberArr)) {
                if (atomicReference.get() != flowableFlatMap$InnerSubscriberArr2) {
                }
            }
            return;
        }
    }

    @Override // oz1.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            io.reactivex.internal.util.b.a(this.requested, j);
            drain();
        }
    }

    public void tryEmit(U u, FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber) {
        if (get() == 0 && compareAndSet(0, 1)) {
            long j = this.requested.get();
            av1.g<U> innerQueue = flowableFlatMap$InnerSubscriber.queue;
            if (j == 0 || !(innerQueue == null || innerQueue.isEmpty())) {
                if (innerQueue == null) {
                    innerQueue = getInnerQueue(flowableFlatMap$InnerSubscriber);
                }
                if (!innerQueue.offer(u)) {
                    onError(new MissingBackpressureException("Inner queue full?!"));
                    return;
                }
            } else {
                this.downstream.onNext(u);
                if (j != Long.MAX_VALUE) {
                    this.requested.decrementAndGet();
                }
                flowableFlatMap$InnerSubscriber.requestMore(1L);
            }
            if (decrementAndGet() == 0) {
                return;
            }
        } else {
            av1.g spscArrayQueue = flowableFlatMap$InnerSubscriber.queue;
            if (spscArrayQueue == null) {
                spscArrayQueue = new SpscArrayQueue(this.bufferSize);
                flowableFlatMap$InnerSubscriber.queue = spscArrayQueue;
            }
            if (!spscArrayQueue.offer(u)) {
                onError(new MissingBackpressureException("Inner queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }

    public void tryEmitScalar(U u) throws Exception {
        if (get() == 0 && compareAndSet(0, 1)) {
            long j = this.requested.get();
            av1.g<U> mainQueue = this.queue;
            if (j == 0 || !(mainQueue == null || mainQueue.isEmpty())) {
                if (mainQueue == null) {
                    mainQueue = getMainQueue();
                }
                if (!mainQueue.offer(u)) {
                    onError(new IllegalStateException("Scalar queue full?!"));
                    return;
                }
            } else {
                this.downstream.onNext(u);
                if (j != Long.MAX_VALUE) {
                    this.requested.decrementAndGet();
                }
                if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled) {
                    int i = this.scalarEmitted + 1;
                    this.scalarEmitted = i;
                    int i2 = this.scalarLimit;
                    if (i == i2) {
                        this.scalarEmitted = 0;
                        this.upstream.request(i2);
                    }
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        } else if (!getMainQueue().offer(u)) {
            onError(new IllegalStateException("Scalar queue full?!"));
            return;
        } else if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }
}
