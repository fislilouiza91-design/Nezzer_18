package com.uc.webview.internal.stats;

import android.webkit.ValueCallback;
import com.uc.webview.base.Log;
import com.uc.webview.base.timing.StartupTimingKeys;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class j {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static void a(boolean z) {
        AtomicBoolean atomicBoolean = a;
        if (atomicBoolean.get()) {
            int i = Log.c;
            return;
        }
        if (!z) {
            boolean z2 = com.uc.webview.base.timing.d.a(StartupTimingKeys.FIRST_EXPORT_WEBVIEW) != null;
            boolean z3 = com.uc.webview.base.timing.d.a(StartupTimingKeys.SDK_INIT_READY) != null;
            if (!z2 || !z3) {
                Log.d("u4perf", "commitStartup not ready " + z2 + ", " + z3);
                return;
            }
        }
        if (atomicBoolean.getAndSet(true)) {
            return;
        }
        int i2 = Log.c;
        new h("cmsus", new b()).a(0L);
    }

    public static void a(ValueCallback valueCallback, String str) {
        if (valueCallback != null) {
            try {
                valueCallback.onReceiveValue(str);
            } catch (Throwable th) {
                Log.w("u4perf", "doCallback falied", th);
            }
        }
    }
}
