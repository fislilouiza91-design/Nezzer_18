package py;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final int b;

    public c(@NotNull String str, int i) {
        kotlin.jvm.internal.i.f(str, "productId");
        this.a = str;
        this.b = i;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "194959129") ? ((Integer) iSurgeon.surgeon$dispatch("194959129", new Object[]{this})).intValue() : this.b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-121817553") ? (String) iSurgeon.surgeon$dispatch("-121817553", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873417978")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1873417978", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.i.a(this.a, cVar.a) && this.b == cVar.b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1727047869") ? ((Integer) iSurgeon.surgeon$dispatch("1727047869", new Object[]{this})).intValue() : (this.a.hashCode() * 31) + this.b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1129706265")) {
            return (String) iSurgeon.surgeon$dispatch("-1129706265", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CommonRecommendProductExposure(productId=");
        sb.append(this.a);
        sb.append(", position=");
        return android.taobao.windvane.webview.c.a(sb, this.b, ')');
    }
}
