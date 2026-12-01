package com.alibaba.arch.lifecycle;

import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f9359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f9360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Lambda f9361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f9362d;

    public o(d0 d0Var, Ref.ObjectRef objectRef, kv1.p pVar, Ref.ObjectRef objectRef2) {
        this.f9359a = d0Var;
        this.f9360b = objectRef;
        this.f9361c = (Lambda) pVar;
        this.f9362d = objectRef2;
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(@Nullable Object obj) {
        this.f9360b.element = obj;
        this.f9359a.m(this.f9361c.invoke(obj, this.f9362d.element));
    }
}
