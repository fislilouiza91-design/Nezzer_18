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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f50685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f50686b;

    public b(@NotNull String imgUrl, int i12) {
        i.f(imgUrl, "imgUrl");
        this.f50685a = imgUrl;
        this.f50686b = i12;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2025642116") ? (String) iSurgeon.surgeon$dispatch("2025642116", new Object[]{this}) : this.f50685a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1725620472") ? ((Integer) iSurgeon.surgeon$dispatch("1725620472", new Object[]{this})).intValue() : this.f50686b;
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
        return i.a(this.f50685a, bVar.f50685a) && this.f50686b == bVar.f50686b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1422502724") ? ((Integer) iSurgeon.surgeon$dispatch("1422502724", new Object[]{this})).intValue() : (this.f50685a.hashCode() * 31) + this.f50686b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391935680")) {
            return (String) iSurgeon.surgeon$dispatch("-391935680", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PreloadItem(imgUrl=");
        sb2.append(this.f50685a);
        sb2.append(", targetWidthPx=");
        return c.a(sb2, this.f50686b, ')');
    }
}
