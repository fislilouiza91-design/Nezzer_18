package io.reactivex.internal.operators.mixed;

import av1.f;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oz1.c;
import oz1.d;
import uu1.g;
import uu1.i;
import uu1.j;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableConcatMapMaybe$ConcatMapMaybeSubscriber<T, R> extends AtomicInteger implements g<T>, d {
    static final int STATE_ACTIVE = 1;
    static final int STATE_INACTIVE = 0;
    static final int STATE_RESULT_VALUE = 2;
    private static final long serialVersionUID = -9140123220065488293L;
    volatile boolean cancelled;
    int consumed;
    volatile boolean done;
    final c<? super R> downstream;
    long emitted;
    final ErrorMode errorMode;
    R item;
    final h<? super T, ? extends j<? extends R>> mapper;
    final int prefetch;
    final f<T> queue;
    volatile int state;
    d upstream;
    final AtomicLong requested = new AtomicLong();
    final AtomicThrowable errors = new AtomicThrowable();
    final ConcatMapMaybeObserver<R> inner = new ConcatMapMaybeObserver<>(this);

    public static final class ConcatMapMaybeObserver<R> extends AtomicReference<b> implements i<R> {
        private static final long serialVersionUID = -3051469169682093892L;
        final FlowableConcatMapMaybe$ConcatMapMaybeSubscriber<?, R> parent;

        public ConcatMapMaybeObserver(FlowableConcatMapMaybe$ConcatMapMaybeSubscriber<?, R> flowableConcatMapMaybe$ConcatMapMaybeSubscriber) {
            this.parent = flowableConcatMapMaybe$ConcatMapMaybeSubscriber;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // uu1.i
        public void onComplete() throws Exception {
            this.parent.innerComplete();
        }

        @Override // uu1.i
        public void onError(Throwable th) throws Exception {
            this.parent.innerError(th);
        }

        @Override // uu1.i
        public void onSubscribe(b bVar) {
            DisposableHelper.replace(this, bVar);
        }

        @Override // uu1.i
        public void onSuccess(R r) throws Exception {
            this.parent.innerSuccess(r);
        }
    }

    public FlowableConcatMapMaybe$ConcatMapMaybeSubscriber(c<? super R> cVar, h<? super T, ? extends j<? extends R>> hVar, int i, ErrorMode errorMode) {
        this.downstream = cVar;
        this.mapper = hVar;
        this.prefetch = i;
        this.errorMode = errorMode;
        this.queue = new SpscArrayQueue(i);
    }

    @Override // oz1.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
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
        c<? super R> cVar = this.downstream;
        ErrorMode errorMode = this.errorMode;
        f<T> fVar = this.queue;
        AtomicThrowable atomicThrowable = this.errors;
        AtomicLong atomicLong = this.requested;
        int i = this.prefetch;
        int i2 = i - (i >> 1);
        int iAddAndGet = 1;
        while (true) {
            if (!this.cancelled) {
                int i3 = this.state;
                if (atomicThrowable.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i3 == 0))) {
                    break;
                }
                if (i3 == 0) {
                    boolean z = this.done;
                    T tPoll = fVar.poll();
                    boolean z2 = tPoll == null;
                    if (z && z2) {
                        Throwable thTerminate = atomicThrowable.terminate();
                        if (thTerminate == null) {
                            cVar.onComplete();
                            return;
                        } else {
                            cVar.onError(thTerminate);
                            return;
                        }
                    }
                    if (!z2) {
                        int i4 = this.consumed + 1;
                        if (i4 == i2) {
                            this.consumed = 0;
                            this.upstream.request(i2);
                        } else {
                            this.consumed = i4;
                        }
                        try {
                            j<? extends R> jVarApply = this.mapper.apply(tPoll);
                            a.b(jVarApply, "The mapper returned a null MaybeSource");
                            j<? extends R> jVar = jVarApply;
                            this.state = 1;
                            jVar.a(this.inner);
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.a(th);
                            this.upstream.cancel();
                            fVar.clear();
                            atomicThrowable.addThrowable(th);
                            cVar.onError(atomicThrowable.terminate());
                            return;
                        }
                    }
                } else if (i3 == 2) {
                    long j = this.emitted;
                    if (j != atomicLong.get()) {
                        R r = this.item;
                        this.item = null;
                        cVar.onNext(r);
                        this.emitted = j + 1;
                        this.state = 0;
                    }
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
        cVar.onError(atomicThrowable.terminate());
    }

    public void innerComplete() throws Exception {
        this.state = 0;
        drain();
    }

    public void innerError(Throwable th) throws Exception {
        if (!this.errors.addThrowable(th)) {
            bv1.a.b(th);
            return;
        }
        if (this.errorMode != ErrorMode.END) {
            this.upstream.cancel();
        }
        this.state = 0;
        drain();
    }

    public void innerSuccess(R r) throws Exception {
        this.item = r;
        this.state = 2;
        drain();
    }

    @Override // oz1.c
    public void onComplete() throws Exception {
        this.done = true;
        drain();
    }

    @Override // oz1.c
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

    @Override // oz1.c
    public void onNext(T t) throws Exception {
        if (this.queue.offer(t)) {
            drain();
        } else {
            this.upstream.cancel();
            onError(new MissingBackpressureException("queue full?!"));
        }
    }

    @Override // oz1.c
    public void onSubscribe(d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
            dVar.request(this.prefetch);
        }
    }

    @Override // oz1.d
    public void request(long j) throws Exception {
        io.reactivex.internal.util.b.a(this.requested, j);
        drain();
    }
}
