package io.reactivex.internal.subscriptions;

import av1.d;
import io.reactivex.annotations.Nullable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BasicIntQueueSubscription<T> extends AtomicInteger implements d<T> {
    private static final long serialVersionUID = -6671519529404341862L;

    public abstract /* synthetic */ void cancel();

    public abstract /* synthetic */ void clear();

    public abstract /* synthetic */ boolean isEmpty();

    @Override // av1.g
    public final boolean offer(T t7) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Nullable
    public abstract /* synthetic */ Object poll() throws Exception;

    public abstract /* synthetic */ void request(long j12);

    public abstract /* synthetic */ int requestFusion(int i12);

    public final boolean offer(T t7, T t12) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
