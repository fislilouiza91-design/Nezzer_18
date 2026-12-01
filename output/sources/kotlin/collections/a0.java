package kotlin.collections;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f57897b;

    public a0(int i12, T t7) {
        this.f57896a = i12;
        this.f57897b = t7;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f57896a == a0Var.f57896a && kotlin.jvm.internal.i.a(this.f57897b, a0Var.f57897b);
    }

    public final int hashCode() {
        int i12 = this.f57896a * 31;
        T t7 = this.f57897b;
        return i12 + (t7 == null ? 0 : t7.hashCode());
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IndexedValue(index=");
        sb2.append(this.f57896a);
        sb2.append(", value=");
        return anet.channel.session.h.c(sb2, this.f57897b, ')');
    }
}
