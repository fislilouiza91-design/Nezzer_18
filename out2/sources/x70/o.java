package x70;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final Object c;

    public o(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
        this.a = str;
        this.b = str2;
        this.c = map;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1880618320") ? (Map) iSurgeon.surgeon$dispatch("1880618320", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "32041761") ? (String) iSurgeon.surgeon$dispatch("32041761", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "816008566") ? (String) iSurgeon.surgeon$dispatch("816008566", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-641095235")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-641095235", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof o) {
                o oVar = (o) obj;
                if (kotlin.jvm.internal.i.a(this.a, oVar.a) && kotlin.jvm.internal.i.a(this.b, oVar.b) && kotlin.jvm.internal.i.a(this.c, oVar.c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1059932300") ? ((Integer) iSurgeon.surgeon$dispatch("-1059932300", new Object[]{this})).intValue() : this.c.hashCode() + d1.a(this.a.hashCode() * 31, 31, this.b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1582406896")) {
            return (String) iSurgeon.surgeon$dispatch("-1582406896", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("UtParams(expName=");
        sb.append(this.a);
        sb.append(", clickName=");
        sb.append(this.b);
        sb.append(", args=");
        return anet.channel.session.h.c(sb, this.c, ')');
    }

    public o() {
        this(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, i0.e());
    }
}
