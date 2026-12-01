package hx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.types.CategoryLayoutArea;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f55345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CategoryLayoutArea f55346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f55347c;

    public a(@NotNull String key, @NotNull CategoryLayoutArea area, boolean z12) {
        kotlin.jvm.internal.i.f(key, "key");
        kotlin.jvm.internal.i.f(area, "area");
        this.f55345a = key;
        this.f55346b = area;
        this.f55347c = z12;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "185738979") ? (String) iSurgeon.surgeon$dispatch("185738979", new Object[]{this}) : this.f55345a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1586179879")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1586179879", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (kotlin.jvm.internal.i.a(this.f55345a, aVar.f55345a) && this.f55346b == aVar.f55346b && this.f55347c == aVar.f55347c) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1938837726")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1938837726", new Object[]{this})).intValue();
        }
        int iHashCode = (this.f55346b.hashCode() + (this.f55345a.hashCode() * 31)) * 31;
        boolean z12 = this.f55347c;
        return iHashCode + (z12 ? 1 : z12);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1256355098")) {
            return (String) iSurgeon.surgeon$dispatch("-1256355098", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CategoryBlock(key=");
        sb2.append(this.f55345a);
        sb2.append(", area=");
        sb2.append(this.f55346b);
        sb2.append(", implemented=");
        return androidx.recyclerview.widget.c.c(sb2, this.f55347c, ')');
    }
}
