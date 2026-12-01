package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.SelectInputFieldData;
import com.alibaba.global.payment.ui.widgets.SelectInputLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentSelectInputViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/q0;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentSelectInputViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.q0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final SelectInputLayout f11525c;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1064505095")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-1064505095", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$selectInput")) {
                return new com.alibaba.global.payment.ui.viewmodel.q0(iDMComponent);
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.q0> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1153855039")) {
                return (PaymentSelectInputViewHolder) iSurgeon.surgeon$dispatch("-1153855039", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentSelectInputViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560428, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public PaymentSelectInputViewHolder(@NotNull View view) {
        super(view, 0);
        this.f11525c = (SelectInputLayout) view.findViewById(2131366291);
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        final com.alibaba.global.payment.ui.viewmodel.q0 q0Var = (com.alibaba.global.payment.ui.viewmodel.q0) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1173966779")) {
            iSurgeon.surgeon$dispatch("-1173966779", new Object[]{this, q0Var});
            return;
        }
        kotlin.jvm.internal.i.f(q0Var, "viewModel");
        SelectInputLayout selectInputLayout = this.f11525c;
        q0Var.Z0(selectInputLayout);
        SelectInputFieldData selectInputFieldDataX0 = q0Var.X0();
        if (selectInputFieldDataX0 != null) {
            if (selectInputLayout != null) {
                selectInputLayout.setSelectInputFieldData(selectInputFieldDataX0);
            }
            if (selectInputLayout != null) {
                selectInputLayout.setListener(new kv1.l<SelectInputFieldData.SelectItem, kotlin.l>() { // from class: com.alibaba.global.payment.ui.viewholder2.PaymentSelectInputViewHolder$onBindData$1$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((SelectInputFieldData.SelectItem) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull SelectInputFieldData.SelectItem selectItem) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1787799466")) {
                            iSurgeon2.surgeon$dispatch("1787799466", new Object[]{this, selectItem});
                        } else {
                            kotlin.jvm.internal.i.f(selectItem, "item");
                            q0Var.Y0(selectItem);
                        }
                    }
                });
            }
        }
    }
}
