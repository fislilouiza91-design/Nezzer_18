package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ReentrantLock f59437a = new ReentrantLock();

    public b(int i12) {
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.k
    public void lock() {
        this.f59437a.lock();
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.k
    public final void unlock() {
        this.f59437a.unlock();
    }
}
