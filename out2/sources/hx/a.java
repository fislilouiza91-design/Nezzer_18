package hx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.types.CategoryLayoutArea;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final CategoryLayoutArea b;
    public final boolean c;

    public a(@NotNull String str, @NotNull CategoryLayoutArea categoryLayoutArea, boolean z) {
        kotlin.jvm.internal.i.f(str, "key");
        kotlin.jvm.internal.i.f(categoryLayoutArea, "area");
        this.a = str;
        this.b = categoryLayoutArea;
        this.c = z;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "185738979") ? (String) iSurgeon.surgeon$dispatch("185738979", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1586179879")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1586179879", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (kotlin.jvm.internal.i.a(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c) {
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
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        boolean z = this.c;
        return iHashCode + (z ? 1 : z);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1256355098")) {
            return (String) iSurgeon.surgeon$dispatch("-1256355098", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryBlock(key=");
        sb.append(this.a);
        sb.append(", area=");
        sb.append(this.b);
        sb.append(", implemented=");
        return androidx.recyclerview.widget.c.c(sb, this.c, ')');
    }
}
