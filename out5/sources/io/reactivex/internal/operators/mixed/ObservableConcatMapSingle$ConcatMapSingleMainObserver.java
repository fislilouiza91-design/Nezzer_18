package io.reactivex.internal.operators.mixed;

import av1.f;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import uu1.q;
import uu1.t;
import uu1.u;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableConcatMapSingle$ConcatMapSingleMainObserver<T, R> extends AtomicInteger implements q<T>, b {
    static final int STATE_ACTIVE = 1;
    static final int STATE_INACTIVE = 0;
    static final int STATE_RESULT_VALUE = 2;
    private static final long serialVersionUID = -9140123220065488293L;
    volatile boolean cancelled;
    volatile boolean done;
    final q<? super R> downstream;
    final ErrorMode errorMode;
    final AtomicThrowable errors = new AtomicThrowable();
    final ConcatMapSingleObserver<R> inner = new ConcatMapSingleObserver<>(this);
    R item;
    final h<? super T, ? extends u<? extends R>> mapper;
    final f<T> queue;
    volatile int state;
    b upstream;

    public static final class ConcatMapSingleObserver<R> extends AtomicReference<b> implements t<R> {
        private static final long serialVersionUID = -3051469169682093892L;
        final ObservableConcatMapSingle$ConcatMapSingleMainObserver<?, R> parent;

        public ConcatMapSingleObserver(ObservableConcatMapSingle$ConcatMapSingleMainObserver<?, R> observableConcatMapSingle$ConcatMapSingleMainObserver) {
            this.parent = observableConcatMapSingle$ConcatMapSingleMainObserver;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // uu1.t
        public void onError(Throwable th) throws Exception {
            this.parent.innerError(th);
        }

        @Override // uu1.t
        public void onSubscribe(b bVar) {
            DisposableHelper.replace(this, bVar);
        }

        @Override // uu1.t
        public void onSuccess(R r) throws Exception {
            this.parent.innerSuccess(r);
        }
    }

    public ObservableConcatMapSingle$ConcatMapSingleMainObserver(q<? super R> qVar, h<? super T, ? extends u<? extends R>> hVar, int i, ErrorMode errorMode) {
        this.downstream = qVar;
        this.mapper = hVar;
        this.errorMode = errorMode;
        this.queue = new a(i);
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.inner.dispose();
        if (getAndIncrement() == 0) {
            this.queue.clear();
            this.item = null;
        }
    }

    public void drain() throws Exception {
        if (getAndIncrement() != 0) {
            return;
        }
        q<? super R> qVar = this.downstream;
        ErrorMode errorMode = this.errorMode;
        f<T> fVar = this.queue;
        AtomicThrowable atomicThrowable = this.errors;
        int iAddAndGet = 1;
        while (true) {
            if (!this.cancelled) {
                int i = this.state;
                if (atomicThrowable.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i == 0))) {
                    break;
                }
                if (i == 0) {
                    boolean z = this.done;
                    T tPoll = fVar.poll();
                    boolean z2 = tPoll == null;
                    if (z && z2) {
                        Throwable thTerminate = atomicThrowable.terminate();
                        if (thTerminate == null) {
                            qVar.onComplete();
                            return;
                        } else {
                            qVar.onError(thTerminate);
                            return;
                        }
                    }
                    if (!z2) {
                        try {
                            u<? extends R> uVarApply = this.mapper.apply(tPoll);
                            io.reactivex.internal.functions.a.b(uVarApply, "The mapper returned a null SingleSource");
                            u<? extends R> uVar = uVarApply;
                            this.state = 1;
                            uVar.a(this.inner);
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.a(th);
                            this.upstream.dispose();
                            fVar.clear();
                            atomicThrowable.addThrowable(th);
                            qVar.onError(atomicThrowable.terminate());
                            return;
                        }
                    }
                } else if (i == 2) {
                    R r = this.item;
                    this.item = null;
                    qVar.onNext(r);
                    this.state = 0;
                }
            } else {
                fVar.clear();
                this.item = null;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        fVar.clear();
        this.item = null;
        qVar.onError(atomicThrowable.terminate());
    }

    public void innerError(Throwable th) throws Exception {
        if (!this.errors.addThrowable(th)) {
            bv1.a.b(th);
            return;
        }
        if (this.errorMode != ErrorMode.END) {
            this.upstream.dispose();
        }
        this.state = 0;
        drain();
    }

    public void innerSuccess(R r) throws Exception {
        this.item = r;
        this.state = 2;
        drain();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // uu1.q
    public void onComplete() throws Exception {
        this.done = true;
        drain();
    }

    @Override // uu1.q
    public void onError(Throwable th) throws Exception {
        if (!this.errors.addThrowable(th)) {
            bv1.a.b(th);
            return;
        }
        if (this.errorMode == ErrorMode.IMMEDIATE) {
            this.inner.dispose();
        }
        this.done = true;
        drain();
    }

    @Override // uu1.q
    public void onNext(T t) throws Exception {
        this.queue.offer(t);
        drain();
    }

    @Override // uu1.q
    public void onSubscribe(b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
