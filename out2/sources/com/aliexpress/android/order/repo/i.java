package com.aliexpress.android.order.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ OrderRepositoryImpl$fetchOrderDetail$2$callback$1 a;

    public i(OrderRepositoryImpl$fetchOrderDetail$2$callback$1 orderRepositoryImpl$fetchOrderDetail$2$callback$1) {
        this.a = orderRepositoryImpl$fetchOrderDetail$2$callback$1;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "653030190")) {
            iSurgeon.surgeon$dispatch("653030190", new Object[]{this, businessResult});
        } else {
            invoke(new a(businessResult.isSuccessful(), businessResult.getData()));
        }
    }
}
