package x90;

import aa0.x;
import aa0.z;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public long a;

    public final void a(x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714414190")) {
            iSurgeon.surgeon$dispatch("-714414190", new Object[]{this, xVar});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.a >= 1000) {
            this.a = jCurrentTimeMillis;
            z.e();
        }
    }
}
