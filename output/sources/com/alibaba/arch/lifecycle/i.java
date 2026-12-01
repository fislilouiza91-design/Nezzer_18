package com.alibaba.arch.lifecycle;

import androidx.p004lifecycle.f0;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f11454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kv1.a f11455b;

    public i(Ref$ObjectRef ref$ObjectRef, kv1.a aVar) {
        this.f11454a = ref$ObjectRef;
        this.f11455b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.p004lifecycle.f0
    public final void onChanged(@Nullable Object obj) {
        this.f11454a.element = obj;
        this.f11455b.invoke();
    }
}
