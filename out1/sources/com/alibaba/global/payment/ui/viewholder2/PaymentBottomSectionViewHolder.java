package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.BottomSectionModel;
import com.alibaba.global.payment.ui.widgets.BottomSectionView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.impl.page.PullRefreshDelegate;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider;
import com.aliexpress.android.moduleaisku.ui.AISkuBuyTogetherProvider;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentBottomSectionViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/n;", "Lcom/alibaba/global/payment/ui/widgets/BottomSectionView$a;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentBottomSectionViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentBottomSectionViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentBottomSectionViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
public final class PaymentBottomSectionViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.n> implements BottomSectionView.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final BottomSectionView f11388c;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public String f11389a;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2054330937")) {
                return (hk.a) iSurgeon.surgeon$dispatch("2054330937", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$payBottomSection")) {
                return new com.alibaba.global.payment.ui.viewmodel.n(iDMComponent, this.f11389a);
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.n> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2100060213")) {
                return (PaymentBottomSectionViewHolder) iSurgeon.surgeon$dispatch("2100060213", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentBottomSectionViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560332, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public PaymentBottomSectionViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131362375);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.bottom_sction_view)");
        this.f11388c = (BottomSectionView) viewFindViewById;
    }

    public static void U(PaymentBottomSectionViewHolder paymentBottomSectionViewHolder, BottomSectionModel bottomSectionModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765682207")) {
            iSurgeon.surgeon$dispatch("1765682207", new Object[]{paymentBottomSectionViewHolder, bottomSectionModel});
        } else if (bottomSectionModel != null) {
            paymentBottomSectionViewHolder.f11388c.bindData(bottomSectionModel);
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        final int i10 = 0;
        com.alibaba.global.payment.ui.viewmodel.n nVar = (com.alibaba.global.payment.ui.viewmodel.n) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1027349085")) {
            iSurgeon.surgeon$dispatch("1027349085", new Object[]{this, nVar});
            return;
        }
        kotlin.jvm.internal.i.f(nVar, "viewModel");
        nVar.a1();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-804651670")) {
            iSurgeon2.surgeon$dispatch("-804651670", new Object[]{this, nVar});
        } else {
            androidx.p002lifecycle.x owner = getOwner();
            if (owner != null) {
                nVar.Z0().f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.m
                    @Override // androidx.p002lifecycle.f0
                    public final void onChanged(Object obj) {
                        switch (i10) {
                            case 0:
                                PaymentBottomSectionViewHolder.U((PaymentBottomSectionViewHolder) this, (BottomSectionModel) obj);
                                break;
                            case 1:
                                PullRefreshDelegate.b((PullRefreshDelegate.bindViewModel.1.2) this, obj);
                                break;
                            case 2:
                                AISkuBuyTogetherProvider.AISkuANCBuyTogetherVH.T((AISkuBuyTogetherProvider.AISkuANCBuyTogetherVH) this, (i70.a) obj);
                                break;
                            default:
                                BaseSkuProvider.BaseSkuHolder.X((BaseSkuProvider.BaseSkuHolder) this, (List) obj);
                                break;
                        }
                    }
                });
            }
        }
        BottomSectionView bottomSectionView = this.f11388c;
        bottomSectionView.setBottomSectionListener(this);
        bottomSectionView.setReferPageName(nVar.Y0());
    }

    @Override // com.alibaba.global.payment.ui.widgets.BottomSectionView.a
    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1397782429")) {
            iSurgeon.surgeon$dispatch("-1397782429", new Object[]{this});
            return;
        }
        com.alibaba.global.payment.ui.viewmodel.n nVar = (com.alibaba.global.payment.ui.viewmodel.n) this.f11179b;
        if (nVar != null) {
            nVar.b1();
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.BottomSectionView.a
    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1097732245")) {
            iSurgeon.surgeon$dispatch("-1097732245", new Object[]{this});
            return;
        }
        com.alibaba.global.payment.ui.viewmodel.n nVar = (com.alibaba.global.payment.ui.viewmodel.n) this.f11179b;
        if (nVar != null) {
            nVar.c1();
        }
    }
}
