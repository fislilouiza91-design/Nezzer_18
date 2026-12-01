package com.alibaba.arch;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final h f11436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final T f11437b;

    public i(@NotNull h state, @Nullable T t7) {
        kotlin.jvm.internal.i.g(state, "state");
        this.f11436a = state;
        this.f11437b = t7;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.i.a(this.f11436a, iVar.f11436a) && kotlin.jvm.internal.i.a(this.f11437b, iVar.f11437b);
    }

    public final int hashCode() {
        h hVar = this.f11436a;
        int iHashCode = (hVar != null ? hVar.hashCode() : 0) * 31;
        T t7 = this.f11437b;
        return iHashCode + (t7 != null ? t7.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Resource(state=");
        sb2.append(this.f11436a);
        sb2.append(", data=");
        return androidx.core.util.c.a(sb2, ")", this.f11437b);
    }
}
