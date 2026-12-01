package androidx.core.util;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class Pair<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f1868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f1869b;

    public Pair(F f10, S s10) {
        this.f1868a = f10;
        this.f1869b = s10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return b.a(pair.f1868a, this.f1868a) && b.a(pair.f1869b, this.f1869b);
    }

    public final int hashCode() {
        F f10 = this.f1868a;
        int iHashCode = f10 == null ? 0 : f10.hashCode();
        S s10 = this.f1869b;
        return (s10 != null ? s10.hashCode() : 0) ^ iHashCode;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Pair{");
        sb2.append(this.f1868a);
        sb2.append(" ");
        return c.a(sb2, "}", this.f1869b);
    }
}
