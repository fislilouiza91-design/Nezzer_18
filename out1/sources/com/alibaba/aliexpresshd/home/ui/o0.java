package com.alibaba.aliexpresshd.home.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import androidx.p004work.WorkRequest;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.safemode.SafemodeActivity;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.android.moduleaisku.data.repo.AISkuRepoImpl;
import com.aliexpress.android.order.ui.widget.tip.OrderActionTipScheduler;
import com.aliexpress.framework.inject.traffic.ITrafficDIService;
import com.aliexpress.module.cart.engine.CartPersistenceService;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.push.service.IPushService;
import com.aliexpress.module.update.service.IUpdateService;
import java.util.HashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final o0 f8537a = new o0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Handler f8538b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final d0 f8539c;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.alibaba.aliexpresshd.home.ui.d0] */
    static {
        final int i10 = 0;
        f8539c = new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.d0
            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        o0.a();
                        break;
                    case 1:
                        SafemodeActivity.k();
                        break;
                    default:
                        OrderActionTipScheduler.a();
                        break;
                }
            }
        };
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "972907842")) {
            iSurgeon.surgeon$dispatch("972907842", new Object[0]);
        } else {
            t0.f8553a.d(tg0.i.e().getAppLanguage());
        }
    }

    public static void b(final MainActivity mainActivity, final com.alibaba.aliexpresshd.home.manager.p pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-9637608")) {
            iSurgeon.surgeon$dispatch("-9637608", new Object[]{Boolean.TRUE, mainActivity, pVar});
        } else {
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.alibaba.aliexpresshd.home.ui.l0
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    return o0.d(mainActivity, pVar);
                }
            });
        }
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "262319763")) {
            iSurgeon.surgeon$dispatch("262319763", new Object[0]);
        } else {
            ag0.j.f(com.aidc.immortal.a.f6247a);
        }
    }

    public static boolean d(MainActivity mainActivity, com.alibaba.aliexpresshd.home.manager.p pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "79108765")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("79108765", new Object[]{Boolean.TRUE, mainActivity, pVar})).booleanValue();
        }
        op0.a.a();
        com.aliexpress.component.monitor.launch.a aVar = com.aliexpress.component.monitor.launch.a.a;
        if (!aVar.c()) {
            aVar.e();
        }
        if (!mainActivity.isFinishing() && !mainActivity.isDestoryed() && pVar != null) {
            pVar.q(mainActivity);
        }
        return false;
    }

    public static void e(Intent intent, MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "344935623")) {
            iSurgeon.surgeon$dispatch("344935623", new Object[]{mainActivity, intent});
        } else {
            f8537a.q(intent, mainActivity);
        }
    }

    public static boolean f(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-22954796")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-22954796", new Object[]{Boolean.valueOf(z10)})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-423146153")) {
            iSurgeon2.surgeon$dispatch("-423146153", new Object[]{f8537a});
        } else {
            ya0.a.b().a("abtest");
            ya0.a.b().a("dnsRefresh");
        }
        if (z10) {
            op0.a.b();
        }
        IPushService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IPushService.class);
        if (serviceInstance != null) {
            serviceInstance.trackNotificationStatus();
        }
        return false;
    }

    public static void g(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "869073950")) {
            iSurgeon.surgeon$dispatch("869073950", new Object[]{mainActivity});
            return;
        }
        final Context applicationContext = mainActivity.getApplicationContext();
        ag0.h.j(applicationContext, true);
        dh.s.f12946a.a(false);
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.alibaba.aliexpresshd.home.ui.n0
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                return o0.k(applicationContext);
            }
        });
    }

    public static void h(final boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1398445280")) {
            iSurgeon.surgeon$dispatch("-1398445280", new Object[]{Boolean.valueOf(z10)});
        } else {
            com.alibaba.aliexpresshd.home.splash.d.r();
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.alibaba.aliexpresshd.home.ui.e0
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    return o0.f(z10);
                }
            });
        }
    }

    public static void i(boolean z10, Context context, final MainActivity mainActivity) {
        IUpdateService iUpdateService;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-532284136")) {
            iSurgeon.surgeon$dispatch("-532284136", new Object[]{Boolean.valueOf(z10), context, mainActivity});
            return;
        }
        if (!z10) {
            ag0.h.j(context, z10);
            dh.s.f12946a.a(false);
        }
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.alibaba.aliexpresshd.home.ui.m0
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                return o0.j(mainActivity);
            }
        });
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "982905286")) {
            iSurgeon2.surgeon$dispatch("982905286", new Object[]{f8537a, mainActivity});
        } else {
            if (dh0.m.a.a() || (iUpdateService = (IUpdateService) com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class)) == null) {
                return;
            }
            iUpdateService.checkUpdate(mainActivity, mainActivity.getTaskManager());
        }
    }

    public static boolean j(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950579958")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1950579958", new Object[]{mainActivity})).booleanValue();
        }
        mainActivity.syncShopCartCountFromNetWork();
        return false;
    }

    public static boolean k(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1624010049")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1624010049", new Object[]{context})).booleanValue();
        }
        uf0.a.b();
        tg0.e.q().B(context);
        xi0.a.b();
        rg0.b.a();
        com.alibaba.aliexpress.gundam.ocean.h.i(context);
        ug0.a.b();
        ph0.c.c().b();
        a01.d.a.d(true);
        return false;
    }

    public final void l(@Nullable Intent intent, @NotNull final MainActivity mainActivity, @Nullable final com.alibaba.aliexpresshd.home.manager.p pVar) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727494195")) {
            iSurgeon.surgeon$dispatch("727494195", new Object[]{this, intent, mainActivity, pVar});
            return;
        }
        n(mainActivity, true);
        m(true, mainActivity, intent);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-316791878");
        Handler handler = f8538b;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-316791878", new Object[]{this, mainActivity});
        } else {
            handler.postDelayed(new k0(mainActivity, i10), 3000L);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "640749719")) {
            iSurgeon3.surgeon$dispatch("640749719", new Object[]{this, Boolean.TRUE, mainActivity, pVar});
        } else {
            handler.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.j0
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            o0.b((MainActivity) mainActivity, (com.alibaba.aliexpresshd.home.manager.p) pVar);
                            break;
                        default:
                            AEGlobalExperimentSDK.e((String) mainActivity, (String) pVar);
                            break;
                    }
                }
            }, WorkRequest.MIN_BACKOFF_MILLIS);
        }
    }

    public final void m(final boolean z10, final MainActivity mainActivity, final Intent intent) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1749640210")) {
            iSurgeon.surgeon$dispatch("-1749640210", new Object[]{this, Boolean.valueOf(z10), mainActivity, intent});
            return;
        }
        if (com.aliexpress.service.utils.t.a) {
            hh0.a.d.a().f9321a.execute(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.h0
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            o0.e((Intent) intent, (MainActivity) mainActivity);
                            break;
                        case 1:
                            KRHomeFragmentV5.source.2.a.k1((KRHomeFragmentV5.source.2.a) mainActivity, (List) intent);
                            break;
                        default:
                            AISkuRepoImpl.a((AISkuRepoImpl) mainActivity, (com.aliexpress.w.library.page.bonus.source.a) intent);
                            break;
                    }
                }
            });
        } else {
            q(intent, mainActivity);
        }
        final Context applicationContext = mainActivity.getApplicationContext();
        f8538b.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.i0
            @Override // java.lang.Runnable
            public final void run() {
                o0.i(z10, applicationContext, mainActivity);
            }
        }, 1000L);
    }

    public final void n(MainActivity mainActivity, final boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1713548341")) {
            iSurgeon.surgeon$dispatch("1713548341", new Object[]{this, Boolean.valueOf(z10), mainActivity});
            return;
        }
        Handler handler = f8538b;
        handler.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.f0
            @Override // java.lang.Runnable
            public final void run() {
                o0.h(z10);
            }
        }, 5000L);
        handler.postDelayed(f8539c, 5000L);
    }

    public final void o(@Nullable Intent intent, @NotNull MainActivity mainActivity) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1290340864")) {
            iSurgeon.surgeon$dispatch("1290340864", new Object[]{this, intent, mainActivity});
            return;
        }
        boolean z10 = intent != null && "android.intent.action.MAIN".equals(intent.getAction());
        com.aliexpress.service.utils.l.a(MainActivity.MY_LOG_TAG, "hotStartUp, intent.action: %s, mainAction: %s", new Object[]{intent == null ? null : intent.getAction(), Boolean.valueOf(z10)});
        if (z10) {
            n(mainActivity, false);
            m(false, mainActivity, intent);
        } else {
            mainActivity.syncShopCartCountFromNetWork();
            f8538b.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.g0
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            o0.c();
                            break;
                        default:
                            CartPersistenceService.b();
                            break;
                    }
                }
            }, 1000L);
        }
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1454614634")) {
            iSurgeon.surgeon$dispatch("-1454614634", new Object[]{this});
        } else {
            f8538b.removeCallbacks(f8539c);
        }
    }

    public final void q(Intent intent, MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850092369")) {
            iSurgeon.surgeon$dispatch("-1850092369", new Object[]{this, mainActivity, intent});
            return;
        }
        try {
            Context applicationContext = mainActivity.getApplicationContext();
            HashMap map = new HashMap();
            String strC = wa0.c.c();
            kotlin.jvm.internal.i.e(strC, "getScreenTypeName()");
            map.put("App Run Screen", strC);
            map.put("isPlayInstalled", String.valueOf(com.aliexpress.service.utils.a.o(applicationContext, "com.android.vending")));
            ke.i.F("Home", wa0.c.c(), map);
            if ((intent == null ? null : intent.getStringExtra("from")) != null) {
                ke.i.D(mainActivity.getPage(), "startAppPush");
            }
            ITrafficDIService iTrafficDIService = (ITrafficDIService) com.alibaba.droid.ripper.c.getServiceInstance(ITrafficDIService.class);
            if (iTrafficDIService != null) {
                iTrafficDIService.trackEvent("open");
            }
            ke.i.u("ShipToIntegrityCheck", t0.f8553a.e());
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }
}
