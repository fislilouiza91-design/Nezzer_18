package io.reactivex.internal.operators.flowable;

import io.reactivex.annotations.NonNull;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
abstract class FlowableCreate$BaseEmitter<T> extends AtomicLong implements uu1.f<T>, oz1.d {
    private static final long serialVersionUID = 7326289992464377023L;
    final oz1.c<? super T> downstream;
    final SequentialDisposable serial = new SequentialDisposable();

    public FlowableCreate$BaseEmitter(oz1.c<? super T> cVar) {
        this.downstream = cVar;
    }

    @Override // oz1.d
    public final void cancel() {
        this.serial.dispose();
        onUnsubscribed();
    }

    public void complete() {
        if (isCancelled()) {
            return;
        }
        try {
            this.downstream.onComplete();
        } finally {
            this.serial.dispose();
        }
    }

    public boolean error(Throwable th2) {
        if (th2 == null) {
            th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        if (isCancelled()) {
            return false;
        }
        try {
            this.downstream.onError(th2);
            return true;
        } finally {
            this.serial.dispose();
        }
    }

    public final boolean isCancelled() {
        return this.serial.isDisposed();
    }

    @Override // uu1.d
    public void onComplete() {
        complete();
    }

    @Override // uu1.d
    public final void onError(Throwable th2) {
        if (tryOnError(th2)) {
            return;
        }
        bv1.a.b(th2);
    }

    @Override // uu1.d
    public abstract /* synthetic */ void onNext(@NonNull Object obj);

    public void onRequested() {
    }

    public void onUnsubscribed() {
    }

    @Override // oz1.d
    public final void request(long j12) {
        if (SubscriptionHelper.validate(j12)) {
            io.reactivex.internal.util.b.a(this, j12);
            onRequested();
        }
    }

    public final long requested() {
        return get();
    }

    public final uu1.f<T> serialize() {
        return new FlowableCreate$SerializedEmitter(this);
    }

    public final void setCancellable(yu1.f fVar) {
        setDisposable(new CancellableDisposable(fVar));
    }

    public final void setDisposable(io.reactivex.disposables.b bVar) {
        this.serial.update(bVar);
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return getClass().getSimpleName() + "{" + super.toString() + "}";
    }

    public boolean tryOnError(Throwable th2) {
        return error(th2);
    }
}
