package kotlin.reflect.jvm.internal.impl.load.java;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v {

    @NotNull
    public static final v d = new v(ReportLevel.STRICT, 6);

    @NotNull
    public final ReportLevel a;

    @Nullable
    public final kotlin.d b;

    @NotNull
    public final ReportLevel c;

    public v(@NotNull ReportLevel reportLevelBefore, @Nullable kotlin.d dVar, @NotNull ReportLevel reportLevelAfter) {
        kotlin.jvm.internal.i.f(reportLevelBefore, "reportLevelBefore");
        kotlin.jvm.internal.i.f(reportLevelAfter, "reportLevelAfter");
        this.a = reportLevelBefore;
        this.b = dVar;
        this.c = reportLevelAfter;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.a == vVar.a && kotlin.jvm.internal.i.a(this.b, vVar.b) && this.c == vVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        kotlin.d dVar = this.b;
        return this.c.hashCode() + ((iHashCode + (dVar == null ? 0 : dVar.d)) * 31);
    }

    @NotNull
    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.a + ", sinceVersion=" + this.b + ", reportLevelAfter=" + this.c + ')';
    }

    public v(ReportLevel reportLevel, int i) {
        this(reportLevel, (i & 2) != 0 ? new kotlin.d(1, 0, 0) : null, reportLevel);
    }
}
