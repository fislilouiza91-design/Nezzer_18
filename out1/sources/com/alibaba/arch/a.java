package com.alibaba.arch;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f9315a;

    public a(@NotNull Object obj) {
        kotlin.jvm.internal.i.g(obj, "result");
        this.f9315a = obj;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this != obj) {
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.f9315a, ((a) obj).f9315a);
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.f9315a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    @NotNull
    public final String toString() {
        return androidx.core.util.c.a(new StringBuilder("ApiEmptyResponse(result="), ")", this.f9315a);
    }
}
