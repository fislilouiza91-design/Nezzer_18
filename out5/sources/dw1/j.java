package dw1;

import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j {

    @NotNull
    public final NullabilityQualifier a;
    public final boolean b;

    public j(@NotNull NullabilityQualifier qualifier, boolean z) {
        kotlin.jvm.internal.i.f(qualifier, "qualifier");
        this.a = qualifier;
        this.b = z;
    }

    public static j a(j jVar, NullabilityQualifier qualifier, boolean z, int i) {
        if ((i & 1) != 0) {
            qualifier = jVar.a;
        }
        if ((i & 2) != 0) {
            z = jVar.b;
        }
        jVar.getClass();
        kotlin.jvm.internal.i.f(qualifier, "qualifier");
        return new j(qualifier, z);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.a == jVar.a && this.b == jVar.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + (this.b ? 1231 : 1237);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("NullabilityQualifierWithMigrationStatus(qualifier=");
        sb.append(this.a);
        sb.append(", isForWarningOnly=");
        return androidx.recyclerview.widget.c.c(sb, this.b, ')');
    }
}
