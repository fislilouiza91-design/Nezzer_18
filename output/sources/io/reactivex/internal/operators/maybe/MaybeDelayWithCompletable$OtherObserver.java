package io.reactivex.internal.operators.maybe;

import com.google.android.play.core.splitinstall.internal.b1;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import uu1.i;
import uu1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class MaybeDelayWithCompletable$OtherObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements uu1.b, io.reactivex.disposables.b {
    private static final long serialVersionUID = 703409937383992161L;
    final i<? super T> downstream;
    final j<T> source;

    public MaybeDelayWithCompletable$OtherObserver(i<? super T> iVar, j<T> jVar) {
        this.downstream = iVar;
        this.source = jVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // uu1.b
    public void onComplete() {
        this.source.a(new b1(this, this.downstream));
    }

    @Override // uu1.b
    public void onError(Throwable th2) {
        this.downstream.onError(th2);
    }

    @Override // uu1.b
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.downstream.onSubscribe(this);
        }
    }
}
