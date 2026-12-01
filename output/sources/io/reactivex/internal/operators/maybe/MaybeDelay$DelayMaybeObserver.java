package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import uu1.i;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class MaybeDelay$DelayMaybeObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements i<T>, io.reactivex.disposables.b, Runnable {
    private static final long serialVersionUID = 5566860102500855068L;
    final long delay;
    final i<? super T> downstream;
    Throwable error;
    final r scheduler;
    final TimeUnit unit;
    T value;

    public MaybeDelay$DelayMaybeObserver(i<? super T> iVar, long j12, TimeUnit timeUnit, r rVar) {
        this.downstream = iVar;
        this.delay = j12;
        this.unit = timeUnit;
        this.scheduler = rVar;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // uu1.i
    public void onComplete() {
        schedule();
    }

    @Override // uu1.i
    public void onError(Throwable th2) {
        this.error = th2;
        schedule();
    }

    @Override // uu1.i
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // uu1.i
    public void onSuccess(T t7) {
        this.value = t7;
        schedule();
    }

    @Override // java.lang.Runnable
    public void run() {
        Throwable th2 = this.error;
        if (th2 != null) {
            this.downstream.onError(th2);
            return;
        }
        T t7 = this.value;
        if (t7 != null) {
            this.downstream.onSuccess(t7);
        } else {
            this.downstream.onComplete();
        }
    }

    public void schedule() {
        DisposableHelper.replace(this, this.scheduler.d(this, this.delay, this.unit));
    }
}
