package z10;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f75015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f75016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f75017d;

    public b(int i12, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f75014a = i12;
        this.f75015b = str;
        this.f75016c = str2;
        this.f75017d = str3;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1746097762") ? ((Integer) iSurgeon.surgeon$dispatch("1746097762", new Object[]{this})).intValue() : this.f75014a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "195416460") ? (String) iSurgeon.surgeon$dispatch("195416460", new Object[]{this}) : this.f75016c;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1965705945") ? (String) iSurgeon.surgeon$dispatch("1965705945", new Object[]{this}) : this.f75015b;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1388991360") ? (String) iSurgeon.surgeon$dispatch("1388991360", new Object[]{this}) : this.f75017d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1961433319")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1961433319", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f75014a == bVar.f75014a && kotlin.jvm.internal.i.a(this.f75015b, bVar.f75015b) && kotlin.jvm.internal.i.a(this.f75016c, bVar.f75016c) && kotlin.jvm.internal.i.a(this.f75017d, bVar.f75017d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929157936")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-929157936", new Object[]{this})).intValue();
        }
        int i12 = this.f75014a * 31;
        String str = this.f75015b;
        int iHashCode = (i12 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f75016c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f75017d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "436785460")) {
            return (String) iSurgeon.surgeon$dispatch("436785460", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("NetworkErrorInfo(code=");
        sb2.append(this.f75014a);
        sb2.append(", message=");
        sb2.append(this.f75015b);
        sb2.append(", exceptionName=");
        sb2.append(this.f75016c);
        sb2.append(", retCode=");
        return z0.b(sb2, this.f75017d, ')');
    }
}
