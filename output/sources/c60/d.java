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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f6465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6467d;

    public d(@NotNull String str, int i12, @NotNull String str2, boolean z12) {
        this.f6464a = str;
        this.f6465b = str2;
        this.f6466c = z12;
        this.f6467d = i12;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "91627110") ? (String) iSurgeon.surgeon$dispatch("91627110", new Object[]{this}) : this.f6465b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1990848073") ? ((Boolean) iSurgeon.surgeon$dispatch("-1990848073", new Object[]{this})).booleanValue() : this.f6466c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1907553305") ? ((Integer) iSurgeon.surgeon$dispatch("1907553305", new Object[]{this})).intValue() : this.f6467d;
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
        return i.a(this.f6464a, dVar.f6464a) && i.a(this.f6465b, dVar.f6465b) && this.f6466c == dVar.f6466c && this.f6467d == dVar.f6467d;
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
        int iA = d1.a(this.f6464a.hashCode() * 31, 31, this.f6465b);
        boolean z12 = this.f6466c;
        return ((iA + (z12 ? 1 : z12)) * 31) + this.f6467d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388393801")) {
            return (String) iSurgeon.surgeon$dispatch("-1388393801", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SkuPathInfo(skuId=");
        sb2.append(this.f6464a);
        sb2.append(", path=");
        sb2.append(this.f6465b);
        sb2.append(", salable=");
        sb2.append(this.f6466c);
        sb2.append(", skuStock=");
        return android.taobao.windvane.webview.c.a(sb2, this.f6467d, ')');
    }
}
