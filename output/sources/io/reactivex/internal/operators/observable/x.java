package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x<T> implements uu1.q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableSequenceEqual$EqualCoordinator<T> f56301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.reactivex.internal.queue.a<T> f56302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f56304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Throwable f56305e;

    public x(ObservableSequenceEqual$EqualCoordinator<T> observableSequenceEqual$EqualCoordinator, int i12, int i13) {
        this.f56301a = observableSequenceEqual$EqualCoordinator;
        this.f56303c = i12;
        this.f56302b = new io.reactivex.internal.queue.a<>(i13);
    }

    @Override // uu1.q
    public final void onComplete() {
        this.f56304d = true;
        this.f56301a.drain();
    }

    @Override // uu1.q
    public final void onError(Throwable th2) {
        this.f56305e = th2;
        this.f56304d = true;
        this.f56301a.drain();
    }

    @Override // uu1.q
    public final void onNext(T t7) {
        this.f56302b.offer(t7);
        this.f56301a.drain();
    }

    @Override // uu1.q
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        this.f56301a.setDisposable(bVar, this.f56303c);
    }
}
