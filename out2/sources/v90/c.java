package v90;

import android.app.Application;
import com.alibaba.aliexpresshd.android.PushAppLifeCycleManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.common.util.m;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.utils.l;
import dh.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements BaseApplication.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();
    public static boolean b;
    public static boolean c;

    public final void onApplicationEnterBackground(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1957170418")) {
            iSurgeon.surgeon$dispatch("-1957170418", new Object[]{this, application});
            return;
        }
        l.e("ApplicationLifeCycleDelegate", "onApplicationEnterBackground", new Object[0]);
        if (!b) {
            b = true;
        }
        com.aliexpress.framework.base.g.g().onApplicationEnterBackground(application);
        jb0.a.t().a();
        com.aliexpress.app.util.b.a.b();
        m.a();
        gg0.h.d(false);
        b.a.a();
        com.alibaba.aliexpress.painter.cache.dns.a.g().n();
        t51.c.a().c();
        if (!StartupAB.G().k() && application != null) {
            s90.l.a.b(application);
        }
        if (com.aliexpress.component.monitor.launch.a.a.c()) {
            PushAppLifeCycleManager.a().c(application);
        }
    }

    public final void onApplicationEnterForeground(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972386397")) {
            iSurgeon.surgeon$dispatch("-1972386397", new Object[]{this, application});
            return;
        }
        l.e("ApplicationLifeCycleDelegate", "onApplicationEnterForeground", new Object[0]);
        com.aliexpress.framework.base.g.g().onApplicationEnterForeground(application);
        eu0.f.a();
        if (b) {
            IGlobalHouyiFacadeService iGlobalHouyiFacadeService = (IGlobalHouyiFacadeService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
            if (iGlobalHouyiFacadeService != null) {
                iGlobalHouyiFacadeService.asyncFetchData(null);
            }
            if (((za0.g) k.d(za0.g.class)).v()) {
                com.alibaba.aliexpresshd.home.splash.d.r();
            }
            i.b();
        }
        if (!c) {
            j61.a.i(application);
            c = true;
        }
        if (!StartupAB.G().k()) {
            if ((StartupAB.G().U() ? b : true) && application != null) {
                s90.l.a.a(application);
            }
        }
        if (com.aliexpress.component.monitor.launch.a.a.c()) {
            PushAppLifeCycleManager.a().d(application);
        }
    }
}
