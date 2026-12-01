package com.aliexpress.android.order.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.OrderListActivity;
import com.aliexpress.service.task.task.BusinessResult;
import kotlin.Result;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ OrderRepositoryImpl$fetchOrderList$2$callback$1 a;

    public k(d dVar, OrderRepositoryImpl$fetchOrderList$2$callback$1 orderRepositoryImpl$fetchOrderList$2$callback$1) {
        this.a = orderRepositoryImpl$fetchOrderList$2$callback$1;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1205965316")) {
            iSurgeon.surgeon$dispatch("-1205965316", new Object[]{this, businessResult});
            return;
        }
        fd0.b bVarA = fd0.a.a.a();
        if (bVarA != null) {
            Object obj = businessResult.get("StatisticData");
            bVarA.a(OrderListActivity.PAGE_NAME, obj instanceof ec.l ? (ec.l) obj : null);
        }
        try {
            Object obj2 = businessResult.get("StatisticData");
            gd0.e.a.a().a(OrderListActivity.PAGE_NAME, obj2 instanceof ec.l ? (ec.l) obj2 : null);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        invoke(new a(businessResult.isSuccessful(), businessResult.getData()));
    }
}
