package fe0;

import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ga.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "7169998")) {
            iSurgeon.surgeon$dispatch("7169998", new Object[]{this});
        } else {
            g(AHEListBean.class, "nt_js_cell");
        }
    }
}
