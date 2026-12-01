package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y<T> implements uu1.q<T> {
    public final ObservableSequenceEqualSingle$EqualCoordinator<T> a;
    public final io.reactivex.internal.queue.a<T> b;
    public final int c;
    public volatile boolean d;
    public Throwable e;

    public y(ObservableSequenceEqualSingle$EqualCoordinator<T> observableSequenceEqualSingle$EqualCoordinator, int i, int i2) {
        this.a = observableSequenceEqualSingle$EqualCoordinator;
        this.c = i;
        this.b = new io.reactivex.internal.queue.a<>(i2);
    }

    @Override // uu1.q
    public final void onComplete() {
        this.d = true;
        this.a.drain();
    }

    @Override // uu1.q
    public final void onError(Throwable th) {
        this.e = th;
        this.d = true;
        this.a.drain();
    }

    @Override // uu1.q
    public final void onNext(T t) {
        this.b.offer(t);
        this.a.drain();
    }

    @Override // uu1.q
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        this.a.setDisposable(bVar, this.c);
    }
}
