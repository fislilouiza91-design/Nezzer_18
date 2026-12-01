package com.alibaba.arch.lifecycle;

import androidx.p002lifecycle.f0;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f9349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kv1.a f9350b;

    public j(Ref.ObjectRef objectRef, kv1.a aVar) {
        this.f9349a = objectRef;
        this.f9350b = aVar;
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(@Nullable Object obj) {
        this.f9349a.element = obj;
        this.f9350b.invoke();
    }
}
