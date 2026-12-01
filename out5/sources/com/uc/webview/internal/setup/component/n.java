package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.uc.webview.base.UCBuildFlags;
import com.uc.webview.export.extension.ICoreVersion;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class n {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public n() {
        String strBuildTimestamp;
        String strVersion;
        int i;
        com.uc.webview.internal.setup.e1 e1Var = com.uc.webview.internal.setup.d1.a;
        ICoreVersion iCoreVersion = e1Var.b().u;
        if (iCoreVersion != null) {
            strVersion = iCoreVersion.version();
            strBuildTimestamp = iCoreVersion.buildTimestamp();
        } else {
            strBuildTimestamp = UCBuildFlags.BUILD_TIMESTAMP;
            strVersion = UCBuildFlags.UC_CORE_VERSION;
        }
        this.a = strVersion;
        this.b = strBuildTimestamp;
        this.c = e1Var.b().u.getCoreFeature();
        if (TextUtils.isEmpty(strVersion)) {
            i = -1;
        } else {
            int iA = k2.a(strVersion, UCBuildFlags.UC_CORE_VERSION);
            i = iA == 0 ? 0 : iA > 0 ? 1 : strVersion.endsWith(".0") ? 2 : 3;
        }
        this.d = i;
    }
}
