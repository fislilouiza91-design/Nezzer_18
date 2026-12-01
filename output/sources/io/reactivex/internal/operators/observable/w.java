package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w<T> implements uu1.q<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableSampleWithObservable$SampleMainObserver<T> f56300a;

    public w(ObservableSampleWithObservable$SampleMainObserver<T> observableSampleWithObservable$SampleMainObserver) {
        this.f56300a = observableSampleWithObservable$SampleMainObserver;
    }

    @Override // uu1.q
    public final void onComplete() {
        this.f56300a.complete();
    }

    @Override // uu1.q
    public final void onError(Throwable th2) {
        this.f56300a.error(th2);
    }

    @Override // uu1.q
    public final void onNext(Object obj) {
        this.f56300a.run();
    }

    @Override // uu1.q
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        this.f56300a.setOther(bVar);
    }
}
