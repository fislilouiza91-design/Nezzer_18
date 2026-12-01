package lj;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f14619a = new g();

    static {
        synchronized (g.class) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2001715347")) {
                iSurgeon.surgeon$dispatch("-2001715347", new Object[0]);
                return;
            }
            sk.a.f15917c = new d();
            sk.a.f15915a = new e();
            sk.a.f15916b = new f();
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-823310652")) {
            iSurgeon.surgeon$dispatch("-823310652", new Object[]{this});
        }
    }
}
