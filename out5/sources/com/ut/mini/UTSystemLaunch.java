package com.ut.mini;

import android.content.Context;
import android.os.SystemClock;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.c;
import com.alibaba.analytics.d;
import ph.a;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class UTSystemLaunch {
    private static volatile boolean bSend = false;

    /* JADX INFO: Access modifiers changed from: private */
    public static void send() {
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder("BootTime");
        uTCustomHitBuilder.setProperty("bootTime", "" + jCurrentTimeMillis);
        UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
    }

    public static void sendBootTime(final Context context) {
        synchronized (UTSystemLaunch.class) {
            try {
                if (bSend) {
                    return;
                }
                bSend = true;
                o oVarB = o.b();
                Runnable runnable = new Runnable() { // from class: com.ut.mini.UTSystemLaunch.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Context context2 = context;
                        if (context2 == null || !a.e(context2)) {
                            return;
                        }
                        UTSystemLaunch.send();
                        try {
                            Thread.sleep(500L);
                            if (AnalyticsMgr.b()) {
                                AnalyticsMgr.d.a(new d());
                            }
                            Thread.sleep(500L);
                            if (AnalyticsMgr.b()) {
                                AnalyticsMgr.d.a(new c(0));
                            }
                        } catch (Exception unused) {
                        }
                    }
                };
                oVarB.getClass();
                o.d(runnable);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
