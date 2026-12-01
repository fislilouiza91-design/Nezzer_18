package com.uc.webview.internal.setup.component;

import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.uc.webview.base.cyclone.BSError;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p1 f49584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f49585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f49586d = new HashSet();

    public q1(String str, HashSet hashSet, p1 p1Var) {
        this.f49583a = str;
        this.f49584b = p1Var;
        this.f49585c = hashSet;
    }

    public final void a() {
        for (l1 l1Var : this.f49585c) {
            if (!l1Var.f49551b) {
                if (l1Var.a()) {
                    r1 r1Var = l1Var.f49550a;
                    this.f49584b.a(r1Var.f49593b == 99 ? -127 : -126, new v(r1Var, l1Var.f49552c));
                } else {
                    this.f49586d.add(l1Var);
                }
            }
        }
        if (this.f49586d.isEmpty()) {
            com.uc.webview.base.task.i.a(this.f49583a, new m1(this, true), null, 0L);
            return;
        }
        this.f49584b.a(this.f49586d);
        for (l1 l1Var2 : new HashSet(this.f49586d)) {
            i1.a(l1Var2.f49550a, l1Var2.f49552c, new o1(this, l1Var2, 0));
        }
    }

    public static int a(q1 q1Var, g1 g1Var, o1 o1Var) {
        synchronized (q1Var.f49586d) {
            try {
                if (!q1Var.f49586d.contains(o1Var.f49572c)) {
                    return -9;
                }
                int iA = o1Var.f49572c.a(g1Var);
                o1Var.f49573d.b();
                if (iA == -401 || iA == -251) {
                    q1Var.f49584b.a(iA, o1Var.f49573d);
                } else if (iA == -9) {
                    q1Var.f49584b.a(o1Var.f49570a == 0 ? BSError.BSDIFF_OOM : BSError.BSDIFF_PATCH_FAILED, o1Var.f49573d);
                    q1Var.f49586d.remove(o1Var.f49572c);
                    if (q1Var.f49586d.isEmpty()) {
                        com.uc.webview.base.task.i.a(q1Var.f49583a, new m1(q1Var, false), null, 0L);
                    }
                }
                return iA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void a(q1 q1Var, int i12, int i13, o1 o1Var) {
        synchronized (q1Var.f49586d) {
            try {
                if (q1Var.f49586d.contains(o1Var.f49572c)) {
                    int i14 = o1Var.f49570a + 1;
                    q1Var.f49584b.a(i12, new u(o1Var.f49572c, i13));
                    if (i14 > 2) {
                        o1Var.f49573d.f49630a[5] = Long.toString(1L);
                        q1Var.f49584b.a(-406, o1Var.f49573d);
                    } else {
                        com.uc.webview.base.task.i.a(q1Var.f49583a, new n1(q1Var, o1Var, i14), null, OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
