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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Object f52581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f52582b;

    public d(@Nullable Object obj, @NotNull String str) {
        this.f52581a = obj;
        this.f52582b = str;
    }

    @Nullable
    public final Object a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2018213230") ? iSurgeon.surgeon$dispatch("2018213230", new Object[]{this}) : this.f52581a;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-606430910") ? (String) iSurgeon.surgeon$dispatch("-606430910", new Object[]{this}) : this.f52582b;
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
        return i.a(this.f52581a, dVar.f52581a) && i.a(this.f52582b, dVar.f52582b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699990816")) {
            return ((Integer) iSurgeon.surgeon$dispatch("699990816", new Object[]{this})).intValue();
        }
        Object obj = this.f52581a;
        return this.f52582b.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "818636004")) {
            return (String) iSurgeon.surgeon$dispatch("818636004", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("RequestReceivedEvent(statisticData=");
        sb2.append(this.f52581a);
        sb2.append(", traceId=");
        return z0.b(sb2, this.f52582b, ')');
    }
}
