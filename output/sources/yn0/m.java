package yn0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class m implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1935042564")) {
            iSurgeon.surgeon$dispatch("1935042564", new Object[]{this, businessResult});
        }
    }
}
