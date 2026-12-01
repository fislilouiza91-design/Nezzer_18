package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.OperationButtonGroupData;
import com.alibaba.global.payment.ui.widgets.OperationContentLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.global.payment.result.AEPaymentResultFragment2;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentResultKrGpOperationViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentResultKrGpOperationViewHolder$b;", "a", "b", "c", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentResultKrGpOperationViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentResultKrGpOperationViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentResultKrGpOperationViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1864#2,3:97\n*S KotlinDebug\n*F\n+ 1 PaymentResultKrGpOperationViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentResultKrGpOperationViewHolder\n*L\n33#1:97,3\n*E\n"})
public final class PaymentResultKrGpOperationViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AEPaymentResultFragment2 f11516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinearLayout f11517d;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1954083387")) {
                return (hk.a) iSurgeon.surgeon$dispatch("-1954083387", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$operation_kr_group")) {
                return new b(iDMComponent, "native$operation_kr_group");
            }
            return null;
        }
    }

    public static final class b extends PaymentResultContentOperationViewHolder.b {
    }

    public static final class c extends PaymentBaseComponent<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final AEPaymentResultFragment2 f11518a;

        public c(@NotNull AEPaymentResultFragment2 aEPaymentResultFragment2) {
            this.f11518a = aEPaymentResultFragment2;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2038113473")) {
                return (PaymentResultKrGpOperationViewHolder) iSurgeon.surgeon$dispatch("2038113473", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentResultKrGpOperationViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560408, viewGroup, viewGroup, "from(parent.context)\n   …on_layout, parent, false)", false), this.f11518a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentResultKrGpOperationViewHolder(@NotNull View view, @NotNull AEPaymentResultFragment2 aEPaymentResultFragment2) {
        super(view, 0);
        kotlin.jvm.internal.i.f(aEPaymentResultFragment2, "lifecycleOwner");
        this.f11516c = aEPaymentResultFragment2;
        View viewFindViewById = view.findViewById(2131364761);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.ll_operation_vertical)");
        this.f11517d = (LinearLayout) viewFindViewById;
    }

    public static void U(OperationButtonGroupData.ButtonItemData buttonItemData, b bVar, OperationButtonGroupData.ButtonItemData buttonItemData2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099909744")) {
            iSurgeon.surgeon$dispatch("1099909744", new Object[]{buttonItemData, bVar, buttonItemData2});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "$viewModel");
        com.alibaba.global.payment.sdk.util.p.c("paymentresultpage_btn", kotlin.collections.i0.k(new Pair[]{new Pair("type", buttonItemData.type), new Pair("url", buttonItemData.redirectUrl)}), "operation");
        if (kotlin.jvm.internal.i.a(buttonItemData2.type, "REPAYMENT_REFRESH")) {
            bVar.Y0();
            return;
        }
        String str = buttonItemData2.redirectUrl;
        if (str != null) {
            bVar.Z0(str, buttonItemData2.type, buttonItemData2.needClosePage);
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        List<OperationButtonGroupData.ButtonItemData> list;
        final b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-940298865")) {
            iSurgeon.surgeon$dispatch("-940298865", new Object[]{this, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "viewModel");
        LinearLayout linearLayout = this.f11517d;
        linearLayout.removeAllViews();
        OperationButtonGroupData operationButtonGroupDataX0 = bVar.X0();
        if (operationButtonGroupDataX0 == null || (list = operationButtonGroupDataX0.buttons) == null) {
            return;
        }
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            final OperationButtonGroupData.ButtonItemData buttonItemData = (OperationButtonGroupData.ButtonItemData) obj;
            if (i10 != 0) {
                View view = new View(linearLayout.getContext());
                Context context = linearLayout.getContext();
                kotlin.jvm.internal.i.e(context, "mLlOperation.context");
                linearLayout.addView(view, new LinearLayout.LayoutParams(1, com.alibaba.global.payment.sdk.util.h.a(context, 16.0f)));
            }
            OperationContentLayout operationContentLayout = new OperationContentLayout(linearLayout.getContext());
            operationContentLayout.setData(buttonItemData, this.f11516c);
            operationContentLayout.setOnItemClickListener(new OperationContentLayout.c() { // from class: com.alibaba.global.payment.ui.viewholder2.r0
                @Override // com.alibaba.global.payment.ui.widgets.OperationContentLayout.c
                public final void a(OperationButtonGroupData.ButtonItemData buttonItemData2) {
                    PaymentResultKrGpOperationViewHolder.U(buttonItemData, bVar, buttonItemData2);
                }
            });
            linearLayout.addView(operationContentLayout, new LinearLayout.LayoutParams(-1, -2));
            com.alibaba.global.payment.sdk.util.p.h("paymentresultpage_btn_exp", kotlin.collections.i0.k(new Pair[]{new Pair("type", buttonItemData.type)}), "operation");
            i10 = i11;
        }
    }
}
