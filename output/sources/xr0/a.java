package xr0;

import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dh0.q;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f73328a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicInteger f73329b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f73330c = -1;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "259896197")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("259896197", new Object[]{this})).booleanValue();
        }
        if (f73330c == -1) {
            f73330c = SystemClock.uptimeMillis();
        }
        return f73329b.get() == 0;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141290821")) {
            iSurgeon.surgeon$dispatch("-2141290821", new Object[]{this});
        } else {
            f73329b.incrementAndGet();
        }
    }

    public final void c(@NotNull String name) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744584687")) {
            iSurgeon.surgeon$dispatch("-744584687", new Object[]{this, name});
            return;
        }
        i.f(name, "name");
        if (f73330c > 0) {
            q.f51348b.b(Long.valueOf(SystemClock.uptimeMillis() - f73330c), i.l("_waiting", name));
        }
        f73329b.decrementAndGet();
    }
}
