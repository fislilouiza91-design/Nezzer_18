package jx;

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
        return InstrumentAPI.support(iSurgeon, "-402411189") ? ((Integer) iSurgeon.surgeon$dispatch("-402411189", new Object[]{this})).intValue() : this.b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "359602304") ? ((Integer) iSurgeon.surgeon$dispatch("359602304", new Object[]{this})).intValue() : this.a;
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
        return this.a == aVar.a && this.b == aVar.b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1951823339") ? ((Integer) iSurgeon.surgeon$dispatch("-1951823339", new Object[]{this})).intValue() : (this.a * 31) + this.b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758791311")) {
            return (String) iSurgeon.surgeon$dispatch("1758791311", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AddCartOverlayInsertHistory(times=");
        sb.append(this.a);
        sb.append(", lastPosition=");
        return android.taobao.windvane.webview.c.a(sb, this.b, ')');
    }

    public a(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
