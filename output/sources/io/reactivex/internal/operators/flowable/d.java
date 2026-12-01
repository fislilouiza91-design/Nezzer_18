package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d<T> implements oz1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final oz1.c<? super T> f56124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f56125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f56126c;

    public d(T t7, oz1.c<? super T> cVar) {
        this.f56125b = t7;
        this.f56124a = cVar;
    }

    @Override // oz1.d
    public final void cancel() {
    }

    @Override // oz1.d
    public final void request(long j12) {
        if (j12 <= 0 || this.f56126c) {
            return;
        }
        this.f56126c = true;
        T t7 = this.f56125b;
        oz1.c<? super T> cVar = this.f56124a;
        cVar.onNext(t7);
        cVar.onComplete();
    }
}
