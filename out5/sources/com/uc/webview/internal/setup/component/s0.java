package com.uc.webview.internal.setup.component;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s0 implements Runnable {
    public final /* synthetic */ t0 a;

    public s0(t0 t0Var) {
        this.a = t0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w0 w0Var = this.a.a;
        HashMap map = w0.l;
        synchronized (w0Var) {
            try {
                if (w0Var.h > 1) {
                    return;
                }
                synchronized (w0Var) {
                    try {
                        Iterator it = w0Var.b.iterator();
                        while (it.hasNext()) {
                            ((d1) it.next()).b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
