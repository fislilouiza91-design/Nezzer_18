package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class OrderDetailPageViewModel$setPageContext$2 extends FunctionReferenceImpl implements kv1.l<q, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public OrderDetailPageViewModel$setPageContext$2(Object obj) {
        super(1, obj, a.class, "handle", "handle(Lcom/aliexpress/android/order/viewmodel/OrderDispatchEventExt;)V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
        invoke((q) obj);
        return kotlin.l.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(@NotNull q qVar) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954402875")) {
            iSurgeon.surgeon$dispatch("-954402875", new Object[]{this, qVar});
        } else {
            kotlin.jvm.internal.i.f(qVar, "p0");
            ((a) ((CallableReference) this).receiver).b(qVar);
        }
    }
}
