package d10;

import android.taobao.windvane.webview.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final int b;

    public b(@NotNull String str, int i) {
        i.f(str, "imgUrl");
        this.a = str;
        this.b = i;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2025642116") ? (String) iSurgeon.surgeon$dispatch("2025642116", new Object[]{this}) : this.a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1725620472") ? ((Integer) iSurgeon.surgeon$dispatch("1725620472", new Object[]{this})).intValue() : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1988166259")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1988166259", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.a, bVar.a) && this.b == bVar.b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1422502724") ? ((Integer) iSurgeon.surgeon$dispatch("1422502724", new Object[]{this})).intValue() : (this.a.hashCode() * 31) + this.b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391935680")) {
            return (String) iSurgeon.surgeon$dispatch("-391935680", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("PreloadItem(imgUrl=");
        sb.append(this.a);
        sb.append(", targetWidthPx=");
        return c.a(sb, this.b, ')');
    }
}
