package com.alibaba.arch.lifecycle;

import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.f0;
import androidx.p002lifecycle.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e<T> extends C0250e0<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f0<T> f9340l;

    @Override // androidx.p002lifecycle.LiveData
    public final void f(@NotNull x xVar, @NotNull f0<T> f0Var) {
        kotlin.jvm.internal.i.g(xVar, "owner");
        kotlin.jvm.internal.i.g(f0Var, "observer");
        f0<T> f0Var2 = this.f9340l;
        if (f0Var2 != null) {
            k(f0Var2);
        }
        super.f(xVar, f0Var);
        kotlin.l lVar = kotlin.l.a;
        this.f9340l = f0Var;
    }

    @Override // androidx.p002lifecycle.LiveData
    public final void g(@NotNull f0<T> f0Var) {
        kotlin.jvm.internal.i.g(f0Var, "observer");
        f0<T> f0Var2 = this.f9340l;
        if (f0Var2 != null) {
            k(f0Var2);
        }
        super.g(f0Var);
        kotlin.l lVar = kotlin.l.a;
        this.f9340l = f0Var;
    }
}
