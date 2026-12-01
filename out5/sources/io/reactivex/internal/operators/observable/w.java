package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w<T> implements uu1.q<Object> {
    public final ObservableSampleWithObservable$SampleMainObserver<T> a;

    public w(ObservableSampleWithObservable$SampleMainObserver<T> observableSampleWithObservable$SampleMainObserver) {
        this.a = observableSampleWithObservable$SampleMainObserver;
    }

    @Override // uu1.q
    public final void onComplete() {
        this.a.complete();
    }

    @Override // uu1.q
    public final void onError(Throwable th) {
        this.a.error(th);
    }

    @Override // uu1.q
    public final void onNext(Object obj) {
        this.a.run();
    }

    @Override // uu1.q
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        this.a.setOther(bVar);
    }
}
