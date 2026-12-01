package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.pojo.CreditCardUserInputData;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.VerifyCardFieldData;
import com.alibaba.global.payment.ui.widgets.UpdateCardView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentUpdateCreditCardViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/s0;", CodeInputView.EMPTY_TEXT, "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentUpdateCreditCardViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.s0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final UpdateCardView f11536c;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "95231075")) {
                return (hk.a) iSurgeon.surgeon$dispatch("95231075", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$updateCard")) {
                return new com.alibaba.global.payment.ui.viewmodel.s0(iDMComponent);
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.s0> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1663749065")) {
                return (PaymentUpdateCreditCardViewHolder) iSurgeon.surgeon$dispatch("1663749065", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentUpdateCreditCardViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560445, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public PaymentUpdateCreditCardViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131368195);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.update_card_view)");
        this.f11536c = (UpdateCardView) viewFindViewById;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        com.alibaba.global.payment.ui.viewmodel.s0 s0Var = (com.alibaba.global.payment.ui.viewmodel.s0) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "379060473")) {
            iSurgeon.surgeon$dispatch("379060473", new Object[]{this, s0Var});
            return;
        }
        kotlin.jvm.internal.i.f(s0Var, "viewModel");
        s0Var.c1(this);
        VerifyCardFieldData verifyCardFieldDataB1 = s0Var.b1();
        if (verifyCardFieldDataB1 != null) {
            this.f11536c.bindData(verifyCardFieldDataB1);
        }
        VerifyCardFieldData verifyCardFieldDataB2 = s0Var.b1();
        com.alibaba.global.payment.sdk.util.q.f(verifyCardFieldDataB2 != null ? verifyCardFieldDataB2.ut : null, null, kotlin.collections.i0.k(new Pair[]{new Pair(AHEScrollableLayout.MSG_PROPERTY_status, "success")}));
    }

    @Nullable
    public final CreditCardUserInputData U() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1568007513") ? (CreditCardUserInputData) iSurgeon.surgeon$dispatch("1568007513", new Object[]{this}) : this.f11536c.collectUserInputCreditCardData();
    }

    public final boolean V() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "76205358") ? ((Boolean) iSurgeon.surgeon$dispatch("76205358", new Object[]{this})).booleanValue() : this.f11536c.isFormValidate();
    }
}
