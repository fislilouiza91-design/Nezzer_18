package py;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f66044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f66045b;

    public c(@NotNull String productId, int i12) {
        kotlin.jvm.internal.i.f(productId, "productId");
        this.f66044a = productId;
        this.f66045b = i12;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "194959129") ? ((Integer) iSurgeon.surgeon$dispatch("194959129", new Object[]{this})).intValue() : this.f66045b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-121817553") ? (String) iSurgeon.surgeon$dispatch("-121817553", new Object[]{this}) : this.f66044a;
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
        return kotlin.jvm.internal.i.a(this.f66044a, cVar.f66044a) && this.f66045b == cVar.f66045b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1727047869") ? ((Integer) iSurgeon.surgeon$dispatch("1727047869", new Object[]{this})).intValue() : (this.f66044a.hashCode() * 31) + this.f66045b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1129706265")) {
            return (String) iSurgeon.surgeon$dispatch("-1129706265", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CommonRecommendProductExposure(productId=");
        sb2.append(this.f66044a);
        sb2.append(", position=");
        return android.taobao.windvane.webview.c.a(sb2, this.f66045b, ')');
    }
}
