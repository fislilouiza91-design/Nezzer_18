package o40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.TimeTracer;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f63748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Integer f63749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public TimeTracer.TimeRecord f63750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f63751d = null;

    public a(String str, Integer num, TimeTracer.TimeRecord timeRecord) {
        this.f63748a = str;
        this.f63749b = num;
        this.f63750c = timeRecord;
    }

    @Nullable
    public final Integer a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1590195964") ? (Integer) iSurgeon.surgeon$dispatch("-1590195964", new Object[]{this}) : this.f63749b;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "877890704") ? (String) iSurgeon.surgeon$dispatch("877890704", new Object[]{this}) : this.f63751d;
    }

    @Nullable
    public final TimeTracer.TimeRecord c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1734449176") ? (TimeTracer.TimeRecord) iSurgeon.surgeon$dispatch("1734449176", new Object[]{this}) : this.f63750c;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "550353343") ? (String) iSurgeon.surgeon$dispatch("550353343", new Object[]{this}) : this.f63748a;
    }

    public final void e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1562480206")) {
            iSurgeon.surgeon$dispatch("1562480206", new Object[]{this, str});
        } else {
            this.f63751d = str;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346001936")) {
            iSurgeon.surgeon$dispatch("346001936", new Object[]{this, null});
        } else {
            this.f63750c = null;
        }
    }
}
