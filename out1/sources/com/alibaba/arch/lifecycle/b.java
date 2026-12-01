package com.alibaba.arch.lifecycle;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f9337b;

    public b(T t7) {
        this.f9337b = t7;
    }

    @Nullable
    public final T a() {
        if (this.f9336a) {
            return null;
        }
        this.f9336a = true;
        return this.f9337b;
    }
}
