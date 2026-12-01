package dc;

import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GdmNetConfig f12909a;

    public g(GdmNetConfig gdmNetConfig) {
        this.f12909a = gdmNetConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414171509")) {
            iSurgeon.surgeon$dispatch("1414171509", new Object[]{this});
            return;
        }
        GdmNetConfig gdmNetConfig = this.f12909a;
        GdmNetConfig.a(gdmNetConfig);
        GdmNetConfig.b(gdmNetConfig);
    }
}
