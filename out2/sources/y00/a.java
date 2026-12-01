package y00;

import android.taobao.windvane.webview.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final int b;
    public final boolean c;
    public final int d;

    public a() {
        this(0);
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1059346429") ? ((Integer) iSurgeon.surgeon$dispatch("1059346429", new Object[]{this})).intValue() : this.b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1374988466") ? ((Integer) iSurgeon.surgeon$dispatch("-1374988466", new Object[]{this})).intValue() : this.a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "334795990") ? ((Boolean) iSurgeon.surgeon$dispatch("334795990", new Object[]{this})).booleanValue() : this.c;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-664343846") ? ((Integer) iSurgeon.surgeon$dispatch("-664343846", new Object[]{this})).intValue() : this.d;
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
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d;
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
        int i = ((this.a * 31) + this.b) * 31;
        boolean z = this.c;
        return ((i + (z ? 1 : z)) * 31) + this.d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "928820220")) {
            return (String) iSurgeon.surgeon$dispatch("928820220", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("FeedbackConfig(displayPosition=");
        sb.append(this.a);
        sb.append(", displayLessThan=");
        sb.append(this.b);
        sb.append(", displayWhenFilter=");
        sb.append(this.c);
        sb.append(", hideDaysAfterSelect=");
        return c.a(sb, this.d, ')');
    }

    public /* synthetic */ a(int i) {
        this(9, 20, 14, true);
    }

    public a(int i, int i2, int i3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = i3;
    }
}
