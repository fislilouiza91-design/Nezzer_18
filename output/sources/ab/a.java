package ab;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements ThreadFactory {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AtomicLong f478b = new AtomicLong(0);

    public a(int i12) {
        this.f477a = i12;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NotNull
    public final Thread newThread(@NotNull Runnable r6) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2102236077")) {
            return (Thread) iSurgeon.surgeon$dispatch("-2102236077", new Object[]{this, r6});
        }
        i.f(r6, "r");
        Thread thread = new Thread(r6, "search-high-thread-" + this.f478b.incrementAndGet());
        thread.setPriority(this.f477a);
        return thread;
    }
}
