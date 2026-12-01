package io.reactivex.internal.operators.observable;

import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableJoin$JoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements io.reactivex.disposables.b, p {
    private static final long serialVersionUID = -6071216598687999801L;
    volatile boolean cancelled;
    final uu1.q<? super R> downstream;
    final yu1.h<? super TLeft, ? extends uu1.o<TLeftEnd>> leftEnd;
    int leftIndex;
    final yu1.c<? super TLeft, ? super TRight, ? extends R> resultSelector;
    final yu1.h<? super TRight, ? extends uu1.o<TRightEnd>> rightEnd;
    int rightIndex;
    static final Integer LEFT_VALUE = 1;
    static final Integer RIGHT_VALUE = 2;
    static final Integer LEFT_CLOSE = 3;
    static final Integer RIGHT_CLOSE = 4;
    final io.reactivex.disposables.a disposables = new io.reactivex.disposables.a();
    final io.reactivex.internal.queue.a<Object> queue = new io.reactivex.internal.queue.a<>(uu1.e.a);
    final Map<Integer, TLeft> lefts = new LinkedHashMap();
    final Map<Integer, TRight> rights = new LinkedHashMap();
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final AtomicInteger active = new AtomicInteger(2);

    public ObservableJoin$JoinDisposable(uu1.q<? super R> qVar, yu1.h<? super TLeft, ? extends uu1.o<TLeftEnd>> hVar, yu1.h<? super TRight, ? extends uu1.o<TRightEnd>> hVar2, yu1.c<? super TLeft, ? super TRight, ? extends R> cVar) {
        this.downstream = qVar;
        this.leftEnd = hVar;
        this.rightEnd = hVar2;
        this.resultSelector = cVar;
    }

    public void cancelAll() {
        this.disposables.dispose();
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        cancelAll();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        io.reactivex.internal.queue.a<?> aVar = this.queue;
        uu1.q<? super R> qVar = this.downstream;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            if (this.error.get() != null) {
                aVar.clear();
                cancelAll();
                errorAll(qVar);
                return;
            }
            boolean z = this.active.get() == 0;
            Integer num = (Integer) aVar.poll();
            boolean z2 = num == null;
            if (z && z2) {
                this.lefts.clear();
                this.rights.clear();
                this.disposables.dispose();
                qVar.onComplete();
                return;
            }
            if (z2) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                Object objPoll = aVar.poll();
                if (num == LEFT_VALUE) {
                    int i = this.leftIndex;
                    this.leftIndex = i + 1;
                    this.lefts.put(Integer.valueOf(i), (TLeft) objPoll);
                    try {
                        uu1.o oVarApply = this.leftEnd.apply(objPoll);
                        io.reactivex.internal.functions.a.b(oVarApply, "The leftEnd returned a null ObservableSource");
                        uu1.o oVar = oVarApply;
                        ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver = new ObservableGroupJoin$LeftRightEndObserver(this, true, i);
                        this.disposables.b(observableGroupJoin$LeftRightEndObserver);
                        oVar.subscribe(observableGroupJoin$LeftRightEndObserver);
                        if (this.error.get() != null) {
                            aVar.clear();
                            cancelAll();
                            errorAll(qVar);
                            return;
                        }
                        Iterator<TRight> it = this.rights.values().iterator();
                        while (it.hasNext()) {
                            try {
                                R rApply = this.resultSelector.apply(objPoll, it.next());
                                io.reactivex.internal.functions.a.b(rApply, "The resultSelector returned a null value");
                                qVar.onNext(rApply);
                            } catch (Throwable th) {
                                fail(th, qVar, aVar);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        fail(th2, qVar, aVar);
                        return;
                    }
                } else if (num == RIGHT_VALUE) {
                    int i2 = this.rightIndex;
                    this.rightIndex = i2 + 1;
                    this.rights.put(Integer.valueOf(i2), (TRight) objPoll);
                    try {
                        uu1.o oVarApply2 = this.rightEnd.apply(objPoll);
                        io.reactivex.internal.functions.a.b(oVarApply2, "The rightEnd returned a null ObservableSource");
                        uu1.o oVar2 = oVarApply2;
                        ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver2 = new ObservableGroupJoin$LeftRightEndObserver(this, false, i2);
                        this.disposables.b(observableGroupJoin$LeftRightEndObserver2);
                        oVar2.subscribe(observableGroupJoin$LeftRightEndObserver2);
                        if (this.error.get() != null) {
                            aVar.clear();
                            cancelAll();
                            errorAll(qVar);
                            return;
                        }
                        Iterator<TLeft> it2 = this.lefts.values().iterator();
                        while (it2.hasNext()) {
                            try {
                                R rApply2 = this.resultSelector.apply(it2.next(), objPoll);
                                io.reactivex.internal.functions.a.b(rApply2, "The resultSelector returned a null value");
                                qVar.onNext(rApply2);
                            } catch (Throwable th3) {
                                fail(th3, qVar, aVar);
                                return;
                            }
                        }
                    } catch (Throwable th4) {
                        fail(th4, qVar, aVar);
                        return;
                    }
                } else if (num == LEFT_CLOSE) {
                    ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver3 = (ObservableGroupJoin$LeftRightEndObserver) objPoll;
                    this.lefts.remove(Integer.valueOf(observableGroupJoin$LeftRightEndObserver3.index));
                    this.disposables.a(observableGroupJoin$LeftRightEndObserver3);
                } else {
                    ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver4 = (ObservableGroupJoin$LeftRightEndObserver) objPoll;
                    this.rights.remove(Integer.valueOf(observableGroupJoin$LeftRightEndObserver4.index));
                    this.disposables.a(observableGroupJoin$LeftRightEndObserver4);
                }
            }
        }
        aVar.clear();
    }

    public void errorAll(uu1.q<?> qVar) {
        Throwable thB = ExceptionHelper.b(this.error);
        this.lefts.clear();
        this.rights.clear();
        qVar.onError(thB);
    }

    public void fail(Throwable th, uu1.q<?> qVar, io.reactivex.internal.queue.a<?> aVar) {
        io.reactivex.exceptions.a.a(th);
        ExceptionHelper.a(this.error, th);
        aVar.clear();
        cancelAll();
        errorAll(qVar);
    }

    @Override // io.reactivex.internal.operators.observable.p
    public void innerClose(boolean z, ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver) {
        synchronized (this) {
            try {
                this.queue.a(z ? LEFT_CLOSE : RIGHT_CLOSE, observableGroupJoin$LeftRightEndObserver);
            } catch (Throwable th) {
                throw th;
            }
        }
        drain();
    }

    @Override // io.reactivex.internal.operators.observable.p
    public void innerCloseError(Throwable th) {
        if (ExceptionHelper.a(this.error, th)) {
            drain();
        } else {
            bv1.a.b(th);
        }
    }

    @Override // io.reactivex.internal.operators.observable.p
    public void innerComplete(ObservableGroupJoin$LeftRightObserver observableGroupJoin$LeftRightObserver) {
        this.disposables.c(observableGroupJoin$LeftRightObserver);
        this.active.decrementAndGet();
        drain();
    }

    @Override // io.reactivex.internal.operators.observable.p
    public void innerError(Throwable th) {
        if (!ExceptionHelper.a(this.error, th)) {
            bv1.a.b(th);
        } else {
            this.active.decrementAndGet();
            drain();
        }
    }

    @Override // io.reactivex.internal.operators.observable.p
    public void innerValue(boolean z, Object obj) {
        synchronized (this) {
            try {
                this.queue.a(z ? LEFT_VALUE : RIGHT_VALUE, obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        drain();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }
}
