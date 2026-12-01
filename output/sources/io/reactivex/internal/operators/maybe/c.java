package io.reactivex.internal.operators.maybe;

import av1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface c<T> extends g<T> {
    int consumerIndex();

    void drop();

    T peek();

    int producerIndex();
}
