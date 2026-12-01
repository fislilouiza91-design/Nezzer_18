package com.alibaba.aliexpress.gundam.ocean;

import android.content.Context;
import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.wish.service.pojo.WishListGroupView;
import com.aliexpress.service.utils.l;
import com.taobao.dp.DeviceSecuritySDK;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.securitybody.ISecurityBodyComponent;
import java.util.Timer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f9897a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f9898b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ConcurrentLinkedQueue f9899c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f9900d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile String f9901e = "NULL";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile Timer f9902f = new Timer();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ScheduledThreadPoolExecutor f9903g = new ScheduledThreadPoolExecutor(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f9904h = dn.a.f51404a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f9905a;

        public a(Context context) {
            this.f9905a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "574869585")) {
                iSurgeon.surgeon$dispatch("574869585", new Object[]{this});
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (f.a(this.f9905a) != null && !h.f9900d) {
                DeviceSecuritySDK deviceSecuritySDK = DeviceSecuritySDK.getInstance(this.f9905a);
                int iInitSync = deviceSecuritySDK.initSync(y51.c.b().c().c(), 0, null);
                deviceSecuritySDK.getSecurityToken();
                h.j(this.f9905a);
                if (200 == iInitSync) {
                    synchronized (h.f9897a) {
                        h.b(this.f9905a);
                        h.f9900d = true;
                    }
                }
            }
            l.e("GdmSecurityGuardUtil", "init end " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, result IS_INIT " + h.f9900d, new Object[0]);
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f9906a;

        public b(Context context) {
            this.f9906a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context = this.f9906a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1232584878")) {
                iSurgeon.surgeon$dispatch("-1232584878", new Object[]{this});
                return;
            }
            try {
                l.e("GdmSecurityGuardUtil", "fillDelayedQueue Start", new Object[0]);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (f.a(context) != null) {
                    ISecurityBodyComponent securityBodyComp = f.a(context).getSecurityBodyComp();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    h.f9899c.offer(new c(jCurrentTimeMillis2, securityBodyComp.getSecurityBodyData(String.valueOf(jCurrentTimeMillis2), y51.c.b().c().c())));
                    l.e("GdmSecurityGuardUtil", "fillDelayedQueue end " + (System.currentTimeMillis() - jCurrentTimeMillis) + " queue.size " + h.f9899c.size(), new Object[0]);
                }
            } catch (Exception e12) {
                l.d("add Wua queue error", e12, new Object[0]);
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f9908b;

        public c(long j12, String str) {
            this.f9907a = j12;
            this.f9908b = str;
        }
    }

    public static void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1892141160")) {
            iSurgeon.surgeon$dispatch("1892141160", new Object[]{context});
            return;
        }
        if (f.a(context) != null) {
            ISecurityBodyComponent securityBodyComp = f.a(context).getSecurityBodyComp();
            long jCurrentTimeMillis = System.currentTimeMillis();
            f9899c = new ConcurrentLinkedQueue();
            for (int i12 = 0; i12 < 5; i12++) {
                long j12 = ((long) i12) + jCurrentTimeMillis;
                f9899c.add(new c(j12, securityBodyComp.getSecurityBodyData(String.valueOf(j12), y51.c.b().c().c())));
            }
        }
    }

    public static void b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659012524")) {
            iSurgeon.surgeon$dispatch("-659012524", new Object[]{context});
        } else {
            if (f9900d) {
                return;
            }
            f9902f.schedule(new g(context), OrderTotalData.PriceReminder.DEFAULT_DURATION_MS, 300000L);
        }
    }

    public static String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-728256568") ? (String) iSurgeon.surgeon$dispatch("-728256568", new Object[0]) : f9901e;
    }

    public static String d(AEApp aEApp) {
        String securityBodyDataEx;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269269502")) {
            return (String) iSurgeon.surgeon$dispatch("1269269502", new Object[]{aEApp});
        }
        boolean z12 = f9904h;
        long jUptimeMillis = z12 ? SystemClock.uptimeMillis() : 0L;
        try {
            securityBodyDataEx = ((com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent) SecurityGuardManager.getInstance(aEApp).getInterface(com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent.class)).getSecurityBodyDataEx(null, null, null, null, 8, 0);
        } catch (Exception e12) {
            l.c("MiniWua", e12.toString(), new Object[0]);
            securityBodyDataEx = null;
        }
        if (z12) {
            l.e("GdmSecurityGuardUtil", a50.a.d(new StringBuilder("getMiniWua cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
        }
        return securityBodyDataEx;
    }

    public static long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-262868705") ? ((Long) iSurgeon.surgeon$dispatch("-262868705", new Object[0])).longValue() : System.currentTimeMillis();
    }

    public static String f(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118327196")) {
            return (String) iSurgeon.surgeon$dispatch("-2118327196", new Object[]{context});
        }
        long jUptimeMillis = f9904h ? SystemClock.uptimeMillis() : 0L;
        String securityToken = "";
        try {
            if (f.a(context) != null) {
                DeviceSecuritySDK deviceSecuritySDK = DeviceSecuritySDK.getInstance(context);
                if (!f9900d && 200 == deviceSecuritySDK.initSync(y51.c.b().c().c(), 0, null)) {
                    f9900d = true;
                }
                securityToken = deviceSecuritySDK.getSecurityToken();
            }
        } catch (Exception e12) {
            l.d("getUmidToken error", e12, new Object[0]);
        }
        if (f9904h) {
            l.e("GdmSecurityGuardUtil", a50.a.d(new StringBuilder("getUmidToken cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
        }
        return securityToken;
    }

    public static String g(Context context) {
        String strH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1862452217")) {
            return (String) iSurgeon.surgeon$dispatch("-1862452217", new Object[]{context});
        }
        boolean z12 = f9904h;
        long jUptimeMillis = z12 ? SystemClock.uptimeMillis() : 0L;
        try {
            i(context);
            strH = h(context);
        } catch (Exception e12) {
            l.d("getWua header error", e12, new Object[0]);
            strH = "";
        }
        if (z12) {
            l.e("GdmSecurityGuardUtil", a50.a.d(new StringBuilder("getWua cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
        }
        return strH;
    }

    public static String h(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681358004")) {
            return (String) iSurgeon.surgeon$dispatch("-1681358004", new Object[]{context});
        }
        l.e("GdmSecurityGuardUtil", "getWua Start", new Object[0]);
        long jUptimeMillis = f9904h ? SystemClock.uptimeMillis() : 0L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        f9903g.schedule(new b(context), 1L, TimeUnit.SECONDS);
        while (!f9899c.isEmpty()) {
            synchronized (f9898b) {
                try {
                    c cVar = (c) f9899c.poll();
                    if (cVar != null && cVar.f9907a > System.currentTimeMillis() - 360000) {
                        l.e("GdmSecurityGuardUtil", "getWua end from cache queue" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", new Object[0]);
                        return cVar.f9908b;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        String securityBodyData = f.a(context).getSecurityBodyComp().getSecurityBodyData(String.valueOf(System.currentTimeMillis()), y51.c.b().c().c());
        l.e("GdmSecurityGuardUtil", "getWua end out of queue " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", new Object[0]);
        if (f9904h) {
            l.e("GdmSecurityGuardUtil", a50.a.d(new StringBuilder("getWuaFromQueue cost "), SystemClock.uptimeMillis() - jUptimeMillis, "ms"), new Object[0]);
        }
        return securityBodyData;
    }

    public static void i(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591736708")) {
            iSurgeon.surgeon$dispatch("-591736708", new Object[]{context});
            return;
        }
        l.e("GdmSecurityGuardUtil", "init Start", new Object[0]);
        if (f9900d) {
            l.e("GdmSecurityGuardUtil", "already init", new Object[0]);
        } else {
            new Thread(new a(context)).start();
        }
    }

    public static void j(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-827458706")) {
            iSurgeon.surgeon$dispatch("-827458706", new Object[]{context});
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if ("NULL".equals(f9901e)) {
                f9901e = SecurityGuardManager.getInstance(context).getSimulatorDetectComp().isSimulator() ? WishListGroupView.TYPE_PUBLIC : WishListGroupView.TYPE_PRIVATE;
            }
            l.e("GdmSecurityGuardUtil", "initSimulator " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, Result " + f9901e, new Object[0]);
        } catch (Exception e12) {
            l.b("GdmSecurityGuardUtil", "initSimulator error", e12, new Object[0]);
        }
    }
}
