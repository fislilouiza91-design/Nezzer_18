package com.aliexpress.android.order.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ OrderRepositoryImpl$asyncRequest$2$callback$1 a;

    public e(OrderRepositoryImpl$asyncRequest$2$callback$1 orderRepositoryImpl$asyncRequest$2$callback$1) {
        this.a = orderRepositoryImpl$asyncRequest$2$callback$1;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-477390596")) {
            iSurgeon.surgeon$dispatch("-477390596", new Object[]{this, businessResult});
        } else {
            invoke(new a(businessResult.isSuccessful(), businessResult.getData()));
        }
    }
}
