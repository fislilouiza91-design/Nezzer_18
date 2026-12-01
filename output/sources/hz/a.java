package hz;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f55474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f55475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f55476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f55477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f55478e;

    public a() {
        this(31, null);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2057530512") ? (String) iSurgeon.surgeon$dispatch("2057530512", new Object[]{this}) : this.f55475b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "411367260") ? (String) iSurgeon.surgeon$dispatch("411367260", new Object[]{this}) : this.f55477d;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1649859111") ? (Map) iSurgeon.surgeon$dispatch("-1649859111", new Object[]{this}) : this.f55478e;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-213838376") ? (String) iSurgeon.surgeon$dispatch("-213838376", new Object[]{this}) : this.f55476c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1672080085")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1672080085", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f55474a, aVar.f55474a) && i.a(this.f55475b, aVar.f55475b) && i.a(this.f55476c, aVar.f55476c) && i.a(this.f55477d, aVar.f55477d) && i.a(this.f55478e, aVar.f55478e);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-816857374") ? ((Integer) iSurgeon.surgeon$dispatch("-816857374", new Object[]{this})).intValue() : this.f55478e.hashCode() + d1.a(d1.a(d1.a(this.f55474a.hashCode() * 31, 31, this.f55475b), 31, this.f55476c), 31, this.f55477d);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "816801122")) {
            return (String) iSurgeon.surgeon$dispatch("816801122", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("RcmdRequest(api=");
        sb2.append(this.f55474a);
        sb2.append(", alias=");
        sb2.append(this.f55475b);
        sb2.append(", version=");
        sb2.append(this.f55476c);
        sb2.append(", appId=");
        sb2.append(this.f55477d);
        sb2.append(", params=");
        return m.b(sb2, this.f55478e, ')');
    }

    public a(int i12, Map params) {
        String str = (i12 & 8) != 0 ? "" : "668";
        params = (i12 & 16) != 0 ? i0.e() : params;
        i.f(params, "params");
        this.f55474a = "aeGsearch";
        this.f55475b = "mtop.relationrecommend.aliexpressrecommend.recommend";
        this.f55476c = "1.0";
        this.f55477d = str;
        this.f55478e = params;
    }
}
