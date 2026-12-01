package ha0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a;
    public String b;
    public Object c;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1384796244")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1384796244", new Object[]{this})).booleanValue();
        }
        return this.a == null;
    }
}
