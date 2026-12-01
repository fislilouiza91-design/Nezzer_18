package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;
import uu1.t;
import uu1.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class SingleSubscribeOn$SubscribeOnObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements t<T>, io.reactivex.disposables.b, Runnable {
    private static final long serialVersionUID = 7000911171163930287L;
    final t<? super T> downstream;
    final u<? extends T> source;
    final SequentialDisposable task = new SequentialDisposable();

    public SingleSubscribeOn$SubscribeOnObserver(t<? super T> tVar, u<? extends T> uVar) {
        this.downstream = tVar;
        this.source = uVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        this.task.dispose();
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // uu1.t
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // uu1.t
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // uu1.t
    public void onSuccess(T t7) {
        this.downstream.onSuccess(t7);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.source.a(this);
    }
}
