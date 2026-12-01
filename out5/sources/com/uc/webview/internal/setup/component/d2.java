package com.uc.webview.internal.setup.component;

import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d2 implements Runnable {
    public final /* synthetic */ x a;
    public final /* synthetic */ i2 b;

    public d2(i2 i2Var, d0 d0Var) {
        this.b = i2Var;
        this.a = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i2 i2Var = this.b;
        if (i2Var.l == null) {
            return;
        }
        synchronized (i2Var) {
            try {
                i2 i2Var2 = this.b;
                if (i2Var2.l == null) {
                    return;
                }
                i2Var2.l = null;
                if (i2Var2.b) {
                    return;
                }
                i2Var2.c.a(-161, this.a);
                i2 i2Var3 = this.b;
                String str = i2Var3.a;
                c2 c2Var = i2Var3.j;
                c2Var.getClass();
                HashSet hashSet = new HashSet();
                l1 l1Var = c2Var.b.d.a;
                if (l1Var != null) {
                    hashSet.add(l1Var);
                }
                l1 l1Var2 = c2Var.b.d.b;
                if (l1Var2 != null) {
                    hashSet.add(l1Var2);
                }
                l1 l1Var3 = c2Var.c;
                if (l1Var3 != null) {
                    hashSet.add(l1Var3);
                }
                new q1(str, hashSet, new e2(i2Var3)).a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
