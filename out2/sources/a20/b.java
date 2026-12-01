package a20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a e = new a();
    public final int a;

    @Nullable
    public final String b;
    public final boolean c;

    @Nullable
    public final z10.b d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b a(@NotNull z10.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-188026134")) {
                return (b) iSurgeon.surgeon$dispatch("-188026134", new Object[]{this, bVar});
            }
            i.f(bVar, "info");
            return new b(bVar.a(), bVar.c(), true, bVar);
        }
    }

    public /* synthetic */ b(int i, String str, int i2) {
        this(i, str, (i2 & 4) == 0, null);
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1504837205") ? ((Integer) iSurgeon.surgeon$dispatch("1504837205", new Object[]{this})).intValue() : this.a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "689994572") ? (String) iSurgeon.surgeon$dispatch("689994572", new Object[]{this}) : this.b;
    }

    @Nullable
    public final z10.b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-847875124") ? (z10.b) iSurgeon.surgeon$dispatch("-847875124", new Object[]{this}) : this.d;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1341095931") ? ((Boolean) iSurgeon.surgeon$dispatch("-1341095931", new Object[]{this})).booleanValue() : this.c;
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
        return this.a == bVar.a && i.a(this.b, bVar.b) && this.c == bVar.c && i.a(this.d, bVar.d);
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
        int i = this.a * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.c;
        int i2 = (iHashCode + (z ? 1 : z)) * 31;
        z10.b bVar = this.d;
        return i2 + (bVar != null ? bVar.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2124841575")) {
            return (String) iSurgeon.surgeon$dispatch("2124841575", new Object[]{this});
        }
        return "ResultError(code=" + this.a + ", message=" + this.b + ", isNetworkError=" + this.c + ", networkErrorInfo=" + this.d + ')';
    }

    public b(int i, @Nullable String str, boolean z, @Nullable z10.b bVar) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = bVar;
    }
}
