package com.aliexpress.android.order.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ OrderRepositoryImpl$executeOrderOperation$2$callback$1 a;

    public g(OrderRepositoryImpl$executeOrderOperation$2$callback$1 orderRepositoryImpl$executeOrderOperation$2$callback$1) {
        this.a = orderRepositoryImpl$executeOrderOperation$2$callback$1;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-589429021")) {
            iSurgeon.surgeon$dispatch("-589429021", new Object[]{this, businessResult});
        } else {
            invoke(new a(businessResult.isSuccessful(), businessResult.getData()));
        }
    }
}
