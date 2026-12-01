package g01;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.form.component.utils.TipMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f53296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f53297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final TipMode f53298c;

    public n(boolean z12, @Nullable String str, @Nullable TipMode tipMode) {
        this.f53296a = z12;
        this.f53297b = str;
        this.f53298c = tipMode;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-736588286") ? (String) iSurgeon.surgeon$dispatch("-736588286", new Object[]{this}) : this.f53297b;
    }

    @Nullable
    public final TipMode b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1375656021") ? (TipMode) iSurgeon.surgeon$dispatch("1375656021", new Object[]{this}) : this.f53298c;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-340092872") ? ((Boolean) iSurgeon.surgeon$dispatch("-340092872", new Object[]{this})).booleanValue() : this.f53296a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660205785")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1660205785", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof n) {
                n nVar = (n) obj;
                if (this.f53296a != nVar.f53296a || !kotlin.jvm.internal.i.a(this.f53297b, nVar.f53297b) || !this.f53298c.equals(nVar.f53298c)) {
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
        if (InstrumentAPI.support(iSurgeon, "-1474592624")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1474592624", new Object[]{this})).intValue();
        }
        boolean z12 = this.f53296a;
        int i12 = (z12 ? 1 : z12) * 31;
        String str = this.f53297b;
        return this.f53298c.hashCode() + ((i12 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1038447988")) {
            return (String) iSurgeon.surgeon$dispatch("1038447988", new Object[]{this});
        }
        return "TipInfo(isError=" + this.f53296a + ", tipContent=" + this.f53297b + ", tipMode=" + this.f53298c + ")";
    }
}
