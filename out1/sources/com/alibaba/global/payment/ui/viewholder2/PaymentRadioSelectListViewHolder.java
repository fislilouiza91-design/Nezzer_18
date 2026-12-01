package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.RadioSelectList;
import com.alibaba.global.payment.ui.widgets.RadioSelectListView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentRadioSelectListViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/m0;", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentRadioSelectListViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.m0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f11479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ImageView f11480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final RadioSelectListView f11481e;

    public static final class a extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.m0> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1377477483")) {
                return (PaymentRadioSelectListViewHolder) iSurgeon.surgeon$dispatch("1377477483", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentRadioSelectListViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560404, viewGroup, viewGroup, "from(parent.context)\n   …iewholder, parent, false)", false));
        }
    }

    public PaymentRadioSelectListViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131368062);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.tv_title)");
        this.f11479c = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131366772);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.text_title_icon)");
        this.f11480d = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131365666);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.radioSelectListView)");
        this.f11481e = (RadioSelectListView) viewFindViewById3;
    }

    public static void U(com.alibaba.global.payment.ui.viewmodel.m0 m0Var, PaymentRadioSelectListViewHolder paymentRadioSelectListViewHolder, View view) {
        dp0.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110859454")) {
            iSurgeon.surgeon$dispatch("-2110859454", new Object[]{m0Var, paymentRadioSelectListViewHolder, view});
            return;
        }
        kotlin.jvm.internal.i.f(m0Var, "$viewModel");
        RadioSelectList radioSelectListX0 = m0Var.X0();
        if (TextUtils.isEmpty(radioSelectListX0 != null ? radioSelectListX0.helpIconUrl : null) || (hVar = yj.a.f17351e) == null) {
            return;
        }
        Context context = paymentRadioSelectListViewHolder.itemView.getContext();
        kotlin.jvm.internal.i.e(context, "itemView.context");
        RadioSelectList radioSelectListX1 = m0Var.X0();
        rh.g.a(hVar, context, radioSelectListX1 != null ? radioSelectListX1.helpIconUrl : null, null, null, 16);
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        final com.alibaba.global.payment.ui.viewmodel.m0 m0Var = (com.alibaba.global.payment.ui.viewmodel.m0) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1905440723")) {
            iSurgeon.surgeon$dispatch("1905440723", new Object[]{this, m0Var});
            return;
        }
        kotlin.jvm.internal.i.f(m0Var, "viewModel");
        RadioSelectList radioSelectListX0 = m0Var.X0();
        RadioSelectListView radioSelectListView = this.f11481e;
        TextView textView = this.f11479c;
        if (radioSelectListX0 == null) {
            textView.setText((CharSequence) null);
            radioSelectListView.setData(null);
        } else {
            RadioSelectList radioSelectListX1 = m0Var.X0();
            textView.setText(radioSelectListX1 != null ? radioSelectListX1.title : null);
            radioSelectListView.setOnSelectedChangeListener(new i0(m0Var));
            radioSelectListView.setData(m0Var.X0());
        }
        RadioSelectList radioSelectListX2 = m0Var.X0();
        boolean zIsEmpty = TextUtils.isEmpty(radioSelectListX2 != null ? radioSelectListX2.helpIconImage : null);
        ImageView imageView = this.f11480d;
        if (zIsEmpty) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            dp0.f fVar = yj.a.f17348b;
            if (fVar != null) {
                RadioSelectList radioSelectListX3 = m0Var.X0();
                fVar.b(imageView, radioSelectListX3 != null ? radioSelectListX3.helpIconImage : null);
            }
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.viewholder2.h0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentRadioSelectListViewHolder.U(m0Var, this, view);
                }
            });
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "93688962")) {
            iSurgeon2.surgeon$dispatch("93688962", new Object[]{this, textView});
            return;
        }
        if (textView == null) {
            return;
        }
        if (textView.getText() != null && TextUtils.isEmpty(textView.getText().toString())) {
            textView.setVisibility(8);
        } else if (textView.getText() == null) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }
}
