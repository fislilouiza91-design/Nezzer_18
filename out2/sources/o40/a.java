package o40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.TimeTracer;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    @Nullable
    public final Integer b;

    @Nullable
    public TimeTracer.TimeRecord c;

    @Nullable
    public String d = null;

    public a(String str, Integer num, TimeTracer.TimeRecord timeRecord) {
        this.a = str;
        this.b = num;
        this.c = timeRecord;
    }

    @Nullable
    public final Integer a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1590195964") ? (Integer) iSurgeon.surgeon$dispatch("-1590195964", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "877890704") ? (String) iSurgeon.surgeon$dispatch("877890704", new Object[]{this}) : this.d;
    }

    @Nullable
    public final TimeTracer.TimeRecord c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1734449176") ? (TimeTracer.TimeRecord) iSurgeon.surgeon$dispatch("1734449176", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "550353343") ? (String) iSurgeon.surgeon$dispatch("550353343", new Object[]{this}) : this.a;
    }

    public final void e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1562480206")) {
            iSurgeon.surgeon$dispatch("1562480206", new Object[]{this, str});
        } else {
            this.d = str;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346001936")) {
            iSurgeon.surgeon$dispatch("346001936", new Object[]{this, null});
        } else {
            this.c = null;
        }
    }
}
