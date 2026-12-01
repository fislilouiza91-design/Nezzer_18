package u10;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    public c() {
        this(0);
    }

    public static c a(c cVar, int i) {
        String str = cVar.b;
        String str2 = cVar.c;
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "833502043")) {
            return (c) iSurgeon.surgeon$dispatch("833502043", new Object[]{cVar, Integer.valueOf(i), str, str2});
        }
        i.f(str, "query");
        i.f(str2, "traceId");
        return new c(i, str, str2);
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1273850631") ? ((Integer) iSurgeon.surgeon$dispatch("-1273850631", new Object[]{this})).intValue() : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3778438")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("3778438", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && i.a(this.b, cVar.b) && i.a(this.c, cVar.c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-819894467") ? ((Integer) iSurgeon.surgeon$dispatch("-819894467", new Object[]{this})).intValue() : this.c.hashCode() + d1.a(this.a * 31, 31, this.b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228807783")) {
            return (String) iSurgeon.surgeon$dispatch("1228807783", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("WhiteScreenMonitorState(currentStagePriority=");
        sb.append(this.a);
        sb.append(", query=");
        sb.append(this.b);
        sb.append(", traceId=");
        return z0.b(sb, this.c, ')');
    }

    public /* synthetic */ c(int i) {
        this(0, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
    }

    public c(int i, @NotNull String str, @NotNull String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }
}
