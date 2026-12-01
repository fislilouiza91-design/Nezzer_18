package com.alibaba.arch.lifecycle;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f11444b;

    public b(T t7) {
        this.f11444b = t7;
    }

    @Nullable
    public final T a() {
        if (this.f11443a) {
            return null;
        }
        this.f11443a = true;
        return this.f11444b;
    }
}
