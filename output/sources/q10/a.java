package q10;

import androidx.credentials.d1;
import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f66137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f66138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f66139c;

    public a(@NotNull String str, @NotNull String str2, boolean z12) {
        this.f66137a = str;
        this.f66138b = str2;
        this.f66139c = z12;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "584981760") ? ((Boolean) iSurgeon.surgeon$dispatch("584981760", new Object[]{this})).booleanValue() : this.f66139c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "574705709") ? (String) iSurgeon.surgeon$dispatch("574705709", new Object[]{this}) : this.f66138b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54390419")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-54390419", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f66137a, aVar.f66137a) && i.a(this.f66138b, aVar.f66138b) && this.f66139c == aVar.f66139c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1030782756")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1030782756", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.f66137a.hashCode() * 31, 31, this.f66138b);
        boolean z12 = this.f66139c;
        return iA + (z12 ? 1 : z12);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574426784")) {
            return (String) iSurgeon.surgeon$dispatch("-574426784", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("NoResultConfig(tipsType=");
        sb2.append(this.f66137a);
        sb2.append(", tipsMessage=");
        sb2.append(this.f66138b);
        sb2.append(", showImageSearch=");
        return c.c(sb2, this.f66139c, ')');
    }
}
