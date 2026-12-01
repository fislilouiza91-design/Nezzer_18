package io.reactivex.internal.operators.maybe;

import io.reactivex.annotations.Nullable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
final class MaybeMergeArray$MpscFillOnceSimpleQueue<T> extends AtomicReferenceArray<T> implements c<T> {
    private static final long serialVersionUID = -7969063454040569579L;
    int consumerIndex;
    final AtomicInteger producerIndex;

    public MaybeMergeArray$MpscFillOnceSimpleQueue(int i12) {
        super(i12);
        this.producerIndex = new AtomicInteger();
    }

    @Override // av1.g
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // io.reactivex.internal.operators.maybe.c
    public int consumerIndex() {
        return this.consumerIndex;
    }

    @Override // io.reactivex.internal.operators.maybe.c
    public void drop() {
        int i12 = this.consumerIndex;
        lazySet(i12, null);
        this.consumerIndex = i12 + 1;
    }

    @Override // av1.g
    public boolean isEmpty() {
        return this.consumerIndex == producerIndex();
    }

    @Override // av1.g
    public boolean offer(T t7) {
        io.reactivex.internal.functions.a.b(t7, "value is null");
        int andIncrement = this.producerIndex.getAndIncrement();
        if (andIncrement >= length()) {
            return false;
        }
        lazySet(andIncrement, t7);
        return true;
    }

    @Override // io.reactivex.internal.operators.maybe.c
    public T peek() {
        int i12 = this.consumerIndex;
        if (i12 == length()) {
            return null;
        }
        return get(i12);
    }

    @Override // av1.g
    @Nullable
    public T poll() {
        int i12 = this.consumerIndex;
        if (i12 == length()) {
            return null;
        }
        AtomicInteger atomicInteger = this.producerIndex;
        do {
            T t7 = get(i12);
            if (t7 != null) {
                this.consumerIndex = i12 + 1;
                lazySet(i12, null);
                return t7;
            }
        } while (atomicInteger.get() != i12);
        return null;
    }

    @Override // io.reactivex.internal.operators.maybe.c
    public int producerIndex() {
        return this.producerIndex.get();
    }

    public boolean offer(T t7, T t12) {
        throw new UnsupportedOperationException();
    }
}
