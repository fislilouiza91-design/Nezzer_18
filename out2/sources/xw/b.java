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
    public final boolean a;

    @Nullable
    public final String b;

    @NotNull
    public final Map<String, String> c;

    public b() {
        throw null;
    }

    public b(int i, String str, Map map, boolean z) {
        str = (i & 2) != 0 ? null : str;
        map = (i & 4) != 0 ? i0.e() : map;
        i.f(map, "extraParams");
        this.a = z;
        this.b = str;
        this.c = map;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "908893536") ? ((Boolean) iSurgeon.surgeon$dispatch("908893536", new Object[]{this})).booleanValue() : this.a;
    }

    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1582299278") ? (Map) iSurgeon.surgeon$dispatch("1582299278", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "523815648") ? (String) iSurgeon.surgeon$dispatch("523815648", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "124725210")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("124725210", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.a == bVar.a && i.a(this.b, bVar.b) && i.a(this.c, bVar.c)) {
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
        boolean z = this.a;
        int i = (z ? 1 : z) * 31;
        String str = this.b;
        return this.c.hashCode() + ((i + (str != null ? str.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683190419")) {
            return (String) iSurgeon.surgeon$dispatch("683190419", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("PageForceRefreshEvent(deferred=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", extraParams=");
        return m.b(sb, this.c, ')');
    }
}
