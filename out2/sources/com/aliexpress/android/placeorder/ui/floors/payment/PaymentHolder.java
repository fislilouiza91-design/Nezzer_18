package com.aliexpress.android.placeorder.ui.floors.payment;

import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/payment/PaymentHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/placeorder/ui/floors/payment/b;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PaymentHolder extends ANCHolder<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FrameLayout a;

    public PaymentHolder(@NotNull View view) {
        super(view);
        View viewFindViewById = view.findViewById(2131365322);
        i.e(viewFindViewById, "itemView.findViewById(R.id.payment_container)");
        this.a = (FrameLayout) viewFindViewById;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        View viewW;
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1044553586")) {
            iSurgeon.surgeon$dispatch("-1044553586", new Object[]{this, bVar});
            return;
        }
        if (bVar == null) {
            return;
        }
        FrameLayout frameLayout = this.a;
        frameLayout.removeAllViews();
        AEFrontPaymentEngine aEFrontPaymentEngineC1 = bVar.c1();
        if (aEFrontPaymentEngineC1 == null || (viewW = aEFrontPaymentEngineC1.w()) == null) {
            return;
        }
        frameLayout.addView(viewW);
    }
}
