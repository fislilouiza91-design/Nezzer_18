package com.aliexpress.android.globalhouyiadapter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AEHouyiProcessor a;

    public m(AEHouyiProcessor aEHouyiProcessor) {
        this.a = aEHouyiProcessor;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300694460")) {
            iSurgeon.surgeon$dispatch("-300694460", new Object[]{this, businessResult});
        } else if (businessResult != null && businessResult.isSuccessful() && (businessResult.getData() instanceof String)) {
            AEHouyiProcessor.d(this.a, (String) businessResult.getData());
        }
    }
}
