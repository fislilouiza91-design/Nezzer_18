package com.uc.webview.internal;

import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.t;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.base.timing.TraceEvent;
import com.uc.webview.internal.interfaces.ICoreFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c {
    public static volatile ICoreFactory a;

    public static ICoreFactory a() {
        if (a != null) {
            return a;
        }
        synchronized (c.class) {
            try {
                if (a != null) {
                    return a;
                }
                TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.INIT_CORE_FACTORY);
                try {
                    a = (ICoreFactory) t.a("com.uc.sdk_glue.extension.CoreFactoryImpl", "instance", (Class[]) null, (Object[]) null);
                } catch (Throwable th) {
                    try {
                        ErrorCode.CORE_FACTORY_NOT_FOUND.report(th);
                    } catch (Throwable th2) {
                        if (traceEventScoped != null) {
                            try {
                                traceEventScoped.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
                return a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public static boolean a(int i) {
        h.a();
        h.b.get();
        return i == 2;
    }
}
