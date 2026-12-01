package ja;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f14225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f14226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f14227c;

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        i.f(str, "exposureTime");
        i.f(str3, "pageIndex");
        this.f14225a = str;
        this.f14226b = str2;
        this.f14227c = str3;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1575333732") ? (String) iSurgeon.surgeon$dispatch("-1575333732", new Object[]{this}) : this.f14225a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2096245103") ? (String) iSurgeon.surgeon$dispatch("-2096245103", new Object[]{this}) : this.f14227c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "509647864") ? (String) iSurgeon.surgeon$dispatch("509647864", new Object[]{this}) : this.f14226b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014988701")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2014988701", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f14225a, aVar.f14225a) && i.a(this.f14226b, aVar.f14226b) && i.a(this.f14227c, aVar.f14227c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-652273836") ? ((Integer) iSurgeon.surgeon$dispatch("-652273836", new Object[]{this})).intValue() : this.f14227c.hashCode() + d1.a(this.f14225a.hashCode() * 31, 31, this.f14226b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848183504")) {
            return (String) iSurgeon.surgeon$dispatch("-848183504", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ExposureItem(exposureTime=");
        sb2.append(this.f14225a);
        sb2.append(", productId=");
        sb2.append(this.f14226b);
        sb2.append(", pageIndex=");
        return z0.b(sb2, this.f14227c, ')');
    }
}
