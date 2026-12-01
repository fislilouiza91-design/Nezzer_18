package kotlin.reflect.jvm.internal.impl.load.java;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final v f58632d = new v(ReportLevel.STRICT, 6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ReportLevel f58633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final kotlin.d f58634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ReportLevel f58635c;

    public v(@NotNull ReportLevel reportLevelBefore, @Nullable kotlin.d dVar, @NotNull ReportLevel reportLevelAfter) {
        kotlin.jvm.internal.i.f(reportLevelBefore, "reportLevelBefore");
        kotlin.jvm.internal.i.f(reportLevelAfter, "reportLevelAfter");
        this.f58633a = reportLevelBefore;
        this.f58634b = dVar;
        this.f58635c = reportLevelAfter;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f58633a == vVar.f58633a && kotlin.jvm.internal.i.a(this.f58634b, vVar.f58634b) && this.f58635c == vVar.f58635c;
    }

    public final int hashCode() {
        int iHashCode = this.f58633a.hashCode() * 31;
        kotlin.d dVar = this.f58634b;
        return this.f58635c.hashCode() + ((iHashCode + (dVar == null ? 0 : dVar.f57963d)) * 31);
    }

    @NotNull
    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f58633a + ", sinceVersion=" + this.f58634b + ", reportLevelAfter=" + this.f58635c + ')';
    }

    public v(ReportLevel reportLevel, int i12) {
        this(reportLevel, (i12 & 2) != 0 ? new kotlin.d(1, 0, 0) : null, reportLevel);
    }
}
