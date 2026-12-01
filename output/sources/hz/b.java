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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f55480b;

    public b(int i12, @NotNull String message) {
        i.f(message, "message");
        this.f55479a = i12;
        this.f55480b = message;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367502911")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1367502911", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f55479a == bVar.f55479a && i.a(this.f55480b, bVar.f55480b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1518656136") ? ((Integer) iSurgeon.surgeon$dispatch("-1518656136", new Object[]{this})).intValue() : this.f55480b.hashCode() + (this.f55479a * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1668758924")) {
            return (String) iSurgeon.surgeon$dispatch("1668758924", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("RcmdTabPageParseError(code=");
        sb2.append(this.f55479a);
        sb2.append(", message=");
        return z0.b(sb2, this.f55480b, ')');
    }
}
