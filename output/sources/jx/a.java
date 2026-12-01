package jx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57308b;

    public a() {
        this(0, 0);
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-402411189") ? ((Integer) iSurgeon.surgeon$dispatch("-402411189", new Object[]{this})).intValue() : this.f57308b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "359602304") ? ((Integer) iSurgeon.surgeon$dispatch("359602304", new Object[]{this})).intValue() : this.f57307a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1267800670")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1267800670", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f57307a == aVar.f57307a && this.f57308b == aVar.f57308b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1951823339") ? ((Integer) iSurgeon.surgeon$dispatch("-1951823339", new Object[]{this})).intValue() : (this.f57307a * 31) + this.f57308b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758791311")) {
            return (String) iSurgeon.surgeon$dispatch("1758791311", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AddCartOverlayInsertHistory(times=");
        sb2.append(this.f57307a);
        sb2.append(", lastPosition=");
        return android.taobao.windvane.webview.c.a(sb2, this.f57308b, ')');
    }

    public a(int i12, int i13) {
        this.f57307a = i12;
        this.f57308b = i13;
    }
}
