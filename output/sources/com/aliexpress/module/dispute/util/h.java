package com.aliexpress.module.dispute.util;

import androidx.p004lifecycle.f0;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h<T> implements f0<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f29907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kv1.a f29908b;

    public h(Ref$ObjectRef ref$ObjectRef, kv1.a aVar) {
        this.f29907a = ref$ObjectRef;
        this.f29908b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.p004lifecycle.f0
    public final void onChanged(@Nullable Object obj) {
        this.f29907a.element = obj;
        this.f29908b.invoke();
    }
}
