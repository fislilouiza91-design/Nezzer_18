package uu1;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface d<T> {
    void onComplete();

    void onError(@NonNull Throwable th2);

    void onNext(@NonNull T t7);
}
