package com.uc.webview.internal;

import android.os.SystemClock;
import com.taobao.orange.OConstant;
import com.uc.crashsdk.export.ExitType;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.base.timing.TraceEvent;
import com.uc.webview.internal.setup.d1;
import com.uc.webview.internal.setup.e1;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f {
    public final Object a = new Object();

    public final void a() {
        if (h.b()) {
            return;
        }
        if (!d1.a.b.a(32)) {
            Log.rInfo("WebViewFactory", "no init task fallback to system", new Throwable());
            h.a(2, 5);
            return;
        }
        TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.FIRST_EXPORT_WEBVIEW_WAIT);
        try {
            c();
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
        } catch (Throwable th) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void b() {
        synchronized (this.a) {
            try {
                this.a.wait(200L);
            } catch (Exception e) {
                Log.i("WebViewFactory", OConstant.DIMEN_FILE_LOCK, e);
            }
        }
    }

    public final void c() {
        String str;
        int intValue = GlobalSettings.getIntValue(181);
        boolean boolValue = GlobalSettings.getBoolValue(ExitType.UNEXP_REASON_CRASH_NATIVE);
        boolean z = intValue < 0;
        String str2 = String.format("maxWaitMillis:%d, untilFinished:%b, canFallbackSystem:%b", Integer.valueOf(intValue), Boolean.valueOf(z), Boolean.valueOf(boolValue));
        Log.w("WebViewFactory", "waitForInit ".concat(str2));
        long j = intValue;
        int i = com.uc.webview.base.klog.d.h;
        try {
            str = new SimpleDateFormat("yyMMddkkmmssSSS").format(new Date(j));
        } catch (Throwable unused) {
            str = "";
        }
        com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("ucbsInitWait", com.aliexpress.framework.base.a.a(str2, ", ts:", str)));
        long jCurrentTimeMillis = System.currentTimeMillis();
        SystemClock.currentThreadTimeMillis();
        while (!h.b()) {
            e1 e1Var = d1.a;
            if (!e1Var.b.a(4096) && !e1Var.b.a(8192)) {
                b();
                if (!z && System.currentTimeMillis() - jCurrentTimeMillis >= j) {
                    break;
                }
            } else {
                break;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        synchronized (f.class) {
            try {
                if (!h.b()) {
                    if (boolValue) {
                        Log.w("WebViewFactory", "waitForInit timeout fallback to system");
                        h.a(2, 4);
                    } else {
                        Log.w("WebViewFactory", "Thread [" + Thread.currentThread().getName() + "] waitting for init is up to [" + String.valueOf(intValue) + "] milis.");
                        ErrorCode.INIT_WAIT_TIMEOUT.report();
                    }
                }
                Log.d("WebViewFactory", "waitForInit(untilFinished:" + z + ", maxWaitMillis:" + intValue + ", realWaiMillist:" + jCurrentTimeMillis2 + ")=" + h.b.get());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
