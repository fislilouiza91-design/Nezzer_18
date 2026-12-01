package t30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements ThreadFactory {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AtomicInteger f68853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f68854b;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-786842946")) {
            return (Thread) iSurgeon.surgeon$dispatch("-786842946", new Object[]{this, runnable});
        }
        Thread thread = new Thread(runnable, this.f68854b + this.f68853a.incrementAndGet());
        f.f("thread created!", null, "name", thread.getName());
        thread.setPriority(5);
        return thread;
    }
}
