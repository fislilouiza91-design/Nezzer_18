package t90;

import aa0.v0;
import aa0.x0;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitUGCMTK;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.webview.SimpleWebViewActivity;
import com.aliexpress.sky.user.ui.SkyBaseActivity;
import dh0.p;
import java.util.HashMap;
import kotlin.text.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements Application.ActivityLifecycleCallbacks {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ BaseInitApplication a;

    public g(BaseInitApplication baseInitApplication) {
        this.a = baseInitApplication;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593472251")) {
            iSurgeon.surgeon$dispatch("593472251", new Object[]{this, activity, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        h hVar = h.a;
        h.j(activity);
        h.k(activity);
        h.i();
        if (p.d()) {
            if (h.k.get()) {
                String name = activity.getClass().getName();
                tr0.a.a.D(name);
                if (rr0.e.b(name)) {
                    return;
                }
                hVar.r();
                return;
            }
            return;
        }
        boolean z = activity instanceof SkyBaseActivity;
        Application application = this.a;
        if (z) {
            v0.a.b(application);
            return;
        }
        if (activity instanceof SimpleWebViewActivity) {
            aa0.e.a.init(application);
            return;
        }
        String name2 = activity.getClass().getName();
        x90.b bVar = x90.b.a;
        if (!bVar.h(name2)) {
            String strD = StartupAB.G().D();
            kotlin.jvm.internal.i.e(strD, "getAccsInitBackupValue(...)");
            if (!w.u(strD, name2, false)) {
                return;
            }
        }
        aa0.d.a.a();
        if (bVar.g(name2)) {
            new InitUGCMTK().run(application, (HashMap) null);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-832706392")) {
            iSurgeon.surgeon$dispatch("-832706392", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "431801919")) {
            iSurgeon.surgeon$dispatch("431801919", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
            h.l(activity, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112455978")) {
            iSurgeon.surgeon$dispatch("112455978", new Object[]{this, activity});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        h.l(activity, true);
        x0.a.c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-299899758")) {
            iSurgeon.surgeon$dispatch("-299899758", new Object[]{this, activity, bundle});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
            kotlin.jvm.internal.i.f(bundle, "outState");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-701800000")) {
            iSurgeon.surgeon$dispatch("-701800000", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-910631436")) {
            iSurgeon.surgeon$dispatch("-910631436", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }
}
