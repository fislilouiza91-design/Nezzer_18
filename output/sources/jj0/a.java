package jj0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class a<T> extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // jj0.b
    public final void onFailed(Long l12, BusinessResult businessResult, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "375631850")) {
            iSurgeon.surgeon$dispatch("375631850", new Object[]{this, l12, businessResult, Boolean.valueOf(z12)});
        } else {
            super.onFailed(l12, businessResult, z12);
        }
    }

    @Override // jj0.b
    public final void onSuccess(Long l12, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "540965860")) {
            iSurgeon.surgeon$dispatch("540965860", new Object[]{this, l12, businessResult});
        }
    }
}
