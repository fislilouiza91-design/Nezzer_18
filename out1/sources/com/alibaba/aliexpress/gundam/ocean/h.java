package com.alibaba.aliexpress.gundam.ocean;

import android.content.Context;
import android.os.SystemClock;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.l;
import com.taobao.dp.DeviceSecuritySDK;
import com.taobao.dp.http.IUrlRequestService;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.securitybody.ISecurityBodyComponent;
import java.util.HashMap;
import java.util.Timer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f7792a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f7793b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ConcurrentLinkedQueue f7794c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f7795d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile String f7796e = "NULL";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile Timer f7797f = new Timer();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ScheduledThreadPoolExecutor f7798g = new ScheduledThreadPoolExecutor(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f7799h = dn.a.a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f7800a;

        public a(Context context) {
            this.f7800a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "574869585")) {
                iSurgeon.surgeon$dispatch("574869585", new Object[]{this});
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (f.a(this.f7800a) != null && !h.f7795d) {
                DeviceSecuritySDK deviceSecuritySDK = DeviceSecuritySDK.getInstance(this.f7800a);
                int iInitSync = deviceSecuritySDK.initSync(y51.c.b().c().c(), 0, (IUrlRequestService) null);
                deviceSecuritySDK.getSecurityToken();
                h.j(this.f7800a);
                if (200 == iInitSync) {
                    synchronized (h.f7792a) {
                        h.b(this.f7800a);
                        h.f7795d = true;
                    }
                }
            }
            l.e("GdmSecurityGuardUtil", "init end " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, result IS_INIT " + h.f7795d, new Object[0]);
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f7801a;

        public b(Context context) {
            this.f7801a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context = this.f7801a;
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
                    h.f7794c.offer(new c(jCurrentTimeMillis2, securityBodyComp.getSecurityBodyData(String.valueOf(jCurrentTimeMillis2), y51.c.b().c().c())));
                    l.e("GdmSecurityGuardUtil", "fillDelayedQueue end " + (System.currentTimeMillis() - jCurrentTimeMillis) + " queue.size " + h.f7794c.size(), new Object[0]);
                }
            } catch (Exception e10) {
                l.d("add Wua queue error", e10, new Object[0]);
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f7802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f7803b;

        public c(long j10, String str) {
            this.f7802a = j10;
            this.f7803b = str;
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
            f7794c = new ConcurrentLinkedQueue();
            for (int i10 = 0; i10 < 5; i10++) {
                long j10 = ((long) i10) + jCurrentTimeMillis;
                f7794c.add(new c(j10, securityBodyComp.getSecurityBodyData(String.valueOf(j10), y51.c.b().c().c())));
            }
        }
    }

    public static void b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659012524")) {
            iSurgeon.surgeon$dispatch("-659012524", new Object[]{context});
        } else {
            if (f7795d) {
                return;
            }
            f7797f.schedule(new g(context), 3000L, 300000L);
        }
    }

    public static String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-728256568") ? (String) iSurgeon.surgeon$dispatch("-728256568", new Object[0]) : f7796e;
    }

    public static String d(AEApp aEApp) {
        String securityBodyDataEx;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269269502")) {
            return (String) iSurgeon.surgeon$dispatch("1269269502", new Object[]{aEApp});
        }
        boolean z10 = f7799h;
        long jUptimeMillis = z10 ? SystemClock.uptimeMillis() : 0L;
        try {
            securityBodyDataEx = ((com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent) SecurityGuardManager.getInstance(aEApp).getInterface(com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent.class)).getSecurityBodyDataEx((String) null, (String) null, (String) null, (HashMap) null, 8, 0);
        } catch (Exception e10) {
            l.c("MiniWua", e10.toString(), new Object[0]);
            securityBodyDataEx = null;
        }
        if (z10) {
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
        long jUptimeMillis = f7799h ? SystemClock.uptimeMillis() : 0L;
        String securityToken = CodeInputView.EMPTY_TEXT;
        try {
            if (f.a(context) != null) {
                DeviceSecuritySDK deviceSecuritySDK = DeviceSecuritySDK.getInstance(context);
                if (!f7795d && 200 == deviceSecuritySDK.initSync(y51.c.b().c().c(), 0, (IUrlRequestService) null)) {
                    f7795d = true;
                }
                securityToken = deviceSecuritySDK.getSecurityToken();
            }
        } catch (Exception e10) {
            l.d("getUmidToken error", e10, new Object[0]);
        }
        if (f7799h) {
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
        boolean z10 = f7799h;
        long jUptimeMillis = z10 ? SystemClock.uptimeMillis() : 0L;
        try {
            i(context);
            strH = h(context);
        } catch (Exception e10) {
            l.d("getWua header error", e10, new Object[0]);
            strH = CodeInputView.EMPTY_TEXT;
        }
        if (z10) {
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
        long jUptimeMillis = f7799h ? SystemClock.uptimeMillis() : 0L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        f7798g.schedule(new b(context), 1L, TimeUnit.SECONDS);
        while (!f7794c.isEmpty()) {
            synchronized (f7793b) {
                try {
                    c cVar = (c) f7794c.poll();
                    if (cVar != null && cVar.f7802a > System.currentTimeMillis() - 360000) {
                        l.e("GdmSecurityGuardUtil", "getWua end from cache queue" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", new Object[0]);
                        return cVar.f7803b;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        String securityBodyData = f.a(context).getSecurityBodyComp().getSecurityBodyData(String.valueOf(System.currentTimeMillis()), y51.c.b().c().c());
        l.e("GdmSecurityGuardUtil", "getWua end out of queue " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", new Object[0]);
        if (f7799h) {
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
        if (f7795d) {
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
            if ("NULL".equals(f7796e)) {
                f7796e = SecurityGuardManager.getInstance(context).getSimulatorDetectComp().isSimulator() ? "Y" : "N";
            }
            l.e("GdmSecurityGuardUtil", "initSimulator " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, Result " + f7796e, new Object[0]);
        } catch (Exception e10) {
            l.b("GdmSecurityGuardUtil", "initSimulator error", e10, new Object[0]);
        }
    }
}
