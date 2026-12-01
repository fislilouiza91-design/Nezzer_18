package com.uc.webview.internal.setup;

import com.uc.crashsdk.export.ExitType;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.base.timing.StartupTimingKeys;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l0 extends com.uc.webview.base.task.i {
    public final /* synthetic */ n0 f;

    public l0(n0 n0Var) {
        this.f = n0Var;
    }

    @Override // com.uc.webview.base.task.i
    public final void b() {
        if (com.uc.webview.internal.h.c()) {
            ErrorCode.UPDATE_FAILED_BECAUSE_FALLBACK_SYSTEM.report();
        }
        if (!GlobalSettings.getBoolValue(ExitType.UNEXP_REASON_PACKAGE_STATE_CHANGE)) {
            ErrorCode.UPDATE_UC_PLAYER_DISABLED.report();
        }
        n0 n0Var = this.f;
        n0Var.getClass();
        Log.d("Setup.player", "odUpdating");
        n0Var.e.setUrl(n0Var.b).setSpecifiedDir(PathUtils.getDirCacheUpdate(n0Var.a)).setDownloader(n0Var.d).setClient(new i0(n0Var)).start();
    }

    @Override // com.uc.webview.base.task.i
    public final String c() {
        return "Setup.player";
    }

    @Override // com.uc.webview.base.task.i, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return call();
    }

    @Override // com.uc.webview.base.task.i
    public final int d() {
        return StartupTimingKeys.PLAYER_INITIALIZER;
    }
}
