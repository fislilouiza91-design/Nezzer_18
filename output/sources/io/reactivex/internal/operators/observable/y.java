package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y<T> implements uu1.q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableSequenceEqualSingle$EqualCoordinator<T> f56306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.reactivex.internal.queue.a<T> f56307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f56309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Throwable f56310e;

    public y(ObservableSequenceEqualSingle$EqualCoordinator<T> observableSequenceEqualSingle$EqualCoordinator, int i12, int i13) {
        this.f56306a = observableSequenceEqualSingle$EqualCoordinator;
        this.f56308c = i12;
        this.f56307b = new io.reactivex.internal.queue.a<>(i13);
    }

    @Override // uu1.q
    public final void onComplete() {
        this.f56309d = true;
        this.f56306a.drain();
    }

    @Override // uu1.q
    public final void onError(Throwable th2) {
        this.f56310e = th2;
        this.f56309d = true;
        this.f56306a.drain();
    }

    @Override // uu1.q
    public final void onNext(T t7) {
        this.f56307b.offer(t7);
        this.f56306a.drain();
    }

    @Override // uu1.q
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        this.f56306a.setDisposable(bVar, this.f56308c);
    }
}
