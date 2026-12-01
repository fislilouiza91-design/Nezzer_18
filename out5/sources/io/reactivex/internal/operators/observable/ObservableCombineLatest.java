package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ObservableCombineLatest<T, R> extends uu1.l<R> {
    public final uu1.o<? extends T>[] a;
    public final yu1.h<? super Object[], ? extends R> b;
    public final int c;
    public final boolean d = true;

    public static final class CombinerObserver<T, R> extends AtomicReference<io.reactivex.disposables.b> implements uu1.q<T> {
        private static final long serialVersionUID = -4823716997131257941L;
        final int index;
        final LatestCoordinator<T, R> parent;

        public CombinerObserver(LatestCoordinator<T, R> latestCoordinator, int i) {
            this.parent = latestCoordinator;
            this.index = i;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // uu1.q
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }

        @Override // uu1.q
        public void onError(Throwable th) {
            this.parent.innerError(this.index, th);
        }

        @Override // uu1.q
        public void onNext(T t) {
            this.parent.innerNext(this.index, t);
        }

        @Override // uu1.q
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public static final class LatestCoordinator<T, R> extends AtomicInteger implements io.reactivex.disposables.b {
        private static final long serialVersionUID = 8567835998786448817L;
        int active;
        volatile boolean cancelled;
        final yu1.h<? super Object[], ? extends R> combiner;
        int complete;
        final boolean delayError;
        volatile boolean done;
        final uu1.q<? super R> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        Object[] latest;
        final CombinerObserver<T, R>[] observers;
        final io.reactivex.internal.queue.a<Object[]> queue;

        public LatestCoordinator(uu1.q<? super R> qVar, yu1.h<? super Object[], ? extends R> hVar, int i, int i2, boolean z) {
            this.downstream = qVar;
            this.combiner = hVar;
            this.delayError = z;
            this.latest = new Object[i];
            CombinerObserver<T, R>[] combinerObserverArr = new CombinerObserver[i];
            for (int i3 = 0; i3 < i; i3++) {
                combinerObserverArr[i3] = new CombinerObserver<>(this, i3);
            }
            this.observers = combinerObserverArr;
            this.queue = new io.reactivex.internal.queue.a<>(i2);
        }

        public void cancelSources() {
            for (CombinerObserver<T, R> combinerObserver : this.observers) {
                combinerObserver.dispose();
            }
        }

        public void clear(io.reactivex.internal.queue.a<?> aVar) {
            synchronized (this) {
                this.latest = null;
            }
            aVar.clear();
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            cancelSources();
            if (getAndIncrement() == 0) {
                clear(this.queue);
            }
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.internal.queue.a<Object[]> aVar = this.queue;
            uu1.q<? super R> qVar = this.downstream;
            boolean z = this.delayError;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                if (!z && this.errors.get() != null) {
                    cancelSources();
                    clear(aVar);
                    qVar.onError(this.errors.terminate());
                    return;
                }
                boolean z2 = this.done;
                Object[] objArrPoll = aVar.poll();
                boolean z3 = objArrPoll == null;
                if (z2 && z3) {
                    clear(aVar);
                    Throwable thTerminate = this.errors.terminate();
                    if (thTerminate == null) {
                        qVar.onComplete();
                        return;
                    } else {
                        qVar.onError(thTerminate);
                        return;
                    }
                }
                if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rApply = this.combiner.apply(objArrPoll);
                        io.reactivex.internal.functions.a.b(rApply, "The combiner returned a null value");
                        qVar.onNext(rApply);
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.a(th);
                        this.errors.addThrowable(th);
                        cancelSources();
                        clear(aVar);
                        qVar.onError(this.errors.terminate());
                        return;
                    }
                }
            }
            clear(aVar);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x001b A[Catch: all -> 0x0007, TryCatch #0 {all -> 0x0007, blocks: (B:3:0x0001, B:5:0x0005, B:9:0x0009, B:14:0x0013, B:17:0x001d, B:16:0x001b), top: B:24:0x0001 }] */
        public void innerComplete(int i) {
            synchronized (this) {
                try {
                    Object[] objArr = this.latest;
                    if (objArr == null) {
                        return;
                    }
                    boolean z = objArr[i] == null;
                    if (z) {
                        this.done = true;
                    } else {
                        int i2 = this.complete + 1;
                        this.complete = i2;
                        if (i2 == objArr.length) {
                            this.done = true;
                        }
                    }
                    if (z) {
                        cancelSources();
                    }
                    drain();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0027 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:7:0x000e, B:9:0x0012, B:13:0x0016, B:18:0x001f, B:21:0x0029, B:20:0x0027), top: B:31:0x000e }] */
        public void innerError(int i, Throwable th) {
            if (!this.errors.addThrowable(th)) {
                bv1.a.b(th);
                return;
            }
            boolean z = true;
            if (this.delayError) {
                synchronized (this) {
                    try {
                        Object[] objArr = this.latest;
                        if (objArr == null) {
                            return;
                        }
                        boolean z2 = objArr[i] == null;
                        if (z2) {
                            this.done = true;
                        } else {
                            int i2 = this.complete + 1;
                            this.complete = i2;
                            if (i2 == objArr.length) {
                                this.done = true;
                            }
                        }
                        z = z2;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z) {
                cancelSources();
            }
            drain();
        }

        public void innerNext(int i, T t) {
            boolean z;
            synchronized (this) {
                try {
                    Object[] objArr = this.latest;
                    if (objArr == null) {
                        return;
                    }
                    Object obj = objArr[i];
                    int i2 = this.active;
                    if (obj == null) {
                        i2++;
                        this.active = i2;
                    }
                    objArr[i] = t;
                    if (i2 == objArr.length) {
                        this.queue.offer((Object[]) objArr.clone());
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        drain();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(uu1.o<? extends T>[] oVarArr) {
            CombinerObserver<T, R>[] combinerObserverArr = this.observers;
            int length = combinerObserverArr.length;
            this.downstream.onSubscribe(this);
            for (int i = 0; i < length && !this.done && !this.cancelled; i++) {
                oVarArr[i].subscribe(combinerObserverArr[i]);
            }
        }
    }

    public ObservableCombineLatest(uu1.o[] oVarArr, yu1.h hVar, int i) {
        this.a = oVarArr;
        this.b = hVar;
        this.c = i;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super R> qVar) {
        uu1.o<? extends T>[] oVarArr = this.a;
        oVarArr.getClass();
        int length = oVarArr.length;
        if (length == 0) {
            EmptyDisposable.complete(qVar);
        } else {
            new LatestCoordinator(qVar, this.b, length, this.c, this.d).subscribe(oVarArr);
        }
    }
}
