package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i<T, U> extends io.reactivex.internal.operators.flowable.a<T, U> {
    public final yu1.h<? super T, ? extends U> c;

    public static final class a<T, U> extends io.reactivex.internal.subscribers.a<T, U> {
        public final yu1.h<? super T, ? extends U> f;

        public a(av1.a<? super U> aVar, yu1.h<? super T, ? extends U> hVar) {
            super(aVar);
            this.f = hVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // oz1.c
        public final void onNext(T t) {
            if (this.d) {
                return;
            }
            int i = this.e;
            av1.a<? super R> aVar = this.a;
            if (i != 0) {
                aVar.onNext(null);
                return;
            }
            try {
                U uApply = this.f.apply(t);
                io.reactivex.internal.functions.a.b(uApply, "The mapper function returned a null value.");
                aVar.onNext((Object) uApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                this.b.cancel();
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

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // av1.a
        public final boolean tryOnNext(T t) {
            if (this.d) {
                return false;
            }
            try {
                U uApply = this.f.apply(t);
                io.reactivex.internal.functions.a.b(uApply, "The mapper function returned a null value.");
                return this.a.tryOnNext((Object) uApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                this.b.cancel();
                onError(th);
                return true;
            }
        }
    }

    public static final class b<T, U> extends io.reactivex.internal.subscribers.b<T, U> {
        public final yu1.h<? super T, ? extends U> f;

        public b(uu1.g gVar, yu1.h hVar) {
            super(gVar);
            this.f = hVar;
        }

        @Override // oz1.c
        public final void onNext(T t) {
            if (this.d) {
                return;
            }
            int i = this.e;
            uu1.g gVar = this.a;
            if (i != 0) {
                gVar.onNext(null);
                return;
            }
            try {
                U uApply = this.f.apply(t);
                io.reactivex.internal.functions.a.b(uApply, "The mapper function returned a null value.");
                gVar.onNext(uApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                this.b.cancel();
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

    public i(uu1.e<T> eVar, yu1.h<? super T, ? extends U> hVar) {
        super(eVar);
        this.c = hVar;
    }

    @Override // uu1.e
    public final void c(uu1.g gVar) {
        boolean z = gVar instanceof av1.a;
        yu1.h<? super T, ? extends U> hVar = this.c;
        uu1.e<T> eVar = this.b;
        if (z) {
            eVar.b(new a((av1.a) gVar, hVar));
        } else {
            eVar.b(new b(gVar, hVar));
        }
    }
}
