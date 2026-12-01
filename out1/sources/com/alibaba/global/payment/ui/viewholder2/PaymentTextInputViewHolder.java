package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.module.placeorder.biz.ui.one_click.PlaceOrderOneClickActivity;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentTextInputViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewmodel/r0;", CodeInputView.EMPTY_TEXT, "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentTextInputViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentTextInputViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentTextInputViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
public final class PaymentTextInputViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<com.alibaba.global.payment.ui.viewmodel.r0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextInputWithPrefixSelectLayout f11535c;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-665280295")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-665280295", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$txtInput")) {
                return new com.alibaba.global.payment.ui.viewmodel.r0(iDMComponent);
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<com.alibaba.global.payment.ui.viewmodel.r0> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1001009902")) {
                return (PaymentTextInputViewHolder) iSurgeon.surgeon$dispatch("-1001009902", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentTextInputViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560441, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public PaymentTextInputViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131368161);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.…t_input_component_layout)");
        this.f11535c = (TextInputWithPrefixSelectLayout) viewFindViewById;
        X().setPrefixLayoutBackground(2131232053);
        X().setInputLayoutBackground(2131232053);
    }

    public static void U(com.alibaba.global.payment.ui.viewmodel.r0 r0Var, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1044155402")) {
            iSurgeon.surgeon$dispatch("1044155402", new Object[]{r0Var, str});
            return;
        }
        kotlin.jvm.internal.i.f(r0Var, "$viewModel");
        if (str != null) {
            r0Var.Z0().m(str);
        }
    }

    public static void V(com.alibaba.global.payment.ui.viewmodel.r0 r0Var, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273421836")) {
            iSurgeon.surgeon$dispatch("273421836", new Object[]{r0Var, str});
            return;
        }
        kotlin.jvm.internal.i.f(r0Var, "$viewModel");
        if (str != null) {
            r0Var.Y0().m(str);
        }
    }

    public static void W(com.alibaba.global.payment.ui.viewmodel.r0 r0Var, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419443614")) {
            iSurgeon.surgeon$dispatch("-419443614", new Object[]{r0Var, textView});
        } else {
            kotlin.jvm.internal.i.f(r0Var, "$viewModel");
            r0Var.X0();
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        final int i10 = 0;
        final com.alibaba.global.payment.ui.viewmodel.r0 r0Var = (com.alibaba.global.payment.ui.viewmodel.r0) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1515845085")) {
            iSurgeon.surgeon$dispatch("-1515845085", new Object[]{this, r0Var});
            return;
        }
        kotlin.jvm.internal.i.f(r0Var, "viewModel");
        androidx.p002lifecycle.x owner = getOwner();
        if (owner != null) {
            X().selectPrefixIdLiveData.f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.u0
                @Override // androidx.p002lifecycle.f0
                public final void onChanged(Object obj) {
                    PaymentTextInputViewHolder.U(r0Var, (String) obj);
                }
            });
            X().inputDataLiveData.f(owner, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewholder2.v0
                @Override // androidx.p002lifecycle.f0
                public final void onChanged(Object obj) {
                    switch (i10) {
                        case 0:
                            PaymentTextInputViewHolder.V((com.alibaba.global.payment.ui.viewmodel.r0) r0Var, (String) obj);
                            break;
                        case 1:
                            AISkuPanelViewModel.n1((androidx.p002lifecycle.d0) r0Var, (JSONObject) obj);
                            break;
                        default:
                            PlaceOrderOneClickActivity.o((PlaceOrderOneClickActivity) r0Var, (Integer) obj);
                            break;
                    }
                }
            });
        }
        TextInputFieldData textInputFieldDataB1 = r0Var.b1();
        if (textInputFieldDataB1 != null) {
            X().setTextInputFieldData(textInputFieldDataB1);
        }
        r0Var.c1(this);
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayoutX = X();
        mk.a aVar2 = new mk.a();
        aVar2.a(new w0(r0Var));
        textInputWithPrefixSelectLayoutX.setDoneClickEventListener(aVar2);
    }

    @NotNull
    public final TextInputWithPrefixSelectLayout X() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1827064952") ? (TextInputWithPrefixSelectLayout) iSurgeon.surgeon$dispatch("1827064952", new Object[]{this}) : this.f11535c;
    }
}
