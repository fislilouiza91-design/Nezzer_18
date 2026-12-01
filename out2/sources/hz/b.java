package hz;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @NotNull
    public final String b;

    public b(int i, @NotNull String str) {
        i.f(str, "message");
        this.a = i;
        this.b = str;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367502911")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1367502911", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.a == bVar.a && i.a(this.b, bVar.b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1518656136") ? ((Integer) iSurgeon.surgeon$dispatch("-1518656136", new Object[]{this})).intValue() : this.b.hashCode() + (this.a * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1668758924")) {
            return (String) iSurgeon.surgeon$dispatch("1668758924", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RcmdTabPageParseError(code=");
        sb.append(this.a);
        sb.append(", message=");
        return z0.b(sb, this.b, ')');
    }
}
