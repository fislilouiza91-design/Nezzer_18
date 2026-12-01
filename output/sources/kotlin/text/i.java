package kotlin.text;

import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f59780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final IntRange f59781b;

    public i(@NotNull String str, @NotNull IntRange intRange) {
        this.f59780a = str;
        this.f59781b = intRange;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.i.a(this.f59780a, iVar.f59780a) && kotlin.jvm.internal.i.a(this.f59781b, iVar.f59781b);
    }

    public final int hashCode() {
        return this.f59781b.hashCode() + (this.f59780a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "MatchGroup(value=" + this.f59780a + ", range=" + this.f59781b + ')';
    }
}
