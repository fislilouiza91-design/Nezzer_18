package nq1;

import aa0.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final e f63243d = new e(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f63244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f63245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f63246c;

    public e() {
        this(0);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        eVar.getClass();
        return this.f63244a == eVar.f63244a && this.f63245b == eVar.f63245b && this.f63246c == eVar.f63246c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        boolean z12 = this.f63244a;
        ?? r1 = z12;
        if (z12) {
            r1 = 1;
        }
        int i12 = r1 * 31;
        boolean z13 = this.f63245b;
        ?? r6 = z13;
        if (z13) {
            r6 = 1;
        }
        int i13 = (i12 + r6) * 31;
        boolean z14 = this.f63246c;
        return (i13 + (z14 ? 1 : z14)) * 961;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KsoupHtmlOptions(xmlMode=false, decodeEntities=");
        sb2.append(this.f63244a);
        sb2.append(", lowerCaseTags=");
        sb2.append(this.f63245b);
        sb2.append(", lowerCaseAttributeNames=");
        return z0.c(sb2, ", recognizeCDATA=false, recognizeSelfClosing=false)", this.f63246c);
    }

    public e(int i12) {
        this.f63244a = true;
        this.f63245b = true;
        this.f63246c = true;
    }
}
