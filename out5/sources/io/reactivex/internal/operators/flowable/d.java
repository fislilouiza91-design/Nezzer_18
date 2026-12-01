package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d<T> implements oz1.d {
    public final oz1.c<? super T> a;
    public final T b;
    public boolean c;

    public d(T t, oz1.c<? super T> cVar) {
        this.b = t;
        this.a = cVar;
    }

    @Override // oz1.d
    public final void cancel() {
    }

    @Override // oz1.d
    public final void request(long j) {
        if (j <= 0 || this.c) {
            return;
        }
        this.c = true;
        T t = this.b;
        oz1.c<? super T> cVar = this.a;
        cVar.onNext(t);
        cVar.onComplete();
    }
}
