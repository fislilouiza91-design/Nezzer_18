package com.alibaba.arch.lifecycle;

import androidx.p002lifecycle.f0;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f9343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kv1.a f9344b;

    public g(Ref.ObjectRef objectRef, kv1.a aVar) {
        this.f9343a = objectRef;
        this.f9344b = aVar;
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(@Nullable Object obj) {
        this.f9343a.element = obj;
        this.f9344b.invoke();
    }
}
