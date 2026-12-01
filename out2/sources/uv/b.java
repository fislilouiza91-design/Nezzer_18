package uv;

import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NotNull AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "927149134")) {
            iSurgeon.surgeon$dispatch("927149134", new Object[]{this, aHERootView});
        } else {
            i.f(aHERootView, "aheRootView");
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1446923465")) {
            iSurgeon.surgeon$dispatch("1446923465", new Object[]{this});
        }
    }

    public final void c(@NotNull AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1259574436")) {
            iSurgeon.surgeon$dispatch("-1259574436", new Object[]{this, aHERootView});
        } else {
            i.f(aHERootView, "aheRootView");
        }
    }
}
