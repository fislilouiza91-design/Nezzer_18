package wu;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f72494a = new a();

    public final int a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "43558811") ? ((Integer) iSurgeon.surgeon$dispatch("43558811", new Object[]{this, str})).intValue() : ib0.a.e("AddOnNj").f(str.concat("sp_Count"), 0);
    }

    public final long b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2135985193") ? ((Long) iSurgeon.surgeon$dispatch("2135985193", new Object[]{this, str})).longValue() : ib0.a.e("AddOnNj").i(str.concat("sp_TimeInterval"), 0L);
    }

    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-229155404")) {
            iSurgeon.surgeon$dispatch("-229155404", new Object[]{this, str});
        } else {
            ib0.a.e("AddOnNj").w(str.concat("sp_Count"), a(str) + 1);
        }
    }

    public final void d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-230215511")) {
            iSurgeon.surgeon$dispatch("-230215511", new Object[]{this, str});
        } else {
            ib0.a.e("AddOnNj").x(str.concat("sp_TimeInterval"), System.currentTimeMillis());
        }
    }
}
