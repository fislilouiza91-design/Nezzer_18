package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface l<T> {
    void complete();

    void error(Throwable th2);

    void next(T t7);

    void replay(FlowableReplay$InnerSubscription<T> flowableReplay$InnerSubscription);
}
