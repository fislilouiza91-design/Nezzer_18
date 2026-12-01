package dt;

import androidx.credentials.d1;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f51588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f51589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f51590c;

    public d() {
        this(false, 15);
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "162926165") ? ((Integer) iSurgeon.surgeon$dispatch("162926165", new Object[]{this})).intValue() : this.f51589b;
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
        return InstrumentAPI.support(iSurgeon, "1557524389") ? (String) iSurgeon.surgeon$dispatch("1557524389", new Object[]{this}) : this.f51590c;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1625028281") ? ((Boolean) iSurgeon.surgeon$dispatch("-1625028281", new Object[]{this})).booleanValue() : this.f51588a;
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
            if (this.f51588a == dVar.f51588a && this.f51589b == dVar.f51589b && i.a(this.f51590c, dVar.f51590c)) {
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
        boolean z12 = this.f51588a;
        return d1.a((((z12 ? 1 : z12) * 31) + this.f51589b) * 31, 31, this.f51590c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1485450762")) {
            return (String) iSurgeon.surgeon$dispatch("-1485450762", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("StickyInfo(isSticky=");
        sb2.append(this.f51588a);
        sb2.append(", stickyOffset=");
        sb2.append(this.f51589b);
        sb2.append(", stickyType=");
        return a0.b(sb2, this.f51590c, ", stickyPriority=0)");
    }

    public d(boolean z12, int i12) {
        z12 = (i12 & 1) != 0 ? false : z12;
        String str = (i12 & 4) != 0 ? "" : ProtocolConst.VAL_CORNER_TYPE_TOP;
        this.f51588a = z12;
        this.f51589b = 0;
        this.f51590c = str;
    }
}
