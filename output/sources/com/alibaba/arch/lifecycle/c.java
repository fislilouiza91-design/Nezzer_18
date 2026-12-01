package com.alibaba.arch.lifecycle;

import androidx.p004lifecycle.f0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c<T> implements f0<b<? extends T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lambda f11445a;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull kv1.l<? super T, kotlin.l> lVar) {
        this.f11445a = (Lambda) lVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.internal.Lambda, kv1.l] */
    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        Object objA;
        b bVar = (b) obj;
        if (bVar == null || (objA = bVar.a()) == null) {
            return;
        }
        this.f11445a.invoke(objA);
    }
}
