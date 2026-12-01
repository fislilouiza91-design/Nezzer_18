package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.Functions;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g<T> extends io.reactivex.internal.operators.observable.a<T, T> {
    public final yu1.g<? super T> b;
    public final yu1.g<? super Throwable> c;
    public final Functions.b d;
    public final Functions.b e;

    public static final class a<T> implements uu1.q<T>, io.reactivex.disposables.b {
        public final uu1.q<? super T> a;
        public final yu1.g<? super T> b;
        public final yu1.g<? super Throwable> c;
        public final Functions.b d;
        public final Functions.b e;
        public io.reactivex.disposables.b f;
        public boolean g;

        public a(uu1.q qVar, yu1.g gVar, yu1.g gVar2, Functions.b bVar, Functions.b bVar2) {
            this.a = qVar;
            this.b = gVar;
            this.c = gVar2;
            this.d = bVar;
            this.e = bVar2;
        }

        @Override // io.reactivex.disposables.b
        public final void dispose() {
            this.f.dispose();
        }

        @Override // io.reactivex.disposables.b
        public final boolean isDisposed() {
            return this.f.isDisposed();
        }

        @Override // uu1.q
        public final void onComplete() {
            if (this.g) {
                return;
            }
            try {
                this.d.getClass();
                this.g = true;
                this.a.onComplete();
                try {
                    this.e.getClass();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.a(th);
                    bv1.a.b(th);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                onError(th2);
            }
        }

        @Override // uu1.q
        public final void onError(Throwable th) {
            if (this.g) {
                bv1.a.b(th);
                return;
            }
            this.g = true;
            try {
                this.c.accept(th);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                th = new CompositeException(th, th2);
            }
            this.a.onError(th);
            try {
                this.e.getClass();
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.a(th3);
                bv1.a.b(th3);
            }
        }

        @Override // uu1.q
        public final void onNext(T t) {
            if (this.g) {
                return;
            }
            try {
                this.b.accept(t);
                this.a.onNext(t);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                this.f.dispose();
                onError(th);
            }
        }

        @Override // uu1.q
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.f, bVar)) {
                this.f = bVar;
                this.a.onSubscribe(this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(uu1.l lVar, yu1.g gVar, yu1.g gVar2) {
        super(lVar);
        Functions.b bVar = Functions.c;
        this.b = gVar;
        this.c = gVar2;
        this.d = bVar;
        this.e = bVar;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super T> qVar) {
        this.a.subscribe(new a(qVar, this.b, this.c, this.d, this.e));
    }
}
