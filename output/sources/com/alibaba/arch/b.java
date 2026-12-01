package com.alibaba.arch;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f11423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f11424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Exception f11425c;

    public b(@NotNull Object result, @Nullable String str, @Nullable Exception exc) {
        kotlin.jvm.internal.i.g(result, "result");
        this.f11423a = result;
        this.f11424b = str;
        this.f11425c = exc;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.i.a(this.f11423a, bVar.f11423a) && kotlin.jvm.internal.i.a(this.f11424b, bVar.f11424b) && kotlin.jvm.internal.i.a(this.f11425c, bVar.f11425c);
    }

    public final int hashCode() {
        Object obj = this.f11423a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        String str = this.f11424b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Exception exc = this.f11425c;
        return iHashCode2 + (exc != null ? exc.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "ApiErrorResponse(result=" + this.f11423a + ", message=" + this.f11424b + ", exception=" + this.f11425c + ")";
    }
}
