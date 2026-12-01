package com.uc.webview.internal.setup.component;

import com.uc.webview.export.extension.U4Engine;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b = 2;
    public final /* synthetic */ t1 c;

    public w1(int i, b2 b2Var) {
        this.a = i;
        this.c = b2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        int i2 = this.b;
        t1 t1Var = this.c;
        if (i1.a == null || i1.b == null || v0.b == null) {
            return;
        }
        synchronized (a2.class) {
            boolean z = i == 0;
            try {
                p.a = z;
                a2 a2Var = a2.d;
                if (a2Var != null) {
                    if (a2Var.a == i2) {
                        if (!z) {
                            a2Var.c.c();
                        }
                        return;
                    } else {
                        a2Var.c.b();
                        a2.d = null;
                    }
                }
                a2 a2Var2 = new a2(i2, new z1(t1Var));
                if (a2Var2.a()) {
                    a2.d = a2Var2;
                }
                U4Engine.UpgradingObserver upgradingObserver = a2.e;
                if (upgradingObserver != null) {
                    upgradingObserver.onStart();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
