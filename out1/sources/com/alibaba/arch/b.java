package com.alibaba.arch;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f9316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f9317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Exception f9318c;

    public b(@NotNull Object obj, @Nullable String str, @Nullable Exception exc) {
        kotlin.jvm.internal.i.g(obj, "result");
        this.f9316a = obj;
        this.f9317b = str;
        this.f9318c = exc;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.i.a(this.f9316a, bVar.f9316a) && kotlin.jvm.internal.i.a(this.f9317b, bVar.f9317b) && kotlin.jvm.internal.i.a(this.f9318c, bVar.f9318c);
    }

    public final int hashCode() {
        Object obj = this.f9316a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        String str = this.f9317b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Exception exc = this.f9318c;
        return iHashCode2 + (exc != null ? exc.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "ApiErrorResponse(result=" + this.f9316a + ", message=" + this.f9317b + ", exception=" + this.f9318c + ")";
    }
}
