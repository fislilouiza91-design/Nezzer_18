package f10;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final Object a;

    @NotNull
    public final String b;

    public d(@Nullable Object obj, @NotNull String str) {
        this.a = obj;
        this.b = str;
    }

    @Nullable
    public final Object a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2018213230") ? iSurgeon.surgeon$dispatch("2018213230", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-606430910") ? (String) iSurgeon.surgeon$dispatch("-606430910", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1394926231")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1394926231", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.a, dVar.a) && i.a(this.b, dVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699990816")) {
            return ((Integer) iSurgeon.surgeon$dispatch("699990816", new Object[]{this})).intValue();
        }
        Object obj = this.a;
        return this.b.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "818636004")) {
            return (String) iSurgeon.surgeon$dispatch("818636004", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RequestReceivedEvent(statisticData=");
        sb.append(this.a);
        sb.append(", traceId=");
        return z0.b(sb, this.b, ')');
    }
}
