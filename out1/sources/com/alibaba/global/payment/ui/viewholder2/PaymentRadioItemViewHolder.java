package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.LiveData;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.viewmodel.PaymentRadioItemViewModel;
import com.alibaba.global.payment.ui.widgets.BottomSectionView;
import com.alibaba.global.payment.ui.widgets.RadioItemView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.android.placeorder.ui.PlaceOrderFragment;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;
import com.aliexpress.module.cart.engine.data.RenderData;
import com.aliexpress.module.shippingmethod.v2.components.shipTo.ShipToProvider;
import com.aliexpress.w.library.page.home.bean.SelectType;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeMyCardFragment;
import com.aliexpress.w.library.page.home.fragment2.WalletHomePADFragment;
import com.aliexpress.w.library.page.home.rep.WalletHomeBonusRepository;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentRadioItemViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/PaymentRadioItemViewModel;", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentRadioItemViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentRadioItemViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentRadioItemViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,154:1\n1855#2,2:155\n1#3:157\n*S KotlinDebug\n*F\n+ 1 PaymentRadioItemViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentRadioItemViewHolder\n*L\n146#1:155,2\n*E\n"})
public final class PaymentRadioItemViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<PaymentRadioItemViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ANCAdapterHelper f11474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final LinearLayout f11475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final RadioItemView f11476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final View f11477f;

    public static final class a extends PaymentBaseComponent<PaymentRadioItemViewModel> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final ANCAdapterHelper f11478a;

        public a(@NotNull ANCAdapterHelper aNCAdapterHelper) {
            kotlin.jvm.internal.i.f(aNCAdapterHelper, "adapterHelper");
            this.f11478a = aNCAdapterHelper;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "136180114")) {
                return (PaymentRadioItemViewHolder) iSurgeon.surgeon$dispatch("136180114", new Object[]{this, viewGroup});
            }
            View viewB = c8.a.b(2131560403, viewGroup, viewGroup, "viewGroup", false);
            kotlin.jvm.internal.i.e(viewB, "view");
            return new PaymentRadioItemViewHolder(viewB, this.f11478a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentRadioItemViewHolder(@NotNull View view, @NotNull ANCAdapterHelper aNCAdapterHelper) {
        super(view, 0);
        kotlin.jvm.internal.i.f(aNCAdapterHelper, "viewHolderFactory");
        this.f11474c = aNCAdapterHelper;
        this.f11476e = (RadioItemView) view.findViewById(2131365669);
        this.f11475d = (LinearLayout) view.findViewById(2131364671);
        this.f11477f = view.findViewById(2131365670);
    }

    public static void U(PaymentRadioItemViewModel paymentRadioItemViewModel, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-558736125")) {
            iSurgeon.surgeon$dispatch("-558736125", new Object[]{paymentRadioItemViewModel, bool});
            return;
        }
        kotlin.jvm.internal.i.f(paymentRadioItemViewModel, "$viewModel");
        if (kotlin.jvm.internal.i.a(bool, Boolean.TRUE) || paymentRadioItemViewModel.q1()) {
            paymentRadioItemViewModel.C1();
        } else {
            paymentRadioItemViewModel.p1();
        }
    }

    public static void V(PaymentRadioItemViewHolder paymentRadioItemViewHolder, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-818323870")) {
            iSurgeon.surgeon$dispatch("-818323870", new Object[]{paymentRadioItemViewHolder, bool});
            return;
        }
        boolean zA = kotlin.jvm.internal.i.a(bool, Boolean.FALSE);
        View view = paymentRadioItemViewHolder.f11477f;
        LinearLayout linearLayout = paymentRadioItemViewHolder.f11475d;
        RadioItemView radioItemView = paymentRadioItemViewHolder.f11476e;
        if (zA) {
            PaymentRadioItemViewModel paymentRadioItemViewModel = (PaymentRadioItemViewModel) paymentRadioItemViewHolder.f11179b;
            if (kotlin.jvm.internal.i.a(paymentRadioItemViewModel != null ? paymentRadioItemViewModel.x0() : null, BottomSectionView.GOOGLE_PAY)) {
                if (radioItemView != null) {
                    radioItemView.setVisibility(8);
                }
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                if (view == null) {
                    return;
                }
                view.setVisibility(8);
                return;
            }
        }
        if (radioItemView != null) {
            radioItemView.setVisibility(0);
        }
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        if (view == null) {
            return;
        }
        view.setVisibility(0);
    }

    public static void W(PaymentRadioItemViewHolder paymentRadioItemViewHolder, RadioItem radioItem) {
        RadioItemView radioItemView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714962505")) {
            iSurgeon.surgeon$dispatch("714962505", new Object[]{paymentRadioItemViewHolder, radioItem});
            return;
        }
        LinearLayout linearLayout = paymentRadioItemViewHolder.f11475d;
        if (radioItem == null || !radioItem.getShowEdit()) {
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        } else if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        if (radioItem == null || (radioItemView = paymentRadioItemViewHolder.f11476e) == null) {
            return;
        }
        radioItemView.bindData(radioItem);
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        List<hk.a> listX0;
        LiveData<Boolean> liveDataB1;
        final int i10 = 0;
        final PaymentRadioItemViewModel paymentRadioItemViewModel = (PaymentRadioItemViewModel) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "57543493")) {
            iSurgeon.surgeon$dispatch("57543493", new Object[]{this, paymentRadioItemViewModel});
            return;
        }
        kotlin.jvm.internal.i.f(paymentRadioItemViewModel, "viewModel");
        RadioItemView radioItemView = this.f11476e;
        if (radioItemView != null) {
            radioItemView.setVisibility(0);
        }
        LinearLayout linearLayout = this.f11475d;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        View view = this.f11477f;
        if (view != null) {
            view.setVisibility(0);
        }
        androidx.p002lifecycle.x owner = getOwner();
        if (owner != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-458708549")) {
                iSurgeon2.surgeon$dispatch("-458708549", new Object[]{this, paymentRadioItemViewModel, owner});
            } else {
                paymentRadioItemViewModel.c1();
                paymentRadioItemViewModel.h1().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.e0
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        switch (i10) {
                            case 0:
                                PaymentRadioItemViewHolder.W((PaymentRadioItemViewHolder) this, (RadioItem) obj);
                                break;
                            case 1:
                                ANCCartFragment.I2((ANCCartFragment) this, (com.aliexpress.module.cart.anc.engine.e.b) obj);
                                break;
                            default:
                                WalletHomePADFragment.S2((WalletHomePADFragment) this, (SelectType) obj);
                                break;
                        }
                    }
                });
                paymentRadioItemViewModel.n1().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.f0
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        switch (i10) {
                            case 0:
                                PaymentRadioItemViewHolder.V((PaymentRadioItemViewHolder) this, (Boolean) obj);
                                break;
                            case 1:
                                ANCCartFragment.M2((ANCCartFragment) this, (Integer) obj);
                                break;
                            case 2:
                                WalletHomeBonusRepository.a((WalletHomeBonusRepository.renderBonus.1.1) this, obj);
                                break;
                            default:
                                ShipToProvider.ShipToViewHolder.W((ShipToProvider.ShipToViewHolder) this, (String) obj);
                                break;
                        }
                    }
                });
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1134733147")) {
                iSurgeon3.surgeon$dispatch("1134733147", new Object[]{this, paymentRadioItemViewModel, owner});
            } else {
                Context context = this.itemView.getContext();
                if ((context instanceof FragmentActivity) && (liveDataB1 = paymentRadioItemViewModel.b1((FragmentActivity) context)) != null) {
                    liveDataB1.f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.d0
                        @Override // androidx.p002lifecycle.f0
                        public final void onChanged(Object obj) {
                            switch (i10) {
                                case 0:
                                    PaymentRadioItemViewHolder.U((PaymentRadioItemViewModel) paymentRadioItemViewModel, (Boolean) obj);
                                    break;
                                case 1:
                                    PageViewModel.f((PageViewModel) paymentRadioItemViewModel, (List) obj);
                                    break;
                                case 2:
                                    AISkuNPANCBottomBarVHV2.e0((AISkuNPANCBottomBarVHV2) paymentRadioItemViewModel, (com.aliexpress.android.moduleaisku.ui.component.bottombar.e) obj);
                                    break;
                                case 3:
                                    PlaceOrderFragment.J2((PlaceOrderFragment) paymentRadioItemViewModel, obj);
                                    break;
                                case 4:
                                    ANCCartFragment.T2((ANCCartFragment) paymentRadioItemViewModel, (RenderData.PageConfig) obj);
                                    break;
                                default:
                                    WalletHomeMyCardFragment.U2((WalletHomeMyCardFragment) paymentRadioItemViewModel, (SelectType) obj);
                                    break;
                            }
                        }
                    });
                }
            }
        }
        if (radioItemView != null) {
            radioItemView.setItemClickListener(new g0(paymentRadioItemViewModel, this));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1475920500")) {
            iSurgeon4.surgeon$dispatch("1475920500", new Object[]{this, paymentRadioItemViewModel});
        } else if (linearLayout != null) {
            if (paymentRadioItemViewModel.r1() || !paymentRadioItemViewModel.J() || (listX0 = paymentRadioItemViewModel.X0()) == null || !(!listX0.isEmpty())) {
                linearLayout.setVisibility(8);
            } else {
                linearLayout.setVisibility(0);
                linearLayout.removeAllViews();
                List<hk.a> listX1 = paymentRadioItemViewModel.X0();
                if (listX1 != null) {
                    Iterator<T> it = listX1.iterator();
                    while (it.hasNext()) {
                        this.f11474c.q(linearLayout, (hk.a) it.next());
                    }
                }
            }
        }
        com.alibaba.global.payment.sdk.util.q.f(paymentRadioItemViewModel.f1().getUt(), null, null);
    }
}
