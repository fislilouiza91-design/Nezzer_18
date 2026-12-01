package com.uc.webview.internal.setup.component;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f49599a;

    public s0(t0 t0Var) {
        this.f49599a = t0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w0 w0Var = this.f49599a.f49602a;
        HashMap map = w0.f49615l;
        synchronized (w0Var) {
            try {
                if (w0Var.f49623h > 1) {
                    return;
                }
                synchronized (w0Var) {
                    try {
                        Iterator it = w0Var.f49617b.iterator();
                        while (it.hasNext()) {
                            ((d1) it.next()).b();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
