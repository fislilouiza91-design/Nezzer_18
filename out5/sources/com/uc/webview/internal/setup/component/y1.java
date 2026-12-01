package com.uc.webview.internal.setup.component;

import com.uc.webview.export.extension.U4Engine;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public y1(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        U4Engine.UpgradingObserver upgradingObserver = a2.e;
        int i = this.a;
        upgradingObserver.onFailed(i, String.format("{e1: %d, e2: %d, e3: %d}", Integer.valueOf(i), Integer.valueOf(this.b), Integer.valueOf(this.c)));
    }
}
