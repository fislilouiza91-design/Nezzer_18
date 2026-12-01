package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.LiveData;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.viewmodel.PaymentRadioItemViewModel;
import com.alibaba.global.payment.ui.widgets.BottomSectionView;
import com.alibaba.global.payment.ui.widgets.RadioItemView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.OpenWalletActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/RecommendItemViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/PaymentRadioItemViewModel;", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RecommendItemViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<PaymentRadioItemViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final RadioItemView f11563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final androidx.p002lifecycle.x f11564d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendItemViewHolder(@NotNull RadioItemView radioItemView, @NotNull androidx.p002lifecycle.x xVar) {
        super(radioItemView, 0);
        kotlin.jvm.internal.i.f(radioItemView, "radioItemView");
        kotlin.jvm.internal.i.f(xVar, "lifecycleOwner");
        this.f11563c = radioItemView;
        this.f11564d = xVar;
    }

    public static void U(RecommendItemViewHolder recommendItemViewHolder, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "539854818")) {
            iSurgeon.surgeon$dispatch("539854818", new Object[]{recommendItemViewHolder, bool});
            return;
        }
        boolean zA = kotlin.jvm.internal.i.a(bool, Boolean.FALSE);
        RadioItemView radioItemView = recommendItemViewHolder.f11563c;
        if (zA) {
            PaymentRadioItemViewModel paymentRadioItemViewModel = (PaymentRadioItemViewModel) recommendItemViewHolder.f11179b;
            if (kotlin.jvm.internal.i.a(paymentRadioItemViewModel != null ? paymentRadioItemViewModel.x0() : null, BottomSectionView.GOOGLE_PAY)) {
                radioItemView.setVisibility(8);
                return;
            }
        }
        radioItemView.setVisibility(0);
    }

    public static void V(RecommendItemViewHolder recommendItemViewHolder, RadioItem radioItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24061397")) {
            iSurgeon.surgeon$dispatch("-24061397", new Object[]{recommendItemViewHolder, radioItem});
        } else if (radioItem != null) {
            recommendItemViewHolder.f11563c.bindData(radioItem);
        }
    }

    public static void W(PaymentRadioItemViewModel paymentRadioItemViewModel, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265578178")) {
            iSurgeon.surgeon$dispatch("265578178", new Object[]{paymentRadioItemViewModel, bool});
            return;
        }
        kotlin.jvm.internal.i.f(paymentRadioItemViewModel, "$viewModel");
        if (kotlin.jvm.internal.i.a(bool, Boolean.TRUE) || paymentRadioItemViewModel.q1()) {
            paymentRadioItemViewModel.C1();
        } else {
            paymentRadioItemViewModel.p1();
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        LiveData<Boolean> liveDataB1;
        final int i10 = 0;
        PaymentRadioItemViewModel paymentRadioItemViewModel = (PaymentRadioItemViewModel) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1152884890")) {
            iSurgeon.surgeon$dispatch("-1152884890", new Object[]{this, paymentRadioItemViewModel});
            return;
        }
        kotlin.jvm.internal.i.f(paymentRadioItemViewModel, "viewModel");
        RadioItemView radioItemView = this.f11563c;
        radioItemView.setVisibility(0);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1810299334");
        androidx.p002lifecycle.x xVar = this.f11564d;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1810299334", new Object[]{this, paymentRadioItemViewModel, xVar});
        } else {
            paymentRadioItemViewModel.c1();
            paymentRadioItemViewModel.h1().f(xVar, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.g1
                @Override // androidx.p002lifecycle.f0
                public final void onChanged(Object obj) {
                    switch (i10) {
                        case 0:
                            RecommendItemViewHolder.V((RecommendItemViewHolder) this, (RadioItem) obj);
                            break;
                        case 1:
                            com.aliexpress.android.moduleaidetail.ui.event.k.a((com.aliexpress.android.moduleaidetail.ui.event.k) this, (Boolean) obj);
                            break;
                        default:
                            OpenWalletActivity.p((OpenWalletActivity) this, (com.alibaba.arch.i) obj);
                            break;
                    }
                }
            });
            paymentRadioItemViewModel.n1().f(xVar, new com.alibaba.aliexpress.android.search.activate.nav.activate.j(this, 1));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1406466236")) {
            iSurgeon3.surgeon$dispatch("1406466236", new Object[]{this, paymentRadioItemViewModel, xVar});
        } else {
            Context context = this.itemView.getContext();
            if ((context instanceof FragmentActivity) && (liveDataB1 = paymentRadioItemViewModel.b1((FragmentActivity) context)) != null) {
                liveDataB1.f(xVar, new com.alibaba.aliexpress.android.search.activate.nav.activate.k(paymentRadioItemViewModel, 1));
            }
        }
        radioItemView.setItemClickListener(new h1(paymentRadioItemViewModel, this));
        com.alibaba.global.payment.sdk.util.q.f(paymentRadioItemViewModel.f1().getUt(), null, null);
    }
}
