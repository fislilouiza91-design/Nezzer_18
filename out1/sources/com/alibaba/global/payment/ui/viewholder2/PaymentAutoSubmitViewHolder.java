package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.viewmodel.PaymentAutoSubmitActionViewModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentAutoSubmitViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/PaymentAutoSubmitActionViewModel;", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentAutoSubmitViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<PaymentAutoSubmitActionViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ImageView f11374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinearLayout f11375d;

    public static final class a extends PaymentBaseComponent<PaymentAutoSubmitActionViewModel> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1856259355")) {
                return (PaymentAutoSubmitViewHolder) iSurgeon.surgeon$dispatch("-1856259355", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentAutoSubmitViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560443, viewGroup, viewGroup, "from(parent.context).inf…mage_item, parent, false)", false));
        }
    }

    public PaymentAutoSubmitViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131364269);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.iv_image)");
        this.f11374c = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131364543);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.linearLayout)");
        this.f11375d = (LinearLayout) viewFindViewById2;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        PaymentAutoSubmitActionViewModel paymentAutoSubmitActionViewModel = (PaymentAutoSubmitActionViewModel) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929945809")) {
            iSurgeon.surgeon$dispatch("-929945809", new Object[]{this, paymentAutoSubmitActionViewModel});
            return;
        }
        kotlin.jvm.internal.i.f(paymentAutoSubmitActionViewModel, "viewModel");
        LinearLayout linearLayout = this.f11375d;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            Context context = this.itemView.getContext();
            kotlin.jvm.internal.i.e(context, "itemView.context");
            layoutParams.height = com.alibaba.global.payment.sdk.util.h.a(context, 250.0f);
            linearLayout.setLayoutParams(layoutParams);
        }
        String strF1 = paymentAutoSubmitActionViewModel.f1();
        if (strF1 != null) {
            ImageView imageView = this.f11374c;
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                imageView.setLayoutParams(layoutParams2);
            }
            dp0.f fVar = yj.a.f17348b;
            if (fVar != null) {
                fVar.a(imageView, strF1);
            }
        }
    }
}
