package a20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f31e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f33b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final z10.b f35d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b a(@NotNull z10.b info) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-188026134")) {
                return (b) iSurgeon.surgeon$dispatch("-188026134", new Object[]{this, info});
            }
            i.f(info, "info");
            return new b(info.a(), info.c(), true, info);
        }
    }

    public /* synthetic */ b(int i12, String str, int i13) {
        this(i12, str, (i13 & 4) == 0, null);
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1504837205") ? ((Integer) iSurgeon.surgeon$dispatch("1504837205", new Object[]{this})).intValue() : this.f32a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "689994572") ? (String) iSurgeon.surgeon$dispatch("689994572", new Object[]{this}) : this.f33b;
    }

    @Nullable
    public final z10.b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-847875124") ? (z10.b) iSurgeon.surgeon$dispatch("-847875124", new Object[]{this}) : this.f35d;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1341095931") ? ((Boolean) iSurgeon.surgeon$dispatch("-1341095931", new Object[]{this})).booleanValue() : this.f34c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171230086")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("171230086", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f32a == bVar.f32a && i.a(this.f33b, bVar.f33b) && this.f34c == bVar.f34c && i.a(this.f35d, bVar.f35d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "181699389")) {
            return ((Integer) iSurgeon.surgeon$dispatch("181699389", new Object[]{this})).intValue();
        }
        int i12 = this.f32a * 31;
        String str = this.f33b;
        int iHashCode = (i12 + (str == null ? 0 : str.hashCode())) * 31;
        boolean z12 = this.f34c;
        int i13 = (iHashCode + (z12 ? 1 : z12)) * 31;
        z10.b bVar = this.f35d;
        return i13 + (bVar != null ? bVar.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2124841575")) {
            return (String) iSurgeon.surgeon$dispatch("2124841575", new Object[]{this});
        }
        return "ResultError(code=" + this.f32a + ", message=" + this.f33b + ", isNetworkError=" + this.f34c + ", networkErrorInfo=" + this.f35d + ')';
    }

    public b(int i12, @Nullable String str, boolean z12, @Nullable z10.b bVar) {
        this.f32a = i12;
        this.f33b = str;
        this.f34c = z12;
        this.f35d = bVar;
    }
}
