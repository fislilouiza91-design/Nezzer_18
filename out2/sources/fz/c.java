package fz;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final int c;

    public c(@NotNull String str, @NotNull String str2, int i) {
        i.f(str, "walleData");
        i.f(str2, "productId");
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1895378677")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1895378677", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.a, cVar.a) && i.a(this.b, cVar.b) && this.c == cVar.c;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1097051308") ? ((Integer) iSurgeon.surgeon$dispatch("1097051308", new Object[]{this})).intValue() : d1.a(this.a.hashCode() * 31, 31, this.b) + this.c;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-261126952")) {
            return (String) iSurgeon.surgeon$dispatch("-261126952", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("DaiClickData(walleData=");
        sb.append(this.a);
        sb.append(", productId=");
        sb.append(this.b);
        sb.append(", position=");
        return android.taobao.windvane.webview.c.a(sb, this.c, ')');
    }
}
