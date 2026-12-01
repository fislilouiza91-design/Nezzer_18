package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e0<T, B> extends io.reactivex.observers.b<B> {
    public final ObservableWindowBoundary$WindowBoundaryMainObserver<T, B> b;
    public boolean c;

    public e0(ObservableWindowBoundary$WindowBoundaryMainObserver<T, B> observableWindowBoundary$WindowBoundaryMainObserver) {
        this.b = observableWindowBoundary$WindowBoundaryMainObserver;
    }

    @Override // uu1.q
    public final void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.innerComplete();
    }

    @Override // uu1.q
    public final void onError(Throwable th) {
        if (this.c) {
            bv1.a.b(th);
        } else {
            this.c = true;
            this.b.innerError(th);
        }
    }

    @Override // uu1.q
    public final void onNext(B b) {
        if (this.c) {
            return;
        }
        this.b.innerNext();
    }
}
