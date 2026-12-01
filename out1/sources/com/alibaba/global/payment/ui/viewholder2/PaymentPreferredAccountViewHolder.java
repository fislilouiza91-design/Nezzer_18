package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.global.payment.sdk.front.ChosenChannel;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.pojo.PreferredAccountData;
import com.alibaba.global.payment.ui.widgets.IconTextView;
import com.alibaba.global.payment.ui.widgets.j1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.module.myorder.FeedbackQARecFragment;
import com.aliexpress.module.myorder.base.PageDataFragment;
import com.aliexpress.module.myorder.pojo.FeedbackQARecData;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.mobile.fragment.MobileNumberFragment;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentPreferredAccountViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/f0;", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentPreferredAccountViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.f0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final View f11467c;

    public static final class a extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.f0> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "702723269")) {
                return (PaymentPreferredAccountViewHolder) iSurgeon.surgeon$dispatch("702723269", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentPreferredAccountViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560400, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public PaymentPreferredAccountViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131368423);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.view_pmt_sub_container)");
        this.f11467c = viewFindViewById;
    }

    public static void U(View view, RadioItem radioItem, com.alibaba.global.payment.ui.viewmodel.f0 f0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678109173")) {
            iSurgeon.surgeon$dispatch("1678109173", new Object[]{f0Var, radioItem, view});
            return;
        }
        kotlin.jvm.internal.i.f(f0Var, "$viewModel");
        kotlin.jvm.internal.i.f(radioItem, "$item");
        f0Var.Z0(radioItem);
    }

    public static void V(RadioItem radioItem, com.alibaba.global.payment.ui.viewmodel.f0 f0Var, View view, View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1701444277")) {
            iSurgeon.surgeon$dispatch("1701444277", new Object[]{radioItem, f0Var, view, view2});
            return;
        }
        kotlin.jvm.internal.i.f(radioItem, "$item");
        kotlin.jvm.internal.i.f(f0Var, "$viewModel");
        List<ChosenChannel.Information> listInformationsWithCompt = radioItem.informationsWithCompt();
        if (listInformationsWithCompt == null || true != (!listInformationsWithCompt.isEmpty())) {
            return;
        }
        Context context = view.getContext();
        RadioItem radioItem2 = new RadioItem();
        radioItem2.setHelpIconTip(listInformationsWithCompt.get(0).helpIconTip);
        kotlin.l lVar = kotlin.l.a;
        f0Var.Y0(context, radioItem2);
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        com.alibaba.global.payment.ui.viewmodel.f0 f0Var = (com.alibaba.global.payment.ui.viewmodel.f0) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1173443513")) {
            iSurgeon.surgeon$dispatch("1173443513", new Object[]{this, f0Var});
            return;
        }
        kotlin.jvm.internal.i.f(f0Var, "viewModel");
        TextView textView = (TextView) this.itemView.findViewById(2131368062);
        PreferredAccountData preferredAccountDataX0 = f0Var.X0();
        String str = preferredAccountDataX0 != null ? preferredAccountDataX0.title : null;
        if (str == null || str.length() == 0) {
            textView.setVisibility(8);
        } else {
            PreferredAccountData preferredAccountDataX1 = f0Var.X0();
            textView.setText(preferredAccountDataX1 != null ? preferredAccountDataX1.title : null);
            textView.setVisibility(0);
        }
        PreferredAccountData preferredAccountDataX2 = f0Var.X0();
        List<RadioItem> list = preferredAccountDataX2 != null ? preferredAccountDataX2.subRadioItemList : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-642849663")) {
            iSurgeon2.surgeon$dispatch("-642849663", new Object[]{this, f0Var, list});
            return;
        }
        try {
            List<RadioItem> list2 = list;
            View view = this.f11467c;
            if (list2 == null || list2.isEmpty()) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
                View viewFindViewById = this.itemView.findViewById(2131368421);
                View viewFindViewById2 = this.itemView.findViewById(2131368422);
                kotlin.jvm.internal.i.e(viewFindViewById, "viewPmtSub1");
                W(viewFindViewById, list.get(0), f0Var);
                if (list.size() >= 2) {
                    kotlin.jvm.internal.i.e(viewFindViewById2, "viewPmtSub2");
                    W(viewFindViewById2, list.get(1), f0Var);
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void W(final View view, final RadioItem radioItem, final com.alibaba.global.payment.ui.viewmodel.f0 f0Var) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1696366019")) {
            iSurgeon.surgeon$dispatch("-1696366019", new Object[]{this, view, f0Var, radioItem});
            return;
        }
        TextView textView = (TextView) view.findViewById(2131368427);
        IconTextView iconTextView = (IconTextView) view.findViewById(2131368426);
        textView.setText(radioItem.getTitle());
        if (radioItem.getDisable()) {
            view.setEnabled(false);
            textView.setTextColor(this.itemView.getContext().getResources().getColor(2131100255));
        } else {
            textView.setTextColor(this.itemView.getContext().getResources().getColor(2131100245));
            view.setEnabled(true);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.viewholder2.b0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (i10) {
                        case 0:
                            PaymentPreferredAccountViewHolder.U(view2, (RadioItem) radioItem, (com.alibaba.global.payment.ui.viewmodel.f0) f0Var);
                            break;
                        case 1:
                            AISkuNPANCBottomBarVHV2.j0((AISkuNPANCBottomBarVHV2) f0Var, (Ref.IntRef) radioItem, view2);
                            break;
                        case 2:
                            MobileNumberFragment.I2((HashMap) f0Var, (MobileNumberFragment) radioItem, view2);
                            break;
                        default:
                            FeedbackQARecFragment feedbackQARecFragment = (FeedbackQARecFragment) f0Var;
                            Nav.d(feedbackQARecFragment.getContext()).z(((FeedbackQARecData.EvaluationBenefitContext) radioItem).jumpUrl);
                            ((PageDataFragment) feedbackQARecFragment).a.findViewById(2131364630).setVisibility(8);
                            pt0.a.b(feedbackQARecFragment);
                            break;
                    }
                }
            });
        }
        String id = radioItem.getId();
        PreferredAccountData preferredAccountDataX0 = f0Var.X0();
        if (kotlin.jvm.internal.i.a(id, preferredAccountDataX0 != null ? preferredAccountDataX0.selectedSubItemId : null)) {
            view.setBackgroundResource(2131232063);
            textView.setTypeface(Typeface.create(textView.getTypeface(), 1));
        } else {
            view.setBackgroundResource(2131232062);
            textView.setTypeface(Typeface.create(textView.getTypeface(), 0));
        }
        if (iconTextView != null) {
            List<IconTextData> listA = j1.a(radioItem);
            if (listA.isEmpty()) {
                iconTextView.setVisibility(8);
            } else {
                iconTextView.setVisibility(0);
                iconTextView.bindData(listA.get(0), new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.viewholder2.c0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        PaymentPreferredAccountViewHolder.V(radioItem, f0Var, view, view2);
                    }
                });
            }
        }
    }
}
