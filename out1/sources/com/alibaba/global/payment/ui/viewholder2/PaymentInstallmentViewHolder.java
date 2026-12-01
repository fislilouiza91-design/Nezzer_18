package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.PaymentInstallmentFieldData;
import com.alibaba.global.payment.ui.widgets.PaymentInstallmentEntryView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.global.payment.AEPaymentBaseFragment2;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentInstallmentViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/v;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentInstallmentViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.v> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AEPaymentBaseFragment2 f11431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11432d;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "470360281")) {
                return (hk.a) iSurgeon.surgeon$dispatch("470360281", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$installmentList")) {
                return new com.alibaba.global.payment.ui.viewmodel.v(iDMComponent);
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.v> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final AEPaymentBaseFragment2 f11433a;

        public b(@NotNull AEPaymentBaseFragment2 aEPaymentBaseFragment2) {
            this.f11433a = aEPaymentBaseFragment2;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-746352778")) {
                return (PaymentInstallmentViewHolder) iSurgeon.surgeon$dispatch("-746352778", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentInstallmentViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560371, viewGroup, viewGroup, "from(parent.context)\n   …iewholder, parent, false)", false), this.f11433a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentInstallmentViewHolder(@NotNull View view, @NotNull AEPaymentBaseFragment2 aEPaymentBaseFragment2) {
        super(view, 0);
        kotlin.jvm.internal.i.f(aEPaymentBaseFragment2, "scroll2BtmHint");
        this.f11431c = aEPaymentBaseFragment2;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        final com.alibaba.global.payment.ui.viewmodel.v vVar = (com.alibaba.global.payment.ui.viewmodel.v) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118109925")) {
            iSurgeon.surgeon$dispatch("-2118109925", new Object[]{this, vVar});
            return;
        }
        kotlin.jvm.internal.i.f(vVar, "viewModel");
        PaymentInstallmentFieldData paymentInstallmentFieldDataX0 = vVar.X0();
        if (paymentInstallmentFieldDataX0 != null) {
            if (Boolean.TRUE.equals(paymentInstallmentFieldDataX0.showChooseInstallmentPlanToast) && !this.f11432d) {
                this.f11431c.D3();
                this.f11432d = true;
            }
            PaymentInstallmentEntryView paymentInstallmentEntryView = (PaymentInstallmentEntryView) this.itemView.findViewById(2131365328);
            paymentInstallmentEntryView.setOnSelectListener(new kv1.l<PaymentInstallmentFieldData.Installment, kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewholder2.PaymentInstallmentViewHolder$onBindData$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((PaymentInstallmentFieldData.Installment) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull PaymentInstallmentFieldData.Installment installment) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-941517524")) {
                        iSurgeon2.surgeon$dispatch("-941517524", new Object[]{this, installment});
                    } else {
                        kotlin.jvm.internal.i.f(installment, "item");
                        vVar.Y0(installment);
                    }
                }
            });
            paymentInstallmentEntryView.setData(paymentInstallmentFieldDataX0);
        }
        vVar.V0("exposure", null);
    }
}
