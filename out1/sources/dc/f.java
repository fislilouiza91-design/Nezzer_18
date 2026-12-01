package dc;

import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GdmNetConfig f12907a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1726581185")) {
                iSurgeon.surgeon$dispatch("1726581185", new Object[]{this});
                return;
            }
            f fVar = f.this;
            GdmNetConfig.a(fVar.f12907a);
            GdmNetConfig.b(fVar.f12907a);
        }
    }

    public f(GdmNetConfig gdmNetConfig) {
        this.f12907a = gdmNetConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073341324")) {
            iSurgeon.surgeon$dispatch("-1073341324", new Object[]{this});
        } else {
            mtopsdk.mtop.util.e.h(new a());
        }
    }
}
