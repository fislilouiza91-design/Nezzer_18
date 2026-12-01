package tt;

import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Boolean[] a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1547782196")) {
            return (Boolean[]) iSurgeon.surgeon$dispatch("-1547782196", new Object[]{this});
        }
        Boolean bool = Boolean.FALSE;
        return new Boolean[]{bool, bool, bool, bool};
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1868788789")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1868788789", new Object[]{this})).intValue();
        }
        return 0;
    }

    @NotNull
    public final Drawable c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-151624749")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-151624749", new Object[]{this});
        }
        return null;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1034599655")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1034599655", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771374006")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1771374006", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-830902269")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-830902269", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final boolean g(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1671315242")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1671315242", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
        }
        return false;
    }
}
