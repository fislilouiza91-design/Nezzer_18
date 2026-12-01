package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r<T, U> extends io.reactivex.internal.operators.observable.a<T, U> {
    public final yu1.h<? super T, ? extends U> b;

    public static final class a<T, U> extends io.reactivex.internal.observers.a<T, U> {
        public final yu1.h<? super T, ? extends U> f;

        public a(uu1.q<? super U> qVar, yu1.h<? super T, ? extends U> hVar) {
            super(qVar);
            this.f = hVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // uu1.q
        public final void onNext(T t) {
            if (this.d) {
                return;
            }
            int i = this.e;
            uu1.q<? super R> qVar = this.a;
            if (i != 0) {
                qVar.onNext(null);
                return;
            }
            try {
                U uApply = this.f.apply(t);
                io.reactivex.internal.functions.a.b(uApply, "The mapper function returned a null value.");
                qVar.onNext((Object) uApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                this.b.dispose();
                onError(th);
            }
        }

        @Override // av1.g
        @Nullable
        public final U poll() throws Exception {
            T tPoll = this.c.poll();
            if (tPoll == null) {
                return null;
            }
            U uApply = this.f.apply(tPoll);
            io.reactivex.internal.functions.a.b(uApply, "The mapper function returned a null value.");
            return uApply;
        }
    }

    public r(uu1.l lVar, yu1.h hVar) {
        super(lVar);
        this.b = hVar;
    }

    @Override // uu1.l
    public final void j(uu1.q<? super U> qVar) {
        this.a.subscribe(new a(qVar, this.b));
    }
}
