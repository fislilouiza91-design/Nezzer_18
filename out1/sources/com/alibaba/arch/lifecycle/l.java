package com.alibaba.arch.lifecycle;

import androidx.p002lifecycle.f0;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f9353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kv1.a f9354b;

    public l(Ref.ObjectRef objectRef, kv1.a aVar) {
        this.f9353a = objectRef;
        this.f9354b = aVar;
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(@Nullable Object obj) {
        this.f9353a.element = obj;
        this.f9354b.invoke();
    }
}
