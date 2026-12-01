package com.aliexpress.module.imagesearch.irp;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.imagesearch.pojo.TrafficRedirectResult;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.l;
import kb0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        TrafficRedirectResult trafficRedirectResult;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1912912340")) {
            iSurgeon.surgeon$dispatch("1912912340", new Object[]{this, businessResult});
            return;
        }
        if (!businessResult.isSuccessful()) {
            l.c("IrpActivity", "trafficRedirect request error", new Object[0]);
        } else {
            if (businessResult.getData() == null || !(businessResult.getData() instanceof TrafficRedirectResult) || (trafficRedirectResult = (TrafficRedirectResult) businessResult.getData()) == null || !trafficRedirectResult.success) {
                return;
            }
            e.d(trafficRedirectResult.affiliateParameter);
        }
    }
}
