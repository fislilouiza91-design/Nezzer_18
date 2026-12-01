package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t5 {
    public long A;
    public long B;
    public long C;
    public long D;

    @Nullable
    public String E;
    public boolean F;
    public long G;
    public long H;
    public final x4 a;
    public final String b;

    @Nullable
    public String c;

    @Nullable
    public String d;

    @Nullable
    public String e;

    @Nullable
    public String f;
    public long g;
    public long h;
    public long i;

    @Nullable
    public String j;
    public long k;

    @Nullable
    public String l;
    public long m;
    public long n;
    public boolean o;
    public boolean p;

    @Nullable
    public String q;

    @Nullable
    public Boolean r;
    public long s;

    @Nullable
    public ArrayList t;

    @Nullable
    public String u;
    public boolean v;
    public long w;
    public long x;
    public long y;
    public long z;

    @WorkerThread
    public t5(x4 x4Var, String str) {
        com.google.android.gms.common.internal.g.i(x4Var);
        com.google.android.gms.common.internal.g.e(str);
        this.a = x4Var;
        this.b = str;
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        v4Var.g();
    }

    @WorkerThread
    public final void A(@Nullable List list) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        if (com.google.android.gms.internal.fido.h.c(this.t, list)) {
            return;
        }
        this.F = true;
        this.t = list != null ? new ArrayList(list) : null;
    }

    @WorkerThread
    public final void B(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.x != j;
        this.x = j;
    }

    @WorkerThread
    public final void C(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.w != j;
        this.w = j;
    }

    @WorkerThread
    public final boolean D() {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        return this.p;
    }

    @WorkerThread
    public final boolean E() {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        return this.v;
    }

    @WorkerThread
    public final long F() {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        return this.k;
    }

    @WorkerThread
    public final long G() {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        return this.s;
    }

    @Nullable
    @WorkerThread
    public final String H() {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        return this.q;
    }

    @Nullable
    @WorkerThread
    public final String I() {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        String str = this.E;
        u(null);
        return str;
    }

    @WorkerThread
    public final String J() {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        return this.b;
    }

    @Nullable
    @WorkerThread
    public final String K() {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        return this.c;
    }

    @Nullable
    @WorkerThread
    public final String L() {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        return this.j;
    }

    @Nullable
    @WorkerThread
    public final String M() {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        return this.f;
    }

    @Nullable
    @WorkerThread
    public final String a() {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        return this.d;
    }

    @WorkerThread
    public final void b() {
        x4 x4Var = this.a;
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        v4Var.g();
        long j = this.g + 1;
        if (j > 2147483647L) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.i.b(p3.n(this.b), "Bundle index overflow. appId");
            j = 0;
        }
        this.F = true;
        this.g = j;
    }

    @WorkerThread
    public final void c(@Nullable String str) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.F |= true ^ com.google.android.gms.internal.fido.h.c(this.q, str);
        this.q = str;
    }

    @WorkerThread
    public final void d(@Nullable String str) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= !com.google.android.gms.internal.fido.h.c(this.c, str);
        this.c = str;
    }

    @WorkerThread
    public final void e(@Nullable String str) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= !com.google.android.gms.internal.fido.h.c(this.l, str);
        this.l = str;
    }

    @WorkerThread
    public final void f(@Nullable String str) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= !com.google.android.gms.internal.fido.h.c(this.j, str);
        this.j = str;
    }

    @WorkerThread
    public final void g(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.k != j;
        this.k = j;
    }

    @WorkerThread
    public final void h(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.G != j;
        this.G = j;
    }

    @WorkerThread
    public final void i(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.B != j;
        this.B = j;
    }

    @WorkerThread
    public final void j(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.C != j;
        this.C = j;
    }

    @WorkerThread
    public final void k(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.A != j;
        this.A = j;
    }

    @WorkerThread
    public final void l(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.z != j;
        this.z = j;
    }

    @WorkerThread
    public final void m(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.D != j;
        this.D = j;
    }

    @WorkerThread
    public final void n(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.y != j;
        this.y = j;
    }

    @WorkerThread
    public final void o(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.n != j;
        this.n = j;
    }

    @WorkerThread
    public final void p(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.s != j;
        this.s = j;
    }

    @WorkerThread
    public final void q(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.H != j;
        this.H = j;
    }

    @WorkerThread
    public final void r(@Nullable String str) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= !com.google.android.gms.internal.fido.h.c(this.f, str);
        this.f = str;
    }

    @WorkerThread
    public final void s(@Nullable String str) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.F |= true ^ com.google.android.gms.internal.fido.h.c(this.d, str);
        this.d = str;
    }

    @WorkerThread
    public final void t(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.m != j;
        this.m = j;
    }

    @WorkerThread
    public final void u(@Nullable String str) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= !com.google.android.gms.internal.fido.h.c(this.E, str);
        this.E = str;
    }

    @WorkerThread
    public final void v(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.i != j;
        this.i = j;
    }

    @WorkerThread
    public final void w(long j) {
        com.google.android.gms.common.internal.g.b(j >= 0);
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.g != j;
        this.g = j;
    }

    @WorkerThread
    public final void x(long j) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.h != j;
        this.h = j;
    }

    @WorkerThread
    public final void y(boolean z) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= this.o != z;
        this.o = z;
    }

    @WorkerThread
    public final void z(@Nullable String str) {
        v4 v4Var = this.a.j;
        x4.k(v4Var);
        v4Var.g();
        this.F |= !com.google.android.gms.internal.fido.h.c(this.e, str);
        this.e = str;
    }
}
