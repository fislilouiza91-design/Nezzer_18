package androidx.core.util;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class Pair<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f2396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f2397b;

    public Pair(F f12, S s12) {
        this.f2396a = f12;
        this.f2397b = s12;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return b.a(pair.f2396a, this.f2396a) && b.a(pair.f2397b, this.f2397b);
    }

    public final int hashCode() {
        F f12 = this.f2396a;
        int iHashCode = f12 == null ? 0 : f12.hashCode();
        S s12 = this.f2397b;
        return (s12 != null ? s12.hashCode() : 0) ^ iHashCode;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Pair{");
        sb2.append(this.f2396a);
        sb2.append(" ");
        return c.a(sb2, "}", this.f2397b);
    }
}
