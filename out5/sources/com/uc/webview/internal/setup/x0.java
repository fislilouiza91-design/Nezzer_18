package com.uc.webview.internal.setup;

import com.uc.webview.base.Log;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.export.Build;
import com.uc.webview.export.extension.ICoreVersion;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x0 extends com.uc.webview.base.task.i {
    public final /* synthetic */ e1 f;

    public x0(e1 e1Var) {
        this.f = e1Var;
    }

    @Override // com.uc.webview.base.task.i
    public final void b() {
        com.uc.webview.internal.c.a();
        this.f.getClass();
        ICoreVersion iCoreVersion = ICoreVersion.Instance.get();
        if (iCoreVersion == null) {
            return;
        }
        Build.UCM_VERSION = iCoreVersion.version();
        Build.UCM_SUPPORT_SDK_MIN = iCoreVersion.minSupportVersion();
        Build.Version.API_LEVEL = iCoreVersion.apiLevel();
        Build.CORE_VERSION = iCoreVersion.version();
        Build.CORE_TIME = iCoreVersion.buildTimestamp();
        Log.d("Setup.ctrl", "versionInfo {\n  ucbs: " + Build.Version.NAME + "_" + Build.TIME + "\n  impl: " + Build.UCM_VERSION + "_" + Build.CORE_TIME + "\n  apiLevel: " + Build.Version.API_LEVEL + "\n  minSupport: " + Build.UCM_SUPPORT_SDK_MIN + "\n}");
    }

    @Override // com.uc.webview.base.task.i
    public final String c() {
        return "dexReady";
    }

    @Override // com.uc.webview.base.task.i, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return call();
    }

    @Override // com.uc.webview.base.task.i
    public final int d() {
        return StartupTimingKeys.INIT_CORE_FACTORY;
    }
}
