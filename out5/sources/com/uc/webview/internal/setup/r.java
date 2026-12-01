package com.uc.webview.internal.setup;

import android.os.SystemClock;
import com.uc.crashsdk.export.ExitType;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.export.extension.U4Engine;
import com.uc.webview.internal.setup.download.IDownloadHandle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r extends com.uc.webview.base.task.i {
    public final /* synthetic */ t f;

    public r(t tVar) {
        this.f = tVar;
    }

    @Override // com.uc.webview.base.task.i
    public final void b() {
        t tVar = this.f;
        tVar.getClass();
        EnvInfo.getContext();
        e1 e1VarF = tVar.f();
        v0 v0VarA = tVar.a();
        c1 c1Var = e1VarF.c;
        c1Var.getClass();
        com.uc.webview.base.task.l.a(new com.uc.webview.base.task.k("sutc", new b1(c1Var, SystemClock.elapsedRealtime())), 180000L);
        com.uc.webview.base.task.l.a("inpc", new y0(v0VarA));
        tVar.d = e1VarF.a(tVar.a(), tVar);
        int intValue = GlobalSettings.getIntValue(178);
        tVar.f = intValue;
        if (intValue < 0) {
            tVar.f = 0;
        }
        U4Engine.InitializerClient initializerClient = tVar.b;
        if (initializerClient != null) {
            initializerClient.onInitStart(tVar.d);
        }
        s0 s0Var = tVar.d;
        if (s0Var.f) {
            if (4 == s0Var.c) {
                if (!com.uc.webview.internal.h.b()) {
                    Log.d(tVar.h(), "download core try use system webview");
                    if (GlobalSettings.getBoolValue(ExitType.UNEXP_REASON_CRASH_NATIVE)) {
                        Log.d(tVar.h(), "fallbackToSystemWebView");
                        com.uc.webview.internal.h.a(2, 3);
                        U4Engine.InitializerClient initializerClient2 = tVar.b;
                        if (initializerClient2 != null) {
                            initializerClient2.onCoreTypeReady(com.uc.webview.internal.h.b.get(), 3);
                        }
                    }
                }
                IDownloadHandle iDownloadHandle = tVar.a().i;
                String str = tVar.a().h;
                iDownloadHandle.setUrl(str).setSpecifiedDir(PathUtils.getDirCacheUpdate(tVar.a().c)).setDownloader(tVar.c).setClient(new m(tVar, str, iDownloadHandle)).start();
                return;
            }
            if (tVar.a().e != null) {
                tVar.d();
                return;
            }
        }
        tVar.b();
    }

    @Override // com.uc.webview.base.task.i
    public final String c() {
        return this.f.h();
    }

    @Override // com.uc.webview.base.task.i, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return call();
    }

    @Override // com.uc.webview.base.task.i
    public final int d() {
        return this.f.i();
    }
}
