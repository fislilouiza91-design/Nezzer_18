package fw;

import androidx.recyclerview.widget.c;
import com.alibaba.aliexpresshd.home.ui.j;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @NotNull
    public final Map<String, JSONObject> b;
    public final boolean c;

    public b(int i, @NotNull Map<String, ? extends JSONObject> map, boolean z) {
        i.f(map, "params");
        this.a = i;
        this.b = map;
        this.c = z;
    }

    @NotNull
    public final Map<String, JSONObject> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "455780744") ? (Map) iSurgeon.surgeon$dispatch("455780744", new Object[]{this}) : this.b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "894379267") ? ((Integer) iSurgeon.surgeon$dispatch("894379267", new Object[]{this})).intValue() : this.a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-669545822") ? ((Boolean) iSurgeon.surgeon$dispatch("-669545822", new Object[]{this})).booleanValue() : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821754020")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-821754020", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.a == bVar.a && i.a(this.b, bVar.b) && this.c == bVar.c) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "518206227")) {
            return ((Integer) iSurgeon.surgeon$dispatch("518206227", new Object[]{this})).intValue();
        }
        int iB = j.b(this.a * 31, 31, this.b);
        boolean z = this.c;
        return iB + (z ? 1 : z);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1407105361")) {
            return (String) iSurgeon.surgeon$dispatch("1407105361", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RecommendSubTabRequest(position=");
        sb.append(this.a);
        sb.append(", params=");
        sb.append(this.b);
        sb.append(", isRefresh=");
        return c.c(sb, this.c, ')');
    }
}
