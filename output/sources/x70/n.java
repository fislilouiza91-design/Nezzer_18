package x70;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f72891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f72892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72893c;

    public n(@Nullable String str, @Nullable String str2, boolean z12) {
        this.f72891a = str;
        this.f72892b = str2;
        this.f72893c = z12;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1718777381") ? (String) iSurgeon.surgeon$dispatch("1718777381", new Object[]{this}) : this.f72891a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2079798001") ? ((Boolean) iSurgeon.surgeon$dispatch("2079798001", new Object[]{this})).booleanValue() : this.f72893c;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2080763237") ? (String) iSurgeon.surgeon$dispatch("2080763237", new Object[]{this}) : this.f72892b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "181072685")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("181072685", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.i.a(this.f72891a, nVar.f72891a) && kotlin.jvm.internal.i.a(this.f72892b, nVar.f72892b) && this.f72893c == nVar.f72893c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-151723804")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-151723804", new Object[]{this})).intValue();
        }
        String str = this.f72891a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f72892b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z12 = this.f72893c;
        return iHashCode2 + (z12 ? 1 : z12);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1865005152")) {
            return (String) iSurgeon.surgeon$dispatch("-1865005152", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("TimeOptionItem(code=");
        sb2.append(this.f72891a);
        sb2.append(", text=");
        sb2.append(this.f72892b);
        sb2.append(", selected=");
        return androidx.recyclerview.widget.c.c(sb2, this.f72893c, ')');
    }
}
