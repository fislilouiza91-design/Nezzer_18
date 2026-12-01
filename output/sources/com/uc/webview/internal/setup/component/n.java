package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.uc.webview.base.UCBuildFlags;
import com.uc.webview.export.extension.ICoreVersion;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f49560d;

    public n() {
        String strBuildTimestamp;
        String strVersion;
        int i12;
        com.uc.webview.internal.setup.e1 e1Var = com.uc.webview.internal.setup.d1.f49647a;
        ICoreVersion iCoreVersion = e1Var.b().f49761u;
        if (iCoreVersion != null) {
            strVersion = iCoreVersion.version();
            strBuildTimestamp = iCoreVersion.buildTimestamp();
        } else {
            strBuildTimestamp = UCBuildFlags.BUILD_TIMESTAMP;
            strVersion = UCBuildFlags.UC_CORE_VERSION;
        }
        this.f49557a = strVersion;
        this.f49558b = strBuildTimestamp;
        this.f49559c = e1Var.b().f49761u.getCoreFeature();
        if (TextUtils.isEmpty(strVersion)) {
            i12 = -1;
        } else {
            int iA = k2.a(strVersion, UCBuildFlags.UC_CORE_VERSION);
            i12 = iA == 0 ? 0 : iA > 0 ? 1 : strVersion.endsWith(".0") ? 2 : 3;
        }
        this.f49560d = i12;
    }
}
