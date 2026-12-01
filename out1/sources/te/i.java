package te;

import android.os.Process;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends Thread {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f16136a;

    public i(h hVar) {
        this.f16136a = hVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "26758849")) {
            iSurgeon.surgeon$dispatch("26758849", new Object[]{this});
        } else {
            Process.setThreadPriority(-4);
            h.a(this.f16136a);
        }
    }
}
