package lw;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final C0753a f61437e = new C0753a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f61440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f61441d;

    /* JADX INFO: renamed from: lw.a$a, reason: collision with other inner class name */
    public static final class C0753a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1609427443") ? (a) iSurgeon.surgeon$dispatch("1609427443", new Object[]{this, Boolean.FALSE}) : new a(null, 0, null, false);
        }
    }

    public a(@Nullable String str, int i12, @Nullable String str2, boolean z12) {
        this.f61438a = z12;
        this.f61439b = i12;
        this.f61440c = str;
        this.f61441d = str2;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1611464362") ? ((Integer) iSurgeon.surgeon$dispatch("1611464362", new Object[]{this})).intValue() : this.f61439b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1640920682") ? ((Boolean) iSurgeon.surgeon$dispatch("-1640920682", new Object[]{this})).booleanValue() : this.f61438a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1535382848")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1535382848", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f61438a == aVar.f61438a && this.f61439b == aVar.f61439b && kotlin.jvm.internal.i.a(this.f61440c, aVar.f61440c) && kotlin.jvm.internal.i.a(this.f61441d, aVar.f61441d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1264748791")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1264748791", new Object[]{this})).intValue();
        }
        boolean z12 = this.f61438a;
        int i12 = (((z12 ? 1 : z12) * 31) + this.f61439b) * 31;
        String str = this.f61440c;
        int iHashCode = (i12 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f61441d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463904237")) {
            return (String) iSurgeon.surgeon$dispatch("1463904237", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CoinApiResult(success=");
        sb2.append(this.f61438a);
        sb2.append(", coinCount=");
        sb2.append(this.f61439b);
        sb2.append(", title=");
        sb2.append(this.f61440c);
        sb2.append(", subTitle=");
        return z0.b(sb2, this.f61441d, ')');
    }
}
