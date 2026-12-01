package xl;

import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import zl.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Exception f73217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f73218b;

    public d(Exception exc, h hVar) {
        this.f73217a = exc;
        this.f73218b = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110350866")) {
            iSurgeon.surgeon$dispatch("-1110350866", new Object[]{this});
            return;
        }
        boolean z12 = this.f73217a instanceof SkyNeedLoginException;
        h hVar = this.f73218b;
        if (z12) {
            hVar.b(2, "refresh token need login");
        } else {
            hVar.b(4, "other error");
        }
    }
}
