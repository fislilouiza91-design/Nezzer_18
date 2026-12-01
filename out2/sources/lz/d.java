package lz;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.service.recommend.CommonRecommendDataSource;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a f = new a();

    @NotNull
    public static final d g = new d(0, false, false, (CommonRecommendDataSource) null, 31);
    public final int a;
    public final boolean b;
    public final boolean c;

    @NotNull
    public final CommonRecommendDataSource d;

    @Nullable
    public final String e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final d a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1786939606") ? (d) iSurgeon.surgeon$dispatch("-1786939606", new Object[]{this}) : d.g;
        }
    }

    public d() {
        this(0, false, false, (CommonRecommendDataSource) null, 31);
    }

    public static d a(d dVar, boolean z, String str) {
        int i = dVar.a;
        boolean z2 = dVar.b;
        CommonRecommendDataSource commonRecommendDataSource = dVar.d;
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "857118849")) {
            return (d) iSurgeon.surgeon$dispatch("857118849", new Object[]{dVar, Integer.valueOf(i), Boolean.valueOf(z2), Boolean.valueOf(z), commonRecommendDataSource, str});
        }
        i.f(commonRecommendDataSource, "dataSource");
        return new d(i, z2, z, commonRecommendDataSource, str);
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1071752880") ? (String) iSurgeon.surgeon$dispatch("1071752880", new Object[]{this}) : this.e;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "754425360") ? ((Boolean) iSurgeon.surgeon$dispatch("754425360", new Object[]{this})).booleanValue() : this.b;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "876180019") ? ((Integer) iSurgeon.surgeon$dispatch("876180019", new Object[]{this})).intValue() : this.a;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1953586551") ? ((Boolean) iSurgeon.surgeon$dispatch("1953586551", new Object[]{this})).booleanValue() : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1555347398")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1555347398", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && this.b == dVar.b && this.c == dVar.c && this.d == dVar.d && i.a(this.e, dVar.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final int hashCode() {
        ?? r3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440727421")) {
            return ((Integer) iSurgeon.surgeon$dispatch("440727421", new Object[]{this})).intValue();
        }
        int i = this.a * 31;
        boolean z = this.b;
        if (z) {
            r3 = z;
            r3 = 1;
        }
        r3 = z;
        int i2 = (i + r3) * 31;
        boolean z2 = this.c;
        int iHashCode = (this.d.hashCode() + ((i2 + (z2 ? 1 : z2)) * 31)) * 31;
        String str = this.e;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082805287")) {
            return (String) iSurgeon.surgeon$dispatch("2082805287", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CommonRecommendState(page=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", isLoading=");
        sb.append(this.c);
        sb.append(", dataSource=");
        sb.append(this.d);
        sb.append(", errorMessage=");
        return z0.b(sb, this.e, ')');
    }

    public d(int i, boolean z, boolean z2, @NotNull CommonRecommendDataSource commonRecommendDataSource, @Nullable String str) {
        i.f(commonRecommendDataSource, "dataSource");
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = commonRecommendDataSource;
        this.e = str;
    }

    public /* synthetic */ d(int i, boolean z, boolean z2, CommonRecommendDataSource commonRecommendDataSource, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? CommonRecommendDataSource.NONE : commonRecommendDataSource, (String) null);
    }
}
