package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f<T> extends io.reactivex.internal.operators.observable.a<T, T> {
    public final yu1.g<? super T> b;

    public static final class a<T> extends io.reactivex.internal.observers.a<T, T> {
        public final yu1.g<? super T> f;

        public a(uu1.q<? super T> qVar, yu1.g<? super T> gVar) {
            super(qVar);
            this.f = gVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // uu1.q
        public final void onNext(T t) {
            this.a.onNext((Object) t);
            if (this.e == 0) {
                try {
                    this.f.accept(t);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.a(th);
                    this.b.dispose();
                    onError(th);
                }
            }
        }

        @Override // av1.g
        @Nullable
        public final T poll() throws Exception {
            T tPoll = this.c.poll();
            if (tPoll != null) {
                this.f.accept(tPoll);
            }
            return tPoll;
        }
    }

    public f(uu1.l lVar, yu1.g gVar) {
        super(lVar);
        this.b = gVar;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super T> qVar) {
        this.a.subscribe(new a(qVar, this.b));
    }
}
