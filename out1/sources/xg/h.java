package xg;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h f16915a = new h();

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1001573742")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1001573742", new Object[]{this})).longValue();
        }
        long jC = xf.b.c("lastRefreshSpecifiedNotifyTimeMillis");
        sf.a.a("PushMessageHelper", i.l(Long.valueOf(jC), "getLastRefreshSpecifiedNotifyTimeMillis,result: "));
        return jC;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-280675697")) {
            return ((Long) iSurgeon.surgeon$dispatch("-280675697", new Object[]{this})).longValue();
        }
        long jC = xf.b.c("lastShowFullScreenNotifyTimeMillis");
        a.a("FullScreenNotificationManager", i.l(Long.valueOf(jC), "getLastShowFullScreenNotifyTimeMillis,result: "));
        return jC;
    }

    public final void c(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2073376526")) {
            iSurgeon.surgeon$dispatch("-2073376526", new Object[]{this, Long.valueOf(j10)});
        } else {
            xf.b.h(j10, "lastRefreshSpecifiedNotifyTimeMillis");
            sf.a.a("PushMessageHelper", i.l(Long.valueOf(j10), "setLastRefreshSpecifiedNotifyTimeMillis: "));
        }
    }

    public final void d(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864068203")) {
            iSurgeon.surgeon$dispatch("-1864068203", new Object[]{this, Long.valueOf(j10)});
        } else {
            xf.b.h(j10, "lastShowFullScreenNotifyTimeMillis");
            a.a("FullScreenNotificationManager", i.l(Long.valueOf(j10), "setLastShowFullScreenNotifyTimeMillis: "));
        }
    }
}
