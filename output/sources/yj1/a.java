package yj1;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface a<V> extends Future<V> {
    void addListener(Runnable runnable, Executor executor);
}
