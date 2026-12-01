package com.uc.webview.internal.setup.component;

import com.uc.webview.base.cyclone.BSError;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q1 {
    public final String a;
    public final p1 b;
    public final Set c;
    public final HashSet d = new HashSet();

    public q1(String str, HashSet hashSet, p1 p1Var) {
        this.a = str;
        this.b = p1Var;
        this.c = hashSet;
    }

    public final void a() {
        for (l1 l1Var : this.c) {
            if (!l1Var.b) {
                if (l1Var.a()) {
                    r1 r1Var = l1Var.a;
                    this.b.a(r1Var.b == 99 ? -127 : -126, new v(r1Var, l1Var.c));
                } else {
                    this.d.add(l1Var);
                }
            }
        }
        if (this.d.isEmpty()) {
            com.uc.webview.base.task.i.a(this.a, new m1(this, true), null, 0L);
            return;
        }
        this.b.a(this.d);
        for (l1 l1Var2 : new HashSet(this.d)) {
            i1.a(l1Var2.a, l1Var2.c, new o1(this, l1Var2, 0));
        }
    }

    public static int a(q1 q1Var, g1 g1Var, o1 o1Var) {
        synchronized (q1Var.d) {
            try {
                if (!q1Var.d.contains(o1Var.c)) {
                    return -9;
                }
                int iA = o1Var.c.a(g1Var);
                o1Var.d.b();
                if (iA == -401 || iA == -251) {
                    q1Var.b.a(iA, o1Var.d);
                } else if (iA == -9) {
                    q1Var.b.a(o1Var.a == 0 ? BSError.BSDIFF_OOM : BSError.BSDIFF_PATCH_FAILED, o1Var.d);
                    q1Var.d.remove(o1Var.c);
                    if (q1Var.d.isEmpty()) {
                        com.uc.webview.base.task.i.a(q1Var.a, new m1(q1Var, false), null, 0L);
                    }
                }
                return iA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(q1 q1Var, int i, int i2, o1 o1Var) {
        synchronized (q1Var.d) {
            try {
                if (q1Var.d.contains(o1Var.c)) {
                    int i3 = o1Var.a + 1;
                    q1Var.b.a(i, new u(o1Var.c, i2));
                    if (i3 > 2) {
                        o1Var.d.a[5] = Long.toString(1L);
                        q1Var.b.a(-406, o1Var.d);
                    } else {
                        com.uc.webview.base.task.i.a(q1Var.a, new n1(q1Var, o1Var, i3), null, 3000L);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
