package com.alibaba.arch;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final h f9329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final T f9330b;

    public i(@NotNull h hVar, @Nullable T t7) {
        kotlin.jvm.internal.i.g(hVar, "state");
        this.f9329a = hVar;
        this.f9330b = t7;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.i.a(this.f9329a, iVar.f9329a) && kotlin.jvm.internal.i.a(this.f9330b, iVar.f9330b);
    }

    public final int hashCode() {
        h hVar = this.f9329a;
        int iHashCode = (hVar != null ? hVar.hashCode() : 0) * 31;
        T t7 = this.f9330b;
        return iHashCode + (t7 != null ? t7.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Resource(state=");
        sb2.append(this.f9329a);
        sb2.append(", data=");
        return androidx.core.util.c.a(sb2, ")", this.f9330b);
    }
}
