package yl0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f74546a = new a();

    public final int a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1881546432") ? ((Integer) iSurgeon.surgeon$dispatch("1881546432", new Object[]{this, str})).intValue() : ib0.a.e("AddOnNj").f(str.concat("sp_Count"), 0);
    }

    public final long b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-661999260") ? ((Long) iSurgeon.surgeon$dispatch("-661999260", new Object[]{this, str})).longValue() : ib0.a.e("AddOnNj").i(str.concat("sp_TimeInterval"), 0L);
    }

    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1608832217")) {
            iSurgeon.surgeon$dispatch("1608832217", new Object[]{this, str});
        } else {
            ib0.a.e("AddOnNj").w(str.concat("sp_Count"), a(str) + 1);
        }
    }

    public final void d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1266767332")) {
            iSurgeon.surgeon$dispatch("1266767332", new Object[]{this, str});
        } else {
            ib0.a.e("AddOnNj").x(str.concat("sp_TimeInterval"), System.currentTimeMillis());
        }
    }
}
