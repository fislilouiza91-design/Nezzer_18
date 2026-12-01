package com.aliexpress.android.order.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.viewmodel.OrderListPageViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class OrderListFragment$registerFloorDelegates$2 extends FunctionReferenceImpl implements kv1.a<kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public OrderListFragment$registerFloorDelegates$2(Object obj) {
        super(0, obj, OrderListPageViewModel.class, "removeSearchRecommendFloor", "removeSearchRecommendFloor()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m846invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m846invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-928063259")) {
            iSurgeon.surgeon$dispatch("-928063259", new Object[]{this});
        } else {
            ((OrderListPageViewModel) ((CallableReference) this).receiver).C1();
        }
    }
}
