package fd0;

import cd0.c;
import cd0.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final a a = new a();
    public static boolean b = true;

    @NotNull
    public final b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718099664")) {
            return (b) iSurgeon.surgeon$dispatch("718099664", new Object[]{this});
        }
        return b ? c.a : h.a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1875386858") ? ((Boolean) iSurgeon.surgeon$dispatch("1875386858", new Object[]{this})).booleanValue() : b;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1741635140")) {
            iSurgeon.surgeon$dispatch("1741635140", new Object[]{this, Boolean.FALSE});
        } else {
            b = false;
        }
    }
}
