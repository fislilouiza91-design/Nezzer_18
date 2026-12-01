package fx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.parse.CategoryParseErrorType;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CategoryParseErrorType a;

    @Nullable
    public final String b;
    public final boolean c;

    public h(CategoryParseErrorType categoryParseErrorType, String str, int i) {
        str = (i & 2) != 0 ? null : str;
        boolean z = categoryParseErrorType == CategoryParseErrorType.NETWORK_ERROR;
        i.f(categoryParseErrorType, "type");
        this.a = categoryParseErrorType;
        this.b = str;
        this.c = z;
    }

    @NotNull
    public final CategoryParseErrorType a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-525206709") ? (CategoryParseErrorType) iSurgeon.surgeon$dispatch("-525206709", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1654167845")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1654167845", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a == hVar.a && i.a(this.b, hVar.b) && this.c == hVar.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122340718")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1122340718", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        boolean z = this.c;
        return iHashCode2 + (z ? 1 : z);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372080562")) {
            return (String) iSurgeon.surgeon$dispatch("1372080562", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryParseError(type=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", isNetworkError=");
        return androidx.recyclerview.widget.c.c(sb, this.c, ')');
    }
}
