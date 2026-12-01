package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    @NonNull
    public static b a(@NonNull Runnable runnable) {
        return new RunnableDisposable(runnable);
    }
}
