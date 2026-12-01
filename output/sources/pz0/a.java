package pz0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.share.service.pojo.UpdateShareTargetTypeResult;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-33101029")) {
            iSurgeon.surgeon$dispatch("-33101029", new Object[]{this, businessResult});
            return;
        }
        if (businessResult == null || !businessResult.isSuccessful()) {
            return;
        }
        Object data = businessResult.getData();
        if (data instanceof UpdateShareTargetTypeResult) {
            UpdateShareTargetTypeResult updateShareTargetTypeResult = (UpdateShareTargetTypeResult) data;
            if (updateShareTargetTypeResult.success) {
                l.e("ShareFragmentV2", "update shareTargetType success", new Object[0]);
                return;
            }
            l.e("ShareFragmentV2", "update shareTargetType failed, errMsg: " + updateShareTargetTypeResult.errorMessage, new Object[0]);
        }
    }
}
