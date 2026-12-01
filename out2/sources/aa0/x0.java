package aa0;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.webview.service.IWebviewService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x0 implements qr0.p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final x0 a = new x0();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    public static kotlin.l a(d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1755102779")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("1755102779", new Object[]{eVar});
        }
        y.f.a().getClass();
        y.f.b(c1.b.d("wv_main_config", "commonwv-data"));
        a.b();
        return kotlin.l.a;
    }

    public final void b() {
        IWebviewService serviceInstance;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433952751")) {
            iSurgeon.surgeon$dispatch("-433952751", new Object[]{this});
        } else if (b.compareAndSet(false, true) && (serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IWebviewService.class)) != null) {
            serviceInstance.initUCLib();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1743482790")) {
            iSurgeon.surgeon$dispatch("-1743482790", new Object[]{this});
        } else if (StartupAB.G().d0() && c.compareAndSet(false, true)) {
            d61.e.b().c(new w0(0), (d61.b) null, d61.d.a.d);
        }
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309421365")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1309421365", new Object[]{this})).booleanValue();
        }
        if (!dh0.a.a()) {
            return true;
        }
        com.alibaba.aliexpress.featuremanager.p.a aVar = com.alibaba.aliexpress.featuremanager.p.n;
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        kotlin.jvm.internal.i.e(baseInitApplication, "getContext(...)");
        return aVar.a(baseInitApplication).k("ucSo");
    }

    public final void init(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1810059346")) {
            iSurgeon.surgeon$dispatch("-1810059346", new Object[]{this, application});
            return;
        }
        if (StartupAB.G().d0()) {
            return;
        }
        if (!dh0.a.a() || d()) {
            System.out.println((Object) "UcCoreInit, apk or Uc has installed, just init uc lib");
            b();
        } else {
            System.out.println((Object) "UcCoreInit, aab and Uc not installed, initMuise first");
            m.d("UcCoreInit");
            b();
        }
    }
}
