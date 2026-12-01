package dt;

import androidx.credentials.d1;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;
    public final int b;

    @NotNull
    public final String c;

    public d() {
        this(false, 15);
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "162926165") ? ((Integer) iSurgeon.surgeon$dispatch("162926165", new Object[]{this})).intValue() : this.b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "994638756")) {
            return ((Integer) iSurgeon.surgeon$dispatch("994638756", new Object[]{this})).intValue();
        }
        return 0;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1557524389") ? (String) iSurgeon.surgeon$dispatch("1557524389", new Object[]{this}) : this.c;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1625028281") ? ((Boolean) iSurgeon.surgeon$dispatch("-1625028281", new Object[]{this})).booleanValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "193316375")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("193316375", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.a == dVar.a && this.b == dVar.b && i.a(this.c, dVar.c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057568818")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1057568818", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        return d1.a((((z ? 1 : z) * 31) + this.b) * 31, 31, this.c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1485450762")) {
            return (String) iSurgeon.surgeon$dispatch("-1485450762", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("StickyInfo(isSticky=");
        sb.append(this.a);
        sb.append(", stickyOffset=");
        sb.append(this.b);
        sb.append(", stickyType=");
        return a0.b(sb, this.c, ", stickyPriority=0)");
    }

    public d(boolean z, int i) {
        z = (i & 1) != 0 ? false : z;
        String str = (i & 4) != 0 ? InitSecurityBridge.BLANK_STRING : "top";
        this.a = z;
        this.b = 0;
        this.c = str;
    }
}
