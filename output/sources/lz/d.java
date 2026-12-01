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

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f61569f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final d f61570g = new d(0, false, false, (CommonRecommendDataSource) null, 31);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f61572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f61573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final CommonRecommendDataSource f61574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f61575e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final d a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1786939606") ? (d) iSurgeon.surgeon$dispatch("-1786939606", new Object[]{this}) : d.f61570g;
        }
    }

    public d() {
        this(0, false, false, (CommonRecommendDataSource) null, 31);
    }

    public static d a(d dVar, boolean z12, String str) {
        int i12 = dVar.f61571a;
        boolean z13 = dVar.f61572b;
        CommonRecommendDataSource dataSource = dVar.f61574d;
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "857118849")) {
            return (d) iSurgeon.surgeon$dispatch("857118849", new Object[]{dVar, Integer.valueOf(i12), Boolean.valueOf(z13), Boolean.valueOf(z12), dataSource, str});
        }
        i.f(dataSource, "dataSource");
        return new d(i12, z13, z12, dataSource, str);
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1071752880") ? (String) iSurgeon.surgeon$dispatch("1071752880", new Object[]{this}) : this.f61575e;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "754425360") ? ((Boolean) iSurgeon.surgeon$dispatch("754425360", new Object[]{this})).booleanValue() : this.f61572b;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "876180019") ? ((Integer) iSurgeon.surgeon$dispatch("876180019", new Object[]{this})).intValue() : this.f61571a;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1953586551") ? ((Boolean) iSurgeon.surgeon$dispatch("1953586551", new Object[]{this})).booleanValue() : this.f61573c;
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
        return this.f61571a == dVar.f61571a && this.f61572b == dVar.f61572b && this.f61573c == dVar.f61573c && this.f61574d == dVar.f61574d && i.a(this.f61575e, dVar.f61575e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final int hashCode() {
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440727421")) {
            return ((Integer) iSurgeon.surgeon$dispatch("440727421", new Object[]{this})).intValue();
        }
        int i12 = this.f61571a * 31;
        boolean z12 = this.f61572b;
        if (z12) {
            r6 = z12;
            r6 = 1;
        }
        r6 = z12;
        int i13 = (i12 + r6) * 31;
        boolean z13 = this.f61573c;
        int iHashCode = (this.f61574d.hashCode() + ((i13 + (z13 ? 1 : z13)) * 31)) * 31;
        String str = this.f61575e;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082805287")) {
            return (String) iSurgeon.surgeon$dispatch("2082805287", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CommonRecommendState(page=");
        sb2.append(this.f61571a);
        sb2.append(", hasMore=");
        sb2.append(this.f61572b);
        sb2.append(", isLoading=");
        sb2.append(this.f61573c);
        sb2.append(", dataSource=");
        sb2.append(this.f61574d);
        sb2.append(", errorMessage=");
        return z0.b(sb2, this.f61575e, ')');
    }

    public d(int i12, boolean z12, boolean z13, @NotNull CommonRecommendDataSource dataSource, @Nullable String str) {
        i.f(dataSource, "dataSource");
        this.f61571a = i12;
        this.f61572b = z12;
        this.f61573c = z13;
        this.f61574d = dataSource;
        this.f61575e = str;
    }

    public /* synthetic */ d(int i12, boolean z12, boolean z13, CommonRecommendDataSource commonRecommendDataSource, int i13) {
        this((i13 & 1) != 0 ? 0 : i12, (i13 & 2) != 0 ? false : z12, (i13 & 4) != 0 ? false : z13, (i13 & 8) != 0 ? CommonRecommendDataSource.NONE : commonRecommendDataSource, (String) null);
    }
}
