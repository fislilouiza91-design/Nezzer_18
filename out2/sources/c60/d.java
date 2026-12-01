package c60;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final boolean c;
    public final int d;

    public d(@NotNull String str, int i, @NotNull String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "91627110") ? (String) iSurgeon.surgeon$dispatch("91627110", new Object[]{this}) : this.b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1990848073") ? ((Boolean) iSurgeon.surgeon$dispatch("-1990848073", new Object[]{this})).booleanValue() : this.c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1907553305") ? ((Integer) iSurgeon.surgeon$dispatch("1907553305", new Object[]{this})).intValue() : this.d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581920566")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1581920566", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.a, dVar.a) && i.a(this.b, dVar.b) && this.c == dVar.c && this.d == dVar.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1352970003")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1352970003", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
        boolean z = this.c;
        return ((iA + (z ? 1 : z)) * 31) + this.d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388393801")) {
            return (String) iSurgeon.surgeon$dispatch("-1388393801", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SkuPathInfo(skuId=");
        sb.append(this.a);
        sb.append(", path=");
        sb.append(this.b);
        sb.append(", salable=");
        sb.append(this.c);
        sb.append(", skuStock=");
        return android.taobao.windvane.webview.c.a(sb, this.d, ')');
    }
}
