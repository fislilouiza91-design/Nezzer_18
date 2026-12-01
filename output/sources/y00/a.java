package y00;

import android.taobao.windvane.webview.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f73661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f73663d;

    public a() {
        this(0);
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1059346429") ? ((Integer) iSurgeon.surgeon$dispatch("1059346429", new Object[]{this})).intValue() : this.f73661b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1374988466") ? ((Integer) iSurgeon.surgeon$dispatch("-1374988466", new Object[]{this})).intValue() : this.f73660a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "334795990") ? ((Boolean) iSurgeon.surgeon$dispatch("334795990", new Object[]{this})).booleanValue() : this.f73662c;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-664343846") ? ((Integer) iSurgeon.surgeon$dispatch("-664343846", new Object[]{this})).intValue() : this.f73663d;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1241027409")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1241027409", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f73660a == aVar.f73660a && this.f73661b == aVar.f73661b && this.f73662c == aVar.f73662c && this.f73663d == aVar.f73663d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1343179016")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1343179016", new Object[]{this})).intValue();
        }
        int i12 = ((this.f73660a * 31) + this.f73661b) * 31;
        boolean z12 = this.f73662c;
        return ((i12 + (z12 ? 1 : z12)) * 31) + this.f73663d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "928820220")) {
            return (String) iSurgeon.surgeon$dispatch("928820220", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("FeedbackConfig(displayPosition=");
        sb2.append(this.f73660a);
        sb2.append(", displayLessThan=");
        sb2.append(this.f73661b);
        sb2.append(", displayWhenFilter=");
        sb2.append(this.f73662c);
        sb2.append(", hideDaysAfterSelect=");
        return c.a(sb2, this.f73663d, ')');
    }

    public /* synthetic */ a(int i12) {
        this(9, 20, 14, true);
    }

    public a(int i12, int i13, int i14, boolean z12) {
        this.f73660a = i12;
        this.f73661b = i13;
        this.f73662c = z12;
        this.f73663d = i14;
    }
}
