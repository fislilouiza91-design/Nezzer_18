package com.uc.webview.internal.setup.component;

import com.uc.crashsdk.export.ExitType;
import com.uc.webview.base.GlobalSettings;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o extends n {
    public final int e;
    public final boolean f;
    public final boolean g;

    public o() {
        int i = com.uc.webview.internal.setup.d1.a.b().b;
        int i2 = 4;
        boolean z = false;
        if (3 != i && 4 != i && !GlobalSettings.get(ExitType.UNEXP_REASON_OTHER_KILLED_BY_SYSTEM, false)) {
            i2 = com.uc.webview.internal.setup.l1.a;
        }
        this.e = i2;
        this.f = (i2 == 2 || i2 == 3) ? false : true;
        if (p.a && l.a) {
            z = true;
        }
        this.g = z;
    }
}
