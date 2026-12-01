package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e<T> extends io.reactivex.internal.operators.flowable.a<T, T> {
    public final yu1.i<? super T> c;

    public static final class a<T> extends io.reactivex.internal.subscribers.a<T, T> {
        public final yu1.i<? super T> f;

        public a(av1.a<? super T> aVar, yu1.i<? super T> iVar) {
            super(aVar);
            this.f = iVar;
        }

        @Override // oz1.c
        public final void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.b.request(1L);
        }

        @Override // av1.g
        @Nullable
        public final T poll() throws Exception {
            av1.d<T> dVar = this.c;
            while (true) {
                T tPoll = dVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (this.f.test(tPoll)) {
                    return tPoll;
                }
                if (this.e == 2) {
                    dVar.request(1L);
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // av1.a
        public final boolean tryOnNext(T t) {
            if (this.d) {
                return false;
            }
            int i = this.e;
            av1.a<? super R> aVar = this.a;
            if (i != 0) {
                return aVar.tryOnNext(null);
            }
            try {
                return this.f.test(t) && aVar.tryOnNext((Object) t);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                this.b.cancel();
                onError(th);
                return true;
            }
        }
    }

    public static final class b<T> extends io.reactivex.internal.subscribers.b<T, T> implements av1.a<T> {
        public final yu1.i<? super T> f;

        public b(uu1.g gVar, yu1.i iVar) {
            super(gVar);
            this.f = iVar;
        }

        @Override // oz1.c
        public final void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.b.request(1L);
        }

        @Override // av1.g
        @Nullable
        public final T poll() throws Exception {
            av1.d<T> dVar = this.c;
            while (true) {
                T tPoll = dVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (this.f.test(tPoll)) {
                    return tPoll;
                }
                if (this.e == 2) {
                    dVar.request(1L);
                }
            }
        }

        @Override // av1.a
        public final boolean tryOnNext(T t) {
            if (this.d) {
                return false;
            }
            int i = this.e;
            uu1.g gVar = this.a;
            if (i != 0) {
                gVar.onNext(null);
                return true;
            }
            try {
                boolean zTest = this.f.test(t);
                if (zTest) {
                    gVar.onNext(t);
                }
                return zTest;
            } catch (Throwable th) {
                io.reactivex.exceptions.a.a(th);
                this.b.cancel();
                onError(th);
                return true;
            }
        }
    }

    public e(uu1.e<T> eVar, yu1.i<? super T> iVar) {
        super(eVar);
        this.c = iVar;
    }

    @Override // uu1.e
    public final void c(uu1.g gVar) {
        boolean z = gVar instanceof av1.a;
        yu1.i<? super T> iVar = this.c;
        uu1.e<T> eVar = this.b;
        if (z) {
            eVar.b(new a((av1.a) gVar, iVar));
        } else {
            eVar.b(new b(gVar, iVar));
        }
    }
}
