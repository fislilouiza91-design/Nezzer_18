package ka0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.l;
import ha0.h;
import ha0.k;
import ha0.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ h a;

    public a(h hVar) {
        this.a = hVar;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346464275")) {
            iSurgeon.surgeon$dispatch("346464275", new Object[]{this, businessResult});
            return;
        }
        n nVar = new n();
        if (businessResult != null) {
            nVar.a = String.valueOf(businessResult.mResultCode);
            nVar.b = businessResult.getResultMsg();
            nVar.c = businessResult.getData();
            businessResult.getException();
        }
        h hVar = this.a;
        k.c(hVar.a, hVar.b, hVar.c, nVar);
        l.a("CPMFlow", "ae net request finish ", new Object[0]);
    }
}
