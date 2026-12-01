package com.alibaba.global.payment.ui.viewholder2;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.PaymentEmptyInstallmentFieldData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentEmptyInstallmentPlanViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/r;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentEmptyInstallmentPlanViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.r> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f11404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ImageView f11405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final TextView f11406e;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "806267744")) {
                return (hk.a) iSurgeon.surgeon$dispatch("806267744", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$emptyInstallmentPlan")) {
                return null;
            }
            com.alibaba.global.payment.ui.viewmodel.r rVar = new com.alibaba.global.payment.ui.viewmodel.r(iDMComponent, "native$emptyInstallmentPlan");
            rVar.f11814c = iDMComponent;
            return rVar;
        }
    }

    public static final class b extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.r> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-522973911")) {
                return (PaymentEmptyInstallmentPlanViewHolder) iSurgeon.surgeon$dispatch("-522973911", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentEmptyInstallmentPlanViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560353, viewGroup, viewGroup, "from(parent.context)\n   …iewholder, parent, false)", false));
        }
    }

    public PaymentEmptyInstallmentPlanViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131363241);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.empty_right_text)");
        this.f11404c = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131363239);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.empty_left_icon)");
        this.f11405d = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131368049);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.tv_text_input_title)");
        this.f11406e = (TextView) viewFindViewById3;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        dp0.f fVar;
        com.alibaba.global.payment.ui.viewmodel.r rVar = (com.alibaba.global.payment.ui.viewmodel.r) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1128023888")) {
            iSurgeon.surgeon$dispatch("1128023888", new Object[]{this, rVar});
            return;
        }
        kotlin.jvm.internal.i.f(rVar, "viewModel");
        PaymentEmptyInstallmentFieldData paymentEmptyInstallmentFieldDataX0 = rVar.X0();
        if (paymentEmptyInstallmentFieldDataX0 != null) {
            if (!TextUtils.isEmpty(paymentEmptyInstallmentFieldDataX0.text)) {
                this.f11404c.setText(paymentEmptyInstallmentFieldDataX0.text);
            }
            if (!TextUtils.isEmpty(paymentEmptyInstallmentFieldDataX0.icon) && (fVar = yj.a.f17348b) != null) {
                fVar.b(this.f11405d, paymentEmptyInstallmentFieldDataX0.icon);
            }
            if (TextUtils.isEmpty(paymentEmptyInstallmentFieldDataX0.title)) {
                return;
            }
            this.f11406e.setText(paymentEmptyInstallmentFieldDataX0.title);
        }
    }
}
