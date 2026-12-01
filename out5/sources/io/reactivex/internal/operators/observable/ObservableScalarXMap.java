package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ObservableScalarXMap {

    public static final class ScalarDisposable<T> extends AtomicInteger implements av1.b<T>, Runnable {
        static final int FUSED = 1;
        static final int ON_COMPLETE = 3;
        static final int ON_NEXT = 2;
        static final int START = 0;
        private static final long serialVersionUID = 3880992722410194083L;
        final uu1.q<? super T> observer;
        final T value;

        public ScalarDisposable(uu1.q<? super T> qVar, T t) {
            this.observer = qVar;
            this.value = t;
        }

        @Override // av1.g
        public void clear() {
            lazySet(3);
        }

        @Override // io.reactivex.disposables.b
        public void dispose() {
            set(3);
        }

        @Override // io.reactivex.disposables.b
        public boolean isDisposed() {
            return get() == 3;
        }

        @Override // av1.g
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // av1.g
        public boolean offer(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // av1.g
        @Nullable
        public T poll() throws Exception {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.value;
        }

        @Override // av1.c
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.observer.onNext(this.value);
                if (get() == 2) {
                    lazySet(3);
                    this.observer.onComplete();
                }
            }
        }

        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException("Should not be called!");
        }
    }

    public static final class a<T, R> extends uu1.l<R> {
        public final T a;
        public final yu1.h<? super T, ? extends uu1.o<? extends R>> b;

        public a(T t, yu1.h<? super T, ? extends uu1.o<? extends R>> hVar) {
            this.a = t;
            this.b = hVar;
        }

        @Override // uu1.l
        public final void j(uu1.q<? super R> qVar) {
            try {
                uu1.o<? extends R> oVarApply = this.b.apply(this.a);
                io.reactivex.internal.functions.a.b(oVarApply, "The mapper returned a null ObservableSource");
                uu1.o<? extends R> oVar = oVarApply;
                if (!(oVar instanceof Callable)) {
                    oVar.subscribe(qVar);
                    return;
                }
                try {
                    Object objCall = ((Callable) oVar).call();
                    if (objCall == null) {
                        EmptyDisposable.complete(qVar);
                        return;
                    }
                    ScalarDisposable scalarDisposable = new ScalarDisposable(qVar, objCall);
                    qVar.onSubscribe(scalarDisposable);
                    scalarDisposable.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.a(th);
                    EmptyDisposable.error(th, qVar);
                }
            } catch (Throwable th2) {
                EmptyDisposable.error(th2, qVar);
            }
        }
    }

    public static boolean a(uu1.q qVar, yu1.h hVar, uu1.o oVar) {
        if (!(oVar instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) oVar).call();
            if (objCall == null) {
                EmptyDisposable.complete((uu1.q<?>) qVar);
                return true;
            }
            try {
                Object objApply = hVar.apply(objCall);
                io.reactivex.internal.functions.a.b(objApply, "The mapper returned a null ObservableSource");
                uu1.o oVar2 = (uu1.o) objApply;
                if (!(oVar2 instanceof Callable)) {
                    oVar2.subscribe(qVar);
                    return true;
                }
                try {
                    Object objCall2 = ((Callable) oVar2).call();
                    if (objCall2 == null) {
                        EmptyDisposable.complete((uu1.q<?>) qVar);
                        return true;
                    }
                    ScalarDisposable scalarDisposable = new ScalarDisposable(qVar, objCall2);
                    qVar.onSubscribe(scalarDisposable);
                    scalarDisposable.run();
                    return true;
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.a(th);
                    EmptyDisposable.error(th, (uu1.q<?>) qVar);
                    return true;
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                EmptyDisposable.error(th2, (uu1.q<?>) qVar);
                return true;
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.a(th3);
            EmptyDisposable.error(th3, (uu1.q<?>) qVar);
            return true;
        }
    }
}
