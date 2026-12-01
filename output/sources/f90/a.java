package f90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final IGalaxyComponent f52732a;

    public a(@NotNull IGalaxyComponent source, @NotNull String name) {
        i.f(name, "name");
        i.f(source, "source");
        this.f52732a = source;
    }

    @NotNull
    public final IGalaxyComponent a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-481737460") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-481737460", new Object[]{this}) : this.f52732a;
    }
}
