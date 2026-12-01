package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z<T> extends io.reactivex.internal.operators.observable.a<T, T> {
    public final long b;

    public static final class a<T> implements uu1.q<T>, io.reactivex.disposables.b {
        public final uu1.q<? super T> a;
        public boolean b;
        public io.reactivex.disposables.b c;
        public long d;

        public a(uu1.q<? super T> qVar, long j) {
            this.a = qVar;
            this.d = j;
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
            if (this.b) {
                return;
            }
            this.b = true;
            this.c.dispose();
            this.a.onComplete();
        }

        @Override // uu1.q
        public final void onError(Throwable th) {
            if (this.b) {
                bv1.a.b(th);
                return;
            }
            this.b = true;
            this.c.dispose();
            this.a.onError(th);
        }

        @Override // uu1.q
        public final void onNext(T t) {
            if (this.b) {
                return;
            }
            long j = this.d;
            long j2 = j - 1;
            this.d = j2;
            if (j > 0) {
                boolean z = j2 == 0;
                this.a.onNext(t);
                if (z) {
                    onComplete();
                }
            }
        }

        @Override // uu1.q
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                long j = this.d;
                uu1.q<? super T> qVar = this.a;
                if (j != 0) {
                    qVar.onSubscribe(this);
                    return;
                }
                this.b = true;
                bVar.dispose();
                EmptyDisposable.complete(qVar);
            }
        }
    }

    public z(uu1.o oVar) {
        super(oVar);
        this.b = 1L;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super T> qVar) {
        this.a.subscribe(new a(qVar, this.b));
    }
}
