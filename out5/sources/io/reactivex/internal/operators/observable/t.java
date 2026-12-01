package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.Functions;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t<T> extends io.reactivex.internal.operators.observable.a<T, T> {
    public final Functions.f b;

    public static final class a<T> implements uu1.q<T>, io.reactivex.disposables.b {
        public final uu1.q<? super T> a;
        public final Functions.f b;
        public io.reactivex.disposables.b c;

        public a(uu1.q qVar, Functions.f fVar) {
            this.a = qVar;
            this.b = fVar;
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            this.c.dispose();
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // uu1.q
        public final void onComplete() {
            this.a.onComplete();
        }

        @Override // uu1.q
        public final void onError(Throwable th) {
            uu1.q<? super T> qVar = this.a;
            try {
                Serializable serializable = this.b.a;
                if (serializable != null) {
                    qVar.onNext(serializable);
                    qVar.onComplete();
                } else {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th);
                    qVar.onError(nullPointerException);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                qVar.onError(new CompositeException(th, th2));
            }
        }

        @Override // uu1.q
        public final void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // uu1.q
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.onSubscribe(this);
            }
        }
    }

    public t(ObservableCreate observableCreate, Functions.f fVar) {
        super(observableCreate);
        this.b = fVar;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super T> qVar) {
        this.a.subscribe(new a(qVar, this.b));
    }
}
