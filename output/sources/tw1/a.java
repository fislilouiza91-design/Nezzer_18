package tw1;

import anet.channel.session.h;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f70058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f70059b;

    public a(T t7, T t12) {
        this.f70058a = t7;
        this.f70059b = t12;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f70058a, aVar.f70058a) && i.a(this.f70059b, aVar.f70059b);
    }

    public final int hashCode() {
        T t7 = this.f70058a;
        int iHashCode = (t7 == null ? 0 : t7.hashCode()) * 31;
        T t12 = this.f70059b;
        return iHashCode + (t12 != null ? t12.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ApproximationBounds(lower=");
        sb2.append(this.f70058a);
        sb2.append(", upper=");
        return h.c(sb2, this.f70059b, ')');
    }
}
