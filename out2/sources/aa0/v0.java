package aa0;

import android.app.Application;
import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.aaid.init.AutoInitHelper;
import com.huawei.hms.utils.HMSPackageManager;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v0 implements qr0.o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final v0 a = new v0();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public static void c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502625200")) {
            iSurgeon.surgeon$dispatch("1502625200", new Object[]{application});
        } else {
            HMSPackageManager.getInstance(application);
        }
    }

    public final void a(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "793437217")) {
            iSurgeon.surgeon$dispatch("793437217", new Object[]{this, application});
        } else {
            b(application);
        }
    }

    public final void b(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833247163")) {
            iSurgeon.surgeon$dispatch("1833247163", new Object[]{this, application});
            return;
        }
        kotlin.jvm.internal.i.f(application, "app");
        if (b.compareAndSet(false, true)) {
            new Thread(new u0(application, 0)).start();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (rl1.d.class) {
                com.huawei.agconnect.core.a.f.e(application);
            }
            com.aliexpress.module.launcher.monitor.util.a.b("ThirdSDKInit", androidx.credentials.e.b(SystemClock.elapsedRealtime() - jElapsedRealtime, "initHuawei, AGConnectInstance.initialize cost: "), new Object[0]);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            AutoInitHelper.doAutoInit(application);
            com.aliexpress.module.launcher.monitor.util.a.b("ThirdSDKInit", androidx.credentials.e.b(SystemClock.elapsedRealtime() - jElapsedRealtime2, "initHuawei, AutoInitHelper.doAutoInit cost: "), new Object[0]);
        }
    }
}
