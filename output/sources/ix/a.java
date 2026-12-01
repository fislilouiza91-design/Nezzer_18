package ix;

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
    public final String f56674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56675b;

    public a(@NotNull String dayKey, int i12) {
        i.f(dayKey, "dayKey");
        this.f56674a = dayKey;
        this.f56675b = i12;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1054591987") ? ((Integer) iSurgeon.surgeon$dispatch("-1054591987", new Object[]{this})).intValue() : this.f56675b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1896179734") ? (String) iSurgeon.surgeon$dispatch("1896179734", new Object[]{this}) : this.f56674a;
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
        return i.a(this.f56674a, aVar.f56674a) && this.f56675b == aVar.f56675b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-600872289") ? ((Integer) iSurgeon.surgeon$dispatch("-600872289", new Object[]{this})).intValue() : (this.f56674a.hashCode() * 31) + this.f56675b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "795806533")) {
            return (String) iSurgeon.surgeon$dispatch("795806533", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AddCartOverlayFatigueRecord(dayKey=");
        sb2.append(this.f56674a);
        sb2.append(", dayCount=");
        return android.taobao.windvane.webview.c.a(sb2, this.f56675b, ')');
    }
}
