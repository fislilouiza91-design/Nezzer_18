package nz;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final a f63517h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final d f63518i = new d(0, 0, 0, false, true, false, "");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f63520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f63521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f63522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f63523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f63524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f63525g;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final d a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1907053676") ? (d) iSurgeon.surgeon$dispatch("1907053676", new Object[]{this}) : d.f63518i;
        }
    }

    public d(int i12, int i13, int i14, boolean z12, boolean z13, boolean z14, @NotNull String traceId) {
        i.f(traceId, "traceId");
        this.f63519a = i12;
        this.f63520b = i13;
        this.f63521c = i14;
        this.f63522d = z12;
        this.f63523e = z13;
        this.f63524f = z14;
        this.f63525g = traceId;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1709276031") ? ((Boolean) iSurgeon.surgeon$dispatch("1709276031", new Object[]{this})).booleanValue() : this.f63522d;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1518871137") ? ((Integer) iSurgeon.surgeon$dispatch("1518871137", new Object[]{this})).intValue() : this.f63520b;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1784732892") ? ((Integer) iSurgeon.surgeon$dispatch("-1784732892", new Object[]{this})).intValue() : this.f63519a;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-165215357") ? ((Integer) iSurgeon.surgeon$dispatch("-165215357", new Object[]{this})).intValue() : this.f63521c;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2033833014") ? (String) iSurgeon.surgeon$dispatch("2033833014", new Object[]{this}) : this.f63525g;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1430591755")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1430591755", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f63519a == dVar.f63519a && this.f63520b == dVar.f63520b && this.f63521c == dVar.f63521c && this.f63522d == dVar.f63522d && this.f63523e == dVar.f63523e && this.f63524f == dVar.f63524f && i.a(this.f63525g, dVar.f63525g)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1610183881") ? ((Boolean) iSurgeon.surgeon$dispatch("-1610183881", new Object[]{this})).booleanValue() : this.f63523e;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "321820200") ? ((Boolean) iSurgeon.surgeon$dispatch("321820200", new Object[]{this})).booleanValue() : this.f63524f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final int hashCode() {
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-443194196")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-443194196", new Object[]{this})).intValue();
        }
        int i12 = ((((this.f63519a * 31) + this.f63520b) * 31) + this.f63521c) * 31;
        boolean z12 = this.f63522d;
        if (z12) {
            r6 = z12;
            r6 = 1;
        }
        r6 = z12;
        int i13 = (i12 + r6) * 31;
        boolean z13 = this.f63523e;
        ?? r12 = z13;
        if (z13) {
            r12 = 1;
        }
        int i14 = (i13 + r12) * 31;
        boolean z14 = this.f63524f;
        return this.f63525g.hashCode() + ((i14 + (z14 ? 1 : z14)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286995240")) {
            return (String) iSurgeon.surgeon$dispatch("-286995240", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SearchListState(page=");
        sb2.append(this.f63519a);
        sb2.append(", itemCount=");
        sb2.append(this.f63520b);
        sb2.append(", renderedCount=");
        sb2.append(this.f63521c);
        sb2.append(", hasMore=");
        sb2.append(this.f63522d);
        sb2.append(", isEmpty=");
        sb2.append(this.f63523e);
        sb2.append(", isLoading=");
        sb2.append(this.f63524f);
        sb2.append(", traceId=");
        return z0.b(sb2, this.f63525g, ')');
    }
}
