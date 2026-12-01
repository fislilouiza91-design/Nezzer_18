package io.reactivex.internal.operators.maybe;

import io.reactivex.annotations.Nullable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class MaybeMergeArray$ClqSimpleQueue<T> extends ConcurrentLinkedQueue<T> implements c<T> {
    private static final long serialVersionUID = -4025173261791142821L;
    int consumerIndex;
    final AtomicInteger producerIndex = new AtomicInteger();

    @Override // io.reactivex.internal.operators.maybe.c
    public int consumerIndex() {
        return this.consumerIndex;
    }

    @Override // io.reactivex.internal.operators.maybe.c
    public void drop() {
        poll();
    }

    public boolean offer(T t7, T t12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, av1.g
    @Nullable
    public T poll() {
        T t7 = (T) super.poll();
        if (t7 != null) {
            this.consumerIndex++;
        }
        return t7;
    }

    @Override // io.reactivex.internal.operators.maybe.c
    public int producerIndex() {
        return this.producerIndex.get();
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, av1.g
    public boolean offer(T t7) {
        this.producerIndex.getAndIncrement();
        return super.offer(t7);
    }
}
