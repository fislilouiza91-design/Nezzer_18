package com.alibaba.arch;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f9319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f9320b;

    public d(@NotNull Object obj, T t7) {
        kotlin.jvm.internal.i.g(obj, "result");
        this.f9319a = obj;
        this.f9320b = t7;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.i.a(this.f9319a, dVar.f9319a) && kotlin.jvm.internal.i.a(this.f9320b, dVar.f9320b);
    }

    public final int hashCode() {
        Object obj = this.f9319a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        T t7 = this.f9320b;
        return iHashCode + (t7 != null ? t7.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ApiSuccessResponse(result=");
        sb2.append(this.f9319a);
        sb2.append(", data=");
        return androidx.core.util.c.a(sb2, ")", this.f9320b);
    }
}
