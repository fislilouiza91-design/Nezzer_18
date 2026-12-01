package og;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import wf.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // og.a
    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-61858480") ? ((Integer) iSurgeon.surgeon$dispatch("-61858480", new Object[]{this})).intValue() : c.b(3000, "device_unlock_delay_show_time");
    }
}
