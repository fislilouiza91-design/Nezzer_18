package kotlin;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.1")
public final class d implements Comparable<d> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final d f57959e = new d(2, 1, 21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57963d;

    public d(int i12, int i13, int i14) {
        this.f57960a = i12;
        this.f57961b = i13;
        this.f57962c = i14;
        if (i12 >= 0 && i12 < 256 && i13 >= 0 && i13 < 256 && i14 >= 0 && i14 < 256) {
            this.f57963d = (i12 << 16) + (i13 << 8) + i14;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i12 + '.' + i13 + '.' + i14).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(d dVar) {
        d other = dVar;
        kotlin.jvm.internal.i.f(other, "other");
        return this.f57963d - other.f57963d;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        d dVar = obj instanceof d ? (d) obj : null;
        return dVar != null && this.f57963d == dVar.f57963d;
    }

    public final int hashCode() {
        return this.f57963d;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f57960a);
        sb2.append('.');
        sb2.append(this.f57961b);
        sb2.append('.');
        sb2.append(this.f57962c);
        return sb2.toString();
    }
}
