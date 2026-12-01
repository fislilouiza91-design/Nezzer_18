package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.KlarnaLocalData;
import com.alibaba.global.payment.ui.pojo.KlarnaPayFieldData;
import com.alibaba.global.payment.ui.pojo.KlarnaRegexModel;
import com.alibaba.global.payment.ui.widgets.KlarnaView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.types.popup.GlobalPopupData;
import com.aliexpress.android.placeorder.ui.PlaceOrderActivity;
import com.aliexpress.android.placeorder.ui.PlaceOrderFragment;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel;
import com.aliexpress.module.placeorder.engine.data.PODialogData;
import com.aliexpress.w.library.page.home.bean.SelectType;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeBonusFragment;
import com.aliexpress.w.library.page.open.vm.OpenWalletVerifyCodeModel;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentKlarnaViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/y;", "Lcom/alibaba/global/payment/ui/widgets/KlarnaView$a;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentKlarnaViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.y> implements KlarnaView.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final KlarnaView f11436c;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1456097783")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-1456097783", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$termAndCondition")) {
                return new com.alibaba.global.payment.ui.viewmodel.y(iDMComponent);
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.y> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1178043760")) {
                return (PaymentKlarnaViewHolder) iSurgeon.surgeon$dispatch("-1178043760", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentKlarnaViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560373, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public PaymentKlarnaViewHolder(@NotNull View view) {
        super(view, 0);
        this.f11436c = (KlarnaView) view.findViewById(2131364477);
    }

    public static void U(PaymentKlarnaViewHolder paymentKlarnaViewHolder, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877926791")) {
            iSurgeon.surgeon$dispatch("-1877926791", new Object[]{paymentKlarnaViewHolder, bool});
        } else {
            paymentKlarnaViewHolder.f11436c.checkPhoneNumberValidate();
        }
    }

    public static void V(PaymentKlarnaViewHolder paymentKlarnaViewHolder, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-398554340")) {
            iSurgeon.surgeon$dispatch("-398554340", new Object[]{paymentKlarnaViewHolder, bool});
        } else {
            paymentKlarnaViewHolder.f11436c.checkLastNameValidate();
        }
    }

    public static void W(PaymentKlarnaViewHolder paymentKlarnaViewHolder, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863561")) {
            iSurgeon.surgeon$dispatch("-863561", new Object[]{paymentKlarnaViewHolder, bool});
        } else {
            paymentKlarnaViewHolder.f11436c.checkEmailValidate();
        }
    }

    public static void X(PaymentKlarnaViewHolder paymentKlarnaViewHolder, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1337085955")) {
            iSurgeon.surgeon$dispatch("-1337085955", new Object[]{paymentKlarnaViewHolder, bool});
        } else {
            paymentKlarnaViewHolder.f11436c.checkFirstNameValidate();
        }
    }

    public static void Y(PaymentKlarnaViewHolder paymentKlarnaViewHolder, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "539977275")) {
            iSurgeon.surgeon$dispatch("539977275", new Object[]{paymentKlarnaViewHolder, bool});
        } else {
            paymentKlarnaViewHolder.f11436c.checkBirthDayValidate();
        }
    }

    public static void Z(PaymentKlarnaViewHolder paymentKlarnaViewHolder, Triple triple) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "932694342")) {
            iSurgeon.surgeon$dispatch("932694342", new Object[]{paymentKlarnaViewHolder, triple});
            return;
        }
        if ((triple != null ? (KlarnaPayFieldData) triple.getFirst() : null) != null) {
            if ((triple != null ? (KlarnaRegexModel) triple.getThird() : null) != null) {
                paymentKlarnaViewHolder.f11436c.bindData((KlarnaPayFieldData) triple.getFirst(), (KlarnaLocalData) triple.getSecond(), (KlarnaRegexModel) triple.getThird());
            }
        }
    }

    public static void a0(PaymentKlarnaViewHolder paymentKlarnaViewHolder, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-939395176")) {
            iSurgeon.surgeon$dispatch("-939395176", new Object[]{paymentKlarnaViewHolder, bool});
        } else {
            paymentKlarnaViewHolder.f11436c.checkSecurityNumberValidate();
        }
    }

    public static void b0(PaymentKlarnaViewHolder paymentKlarnaViewHolder, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1478508890")) {
            iSurgeon.surgeon$dispatch("1478508890", new Object[]{paymentKlarnaViewHolder, bool});
        } else {
            paymentKlarnaViewHolder.f11436c.checkGenderValidate();
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        final int i10 = 0;
        com.alibaba.global.payment.ui.viewmodel.y yVar = (com.alibaba.global.payment.ui.viewmodel.y) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1597708249")) {
            iSurgeon.surgeon$dispatch("1597708249", new Object[]{this, yVar});
            return;
        }
        kotlin.jvm.internal.i.f(yVar, "viewModel");
        yVar.h1();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-275529300")) {
            iSurgeon2.surgeon$dispatch("-275529300", new Object[]{this, yVar});
        } else {
            androidx.p002lifecycle.x owner = getOwner();
            if (owner != null) {
                yVar.d1().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.r
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        switch (i10) {
                            case 0:
                                PaymentKlarnaViewHolder.Z((PaymentKlarnaViewHolder) this, (Triple) obj);
                                break;
                            case 1:
                                AISkuNPANCBottomBarVHV2.g0((AISkuNPANCBottomBarVHV2) this, (com.alibaba.arch.i) obj);
                                break;
                            default:
                                PlaceOrderActivity.s((PlaceOrderActivity) this, (PlaceOrderViewModel.b) obj);
                                break;
                        }
                    }
                });
                yVar.b1().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.s
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        switch (i10) {
                            case 0:
                                PaymentKlarnaViewHolder.X((PaymentKlarnaViewHolder) this, (Boolean) obj);
                                break;
                            case 1:
                                AISkuNPANCBottomBarVHV2.a0((AISkuNPANCBottomBarVHV2) this, (String) obj);
                                break;
                            case 2:
                                PlaceOrderActivity.D((PlaceOrderActivity) this, (d80.b) obj);
                                break;
                            default:
                                OpenWalletVerifyCodeModel.P0((OpenWalletVerifyCodeModel.loadingState.1.1) this, obj);
                                break;
                        }
                    }
                });
                yVar.e1().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.t
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        switch (i10) {
                            case 0:
                                PaymentKlarnaViewHolder.V((PaymentKlarnaViewHolder) this, (Boolean) obj);
                                break;
                            case 1:
                                PlaceOrderActivity.x((PlaceOrderActivity) this, (d80.k) obj);
                                break;
                            case 2:
                                com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity.q((com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity) this, (String) obj);
                                break;
                            default:
                                OpenWalletVerifyCodeModel.S0((OpenWalletVerifyCodeModel.loadingState.1.2) this, obj);
                                break;
                        }
                    }
                });
                yVar.Z0().f(owner, new u(this, 0));
                yVar.c1().f(owner, new v(this, 0));
                yVar.f1().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.w
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        switch (i10) {
                            case 0:
                                PaymentKlarnaViewHolder.U((PaymentKlarnaViewHolder) this, (Boolean) obj);
                                break;
                            case 1:
                                ANCContainerView.q((ANCContainerView) this, (com.alibaba.arch.h) obj);
                                break;
                            case 2:
                                PlaceOrderActivity.p((PlaceOrderActivity) this, (GlobalPopupData) obj);
                                break;
                            case 3:
                                com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity.z((com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity) this, (PODialogData) obj);
                                break;
                            default:
                                WalletHomeBaseFragment.I2((WalletHomeBaseFragment) this, (com.alibaba.arch.h) obj);
                                break;
                        }
                    }
                });
                yVar.g1().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.x
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        switch (i10) {
                            case 0:
                                PaymentKlarnaViewHolder.a0((PaymentKlarnaViewHolder) this, (Boolean) obj);
                                break;
                            case 1:
                                PlaceOrderActivity.r((PlaceOrderActivity) this, (PageConfig) obj);
                                break;
                            case 2:
                                com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity.r((com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity) this, (com.aliexpress.module.placeorder.engine.data.PageConfig.Popup) obj);
                                break;
                            default:
                                WalletHomeBaseFragment.J2((WalletHomeBaseFragment) this, (List) obj);
                                break;
                        }
                    }
                });
                yVar.a1().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.y
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        switch (i10) {
                            case 0:
                                PaymentKlarnaViewHolder.W((PaymentKlarnaViewHolder) this, (Boolean) obj);
                                break;
                            case 1:
                                ANCContainerView.l((ANCContainerView) this, (Boolean) obj);
                                break;
                            case 2:
                                PlaceOrderFragment.E2((PlaceOrderFragment) this, (List) obj);
                                break;
                            case 3:
                                com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity.w((com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity) this, (Map) obj);
                                break;
                            default:
                                WalletHomeBonusFragment.S2((WalletHomeBonusFragment) this, (SelectType) obj);
                                break;
                        }
                    }
                });
            }
        }
        this.f11436c.setKlarnaViewListener(this);
    }

    @Override // com.alibaba.global.payment.ui.widgets.KlarnaView.a
    public final void b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721032468")) {
            iSurgeon.surgeon$dispatch("-1721032468", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        com.alibaba.global.payment.ui.viewmodel.y yVar = (com.alibaba.global.payment.ui.viewmodel.y) this.f11179b;
        if (yVar != null) {
            yVar.i1(i10);
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.KlarnaView.a
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-94236188")) {
            iSurgeon.surgeon$dispatch("-94236188", new Object[]{this});
            return;
        }
        com.alibaba.global.payment.ui.viewmodel.y yVar = (com.alibaba.global.payment.ui.viewmodel.y) this.f11179b;
        if (yVar != null) {
            yVar.Y0();
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.KlarnaView.a
    public final void g(@NotNull KlarnaLocalData klarnaLocalData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-378335763")) {
            iSurgeon.surgeon$dispatch("-378335763", new Object[]{this, klarnaLocalData});
            return;
        }
        kotlin.jvm.internal.i.f(klarnaLocalData, "klarnaLocalData");
        com.alibaba.global.payment.ui.viewmodel.y yVar = (com.alibaba.global.payment.ui.viewmodel.y) this.f11179b;
        if (yVar != null) {
            yVar.m1(klarnaLocalData);
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.KlarnaView.a
    public final void w(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1751140454")) {
            iSurgeon.surgeon$dispatch("1751140454", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        com.alibaba.global.payment.ui.viewmodel.y yVar = (com.alibaba.global.payment.ui.viewmodel.y) this.f11179b;
        if (yVar != null) {
            yVar.j1(z10);
        }
    }
}
