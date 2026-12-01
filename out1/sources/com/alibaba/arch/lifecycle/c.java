package com.alibaba.arch.lifecycle;

import androidx.p002lifecycle.f0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c<T> implements f0<b<? extends T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lambda f9338a;

    public c(@NotNull kv1.l<? super T, kotlin.l> lVar) {
        this.f9338a = (Lambda) lVar;
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(Object obj) {
        Object objA;
        b bVar = (b) obj;
        if (bVar == null || (objA = bVar.a()) == null) {
            return;
        }
        this.f9338a.invoke(objA);
    }
}
