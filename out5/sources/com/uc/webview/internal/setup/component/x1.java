package com.uc.webview.internal.setup.component;

import com.uc.webview.export.extension.ICoreVersion;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x1 implements Runnable {
    public final /* synthetic */ ICoreVersion a;

    public x1(ICoreVersion iCoreVersion) {
        this.a = iCoreVersion;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a2.e.onSuccess(this.a);
    }
}
