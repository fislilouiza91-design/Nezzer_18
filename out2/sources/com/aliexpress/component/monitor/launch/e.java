package com.aliexpress.component.monitor.launch;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import cd0.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.service.utils.t;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.processor.launcher.PageList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static volatile String l = "COLD";
    public final long a;
    public long c;
    public boolean d;
    public boolean e;

    @Nullable
    public d i;
    public final long b = System.currentTimeMillis();

    @NotNull
    public String f = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public String g = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public final g h = new g();

    @NotNull
    public final AtomicBoolean j = new AtomicBoolean(false);
    public boolean k = true;

    public e(long j) {
        this.a = j;
    }

    public static void g(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-20566349")) {
            iSurgeon.surgeon$dispatch("-20566349", new Object[]{str, activity});
            return;
        }
        a aVar = a.a;
        i.e(str, "currentPageName");
        aVar.b(activity, SecExceptionCode.SEC_ERROR_ATLAS_ENC_NO_MEMORY, str);
    }

    public static void h(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004127572")) {
            iSurgeon.surgeon$dispatch("1004127572", new Object[]{str, activity});
        } else {
            a.a.b(activity, SecExceptionCode.SEC_ERROR_ATLAS_ENC_NO_MEMORY, str);
        }
    }

    @Override // com.aliexpress.component.monitor.launch.f
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797216887")) {
            iSurgeon.surgeon$dispatch("-1797216887", new Object[]{this});
        } else {
            this.h.b(g.b.i(), j());
        }
    }

    @Override // com.aliexpress.component.monitor.launch.f
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1384218329")) {
            iSurgeon.surgeon$dispatch("1384218329", new Object[]{this});
        } else {
            this.h.b(g.b.h(), j());
        }
    }

    @Override // com.aliexpress.component.monitor.launch.f
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-904335134")) {
            iSurgeon.surgeon$dispatch("-904335134", new Object[]{this});
        } else {
            this.h.b(g.b.j(), j());
        }
    }

    @Override // com.aliexpress.component.monitor.launch.f
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798456640")) {
            iSurgeon.surgeon$dispatch("1798456640", new Object[]{this});
        } else {
            this.h.b(g.b.g(), j());
        }
    }

    @Override // com.aliexpress.component.monitor.launch.f
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "962997521")) {
            iSurgeon.surgeon$dispatch("962997521", new Object[]{this});
        } else {
            this.h.c(System.currentTimeMillis() - j(), SystemClock.uptimeMillis() - j(), 0L, g.b.f());
        }
    }

    @Override // com.aliexpress.component.monitor.launch.f
    public final void f(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142977806")) {
            iSurgeon.surgeon$dispatch("2142977806", new Object[]{this, str, Integer.valueOf(i)});
            return;
        }
        i.f(str, "pageName");
        String strR = !w.E(this.f) ? w.R(this.f) : this.f;
        String strR2 = !w.E(this.g) ? w.R(this.g) : this.g;
        StringBuilder sb = new StringBuilder("onApmPageLoaded, interactive, isFirstFullPage: ");
        sb.append(this.k);
        sb.append(", launcherActivityName: ");
        com.lazada.msg.ui.component.translationpanel.i.b(sb, this.f, ", simpleLauncherActivityName: ", strR, ", currentActivityName: ");
        com.lazada.msg.ui.component.translationpanel.i.b(sb, this.g, ", simpleCurrentActivityName: ", strR2, ", pageName: ");
        sb.append(str);
        com.aliexpress.module.launcher.monitor.util.a.e("AppLauncherProcessor", sb.toString(), new Object[0]);
        if (!this.k || !str.equals(this.f)) {
            if (this.k && str.equals(this.g)) {
                com.aliexpress.module.launcher.monitor.util.a.c("AppLauncherProcessor", i.l(this.g, "onApmPageLoaded, NODE_LAUNCH_OTHER_PAGE_LOADED, currentActivityName: "), new Object[0]);
                a.a.b(null, SecExceptionCode.SEC_ERROR_ATLAS_ENC_NO_ATLAS_DATA, this.g);
                return;
            }
            return;
        }
        g.a aVar = g.b;
        String strK = aVar.k();
        g gVar = this.h;
        gVar.a(strK, strR);
        gVar.b(aVar.e(), j());
        com.aliexpress.module.launcher.monitor.util.a.b("AppLauncherProcessor", i.l(this.f, "onApmPageLoaded, NODE_LAUNCH_HOME_PAGE_LOADED, launcherActivityName: "), new Object[0]);
        a.a.b(null, 1006, this.f);
        this.k = false;
    }

    public final long i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1871147040") ? ((Long) iSurgeon.surgeon$dispatch("-1871147040", new Object[]{this})).longValue() : this.b;
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1399359781") ? ((Long) iSurgeon.surgeon$dispatch("1399359781", new Object[]{this})).longValue() : SystemClock.uptimeMillis() - this.c;
    }

    public final boolean k(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1434447080") ? ((Boolean) iSurgeon.surgeon$dispatch("-1434447080", new Object[]{this, activity})).booleanValue() : i.a(c.a(activity), this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    public final void l(@Nullable Activity activity, @Nullable Intent intent) {
        ?? A;
        int i;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1148465261")) {
            iSurgeon.surgeon$dispatch("-1148465261", new Object[]{this, activity, intent});
            return;
        }
        String strA = c.a(activity);
        String dataString = intent == null ? null : intent.getDataString();
        if (!this.d) {
            long j = this.a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "366901743");
            AppLauncherMonitor appLauncherMonitor = AppLauncherMonitor.a;
            if (zSupport) {
                A = ((Boolean) iSurgeon2.surgeon$dispatch("366901743", new Object[]{this, activity})).booleanValue();
            } else {
                A = i.a(activity != null ? activity.getClass().getName() : null, appLauncherMonitor.d());
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1121248632")) {
                iSurgeon3.surgeon$dispatch("1121248632", new Object[]{this, Long.valueOf(j), dataString, strA, Boolean.valueOf((boolean) A)});
                i = 0;
            } else {
                AppLauncherDispatcher.a.g(this);
                i = 0;
                i = 0;
                this.c = "COLD".equals(l) ? appLauncherMonitor.c() : SystemClock.uptimeMillis();
                appLauncherMonitor.b();
                appLauncherMonitor.c();
                g gVar = this.h;
                g.a aVar = g.b;
                String str = dataString;
                gVar.a(aVar.m(), Long.valueOf(this.b));
                this.h.a(aVar.c(), Integer.valueOf(l.equals("COLD") ? 1 : 2));
                this.h.a(aVar.o(), Integer.valueOf(GlobalStats.isFirstInstall ? 1 : 0));
                this.h.a(aVar.b(), Integer.valueOf(i.a(GlobalStats.installType, "UPDATE") ? 1 : 0));
                this.h.a(aVar.l(), Long.valueOf(j));
                this.h.a(aVar.p(), Integer.valueOf((int) A));
                g gVar2 = this.h;
                String strD = aVar.d();
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1809030438")) {
                    zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-1809030438", new Object[]{this})).booleanValue();
                } else {
                    zBooleanValue = appLauncherMonitor.a() == null;
                }
                gVar2.a(strD, Integer.valueOf(zBooleanValue ? 1 : 2));
                this.h.a(aVar.a(), strA == null ? "null" : strA);
                h.a.j(this.b);
                if (!(str == null || w.E(str))) {
                    this.h.a(aVar.n(), str);
                }
                d dVar = this.i;
                if (dVar != null) {
                    dVar.b();
                }
            }
            if ("COLD".equals(l) && i.a(strA, GlobalStats.lastTopActivity)) {
                i.e(strA, "currentPageName");
                this.f = strA;
            }
            if ("COLD".equals(l)) {
                a aVar2 = a.a;
                i.e(strA, "currentPageName");
                aVar2.b(activity, AkInvokeException.CODE_IO_EXCEPTION, strA);
                DeviceEvaluateManager deviceEvaluateManager = DeviceEvaluateManager.a;
                com.aliexpress.module.launcher.monitor.util.a.e("AppLauncherProcessor", i.l(Integer.valueOf(deviceEvaluateManager.b()), "DeviceEvaluateManager.deviceLevel: "), new Object[i]);
                if (t.c && d.d.a(strA)) {
                    this.j.compareAndSet(i, true);
                } else {
                    new Handler(Looper.getMainLooper()).postDelayed(new androidx.fragment.app.i(strA, activity, 2), deviceEvaluateManager.b() == 0 ? 2500L : 5000L);
                }
            }
            l = "HOT";
            this.d = true;
        } else if (t.c && this.j.get()) {
            this.j.set(false);
            com.aliexpress.module.launcher.monitor.util.a.c("AppLauncherProcessor", "onActivityCreated, (Http)Dispatcher case, fixPageLoadBackupLogic true", new Object[0]);
            new Handler(Looper.getMainLooper()).postDelayed(new com.aliexpress.android.aesearch.recommend.module.jarvis.c(strA, activity, 1), DeviceEvaluateManager.a.b() == 0 ? 5000L : 8000L);
        }
        if (TextUtils.isEmpty(this.f) && (PageList.isWhiteListEmpty() || PageList.inWhiteList(strA))) {
            i.e(strA, "currentPageName");
            this.f = strA;
        }
        i.e(strA, "currentPageName");
        this.g = strA;
    }

    public final void m(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-613692923")) {
            iSurgeon.surgeon$dispatch("-613692923", new Object[]{this, activity});
        } else if (k(activity)) {
            com.aliexpress.module.launcher.monitor.util.a.c("AppLauncherProcessor", "onActivityDestroyed, stopProcessor", new Object[0]);
            q();
        }
    }

    public final void n(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1234470343")) {
            iSurgeon.surgeon$dispatch("1234470343", new Object[]{this, activity});
            return;
        }
        if (!k(activity) || this.e) {
            return;
        }
        this.e = true;
        d dVar = this.i;
        if (dVar == null) {
            return;
        }
        dVar.c();
    }

    public final void o(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211382929")) {
            iSurgeon.surgeon$dispatch("211382929", new Object[]{this, activity});
        } else if (k(activity)) {
            com.aliexpress.module.launcher.monitor.util.a.c("AppLauncherProcessor", "onActivityStopped, stopProcessor", new Object[0]);
            q();
        }
    }

    public final void p(@NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1105812882")) {
            iSurgeon.surgeon$dispatch("1105812882", new Object[]{this, dVar});
        } else {
            this.i = dVar;
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1400388466")) {
            iSurgeon.surgeon$dispatch("-1400388466", new Object[]{this});
            return;
        }
        AppLauncherDispatcher.a.i(this);
        d dVar = this.i;
        if (dVar == null) {
            return;
        }
        dVar.a();
    }
}
