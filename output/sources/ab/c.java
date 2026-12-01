package ab;

import com.alibaba.aliexpress.android.search.core.utils.thread.Priority;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d61.f;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f482a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ThreadPoolExecutor f483b;

    static {
        int i12 = f.f50935d + 1;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i12, i12, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a(Priority.HIGH.getValue()));
        threadPoolExecutor.prestartCoreThread();
        f483b = threadPoolExecutor;
    }

    public final void a(@NotNull Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1319954987")) {
            iSurgeon.surgeon$dispatch("1319954987", new Object[]{this, runnable});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1928212753")) {
            iSurgeon2.surgeon$dispatch("1928212753", new Object[]{this, runnable, Priority.HIGH});
        } else {
            f483b.execute(runnable);
        }
    }
}
