package v00;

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

    @NotNull
    public final String b;
    public final long c;

    public e(@NotNull String str, @NotNull String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1707133381") ? (String) iSurgeon.surgeon$dispatch("1707133381", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1427451899") ? (String) iSurgeon.surgeon$dispatch("1427451899", new Object[]{this}) : this.b;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-117379181") ? ((Long) iSurgeon.surgeon$dispatch("-117379181", new Object[]{this})).longValue() : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "93436825")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("93436825", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return i.a(this.a, eVar.a) && i.a(this.b, eVar.b) && this.c == eVar.c;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "139592016")) {
            return ((Integer) iSurgeon.surgeon$dispatch("139592016", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
        long j = this.c;
        return iA + ((int) (j ^ (j >>> 32)));
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286749516")) {
            return (String) iSurgeon.surgeon$dispatch("-286749516", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SearchRequestStartEvent(actionName=");
        sb.append(this.a);
        sb.append(", moduleName=");
        sb.append(this.b);
        sb.append(", startTime=");
        return androidx.appcompat.view.menu.a.b(sb, this.c, ')');
    }
}
