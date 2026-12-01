package ts;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final d a = new d();

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1260241856")) {
            iSurgeon.surgeon$dispatch("1260241856", new Object[]{this, businessResult});
            return;
        }
        Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.id) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            e.a(businessResult);
        }
    }
}
