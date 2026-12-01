package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.CreditAccountData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentCreditAccountViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/q;", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentCreditAccountViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.q> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final RemoteImageView f11399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f11400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final TextView f11401e;

    public static final class a extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.q> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-398152474")) {
                return (PaymentCreditAccountViewHolder) iSurgeon.surgeon$dispatch("-398152474", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentCreditAccountViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560341, viewGroup, viewGroup, "from(parent.context)\n   …ount_view, parent, false)", false));
        }
    }

    public PaymentCreditAccountViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131363849);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.icon)");
        this.f11399c = (RemoteImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131366812);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.title)");
        this.f11400d = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131363062);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.desc)");
        this.f11401e = (TextView) viewFindViewById3;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        com.alibaba.global.payment.ui.viewmodel.q qVar = (com.alibaba.global.payment.ui.viewmodel.q) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "95013073")) {
            iSurgeon.surgeon$dispatch("95013073", new Object[]{this, qVar});
            return;
        }
        kotlin.jvm.internal.i.f(qVar, "viewModel");
        CreditAccountData creditAccountDataX0 = qVar.X0();
        if (creditAccountDataX0 != null) {
            this.f11399c.load(creditAccountDataX0.icon);
            this.f11401e.setText(creditAccountDataX0.subtitle);
            this.f11400d.setText(creditAccountDataX0.title);
        }
    }
}
