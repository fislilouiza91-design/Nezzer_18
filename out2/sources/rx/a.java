package rx;

import androidx.credentials.d1;
import anet.channel.session.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final Object c;

    public a(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
        this.a = str;
        this.b = str2;
        this.c = map;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1833472026") ? (String) iSurgeon.surgeon$dispatch("1833472026", new Object[]{this}) : this.a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1193745348") ? (Map) iSurgeon.surgeon$dispatch("-1193745348", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-72713168") ? (String) iSurgeon.surgeon$dispatch("-72713168", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "295767330")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("295767330", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.a.equals(aVar.a) && this.b.equals(aVar.b) && this.c.equals(aVar.c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1226865447") ? ((Integer) iSurgeon.surgeon$dispatch("-1226865447", new Object[]{this})).intValue() : this.c.hashCode() + d1.a(this.a.hashCode() * 31, 31, this.b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1690528843")) {
            return (String) iSurgeon.surgeon$dispatch("1690528843", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("ExceptionEvent(code=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", extra=");
        return h.c(sb, this.c, ')');
    }
}
