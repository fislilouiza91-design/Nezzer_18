package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.f;
import java.util.concurrent.atomic.AtomicReference;
import uu1.t;
import uu1.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class SingleDelayWithSingle$OtherObserver<T, U> extends AtomicReference<io.reactivex.disposables.b> implements t<U>, io.reactivex.disposables.b {
    private static final long serialVersionUID = -8565274649390031272L;
    final t<? super T> downstream;
    final u<T> source;

    public SingleDelayWithSingle$OtherObserver(t<? super T> tVar, u<T> uVar) {
        this.downstream = tVar;
        this.source = uVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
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
        if (DisposableHelper.setOnce(this, bVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // uu1.t
    public void onSuccess(U u12) {
        this.source.a(new f(this, this.downstream));
    }
}
