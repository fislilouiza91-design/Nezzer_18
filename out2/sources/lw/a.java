package lw;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0162a e = new C0162a();
    public final boolean a;
    public final int b;

    @Nullable
    public final String c;

    @Nullable
    public final String d;

    /* JADX INFO: renamed from: lw.a$a, reason: collision with other inner class name */
    public static final class C0162a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1609427443") ? (a) iSurgeon.surgeon$dispatch("1609427443", new Object[]{this, Boolean.FALSE}) : new a(null, 0, null, false);
        }
    }

    public a(@Nullable String str, int i, @Nullable String str2, boolean z) {
        this.a = z;
        this.b = i;
        this.c = str;
        this.d = str2;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1611464362") ? ((Integer) iSurgeon.surgeon$dispatch("1611464362", new Object[]{this})).intValue() : this.b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1640920682") ? ((Boolean) iSurgeon.surgeon$dispatch("-1640920682", new Object[]{this})).booleanValue() : this.a;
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
        return this.a == aVar.a && this.b == aVar.b && kotlin.jvm.internal.i.a(this.c, aVar.c) && kotlin.jvm.internal.i.a(this.d, aVar.d);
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
        boolean z = this.a;
        int i = (((z ? 1 : z) * 31) + this.b) * 31;
        String str = this.c;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463904237")) {
            return (String) iSurgeon.surgeon$dispatch("1463904237", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CoinApiResult(success=");
        sb.append(this.a);
        sb.append(", coinCount=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", subTitle=");
        return z0.b(sb, this.d, ')');
    }
}
