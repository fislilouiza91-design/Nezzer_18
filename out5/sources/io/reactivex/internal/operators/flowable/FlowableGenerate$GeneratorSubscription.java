package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableGenerate$GeneratorSubscription<T, S> extends AtomicLong implements uu1.d<T>, oz1.d {
    private static final long serialVersionUID = 7565982551505011832L;
    volatile boolean cancelled;
    final yu1.g<? super S> disposeState;
    final oz1.c<? super T> downstream;
    final yu1.c<S, ? super uu1.d<T>, S> generator;
    boolean hasNext;
    S state;
    boolean terminate;

    public FlowableGenerate$GeneratorSubscription(oz1.c<? super T> cVar, yu1.c<S, ? super uu1.d<T>, S> cVar2, yu1.g<? super S> gVar, S s) {
        this.downstream = cVar;
        this.generator = cVar2;
        this.disposeState = gVar;
        this.state = s;
    }

    private void dispose(S s) {
        try {
            this.disposeState.accept(s);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.a(th);
            bv1.a.b(th);
        }
    }

    @Override // oz1.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        if (io.reactivex.internal.util.b.a(this, 1L) == 0) {
            S s = this.state;
            this.state = null;
            dispose(s);
        }
    }

    @Override // uu1.d
    public void onComplete() {
        if (this.terminate) {
            return;
        }
        this.terminate = true;
        this.downstream.onComplete();
    }

    @Override // uu1.d
    public void onError(Throwable th) {
        if (this.terminate) {
            bv1.a.b(th);
            return;
        }
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        this.terminate = true;
        this.downstream.onError(th);
    }

    @Override // uu1.d
    public void onNext(T t) {
        if (this.terminate) {
            return;
        }
        if (this.hasNext) {
            onError(new IllegalStateException("onNext already called in this generate turn"));
        } else if (t == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        } else {
            this.hasNext = true;
            this.downstream.onNext(t);
        }
    }

    @Override // oz1.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j) && io.reactivex.internal.util.b.a(this, j) == 0) {
            S sApply = this.state;
            yu1.c<S, ? super uu1.d<T>, S> cVar = this.generator;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        j = get();
                        if (j2 == j) {
                            break;
                        }
                    } else {
                        if (this.cancelled) {
                            this.state = null;
                            dispose(sApply);
                            return;
                        }
                        this.hasNext = false;
                        try {
                            sApply = cVar.apply(sApply, this);
                            if (this.terminate) {
                                this.cancelled = true;
                                this.state = null;
                                dispose(sApply);
                                return;
                            }
                            j2++;
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.a(th);
                            this.cancelled = true;
                            this.state = null;
                            onError(th);
                            dispose(sApply);
                            return;
                        }
                    }
                }
                this.state = sApply;
                j = addAndGet(-j2);
            } while (j != 0);
        }
    }
}
