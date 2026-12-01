package uu1;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface t<T> {
    void onError(@NonNull Throwable th2);

    void onSubscribe(@NonNull io.reactivex.disposables.b bVar);

    void onSuccess(@NonNull T t7);
}
