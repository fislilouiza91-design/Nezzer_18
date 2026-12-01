package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class CompletableDoFinally$DoFinallyObserver extends AtomicInteger implements uu1.b, io.reactivex.disposables.b {
    private static final long serialVersionUID = 4109457741734051389L;
    final uu1.b downstream;
    final yu1.a onFinally;
    io.reactivex.disposables.b upstream;

    public CompletableDoFinally$DoFinallyObserver(uu1.b bVar, yu1.a aVar) {
        this.downstream = bVar;
        this.onFinally = aVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        this.upstream.dispose();
        runFinally();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override // uu1.b
    public void onComplete() {
        this.downstream.onComplete();
        runFinally();
    }

    @Override // uu1.b
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
        runFinally();
    }

    @Override // uu1.b
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.upstream, bVar)) {
            this.upstream = bVar;
            this.downstream.onSubscribe(this);
        }
    }

    public void runFinally() {
        if (compareAndSet(0, 1)) {
            try {
                this.onFinally.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.a(th2);
                bv1.a.b(th2);
            }
        }
    }
}
