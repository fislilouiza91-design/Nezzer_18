package com.uc.webview.internal.setup;

import android.os.SystemClock;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.Log;
import com.uc.webview.base.io.PathUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        d1.a.getClass();
        EnvInfo.is64Bit();
        EnvInfo.g();
        try {
            com.uc.webview.base.f.a();
        } catch (Throwable th) {
            Log.w("CrashSdkHelper", "init failed", th);
        }
        Log.rInfo("Setup.ctrl", "wk_ucCoreInterfaceVersion: 6.15.5.1_260707202153_3161e56ecd5cd9426f7c43c5ec1a4e051e4b72d8");
        com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("wk_ucCoreInterfaceVersion", "6.15.5.1_260707202153_3161e56ecd5cd9426f7c43c5ec1a4e051e4b72d8"));
        d1.c.d();
        d1.b.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SystemClock.currentThreadTimeMillis();
        ClassLoader classLoader = i1.class.getClassLoader();
        i1.a(com.uc.webview.base.loader.e.class, classLoader);
        i1.a(com.uc.webview.base.io.h.class, classLoader);
        i1.a(PathUtils.class, classLoader);
        i1.a(com.uc.webview.base.zip.b.class, classLoader);
        i1.a(com.uc.webview.internal.h.class, classLoader);
        i1.a(com.uc.webview.internal.c.class, classLoader);
        i1.a(s0.class, classLoader);
        i1.a(com.uc.webview.internal.stats.z.class, classLoader);
        Log.d("Setup.prl", "loadSdkClzs cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
