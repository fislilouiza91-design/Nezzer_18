package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k<T> extends io.reactivex.internal.operators.observable.a<T, T> {
    public final yu1.i<? super T> b;

    public static final class a<T> extends io.reactivex.internal.observers.a<T, T> {
        public final yu1.i<? super T> f;

        public a(uu1.q<? super T> qVar, yu1.i<? super T> iVar) {
            super(qVar);
            this.f = iVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // uu1.q
        public final void onNext(T t) {
            int i = this.e;
            uu1.q<? super R> qVar = this.a;
            if (i != 0) {
                qVar.onNext(null);
                return;
            }
            try {
                if (this.f.test(t)) {
                    qVar.onNext((Object) t);
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                this.b.dispose();
                onError(th);
            }
        }

        @Override // av1.g
        @Nullable
        public final T poll() throws Exception {
            T tPoll;
            do {
                tPoll = this.c.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.f.test(tPoll));
            return tPoll;
        }
    }

    public k(uu1.l lVar, yu1.i iVar) {
        super(lVar);
        this.b = iVar;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super T> qVar) {
        this.a.subscribe(new a(qVar, this.b));
    }
}
