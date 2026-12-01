package tj;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements xi1.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f69339a;

    public e(h hVar) {
        this.f69339a = hVar;
    }

    @Override // xi1.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-461831627")) {
            iSurgeon.surgeon$dispatch("-461831627", new Object[]{this});
        } else {
            this.f69339a.a();
        }
    }
}
