package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f<T> extends uu1.e<T> {
    public final uu1.l<T> b;

    public static final class a<T> implements uu1.q<T>, oz1.d {
        public final uu1.g a;
        public io.reactivex.disposables.b b;

        public a(uu1.g gVar) {
            this.a = gVar;
        }

        @Override // oz1.d
        public final void cancel() {
            this.b.dispose();
        }

        @Override // uu1.q
        public final void onComplete() {
            this.a.onComplete();
        }

        @Override // uu1.q
        public final void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // uu1.q
        public final void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // uu1.q
        public final void onSubscribe(io.reactivex.disposables.b bVar) {
            this.b = bVar;
            this.a.onSubscribe(this);
        }

        @Override // oz1.d
        public final void request(long j) {
        }
    }

    public f(uu1.l<T> lVar) {
        this.b = lVar;
    }

    @Override // uu1.e
    public final void c(uu1.g gVar) {
        this.b.subscribe(new a(gVar));
    }
}
