package s7;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f67990a = new AtomicInteger(0);

    @JvmOverloads
    public a() {
    }

    @Override // java.util.concurrent.ThreadFactory
    @NotNull
    public final Thread newThread(@NotNull Runnable r6) {
        i.g(r6, "r");
        Thread thread = new Thread(r6);
        thread.setPriority(5);
        thread.setName("MegaKit-" + this.f67990a.incrementAndGet());
        return thread;
    }
}
