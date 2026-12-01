package l40;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final int b;

    @NotNull
    public final String c;

    public e(@NotNull String str, int i, @NotNull String str2) {
        i.f(str, "title");
        i.f(str2, "desc");
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-876320662") ? (String) iSurgeon.surgeon$dispatch("-876320662", new Object[]{this}) : this.c;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-681201663") ? ((Integer) iSurgeon.surgeon$dispatch("-681201663", new Object[]{this})).intValue() : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1254989653") ? (String) iSurgeon.surgeon$dispatch("1254989653", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1855500594")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1855500594", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                eVar.getClass();
                if (i.a(this.a, eVar.a) && this.b == eVar.b && i.a(this.c, eVar.c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1003921029") ? ((Integer) iSurgeon.surgeon$dispatch("1003921029", new Object[]{this})).intValue() : this.c.hashCode() + ((d1.a(3418029, 31, this.a) + this.b) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574267361")) {
            return (String) iSurgeon.surgeon$dispatch("-574267361", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("Permission(type=opt, title=");
        sb.append(this.a);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", desc=");
        return z0.b(sb, this.c, ')');
    }
}
