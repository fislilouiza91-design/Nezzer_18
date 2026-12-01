package sy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final int b;

    public a() {
        this(0, 0);
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "415082552") ? ((Integer) iSurgeon.surgeon$dispatch("415082552", new Object[]{this})).intValue() : this.b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "275997235") ? ((Integer) iSurgeon.surgeon$dispatch("275997235", new Object[]{this})).intValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784046063")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1784046063", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2035428408") ? ((Integer) iSurgeon.surgeon$dispatch("-2035428408", new Object[]{this})).intValue() : (this.a * 31) + this.b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1640823100")) {
            return (String) iSurgeon.surgeon$dispatch("1640823100", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("JarvisInsertHistory(times=");
        sb.append(this.a);
        sb.append(", lastPosition=");
        return android.taobao.windvane.webview.c.a(sb, this.b, ')');
    }

    public a(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
