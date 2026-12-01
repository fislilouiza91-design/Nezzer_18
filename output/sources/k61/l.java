package k61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1742375966")) {
            iSurgeon.surgeon$dispatch("-1742375966", new Object[]{this});
        }
    }
}
