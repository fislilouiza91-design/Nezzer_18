package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class ObservableSkipLast$SkipLastObserver<T> extends ArrayDeque<T> implements uu1.q<T>, io.reactivex.disposables.b {
    private static final long serialVersionUID = -3807491841935125653L;
    final uu1.q<? super T> downstream;
    final int skip;
    io.reactivex.disposables.b upstream;

    public ObservableSkipLast$SkipLastObserver(uu1.q<? super T> qVar, int i12) {
        super(i12);
        this.downstream = qVar;
        this.skip = i12;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        this.upstream.dispose();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override // uu1.q
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // uu1.q
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // uu1.q
    public void onNext(T t7) {
        if (this.skip == size()) {
            this.downstream.onNext(poll());
        }
        offer(t7);
    }

    @Override // uu1.q
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }
}
