package com.uc.webview.internal.setup.component;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i2 {
    public static final /* synthetic */ boolean n = true;
    public final String a;
    public boolean b;
    public final j0 c;
    public final c2[] d;
    public final com.uc.webview.internal.setup.n1 e;
    public final int f;
    public final a0 g;
    public long h;
    public boolean i;
    public c2 j;
    public boolean k;
    public Runnable l;
    public final AtomicBoolean m;

    public i2(j0 j0Var, c2[] c2VarArr, int i, a0 a0Var) {
        com.uc.webview.internal.setup.n1 n1Var = com.uc.webview.internal.setup.m1.a;
        this.i = true;
        this.m = new AtomicBoolean(false);
        this.a = "U4Patch";
        this.c = j0Var;
        this.d = c2VarArr;
        this.f = i;
        this.e = n1Var;
        this.g = a0Var;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            c2[] c2VarArr = this.d;
            if (i >= c2VarArr.length) {
                return arrayList;
            }
            c2 c2Var = c2VarArr[i];
            c2Var.getClass();
            ArrayList arrayList2 = new ArrayList();
            for (l1 l1Var : c2Var.b.c) {
                if (l1Var.a.b != 100 && l1Var.c != null) {
                    arrayList2.add(l1Var);
                }
            }
            l1 l1Var2 = c2Var.c;
            if (l1Var2.c != null) {
                arrayList2.add(l1Var2);
            }
            arrayList.addAll(arrayList2);
            i++;
        }
    }

    public final void b() {
        if (this.b) {
            return;
        }
        this.b = true;
        j0 j0Var = this.c;
        ArrayList arrayListA = a();
        j0Var.a(-8, arrayListA.isEmpty() ? new t("", "") : new w(arrayListA));
        for (c2 c2Var : this.d) {
            if (!c2Var.g) {
                c2Var.g = true;
            }
        }
    }

    public final void c() {
        synchronized (this) {
            try {
                this.i = false;
                Runnable runnable = this.l;
                if (runnable != null) {
                    com.uc.webview.base.task.i.a(this.a, runnable, new u1(this.c), 0L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int a(i2 i2Var) {
        int i = 0;
        if (i2Var.k) {
            return 0;
        }
        c2[] c2VarArr = i2Var.d;
        int length = c2VarArr.length;
        int i2 = 0;
        while (i < length) {
            c2 c2Var = c2VarArr[i];
            int iA = c2Var.a(2, i2Var.f);
            if (iA == 0) {
                iA = c2Var.c.c == null ? -263 : -264;
            }
            i2Var.c.a(-269, new b0(c2Var, iA));
            i++;
            i2 = iA;
        }
        return i2;
    }
}
