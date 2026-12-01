package xw;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f73435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f73436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f73437c;

    public b() {
        throw null;
    }

    public b(int i12, String str, Map extraParams, boolean z12) {
        str = (i12 & 2) != 0 ? null : str;
        extraParams = (i12 & 4) != 0 ? i0.e() : extraParams;
        i.f(extraParams, "extraParams");
        this.f73435a = z12;
        this.f73436b = str;
        this.f73437c = extraParams;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "908893536") ? ((Boolean) iSurgeon.surgeon$dispatch("908893536", new Object[]{this})).booleanValue() : this.f73435a;
    }

    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1582299278") ? (Map) iSurgeon.surgeon$dispatch("1582299278", new Object[]{this}) : this.f73437c;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "523815648") ? (String) iSurgeon.surgeon$dispatch("523815648", new Object[]{this}) : this.f73436b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "124725210")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("124725210", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f73435a == bVar.f73435a && i.a(this.f73436b, bVar.f73436b) && i.a(this.f73437c, bVar.f73437c)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1961496465")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1961496465", new Object[]{this})).intValue();
        }
        boolean z12 = this.f73435a;
        int i12 = (z12 ? 1 : z12) * 31;
        String str = this.f73436b;
        return this.f73437c.hashCode() + ((i12 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683190419")) {
            return (String) iSurgeon.surgeon$dispatch("683190419", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PageForceRefreshEvent(deferred=");
        sb2.append(this.f73435a);
        sb2.append(", url=");
        sb2.append(this.f73436b);
        sb2.append(", extraParams=");
        return m.b(sb2, this.f73437c, ')');
    }
}
