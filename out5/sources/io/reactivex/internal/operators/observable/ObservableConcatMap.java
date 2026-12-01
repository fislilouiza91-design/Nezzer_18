package io.reactivex.internal.operators.observable;

import android.R;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ObservableConcatMap<T, U> extends a<T, U> {
    public final Functions.e b;
    public final int c;
    public final ErrorMode d;

    public static final class ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements uu1.q<T>, io.reactivex.disposables.b {
        private static final long serialVersionUID = -6951100001833242599L;
        volatile boolean active;
        final int bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        final uu1.q<? super R> downstream;
        final AtomicThrowable error = new AtomicThrowable();
        final yu1.h<? super T, ? extends uu1.o<? extends R>> mapper;
        final DelayErrorInnerObserver<R> observer;
        av1.g<T> queue;
        int sourceMode;
        final boolean tillTheEnd;
        io.reactivex.disposables.b upstream;

        public static final class DelayErrorInnerObserver<R> extends AtomicReference<io.reactivex.disposables.b> implements uu1.q<R> {
            private static final long serialVersionUID = 2620149119579502636L;
            final uu1.q<? super R> downstream;
            final ConcatMapDelayErrorObserver<?, R> parent;

            public DelayErrorInnerObserver(uu1.q<? super R> qVar, ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver) {
                this.downstream = qVar;
                this.parent = concatMapDelayErrorObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // uu1.q
            public void onComplete() {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                concatMapDelayErrorObserver.active = false;
                concatMapDelayErrorObserver.drain();
            }

            @Override // uu1.q
            public void onError(Throwable th) {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                if (!concatMapDelayErrorObserver.error.addThrowable(th)) {
                    bv1.a.b(th);
                    return;
                }
                if (!concatMapDelayErrorObserver.tillTheEnd) {
                    concatMapDelayErrorObserver.upstream.dispose();
                }
                concatMapDelayErrorObserver.active = false;
                concatMapDelayErrorObserver.drain();
            }

            @Override // uu1.q
            public void onNext(R r) {
                this.downstream.onNext(r);
            }

            @Override // uu1.q
            public void onSubscribe(io.reactivex.disposables.b bVar) {
                DisposableHelper.replace(this, bVar);
            }
        }

        public ConcatMapDelayErrorObserver(uu1.q<? super R> qVar, yu1.h<? super T, ? extends uu1.o<? extends R>> hVar, int i, boolean z) {
            this.downstream = qVar;
            this.mapper = hVar;
            this.bufferSize = i;
            this.tillTheEnd = z;
            this.observer = new DelayErrorInnerObserver<>(qVar, this);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.observer.dispose();
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            uu1.q<? super R> qVar = this.downstream;
            av1.g<T> gVar = this.queue;
            AtomicThrowable atomicThrowable = this.error;
            while (true) {
                if (!this.active) {
                    if (this.cancelled) {
                        gVar.clear();
                        return;
                    }
                    if (!this.tillTheEnd && atomicThrowable.get() != null) {
                        gVar.clear();
                        this.cancelled = true;
                        qVar.onError(atomicThrowable.terminate());
                        return;
                    }
                    boolean z = this.done;
                    try {
                        T tPoll = gVar.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            this.cancelled = true;
                            Throwable thTerminate = atomicThrowable.terminate();
                            if (thTerminate != null) {
                                qVar.onError(thTerminate);
                                return;
                            } else {
                                qVar.onComplete();
                                return;
                            }
                        }
                        if (!z2) {
                            try {
                                uu1.o<? extends R> oVarApply = this.mapper.apply(tPoll);
                                io.reactivex.internal.functions.a.b(oVarApply, "The mapper returned a null ObservableSource");
                                uu1.o<? extends R> oVar = oVarApply;
                                if (oVar instanceof Callable) {
                                    try {
                                        R.bool boolVar = (Object) ((Callable) oVar).call();
                                        if (boolVar != null && !this.cancelled) {
                                            qVar.onNext(boolVar);
                                        }
                                    } catch (Throwable th) {
                                        io.reactivex.exceptions.a.a(th);
                                        atomicThrowable.addThrowable(th);
                                    }
                                } else {
                                    this.active = true;
                                    oVar.subscribe(this.observer);
                                }
                            } catch (Throwable th2) {
                                io.reactivex.exceptions.a.a(th2);
                                this.cancelled = true;
                                this.upstream.dispose();
                                gVar.clear();
                                atomicThrowable.addThrowable(th2);
                                qVar.onError(atomicThrowable.terminate());
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        io.reactivex.exceptions.a.a(th3);
                        this.cancelled = true;
                        this.upstream.dispose();
                        atomicThrowable.addThrowable(th3);
                        qVar.onError(atomicThrowable.terminate());
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // uu1.q
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // uu1.q
        public void onError(Throwable th) {
            if (!this.error.addThrowable(th)) {
                bv1.a.b(th);
            } else {
                this.done = true;
                drain();
            }
        }

        @Override // uu1.q
        public void onNext(T t) {
            if (this.sourceMode == 0) {
                this.queue.offer(t);
            }
            drain();
        }

        @Override // uu1.q
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof av1.b) {
                    av1.b bVar2 = (av1.b) bVar;
                    int iRequestFusion = bVar2.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = bVar2;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = bVar2;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new io.reactivex.internal.queue.a(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
    }

    public static final class SourceObserver<T, U> extends AtomicInteger implements uu1.q<T>, io.reactivex.disposables.b {
        private static final long serialVersionUID = 8828587559905699186L;
        volatile boolean active;
        final int bufferSize;
        volatile boolean disposed;
        volatile boolean done;
        final uu1.q<? super U> downstream;
        int fusionMode;
        final InnerObserver<U> inner;
        final yu1.h<? super T, ? extends uu1.o<? extends U>> mapper;
        av1.g<T> queue;
        io.reactivex.disposables.b upstream;

        public static final class InnerObserver<U> extends AtomicReference<io.reactivex.disposables.b> implements uu1.q<U> {
            private static final long serialVersionUID = -7449079488798789337L;
            final uu1.q<? super U> downstream;
            final SourceObserver<?, ?> parent;

            public InnerObserver(uu1.q<? super U> qVar, SourceObserver<?, ?> sourceObserver) {
                this.downstream = qVar;
                this.parent = sourceObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // uu1.q
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override // uu1.q
            public void onError(Throwable th) {
                this.parent.dispose();
                this.downstream.onError(th);
            }

            @Override // uu1.q
            public void onNext(U u) {
                this.downstream.onNext(u);
            }

            @Override // uu1.q
            public void onSubscribe(io.reactivex.disposables.b bVar) {
                DisposableHelper.replace(this, bVar);
            }
        }

        public SourceObserver(uu1.q<? super U> qVar, yu1.h<? super T, ? extends uu1.o<? extends U>> hVar, int i) {
            this.downstream = qVar;
            this.mapper = hVar;
            this.bufferSize = i;
            this.inner = new InnerObserver<>(qVar, this);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            this.disposed = true;
            this.inner.dispose();
            this.upstream.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.disposed) {
                if (!this.active) {
                    boolean z = this.done;
                    try {
                        T tPoll = this.queue.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            this.disposed = true;
                            this.downstream.onComplete();
                            return;
                        }
                        if (!z2) {
                            try {
                                uu1.o<? extends U> oVarApply = this.mapper.apply(tPoll);
                                io.reactivex.internal.functions.a.b(oVarApply, "The mapper returned a null ObservableSource");
                                uu1.o<? extends U> oVar = oVarApply;
                                this.active = true;
                                oVar.subscribe(this.inner);
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.a(th);
                                dispose();
                                this.queue.clear();
                                this.downstream.onError(th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.a(th2);
                        dispose();
                        this.queue.clear();
                        this.downstream.onError(th2);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.queue.clear();
        }

        public void innerComplete() {
            this.active = false;
            drain();
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // uu1.q
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // uu1.q
        public void onError(Throwable th) {
            if (this.done) {
                bv1.a.b(th);
                return;
            }
            this.done = true;
            dispose();
            this.downstream.onError(th);
        }

        @Override // uu1.q
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            if (this.fusionMode == 0) {
                this.queue.offer(t);
            }
            drain();
        }

        @Override // uu1.q
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof av1.b) {
                    av1.b bVar2 = (av1.b) bVar;
                    int iRequestFusion = bVar2.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.fusionMode = iRequestFusion;
                        this.queue = bVar2;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.fusionMode = iRequestFusion;
                        this.queue = bVar2;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new io.reactivex.internal.queue.a(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObservableConcatMap(uu1.l lVar, int i, ErrorMode errorMode) {
        super(lVar);
        Functions.e eVar = Functions.a;
        this.b = eVar;
        this.d = errorMode;
        this.c = Math.max(8, i);
    }

    @Override // uu1.l
    public final void j(uu1.q<? super U> qVar) {
        uu1.o<T> oVar = this.a;
        Functions.e eVar = this.b;
        if (ObservableScalarXMap.a(qVar, eVar, oVar)) {
            return;
        }
        ErrorMode errorMode = ErrorMode.IMMEDIATE;
        int i = this.c;
        ErrorMode errorMode2 = this.d;
        if (errorMode2 == errorMode) {
            oVar.subscribe(new SourceObserver(new io.reactivex.observers.c(qVar), eVar, i));
        } else {
            oVar.subscribe(new ConcatMapDelayErrorObserver(qVar, eVar, i, errorMode2 == ErrorMode.END));
        }
    }
}
