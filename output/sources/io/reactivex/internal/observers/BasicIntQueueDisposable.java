package io.reactivex.internal.observers;

import io.reactivex.annotations.Nullable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements av1.b<T> {
    private static final long serialVersionUID = -1001730202384742097L;

    @Override // av1.g
    public abstract /* synthetic */ void clear();

    @Override // io.reactivex.disposables.b
    public abstract /* synthetic */ void dispose();

    @Override // io.reactivex.disposables.b
    public abstract /* synthetic */ boolean isDisposed();

    @Override // av1.g
    public abstract /* synthetic */ boolean isEmpty();

    @Override // av1.g
    public final boolean offer(T t7) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override // av1.g
    @Nullable
    public abstract /* synthetic */ Object poll() throws Exception;

    @Override // av1.c
    public abstract /* synthetic */ int requestFusion(int i12);

    public final boolean offer(T t7, T t12) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
