package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s<T> extends io.reactivex.internal.operators.observable.a<T, T> {
    public final yu1.h<? super Throwable, ? extends uu1.o<? extends T>> b;

    public static final class a<T> implements uu1.q<T> {
        public final uu1.q<? super T> a;
        public final yu1.h<? super Throwable, ? extends uu1.o<? extends T>> b;
        public final SequentialDisposable c = new SequentialDisposable();
        public boolean d;
        public boolean e;

        public a(uu1.q qVar, yu1.h hVar) {
            this.a = qVar;
            this.b = hVar;
        }

        @Override // uu1.q
        public final void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.d = true;
            this.a.onComplete();
        }

        @Override // uu1.q
        public final void onError(Throwable th) {
            boolean z = this.d;
            uu1.q<? super T> qVar = this.a;
            if (z) {
                if (this.e) {
                    bv1.a.b(th);
                    return;
                } else {
                    qVar.onError(th);
                    return;
                }
            }
            this.d = true;
            try {
                uu1.o<? extends T> oVarApply = this.b.apply(th);
                if (oVarApply != null) {
                    oVarApply.subscribe(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th);
                qVar.onError(nullPointerException);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                qVar.onError(new CompositeException(th, th2));
            }
        }

        @Override // uu1.q
        public final void onNext(T t) {
            if (this.e) {
                return;
            }
            this.a.onNext(t);
        }

        @Override // uu1.q
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            this.c.replace(bVar);
        }
    }

    public s(uu1.l lVar, yu1.h hVar) {
        super(lVar);
        this.b = hVar;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super T> qVar) {
        a aVar = new a(qVar, this.b);
        qVar.onSubscribe(aVar.c);
        this.a.subscribe(aVar);
    }
}
