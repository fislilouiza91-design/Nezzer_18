package uz0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f71136a = new e();

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-912384415") ? ((Long) iSurgeon.surgeon$dispatch("-912384415", new Object[]{this})).longValue() : ib0.a.c().i("share_pref_last_refresh_channel_time", 0L);
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "155061991") ? ((Long) iSurgeon.surgeon$dispatch("155061991", new Object[]{this})).longValue() : ib0.a.c().i("share_pref_refresh_channel_internal", 0L);
    }

    public final void c(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "824175152")) {
            iSurgeon.surgeon$dispatch("824175152", new Object[]{this, Long.valueOf(j12)});
        } else {
            ib0.a.c().x("share_pref_last_refresh_channel_time", j12);
        }
    }

    public final void d(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444724630")) {
            iSurgeon.surgeon$dispatch("-444724630", new Object[]{this, Long.valueOf(j12)});
        } else {
            ib0.a.c().x("share_pref_refresh_channel_internal", j12);
        }
    }
}
