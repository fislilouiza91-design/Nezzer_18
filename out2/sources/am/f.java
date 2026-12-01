package am;

import android.app.Application;
import android.os.Process;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Application a;

    public f(Application application) {
        this.a = application;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1003318072")) {
            iSurgeon.surgeon$dispatch("-1003318072", new Object[]{this});
            return;
        }
        Process.setThreadPriority(-8);
        g.c(this.a);
        ql.a.e();
    }
}
