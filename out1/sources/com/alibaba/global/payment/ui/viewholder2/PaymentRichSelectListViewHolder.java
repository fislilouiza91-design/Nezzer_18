package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.RichSelectListFieldData;
import com.alibaba.global.payment.ui.widgets.RichSelectListLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentRichSelectListViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/n0;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentRichSelectListViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.n0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final RichSelectListLayout f11524c;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-167465493")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-167465493", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$richSelectList")) {
                return new com.alibaba.global.payment.ui.viewmodel.n0(iDMComponent);
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.n0> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1794714781")) {
                return (PaymentRichSelectListViewHolder) iSurgeon.surgeon$dispatch("1794714781", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentRichSelectListViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560424, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public PaymentRichSelectListViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131366292);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.…ct_list_component_layout)");
        this.f11524c = (RichSelectListLayout) viewFindViewById;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        final com.alibaba.global.payment.ui.viewmodel.n0 n0Var = (com.alibaba.global.payment.ui.viewmodel.n0) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1446361977")) {
            iSurgeon.surgeon$dispatch("1446361977", new Object[]{this, n0Var});
            return;
        }
        kotlin.jvm.internal.i.f(n0Var, "viewModel");
        RichSelectListLayout richSelectListLayout = this.f11524c;
        n0Var.Z0(richSelectListLayout);
        RichSelectListFieldData richSelectListFieldDataX0 = n0Var.X0();
        if (richSelectListFieldDataX0 != null) {
            richSelectListLayout.setSelectListFieldData(richSelectListFieldDataX0);
            richSelectListLayout.setListener(new kv1.l<RichSelectListFieldData.Item, kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewholder2.PaymentRichSelectListViewHolder$onBindData$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((RichSelectListFieldData.Item) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull RichSelectListFieldData.Item item) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2117385874")) {
                        iSurgeon2.surgeon$dispatch("2117385874", new Object[]{this, item});
                    } else {
                        kotlin.jvm.internal.i.f(item, "item");
                        n0Var.Y0(item);
                    }
                }
            });
        }
    }
}
