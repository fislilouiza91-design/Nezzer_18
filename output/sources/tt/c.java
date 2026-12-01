package tt;

import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Drawable b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-396115488")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-396115488", new Object[]{this});
        }
        return null;
    }

    public final int c(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-364391563")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-364391563", new Object[]{this, Boolean.valueOf(z12)})).intValue();
        }
        return 0;
    }

    @NotNull
    public final Drawable d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1654979182")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-1654979182", new Object[]{this});
        }
        return null;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605209364")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1605209364", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "510736938")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("510736938", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
