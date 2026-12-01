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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f71153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f71154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f71155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f71156d;

    public d(@NotNull String str, int i12, boolean z12, boolean z13) {
        this.f71153a = z12;
        this.f71154b = z13;
        this.f71155c = str;
        this.f71156d = i12;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1359914702") ? ((Integer) iSurgeon.surgeon$dispatch("-1359914702", new Object[]{this})).intValue() : this.f71156d;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "346501027") ? (String) iSurgeon.surgeon$dispatch("346501027", new Object[]{this}) : this.f71155c;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2099417904") ? ((Boolean) iSurgeon.surgeon$dispatch("-2099417904", new Object[]{this})).booleanValue() : this.f71154b;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1232937090") ? ((Boolean) iSurgeon.surgeon$dispatch("-1232937090", new Object[]{this})).booleanValue() : this.f71153a;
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
        return this.f71153a == dVar.f71153a && this.f71154b == dVar.f71154b && i.a(this.f71155c, dVar.f71155c) && this.f71156d == dVar.f71156d;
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
        boolean z12 = this.f71153a;
        if (z12) {
            r1 = z12;
            r1 = 1;
        }
        r1 = z12;
        int i12 = r1 * 31;
        boolean z13 = this.f71154b;
        return d1.a((i12 + (z13 ? 1 : z13)) * 31, 31, this.f71155c) + this.f71156d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-330699442")) {
            return (String) iSurgeon.surgeon$dispatch("-330699442", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SearchRequestErrorEvent(isNetworkError=");
        sb2.append(this.f71153a);
        sb2.append(", isEmptyResult=");
        sb2.append(this.f71154b);
        sb2.append(", errorMsg=");
        sb2.append(this.f71155c);
        sb2.append(", errorCode=");
        return android.taobao.windvane.webview.c.a(sb2, this.f71156d, ')');
    }
}
