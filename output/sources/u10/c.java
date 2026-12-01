package u10;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f70218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f70219c;

    public c() {
        this(0);
    }

    public static c a(c cVar, int i12) {
        String query = cVar.f70218b;
        String traceId = cVar.f70219c;
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "833502043")) {
            return (c) iSurgeon.surgeon$dispatch("833502043", new Object[]{cVar, Integer.valueOf(i12), query, traceId});
        }
        i.f(query, "query");
        i.f(traceId, "traceId");
        return new c(i12, query, traceId);
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1273850631") ? ((Integer) iSurgeon.surgeon$dispatch("-1273850631", new Object[]{this})).intValue() : this.f70217a;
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
        return this.f70217a == cVar.f70217a && i.a(this.f70218b, cVar.f70218b) && i.a(this.f70219c, cVar.f70219c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-819894467") ? ((Integer) iSurgeon.surgeon$dispatch("-819894467", new Object[]{this})).intValue() : this.f70219c.hashCode() + d1.a(this.f70217a * 31, 31, this.f70218b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228807783")) {
            return (String) iSurgeon.surgeon$dispatch("1228807783", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("WhiteScreenMonitorState(currentStagePriority=");
        sb2.append(this.f70217a);
        sb2.append(", query=");
        sb2.append(this.f70218b);
        sb2.append(", traceId=");
        return z0.b(sb2, this.f70219c, ')');
    }

    public /* synthetic */ c(int i12) {
        this(0, "", "");
    }

    public c(int i12, @NotNull String str, @NotNull String str2) {
        this.f70217a = i12;
        this.f70218b = str;
        this.f70219c = str2;
    }
}
