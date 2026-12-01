package dw1;

import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final NullabilityQualifier f51699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f51700b;

    public j(@NotNull NullabilityQualifier qualifier, boolean z12) {
        kotlin.jvm.internal.i.f(qualifier, "qualifier");
        this.f51699a = qualifier;
        this.f51700b = z12;
    }

    public static j a(j jVar, NullabilityQualifier qualifier, boolean z12, int i12) {
        if ((i12 & 1) != 0) {
            qualifier = jVar.f51699a;
        }
        if ((i12 & 2) != 0) {
            z12 = jVar.f51700b;
        }
        jVar.getClass();
        kotlin.jvm.internal.i.f(qualifier, "qualifier");
        return new j(qualifier, z12);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f51699a == jVar.f51699a && this.f51700b == jVar.f51700b;
    }

    public final int hashCode() {
        return (this.f51699a.hashCode() * 31) + (this.f51700b ? 1231 : 1237);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NullabilityQualifierWithMigrationStatus(qualifier=");
        sb2.append(this.f51699a);
        sb2.append(", isForWarningOnly=");
        return androidx.recyclerview.widget.c.c(sb2, this.f51700b, ')');
    }
}
