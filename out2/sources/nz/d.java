package nz;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a h = new a();

    @NotNull
    public static final d i = new d(0, 0, 0, false, true, false, InitSecurityBridge.BLANK_STRING);
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    @NotNull
    public final String g;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final d a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1907053676") ? (d) iSurgeon.surgeon$dispatch("1907053676", new Object[]{this}) : d.i;
        }
    }

    public d(int i2, int i3, int i4, boolean z, boolean z2, boolean z3, @NotNull String str) {
        i.f(str, "traceId");
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = str;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1709276031") ? ((Boolean) iSurgeon.surgeon$dispatch("1709276031", new Object[]{this})).booleanValue() : this.d;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1518871137") ? ((Integer) iSurgeon.surgeon$dispatch("1518871137", new Object[]{this})).intValue() : this.b;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1784732892") ? ((Integer) iSurgeon.surgeon$dispatch("-1784732892", new Object[]{this})).intValue() : this.a;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-165215357") ? ((Integer) iSurgeon.surgeon$dispatch("-165215357", new Object[]{this})).intValue() : this.c;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2033833014") ? (String) iSurgeon.surgeon$dispatch("2033833014", new Object[]{this}) : this.g;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1430591755")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1430591755", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.a == dVar.a && this.b == dVar.b && this.c == dVar.c && this.d == dVar.d && this.e == dVar.e && this.f == dVar.f && i.a(this.g, dVar.g)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1610183881") ? ((Boolean) iSurgeon.surgeon$dispatch("-1610183881", new Object[]{this})).booleanValue() : this.e;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "321820200") ? ((Boolean) iSurgeon.surgeon$dispatch("321820200", new Object[]{this})).booleanValue() : this.f;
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
        ?? r2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-443194196")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-443194196", new Object[]{this})).intValue();
        }
        int i2 = ((((this.a * 31) + this.b) * 31) + this.c) * 31;
        boolean z = this.d;
        if (z) {
            r2 = z;
            r2 = 1;
        }
        r2 = z;
        int i3 = (i2 + r2) * 31;
        boolean z2 = this.e;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int i4 = (i3 + r3) * 31;
        boolean z3 = this.f;
        return this.g.hashCode() + ((i4 + (z3 ? 1 : z3)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286995240")) {
            return (String) iSurgeon.surgeon$dispatch("-286995240", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SearchListState(page=");
        sb.append(this.a);
        sb.append(", itemCount=");
        sb.append(this.b);
        sb.append(", renderedCount=");
        sb.append(this.c);
        sb.append(", hasMore=");
        sb.append(this.d);
        sb.append(", isEmpty=");
        sb.append(this.e);
        sb.append(", isLoading=");
        sb.append(this.f);
        sb.append(", traceId=");
        return z0.b(sb, this.g, ')');
    }
}
