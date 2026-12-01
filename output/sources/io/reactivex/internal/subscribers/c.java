package io.reactivex.internal.subscribers;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface c<T> {
    void drain();

    void innerComplete(InnerQueuedSubscriber<T> innerQueuedSubscriber);

    void innerError(InnerQueuedSubscriber<T> innerQueuedSubscriber, Throwable th2);

    void innerNext(InnerQueuedSubscriber<T> innerQueuedSubscriber, T t7);
}
