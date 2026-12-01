package com.uc.webview.internal.setup.component;

import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a1 implements Runnable {
    public final String a;
    public final /* synthetic */ b1 b;

    public a1(b1 b1Var, String str) {
        this.b = b1Var;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z0 z0Var = this.b.b;
        synchronized (z0Var.a) {
            try {
                if (!z0Var.a.isEmpty()) {
                    Set<c1> set = (Set) z0Var.a.clone();
                    synchronized (z0Var) {
                        try {
                            boolean zA = false;
                            for (c1 c1Var : set) {
                                if (c1Var.a(z0Var.b.e) && !zA) {
                                    zA = c1Var.a();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.b.b.a(null, true);
    }

    public final String toString() {
        return this.a;
    }
}
