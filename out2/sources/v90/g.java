package v90;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import com.aliexpress.android.aeflash.monitor.SafeModeMonitor;
import com.aliexpress.android.aeflash.safemode.exception.FrequentlyCrashException;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.u;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final g a = new g();

    @Nullable
    public static Boolean b;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-362873468")) {
            iSurgeon.surgeon$dispatch("-362873468", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1023201311")) {
            iSurgeon2.surgeon$dispatch("1023201311", new Object[]{a});
        } else if (i.a(b, Boolean.TRUE)) {
            com.aliexpress.module.launcher.monitor.util.a.c("SREMgr", "onInitialize, shouldEnterSafeMode true", new Object[0]);
            try {
                ke.i.u("AE_app_shouldEnterSafeMode", (Map) null);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00eb  */
    public final void b(@NotNull BaseInitApplication baseInitApplication) {
        int iK;
        boolean zBooleanValue;
        boolean zBooleanValue2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-535677444")) {
            iSurgeon.surgeon$dispatch("-535677444", new Object[]{this, baseInitApplication});
            return;
        }
        i.f(baseInitApplication, "application");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2134235846")) {
            iSurgeon2.surgeon$dispatch("2134235846", new Object[]{this, baseInitApplication});
        } else if (u.a(baseInitApplication)) {
            AESreFlash.f.a().f(new AESreFlash.b().a(baseInitApplication).b());
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1453199807")) {
            zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("-1453199807", new Object[]{this, baseInitApplication})).booleanValue();
        } else {
            if (u.a(baseInitApplication)) {
                kv.f fVar = kv.f.a;
                if (fVar.q(baseInitApplication)) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1330339124")) {
                        zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("1330339124", new Object[]{this, baseInitApplication})).booleanValue();
                    } else {
                        try {
                            if (yr0.a.b()) {
                                throw new FrequentlyCrashException("this device is not supported");
                            }
                            fVar.m(new iv.a(), baseInitApplication, fVar.p(baseInitApplication));
                            fVar.i();
                            iK = fVar.k();
                            if (iK >= 2) {
                                try {
                                    fVar.l(baseInitApplication);
                                } catch (Throwable th) {
                                    th = th;
                                    th.printStackTrace();
                                    if (th instanceof FrequentlyCrashException) {
                                        fVar.h(baseInitApplication);
                                        SafeModeMonitor.a.d(iK);
                                        new Handler(Looper.getMainLooper()).postDelayed(new a9.i(1), 2000L);
                                        zBooleanValue = true;
                                    }
                                    if (zBooleanValue) {
                                        zBooleanValue2 = true;
                                    } else {
                                        SafeModeMonitor.a.f();
                                        pv.a.a.b(baseInitApplication);
                                    }
                                    b = Boolean.valueOf(zBooleanValue2);
                                }
                            }
                            fVar.s(baseInitApplication);
                            zBooleanValue = false;
                        } catch (Throwable th2) {
                            th = th2;
                            iK = 0;
                        }
                    }
                    if (zBooleanValue) {
                        zBooleanValue2 = true;
                    }
                }
            } else {
                Objects.toString(x90.b.a.a());
            }
            SafeModeMonitor.a.f();
            pv.a.a.b(baseInitApplication);
        }
        b = Boolean.valueOf(zBooleanValue2);
    }

    public final void c(@NotNull BaseInitApplication baseInitApplication) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "630024930")) {
            iSurgeon.surgeon$dispatch("630024930", new Object[]{this, baseInitApplication});
            return;
        }
        i.f(baseInitApplication, "application");
        lv.i iVar = lv.i.a;
        if (iVar.l(baseInitApplication)) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1062802286")) {
            iSurgeon2.surgeon$dispatch("1062802286", new Object[]{this, baseInitApplication});
        } else {
            iVar.i(baseInitApplication);
        }
        iVar.d(baseInitApplication);
    }

    public final void d(@NotNull BaseInitApplication baseInitApplication) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273833126")) {
            iSurgeon.surgeon$dispatch("273833126", new Object[]{this, baseInitApplication});
            return;
        }
        i.f(baseInitApplication, "application");
        lv.i iVar = lv.i.a;
        if (iVar.l(baseInitApplication)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1062802286")) {
                iSurgeon2.surgeon$dispatch("1062802286", new Object[]{this, baseInitApplication});
            } else {
                iVar.i(baseInitApplication);
            }
            iVar.d(baseInitApplication);
        }
    }
}
