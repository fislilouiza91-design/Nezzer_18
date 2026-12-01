package io.reactivex.internal.operators.flowable;

import android.R;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class FlowableSwitchMap$SwitchMapSubscriber<T, R> extends AtomicInteger implements uu1.g<T>, oz1.d {
    static final FlowableSwitchMap$SwitchMapInnerSubscriber<Object, Object> CANCELLED;
    private static final long serialVersionUID = -3491074160481096299L;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final oz1.c<? super R> downstream;
    final yu1.h<? super T, ? extends oz1.b<? extends R>> mapper;
    volatile long unique;
    oz1.d upstream;
    final AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> active = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();
    final AtomicThrowable error = new AtomicThrowable();

    static {
        FlowableSwitchMap$SwitchMapInnerSubscriber<Object, Object> flowableSwitchMap$SwitchMapInnerSubscriber = new FlowableSwitchMap$SwitchMapInnerSubscriber<>(null, -1L, 1);
        CANCELLED = flowableSwitchMap$SwitchMapInnerSubscriber;
        flowableSwitchMap$SwitchMapInnerSubscriber.cancel();
    }

    public FlowableSwitchMap$SwitchMapSubscriber(oz1.c<? super R> cVar, yu1.h<? super T, ? extends oz1.b<? extends R>> hVar, int i, boolean z) {
        this.downstream = cVar;
        this.mapper = hVar;
        this.bufferSize = i;
        this.delayErrors = z;
    }

    @Override // oz1.d
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        disposeInner();
    }

    public void disposeInner() {
        FlowableSwitchMap$SwitchMapInnerSubscriber<T, R> andSet;
        FlowableSwitchMap$SwitchMapInnerSubscriber<T, R> flowableSwitchMap$SwitchMapInnerSubscriber = this.active.get();
        FlowableSwitchMap$SwitchMapInnerSubscriber<Object, Object> flowableSwitchMap$SwitchMapInnerSubscriber2 = CANCELLED;
        if (flowableSwitchMap$SwitchMapInnerSubscriber == flowableSwitchMap$SwitchMapInnerSubscriber2 || (andSet = this.active.getAndSet((FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>) flowableSwitchMap$SwitchMapInnerSubscriber2)) == flowableSwitchMap$SwitchMapInnerSubscriber2 || andSet == null) {
            return;
        }
        andSet.cancel();
    }

    public void drain() {
        boolean z;
        R.color colorVarPoll;
        if (getAndIncrement() != 0) {
            return;
        }
        oz1.c<? super R> cVar = this.downstream;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            if (this.done) {
                if (this.delayErrors) {
                    if (this.active.get() == null) {
                        if (this.error.get() != null) {
                            cVar.onError(this.error.terminate());
                            return;
                        } else {
                            cVar.onComplete();
                            return;
                        }
                    }
                } else if (this.error.get() != null) {
                    disposeInner();
                    cVar.onError(this.error.terminate());
                    return;
                } else if (this.active.get() == null) {
                    cVar.onComplete();
                    return;
                }
            }
            FlowableSwitchMap$SwitchMapInnerSubscriber<T, R> flowableSwitchMap$SwitchMapInnerSubscriber = this.active.get();
            av1.g<R> gVar = flowableSwitchMap$SwitchMapInnerSubscriber != null ? flowableSwitchMap$SwitchMapInnerSubscriber.queue : null;
            if (gVar != null) {
                if (flowableSwitchMap$SwitchMapInnerSubscriber.done) {
                    if (this.delayErrors) {
                        if (gVar.isEmpty()) {
                            AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> atomicReference = this.active;
                            while (!atomicReference.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber, null) && atomicReference.get() == flowableSwitchMap$SwitchMapInnerSubscriber) {
                            }
                        }
                    } else if (this.error.get() != null) {
                        disposeInner();
                        cVar.onError(this.error.terminate());
                        return;
                    } else if (gVar.isEmpty()) {
                        AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> atomicReference2 = this.active;
                        while (!atomicReference2.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber, null) && atomicReference2.get() == flowableSwitchMap$SwitchMapInnerSubscriber) {
                        }
                    }
                }
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    z = false;
                    if (j2 != j) {
                        if (!this.cancelled) {
                            boolean z2 = flowableSwitchMap$SwitchMapInnerSubscriber.done;
                            try {
                                colorVarPoll = gVar.poll();
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.a(th);
                                flowableSwitchMap$SwitchMapInnerSubscriber.cancel();
                                this.error.addThrowable(th);
                                colorVarPoll = null;
                                z2 = true;
                            }
                            boolean z3 = colorVarPoll == null;
                            if (flowableSwitchMap$SwitchMapInnerSubscriber == this.active.get()) {
                                if (z2) {
                                    if (this.delayErrors) {
                                        if (z3) {
                                            AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> atomicReference3 = this.active;
                                            while (!atomicReference3.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber, null) && atomicReference3.get() == flowableSwitchMap$SwitchMapInnerSubscriber) {
                                            }
                                        }
                                    } else if (this.error.get() != null) {
                                        cVar.onError(this.error.terminate());
                                        return;
                                    } else if (z3) {
                                        AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> atomicReference4 = this.active;
                                        while (!atomicReference4.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber, null) && atomicReference4.get() == flowableSwitchMap$SwitchMapInnerSubscriber) {
                                        }
                                    }
                                }
                                if (z3) {
                                    break;
                                }
                                cVar.onNext(colorVarPoll);
                                j2++;
                            }
                            z = true;
                            break;
                        }
                        return;
                    }
                    break;
                }
                if (j2 != 0 && !this.cancelled) {
                    if (j != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j2);
                    }
                    flowableSwitchMap$SwitchMapInnerSubscriber.get().request(j2);
                }
                if (z) {
                    continue;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        this.active.lazySet(null);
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
        if (this.done || !this.error.addThrowable(th)) {
            bv1.a.b(th);
            return;
        }
        if (!this.delayErrors) {
            disposeInner();
        }
        this.done = true;
        drain();
    }

    @Override // oz1.c
    public void onNext(T t) {
        if (this.done) {
            return;
        }
        long j = this.unique + 1;
        this.unique = j;
        FlowableSwitchMap$SwitchMapInnerSubscriber<T, R> flowableSwitchMap$SwitchMapInnerSubscriber = this.active.get();
        if (flowableSwitchMap$SwitchMapInnerSubscriber != null) {
            flowableSwitchMap$SwitchMapInnerSubscriber.cancel();
        }
        try {
            oz1.b<? extends R> bVarApply = this.mapper.apply(t);
            io.reactivex.internal.functions.a.b(bVarApply, "The publisher returned is null");
            oz1.b<? extends R> bVar = bVarApply;
            FlowableSwitchMap$SwitchMapInnerSubscriber<T, R> flowableSwitchMap$SwitchMapInnerSubscriber2 = new FlowableSwitchMap$SwitchMapInnerSubscriber<>(this, j, this.bufferSize);
            while (true) {
                FlowableSwitchMap$SwitchMapInnerSubscriber<T, R> flowableSwitchMap$SwitchMapInnerSubscriber3 = this.active.get();
                if (flowableSwitchMap$SwitchMapInnerSubscriber3 == CANCELLED) {
                    return;
                }
                AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> atomicReference = this.active;
                do {
                    if (atomicReference.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber3, flowableSwitchMap$SwitchMapInnerSubscriber2)) {
                        bVar.subscribe(flowableSwitchMap$SwitchMapInnerSubscriber2);
                        return;
                    }
                } while (atomicReference.get() == flowableSwitchMap$SwitchMapInnerSubscriber3);
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.a(th);
            this.upstream.cancel();
            onError(th);
        }
    }

    @Override // oz1.c
    public void onSubscribe(oz1.d dVar) {
        if (SubscriptionHelper.validate(this.upstream, dVar)) {
            this.upstream = dVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // oz1.d
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            io.reactivex.internal.util.b.a(this.requested, j);
            if (this.unique == 0) {
                this.upstream.request(Long.MAX_VALUE);
            } else {
                drain();
            }
        }
    }
}
