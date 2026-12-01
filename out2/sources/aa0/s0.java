package aa0;

import android.app.Application;
import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.middletier.IMiddleTierGenericComponent;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s0 implements qr0.k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final s0 a = new s0();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean d = new AtomicBoolean(false);

    public final void a(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-479607649")) {
            iSurgeon.surgeon$dispatch("-479607649", new Object[]{this, application});
            return;
        }
        kotlin.jvm.internal.i.f(application, "app");
        if (b.compareAndSet(false, true)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                SecurityGuardManager.getInstance(application);
            } catch (SecException unused) {
            }
            com.aliexpress.module.launcher.monitor.util.a.d("SecurityManagerInit", "init SecurityGuardManager, cost: %s", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)});
        }
    }

    public final void b(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "725869956")) {
            iSurgeon.surgeon$dispatch("725869956", new Object[]{this, application});
        } else if (c.compareAndSet(false, true)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                SecurityGuardManager.getInstance(application).getUMIDComp();
            } catch (SecException unused) {
            }
            com.aliexpress.module.launcher.monitor.util.a.d("SecurityManagerInit", "init getUMIDComp, cost: %s", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)});
        }
    }

    public final void c(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1799667960")) {
            iSurgeon.surgeon$dispatch("-1799667960", new Object[]{this, application});
        } else if (d.compareAndSet(false, true)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                SecurityGuardManager.getInstance(application).getInterface(IMiddleTierGenericComponent.class);
            } catch (SecException unused) {
            }
            com.aliexpress.module.launcher.monitor.util.a.d("SecurityManagerInit", "init IMiddleTierGenericComponent, cost: %s", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)});
        }
    }
}
