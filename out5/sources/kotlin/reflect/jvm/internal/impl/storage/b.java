package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class b implements k {

    @NotNull
    public final ReentrantLock a = new ReentrantLock();

    public b(int i) {
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.k
    public void lock() {
        this.a.lock();
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.k
    public final void unlock() {
        this.a.unlock();
    }
}
