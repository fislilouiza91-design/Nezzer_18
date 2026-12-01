package hc0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.AreaSearchFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AreaSearchFragment a;

    public g(AreaSearchFragment areaSearchFragment) {
        this.a = areaSearchFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1254182242")) {
            iSurgeon.surgeon$dispatch("-1254182242", new Object[]{this});
        } else {
            AreaSearchFragment.H2(this.a);
        }
    }
}
