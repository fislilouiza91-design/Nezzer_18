package g00;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a;

    @Nullable
    public final String b;

    public b(@Nullable String str, @NotNull ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @NotNull
    public final List<c> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-834600301") ? (List) iSurgeon.surgeon$dispatch("-834600301", new Object[]{this}) : this.a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1594715841") ? (String) iSurgeon.surgeon$dispatch("-1594715841", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "918768575")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("918768575", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.a.equals(bVar.a) && i.a(this.b, bVar.b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1627692406")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1627692406", new Object[]{this})).intValue();
        }
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471269042")) {
            return (String) iSurgeon.surgeon$dispatch("-471269042", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SortBarData(items=");
        sb.append(this.a);
        sb.append(", tppBuckets=");
        return z0.b(sb, this.b, ')');
    }
}
