package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface c<T> {
    void innerComplete();

    void innerError(Throwable th2);

    void innerNext(T t7);
}
