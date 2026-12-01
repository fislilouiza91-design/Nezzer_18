package qj0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g extends lt.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean isScrollable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1661998917")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1661998917", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
