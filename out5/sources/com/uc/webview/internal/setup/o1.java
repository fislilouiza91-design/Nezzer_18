package com.uc.webview.internal.setup;

import android.content.Context;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.Log;
import com.uc.webview.export.extension.ICoreVersion;
import com.uc.webview.internal.interfaces.IStartupController;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class o1 {
    public static ICoreVersion a(String str) throws ClassNotFoundException {
        File file = new File(str);
        v0 v0Var = new v0(2, false);
        Context context = EnvInfo.getContext();
        v0Var.c = context;
        v0Var.g = file;
        int i = Log.c;
        if (context == null) {
            ErrorCode.CONTEXT_IS_NULL.report();
        }
        v0Var.a();
        s0 s0Var = new s0(v0Var);
        File file2 = s0Var.j;
        File file3 = s0Var.k;
        File file4 = s0Var.h;
        File file5 = s0Var.i;
        com.uc.webview.internal.setup.verify.l.a(EnvInfo.getContext(), file2, file4, 1, true);
        ClassLoader classLoaderA = e1.a(file4, file5, file3);
        Class.forName(IStartupController.CORE_CLASS_STARTUP_CONTROLLER, true, classLoaderA);
        s0Var.x = classLoaderA;
        com.uc.webview.internal.setup.verify.l.a(file2, file3, null, 1, classLoaderA, false, false, null);
        s0Var.a(s0Var.x);
        ICoreVersion iCoreVersion = s0Var.u;
        h0.a(EnvInfo.getContext(), s0Var);
        File file6 = s0Var.j;
        File file7 = new File(file6, com.uc.webview.base.io.f.a(".fc", "_s"));
        File file8 = new File(file6, com.uc.webview.base.io.f.a(".fc", "_f"));
        if (file7.exists() || !file8.exists()) {
            com.uc.webview.base.io.h.b(file7, "FlagMarker-mf");
            com.uc.webview.base.io.h.a(file8, "FlagMarker-mf");
        }
        if (iCoreVersion != null) {
            iCoreVersion.version();
            iCoreVersion.buildTimestamp();
        }
        return iCoreVersion;
    }
}
