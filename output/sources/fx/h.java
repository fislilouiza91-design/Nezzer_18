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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CategoryParseErrorType f53158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f53159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f53160c;

    public h(CategoryParseErrorType type, String str, int i12) {
        str = (i12 & 2) != 0 ? null : str;
        boolean z12 = type == CategoryParseErrorType.NETWORK_ERROR;
        i.f(type, "type");
        this.f53158a = type;
        this.f53159b = str;
        this.f53160c = z12;
    }

    @NotNull
    public final CategoryParseErrorType a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-525206709") ? (CategoryParseErrorType) iSurgeon.surgeon$dispatch("-525206709", new Object[]{this}) : this.f53158a;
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
        return this.f53158a == hVar.f53158a && i.a(this.f53159b, hVar.f53159b) && this.f53160c == hVar.f53160c;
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
        int iHashCode = this.f53158a.hashCode() * 31;
        String str = this.f53159b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        boolean z12 = this.f53160c;
        return iHashCode2 + (z12 ? 1 : z12);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372080562")) {
            return (String) iSurgeon.surgeon$dispatch("1372080562", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CategoryParseError(type=");
        sb2.append(this.f53158a);
        sb2.append(", message=");
        sb2.append(this.f53159b);
        sb2.append(", isNetworkError=");
        return androidx.recyclerview.widget.c.c(sb2, this.f53160c, ')');
    }
}
