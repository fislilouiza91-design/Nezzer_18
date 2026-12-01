package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ObservableFlatMap<T, U> extends a<T, U> {
    public final yu1.h<? super T, ? extends uu1.o<? extends U>> b;
    public final int c;
    public final int d;

    public static final class InnerObserver<T, U> extends AtomicReference<io.reactivex.disposables.b> implements uu1.q<U> {
        private static final long serialVersionUID = -4606175640614850599L;
        volatile boolean done;
        int fusionMode;
        final long id;
        final MergeObserver<T, U> parent;
        volatile av1.g<U> queue;

        public InnerObserver(MergeObserver<T, U> mergeObserver, long j) {
            this.id = j;
            this.parent = mergeObserver;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // uu1.q
        public void onComplete() throws Exception {
            this.done = true;
            this.parent.drain();
        }

        @Override // uu1.q
        public void onError(Throwable th) throws Exception {
            if (!this.parent.errors.addThrowable(th)) {
                bv1.a.b(th);
                return;
            }
            MergeObserver<T, U> mergeObserver = this.parent;
            if (!mergeObserver.delayErrors) {
                mergeObserver.disposeAll();
            }
            this.done = true;
            this.parent.drain();
        }

        @Override // uu1.q
        public void onNext(U u) throws Exception {
            if (this.fusionMode == 0) {
                this.parent.tryEmit(u, this);
            } else {
                this.parent.drain();
            }
        }

        @Override // uu1.q
        public void onSubscribe(io.reactivex.disposables.b bVar) throws Exception {
            if (DisposableHelper.setOnce(this, bVar) && (bVar instanceof av1.b)) {
                av1.b bVar2 = (av1.b) bVar;
                int iRequestFusion = bVar2.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = bVar2;
                    this.done = true;
                    this.parent.drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = bVar2;
                }
            }
        }
    }

    public static final class MergeObserver<T, U> extends AtomicInteger implements io.reactivex.disposables.b, uu1.q<T> {
        private static final long serialVersionUID = -2117620485640801370L;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final uu1.q<? super U> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        long lastId;
        int lastIndex;
        final yu1.h<? super T, ? extends uu1.o<? extends U>> mapper;
        final int maxConcurrency;
        final AtomicReference<InnerObserver<?, ?>[]> observers;
        volatile av1.f<U> queue;
        Queue<uu1.o<? extends U>> sources;
        long uniqueId;
        io.reactivex.disposables.b upstream;
        int wip;
        static final InnerObserver<?, ?>[] EMPTY = new InnerObserver[0];
        static final InnerObserver<?, ?>[] CANCELLED = new InnerObserver[0];

        public MergeObserver(uu1.q<? super U> qVar, yu1.h<? super T, ? extends uu1.o<? extends U>> hVar, boolean z, int i, int i2) {
            this.downstream = qVar;
            this.mapper = hVar;
            this.delayErrors = z;
            this.maxConcurrency = i;
            this.bufferSize = i2;
            if (i != Integer.MAX_VALUE) {
                this.sources = new ArrayDeque(i);
            }
            this.observers = new AtomicReference<>(EMPTY);
        }

        public boolean addInner(InnerObserver<T, U> innerObserver) {
            while (true) {
                InnerObserver<?, ?>[] innerObserverArr = this.observers.get();
                if (innerObserverArr == CANCELLED) {
                    innerObserver.dispose();
                    return false;
                }
                int length = innerObserverArr.length;
                InnerObserver[] innerObserverArr2 = new InnerObserver[length + 1];
                System.arraycopy(innerObserverArr, 0, innerObserverArr2, 0, length);
                innerObserverArr2[length] = innerObserver;
                AtomicReference<InnerObserver<?, ?>[]> atomicReference = this.observers;
                while (!atomicReference.compareAndSet(innerObserverArr, (InnerObserver<?, ?>[]) innerObserverArr2)) {
                    if (atomicReference.get() != innerObserverArr) {
                    }
                }
                return true;
            }
        }

        public boolean checkTerminate() {
            if (this.cancelled) {
                return true;
            }
            Throwable th = this.errors.get();
            if (this.delayErrors || th == null) {
                return false;
            }
            disposeAll();
            Throwable thTerminate = this.errors.terminate();
            if (thTerminate != ExceptionHelper.a) {
                this.downstream.onError(thTerminate);
            }
            return true;
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            Throwable thTerminate;
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            if (!disposeAll() || (thTerminate = this.errors.terminate()) == null || thTerminate == ExceptionHelper.a) {
                return;
            }
            bv1.a.b(thTerminate);
        }

        public boolean disposeAll() {
            InnerObserver<?, ?>[] andSet;
            this.upstream.dispose();
            InnerObserver<?, ?>[] innerObserverArr = this.observers.get();
            InnerObserver<?, ?>[] innerObserverArr2 = CANCELLED;
            if (innerObserverArr == innerObserverArr2 || (andSet = this.observers.getAndSet(innerObserverArr2)) == innerObserverArr2) {
                return false;
            }
            for (InnerObserver<?, ?> innerObserver : andSet) {
                innerObserver.dispose();
            }
            return true;
        }

        public void drain() throws Exception {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        /* JADX WARN: Code duplicated, block: B:120:0x0132 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:133:0x00f9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:84:0x00f8 A[PHI: r4
          0x00f8: PHI (r4v10 int) = (r4v8 int), (r4v11 int) binds: [B:71:0x00d7, B:83:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Multi-variable type inference failed */
        public void drainLoop() throws Exception {
            int size;
            boolean z;
            uu1.q<? super U> qVar = this.downstream;
            int iAddAndGet = 1;
            while (!checkTerminate()) {
                av1.f<U> fVar = this.queue;
                if (fVar != null) {
                    while (!checkTerminate()) {
                        U uPoll = fVar.poll();
                        if (uPoll != null) {
                            qVar.onNext(uPoll);
                        }
                    }
                    return;
                }
                boolean z2 = this.done;
                av1.f<U> fVar2 = this.queue;
                InnerObserver<?, ?>[] innerObserverArr = this.observers.get();
                int length = innerObserverArr.length;
                int i = 0;
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        size = this.sources.size();
                    }
                } else {
                    size = 0;
                }
                if (z2 && ((fVar2 == null || fVar2.isEmpty()) && length == 0 && size == 0)) {
                    Throwable thTerminate = this.errors.terminate();
                    if (thTerminate != ExceptionHelper.a) {
                        if (thTerminate == null) {
                            qVar.onComplete();
                            return;
                        } else {
                            qVar.onError(thTerminate);
                            return;
                        }
                    }
                    return;
                }
                if (length != 0) {
                    long j = this.lastId;
                    int i2 = this.lastIndex;
                    if (length <= i2 || innerObserverArr[i2].id != j) {
                        if (length <= i2) {
                            i2 = 0;
                        }
                        for (int i3 = 0; i3 < length && innerObserverArr[i2].id != j; i3++) {
                            i2++;
                            if (i2 == length) {
                                i2 = 0;
                            }
                        }
                        this.lastIndex = i2;
                        this.lastId = innerObserverArr[i2].id;
                    }
                    int i4 = 0;
                    for (int i5 = 0; i5 < length; i5++) {
                        if (checkTerminate()) {
                            return;
                        }
                        InnerObserver<T, U> innerObserver = innerObserverArr[i2];
                        av1.g<U> gVar = innerObserver.queue;
                        if (gVar != null) {
                            do {
                                try {
                                    U uPoll2 = gVar.poll();
                                    if (uPoll2 == null) {
                                        z = innerObserver.done;
                                        av1.g<U> gVar2 = innerObserver.queue;
                                        if (z && (gVar2 == null || gVar2.isEmpty())) {
                                            removeInner(innerObserver);
                                            if (checkTerminate()) {
                                                return;
                                            } else {
                                                i4++;
                                            }
                                        }
                                        i2++;
                                        if (i2 == length) {
                                            i2 = 0;
                                        }
                                    } else {
                                        qVar.onNext(uPoll2);
                                    }
                                } catch (Throwable th) {
                                    io.reactivex.exceptions.a.a(th);
                                    innerObserver.dispose();
                                    this.errors.addThrowable(th);
                                    if (checkTerminate()) {
                                        return;
                                    }
                                    removeInner(innerObserver);
                                    i4++;
                                    i2++;
                                    if (i2 == length) {
                                    }
                                }
                            } while (!checkTerminate());
                            return;
                        }
                        z = innerObserver.done;
                        av1.g<U> gVar3 = innerObserver.queue;
                        if (z) {
                            removeInner(innerObserver);
                            if (checkTerminate()) {
                                return;
                            } else {
                                i4++;
                            }
                        }
                        i2++;
                        if (i2 == length) {
                            i2 = 0;
                        }
                    }
                    this.lastIndex = i2;
                    this.lastId = innerObserverArr[i2].id;
                    i = i4;
                }
                if (i == 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                    while (true) {
                        int i6 = i - 1;
                        if (i != 0) {
                            synchronized (this) {
                                try {
                                    uu1.o<? extends U> oVarPoll = this.sources.poll();
                                    if (oVarPoll == null) {
                                        this.wip--;
                                    } else {
                                        subscribeInner(oVarPoll);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            i = i6;
                        }
                    }
                } else {
                    continue;
                }
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // uu1.q
        public void onComplete() throws Exception {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // uu1.q
        public void onError(Throwable th) throws Exception {
            if (this.done) {
                bv1.a.b(th);
            } else if (!this.errors.addThrowable(th)) {
                bv1.a.b(th);
            } else {
                this.done = true;
                drain();
            }
        }

        @Override // uu1.q
        public void onNext(T t) throws Exception {
            if (this.done) {
                return;
            }
            try {
                uu1.o<? extends U> oVarApply = this.mapper.apply(t);
                io.reactivex.internal.functions.a.b(oVarApply, "The mapper returned a null ObservableSource");
                uu1.o<? extends U> oVar = oVarApply;
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i = this.wip;
                            if (i == this.maxConcurrency) {
                                this.sources.offer(oVar);
                                return;
                            }
                            this.wip = i + 1;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                subscribeInner(oVar);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                this.upstream.dispose();
                onError(th2);
            }
        }

        @Override // uu1.q
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void removeInner(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            while (true) {
                InnerObserver<?, ?>[] innerObserverArr2 = this.observers.get();
                int length = innerObserverArr2.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (innerObserverArr2[i] == innerObserver) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    innerObserverArr = EMPTY;
                } else {
                    InnerObserver<?, ?>[] innerObserverArr3 = new InnerObserver[length - 1];
                    System.arraycopy(innerObserverArr2, 0, innerObserverArr3, 0, i);
                    System.arraycopy(innerObserverArr2, i + 1, innerObserverArr3, i, (length - i) - 1);
                    innerObserverArr = innerObserverArr3;
                }
                AtomicReference<InnerObserver<?, ?>[]> atomicReference = this.observers;
                while (!atomicReference.compareAndSet(innerObserverArr2, innerObserverArr)) {
                    if (atomicReference.get() != innerObserverArr2) {
                    }
                }
                return;
            }
        }

        public void subscribeInner(uu1.o<? extends U> oVar) {
            boolean z;
            while (oVar instanceof Callable) {
                if (!tryEmitScalar((Callable) oVar) || this.maxConcurrency == Integer.MAX_VALUE) {
                    return;
                }
                synchronized (this) {
                    try {
                        oVar = this.sources.poll();
                        if (oVar == null) {
                            z = true;
                            this.wip--;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    drain();
                    return;
                }
            }
            long j = this.uniqueId;
            this.uniqueId = 1 + j;
            InnerObserver<T, U> innerObserver = new InnerObserver<>(this, j);
            if (addInner(innerObserver)) {
                oVar.subscribe(innerObserver);
            }
        }

        public void tryEmit(U u, InnerObserver<T, U> innerObserver) throws Exception {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.downstream.onNext(u);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                av1.g aVar = innerObserver.queue;
                if (aVar == null) {
                    aVar = new io.reactivex.internal.queue.a(this.bufferSize);
                    innerObserver.queue = aVar;
                }
                aVar.offer(u);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }

        public boolean tryEmitScalar(Callable<? extends U> callable) throws Exception {
            try {
                U uCall = callable.call();
                if (uCall == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.downstream.onNext(uCall);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                } else {
                    av1.f<U> aVar = this.queue;
                    if (aVar == null) {
                        aVar = this.maxConcurrency == Integer.MAX_VALUE ? new io.reactivex.internal.queue.a<>(this.bufferSize) : new SpscArrayQueue<>(this.maxConcurrency);
                        this.queue = aVar;
                    }
                    if (!aVar.offer(uCall)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return true;
                    }
                    if (getAndIncrement() != 0) {
                        return false;
                    }
                }
                drainLoop();
                return true;
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                this.errors.addThrowable(th);
                drain();
                return true;
            }
        }
    }

    public ObservableFlatMap(uu1.l lVar, yu1.h hVar, int i) {
        super(lVar);
        this.b = hVar;
        this.c = Integer.MAX_VALUE;
        this.d = i;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super U> qVar) {
        uu1.o<T> oVar = this.a;
        if (ObservableScalarXMap.a(qVar, this.b, oVar)) {
            return;
        }
        oVar.subscribe(new MergeObserver(qVar, this.b, false, this.c, this.d));
    }
}
