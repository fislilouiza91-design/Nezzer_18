package com.alibaba.arch.lifecycle;

import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f9363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f9364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Lambda f9365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f9366d;

    public p(d0 d0Var, Ref.ObjectRef objectRef, kv1.p pVar, Ref.ObjectRef objectRef2) {
        this.f9363a = d0Var;
        this.f9364b = objectRef;
        this.f9365c = (Lambda) pVar;
        this.f9366d = objectRef2;
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(@Nullable Object obj) {
        this.f9366d.element = obj;
        this.f9363a.m(this.f9365c.invoke(this.f9364b.element, obj));
    }
}
