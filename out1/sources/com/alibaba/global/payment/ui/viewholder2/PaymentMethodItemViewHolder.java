package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.PaymentMethodItemData;
import com.alibaba.global.payment.ui.widgets.PaymentMethodItemView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentMethodItemViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/z;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentMethodItemViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.z> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final PaymentMethodItemView f11448c;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-287239897")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-287239897", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$payMethodItem")) {
                return null;
            }
            com.alibaba.global.payment.ui.viewmodel.z zVar = new com.alibaba.global.payment.ui.viewmodel.z(iDMComponent, "native$payMethodItem");
            try {
                obj = Result.constructor-impl((PaymentMethodItemData) JSON.parseObject(iDMComponent.getFields().toString(), PaymentMethodItemData.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            zVar.f11876c = (PaymentMethodItemData) (Result.isFailure-impl(obj) ? null : obj);
            return zVar;
        }
    }

    public static final class b extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.z> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-57088366")) {
                return (PaymentMethodItemViewHolder) iSurgeon.surgeon$dispatch("-57088366", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentMethodItemViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560381, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public PaymentMethodItemViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131365331);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.…payment_method_item_view)");
        this.f11448c = (PaymentMethodItemView) viewFindViewById;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        com.alibaba.global.payment.ui.viewmodel.z zVar = (com.alibaba.global.payment.ui.viewmodel.z) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508440377")) {
            iSurgeon.surgeon$dispatch("1508440377", new Object[]{this, zVar});
            return;
        }
        kotlin.jvm.internal.i.f(zVar, "viewModel");
        PaymentMethodItemData paymentMethodItemDataX0 = zVar.X0();
        if (paymentMethodItemDataX0 != null) {
            this.f11448c.bindData(paymentMethodItemDataX0);
        }
    }
}
