package f90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent a;

    public a(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull String str) {
        i.f(str, "name");
        i.f(iGalaxyComponent, "source");
        this.a = iGalaxyComponent;
    }

    @NotNull
    public final IGalaxyComponent a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-481737460") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-481737460", new Object[]{this}) : this.a;
    }
}
