package io.reactivex.internal.subscriptions;

import av1.d;
import io.reactivex.annotations.Nullable;
import java.util.concurrent.atomic.AtomicInteger;
import oz1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements d<T> {
    static final int CANCELLED = 2;
    static final int NO_REQUEST = 0;
    static final int REQUESTED = 1;
    private static final long serialVersionUID = -3830916580126663321L;
    final c<? super T> subscriber;
    final T value;

    public ScalarSubscription(c<? super T> cVar, T t7) {
        this.subscriber = cVar;
        this.value = t7;
    }

    @Override // oz1.d
    public void cancel() {
        lazySet(2);
    }

    @Override // av1.g
    public void clear() {
        lazySet(1);
    }

    public boolean isCancelled() {
        return get() == 2;
    }

    @Override // av1.g
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // av1.g
    public boolean offer(T t7) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // av1.g
    @Nullable
    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.value;
    }

    @Override // oz1.d
    public void request(long j12) {
        if (SubscriptionHelper.validate(j12) && compareAndSet(0, 1)) {
            c<? super T> cVar = this.subscriber;
            cVar.onNext(this.value);
            if (get() != 2) {
                cVar.onComplete();
            }
        }
    }

    @Override // av1.c
    public int requestFusion(int i12) {
        return i12 & 1;
    }

    public boolean offer(T t7, T t12) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
