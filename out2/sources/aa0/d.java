package aa0;

import android.os.Process;
import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.config.EnvConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements qr0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "667120587")) {
            iSurgeon.surgeon$dispatch("667120587", new Object[0]);
        } else {
            Process.setThreadPriority(-2);
            a.init();
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-963070360")) {
            iSurgeon.surgeon$dispatch("-963070360", new Object[]{this});
        } else if (c.compareAndSet(false, true)) {
            com.aliexpress.module.launcher.monitor.util.a.b("AccsAgooInit", "initAsync", new Object[0]);
            Thread thread = new Thread(new c(0));
            thread.setName("init_accs_agoo_thread");
            thread.start();
        }
    }

    public final void init() {
        EnvConfig envConfigValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1621572422")) {
            iSurgeon.surgeon$dispatch("1621572422", new Object[]{this});
            return;
        }
        if (b.compareAndSet(false, true)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "674954336");
            tr0.f fVar = tr0.f.a;
            if (zSupport) {
                envConfigValueOf = (EnvConfig) iSurgeon2.surgeon$dispatch("674954336", new Object[]{this});
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-731361009") ? ((Boolean) iSurgeon3.surgeon$dispatch("-731361009", new Object[]{this})).booleanValue() : fVar.v()) {
                    envConfigValueOf = EnvConfig.valueOf(0);
                    kotlin.jvm.internal.i.e(envConfigValueOf, "valueOf(...)");
                } else {
                    envConfigValueOf = EnvConfig.ONLINE;
                }
            }
            AEApp aEApp = com.aidc.immortal.a.a;
            String strB = wa0.a.b();
            ISurgeon iSurgeon4 = $surgeonFlag;
            com.alibaba.aliexpress.gundam.init.a.a(envConfigValueOf, aEApp, strB, InstrumentAPI.support(iSurgeon4, "-731361009") ? ((Boolean) iSurgeon4.surgeon$dispatch("-731361009", new Object[]{this})).booleanValue() : fVar.v());
            com.aliexpress.module.launcher.monitor.util.a.b("AccsAgooInit", androidx.credentials.e.b(SystemClock.elapsedRealtime() - jElapsedRealtime, "init cost: "), new Object[0]);
        }
    }
}
