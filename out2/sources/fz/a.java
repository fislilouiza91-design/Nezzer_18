package fz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final int b;

    public a(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-324798139") ? ((Integer) iSurgeon.surgeon$dispatch("-324798139", new Object[]{this})).intValue() : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-979115518")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-979115518", new Object[]{this, obj})).booleanValue();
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
        return InstrumentAPI.support(iSurgeon, "-1310189127") ? ((Integer) iSurgeon.surgeon$dispatch("-1310189127", new Object[]{this})).intValue() : (this.a * 31) + this.b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "823866219")) {
            return (String) iSurgeon.surgeon$dispatch("823866219", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("BeanPosition(pageNo=");
        sb.append(this.a);
        sb.append(", pagePos=");
        return android.taobao.windvane.webview.c.a(sb, this.b, ')');
    }
}
