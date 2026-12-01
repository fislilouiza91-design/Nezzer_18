package iq;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {
    <T> Future<T> a(Callable<T> callable);

    Future<?> b(Runnable runnable);
}
