package xl;

import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import zl.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Exception a;
    public final /* synthetic */ h b;

    public d(Exception exc, h hVar) {
        this.a = exc;
        this.b = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110350866")) {
            iSurgeon.surgeon$dispatch("-1110350866", new Object[]{this});
            return;
        }
        boolean z = this.a instanceof SkyNeedLoginException;
        h hVar = this.b;
        if (z) {
            hVar.b(2, "refresh token need login");
        } else {
            hVar.b(4, "other error");
        }
    }
}
