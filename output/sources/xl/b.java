package xl;

import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import zl.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Exception f73214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f73215b;

    public b(Exception exc, h hVar) {
        this.f73214a = exc;
        this.f73215b = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1790409236")) {
            iSurgeon.surgeon$dispatch("-1790409236", new Object[]{this});
            return;
        }
        boolean z12 = this.f73214a instanceof SkyNeedLoginException;
        h hVar = this.f73215b;
        if (z12) {
            hVar.b(2, "refresh token need login");
        } else {
            hVar.b(4, "other error");
        }
    }
}
