package zg1;

import androidx.recyclerview.widget.c;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f75366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f75367b;

    public a(@NotNull String name, boolean z12) {
        i.f(name, "name");
        this.f75366a = name;
        this.f75367b = z12;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f75366a, aVar.f75366a) && this.f75367b == aVar.f75367b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int iHashCode = this.f75366a.hashCode() * 31;
        boolean z12 = this.f75367b;
        ?? r1 = z12;
        if (z12) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GateKeeper(name=");
        sb2.append(this.f75366a);
        sb2.append(", value=");
        return c.c(sb2, this.f75367b, ')');
    }
}
