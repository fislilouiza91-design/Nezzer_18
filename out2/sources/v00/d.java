package v00;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;
    public final boolean b;

    @NotNull
    public final String c;
    public final int d;

    public d(@NotNull String str, int i, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = i;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1359914702") ? ((Integer) iSurgeon.surgeon$dispatch("-1359914702", new Object[]{this})).intValue() : this.d;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "346501027") ? (String) iSurgeon.surgeon$dispatch("346501027", new Object[]{this}) : this.c;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2099417904") ? ((Boolean) iSurgeon.surgeon$dispatch("-2099417904", new Object[]{this})).booleanValue() : this.b;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1232937090") ? ((Boolean) iSurgeon.surgeon$dispatch("-1232937090", new Object[]{this})).booleanValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1754587071")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1754587071", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && this.b == dVar.b && i.a(this.c, dVar.c) && this.d == dVar.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final int hashCode() {
        ?? r1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1887318390")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1887318390", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        if (z) {
            r1 = z;
            r1 = 1;
        }
        r1 = z;
        int i = r1 * 31;
        boolean z2 = this.b;
        return d1.a((i + (z2 ? 1 : z2)) * 31, 31, this.c) + this.d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-330699442")) {
            return (String) iSurgeon.surgeon$dispatch("-330699442", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SearchRequestErrorEvent(isNetworkError=");
        sb.append(this.a);
        sb.append(", isEmptyResult=");
        sb.append(this.b);
        sb.append(", errorMsg=");
        sb.append(this.c);
        sb.append(", errorCode=");
        return android.taobao.windvane.webview.c.a(sb, this.d, ')');
    }
}
