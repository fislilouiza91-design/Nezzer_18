package ix;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final int b;

    public a(@NotNull String str, int i) {
        i.f(str, "dayKey");
        this.a = str;
        this.b = i;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1054591987") ? ((Integer) iSurgeon.surgeon$dispatch("-1054591987", new Object[]{this})).intValue() : this.b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1896179734") ? (String) iSurgeon.surgeon$dispatch("1896179734", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "266905320")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("266905320", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && this.b == aVar.b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-600872289") ? ((Integer) iSurgeon.surgeon$dispatch("-600872289", new Object[]{this})).intValue() : (this.a.hashCode() * 31) + this.b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "795806533")) {
            return (String) iSurgeon.surgeon$dispatch("795806533", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AddCartOverlayFatigueRecord(dayKey=");
        sb.append(this.a);
        sb.append(", dayCount=");
        return android.taobao.windvane.webview.c.a(sb, this.b, ')');
    }
}
