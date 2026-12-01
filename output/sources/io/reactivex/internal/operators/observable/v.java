package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface v<T> {
    void complete();

    void error(Throwable th2);

    void next(T t7);

    void replay(ObservableReplay$InnerDisposable<T> observableReplay$InnerDisposable);
}
