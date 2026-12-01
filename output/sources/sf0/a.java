package sf0;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f68105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f68106b;

    public a(@Nullable String str, @Nullable String str2) {
        this.f68105a = str;
        this.f68106b = str2;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "710354118") ? (String) iSurgeon.surgeon$dispatch("710354118", new Object[]{this}) : this.f68105a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-497925439") ? (String) iSurgeon.surgeon$dispatch("-497925439", new Object[]{this}) : this.f68106b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1134893825")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1134893825", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (!i.a(this.f68105a, aVar.f68105a) || !i.a(this.f68106b, aVar.f68106b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1232516790")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1232516790", new Object[]{this})).intValue();
        }
        String str = this.f68105a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f68106b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "289705998")) {
            return (String) iSurgeon.surgeon$dispatch("289705998", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CouponIdInfo(assignCode=");
        sb2.append(this.f68105a);
        sb2.append(", oldPromotionId=");
        return a0.b(sb2, this.f68106b, ")");
    }
}
