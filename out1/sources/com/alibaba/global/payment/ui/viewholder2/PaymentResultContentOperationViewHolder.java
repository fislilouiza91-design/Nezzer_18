package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.OperationButtonGroupData;
import com.alibaba.global.payment.ui.widgets.OperationContentLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.global.payment.AEPaymentBaseFragment2;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentResultContentOperationViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentResultContentOperationViewHolder$b;", "a", "b", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentResultContentOperationViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentResultContentOperationViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentResultContentOperationViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1864#2,3:125\n*S KotlinDebug\n*F\n+ 1 PaymentResultContentOperationViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentResultContentOperationViewHolder\n*L\n38#1:125,3\n*E\n"})
public final class PaymentResultContentOperationViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AEPaymentBaseFragment2 f11491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinearLayout f11492d;

    public static final class a extends PaymentBaseComponent<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final AEPaymentBaseFragment2 f11493a;

        public a(@NotNull AEPaymentBaseFragment2 aEPaymentBaseFragment2) {
            this.f11493a = aEPaymentBaseFragment2;
        }

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-678850466")) {
                return (PaymentResultContentOperationViewHolder) iSurgeon.surgeon$dispatch("-678850466", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentResultContentOperationViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560408, viewGroup, viewGroup, "from(parent.context)\n   …on_layout, parent, false)", false), this.f11493a);
        }
    }

    @SourceDebugExtension({"SMAP\nPaymentResultContentOperationViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentResultContentOperationViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentResultContentOperationViewHolder$PaymentResultContentOperationViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n766#2:125\n857#2,2:126\n1855#2,2:128\n*S KotlinDebug\n*F\n+ 1 PaymentResultContentOperationViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentResultContentOperationViewHolder$PaymentResultContentOperationViewModel\n*L\n113#1:125\n113#1:126,2\n115#1:128,2\n*E\n"})
    public static class b extends hk.c implements com.alibaba.global.payment.sdk.viewmodel.p, com.alibaba.global.payment.sdk.viewmodel.q {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final OperationButtonGroupData f11494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final C0250e0<com.alibaba.arch.lifecycle.b<com.alibaba.global.payment.sdk.viewmodel.p.a>> f11495d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final C0250e0<com.alibaba.arch.lifecycle.b<hk.a>> f11496e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull IDMComponent iDMComponent, @NotNull String str) {
            Object obj;
            super(iDMComponent, str);
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            try {
                obj = Result.constructor-impl((OperationButtonGroupData) JSON.parseObject(iDMComponent.getFields().toString(), OperationButtonGroupData.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            this.f11494c = (OperationButtonGroupData) (Result.isFailure-impl(obj) ? null : obj);
            this.f11495d = new C0250e0<>();
            this.f11496e = new C0250e0<>();
        }

        @Override // com.alibaba.global.payment.sdk.viewmodel.q
        public final LiveData T() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2044729317") ? (C0250e0) iSurgeon.surgeon$dispatch("-2044729317", new Object[]{this}) : this.f11496e;
        }

        @Override // hk.c
        public final boolean T0() {
            List<OperationButtonGroupData.ButtonItemData> list;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "675765599")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("675765599", new Object[]{this})).booleanValue();
            }
            OperationButtonGroupData operationButtonGroupData = this.f11494c;
            if (operationButtonGroupData != null && (list = operationButtonGroupData.buttons) != null) {
                ArrayList<OperationButtonGroupData.ButtonItemData> arrayList = new ArrayList();
                for (Object obj : list) {
                    if (kotlin.jvm.internal.i.a(((OperationButtonGroupData.ButtonItemData) obj).type, "REPAYMENT_CLOSE")) {
                        arrayList.add(obj);
                    }
                }
                for (OperationButtonGroupData.ButtonItemData buttonItemData : arrayList) {
                    String str = buttonItemData.redirectUrl;
                    kotlin.jvm.internal.i.e(str, "it.redirectUrl");
                    Z0(str, buttonItemData.type, true);
                }
            }
            return super.T0();
        }

        @Nullable
        public final OperationButtonGroupData X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1593698779") ? (OperationButtonGroupData) iSurgeon.surgeon$dispatch("-1593698779", new Object[]{this}) : this.f11494c;
        }

        public final void Y0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1975308803")) {
                iSurgeon.surgeon$dispatch("-1975308803", new Object[]{this});
            } else {
                ISurgeon iSurgeon2 = $surgeonFlag;
                (InstrumentAPI.support(iSurgeon2, "-2044729317") ? (C0250e0) iSurgeon2.surgeon$dispatch("-2044729317", new Object[]{this}) : this.f11496e).j(new com.alibaba.arch.lifecycle.b<>(this));
            }
        }

        public final void Z0(@NotNull String str, @Nullable String str2, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-828506368")) {
                iSurgeon.surgeon$dispatch("-828506368", new Object[]{this, str, str2, Boolean.valueOf(z10)});
                return;
            }
            kotlin.jvm.internal.i.f(str, "url");
            ISurgeon iSurgeon2 = $surgeonFlag;
            C0250e0<com.alibaba.arch.lifecycle.b<com.alibaba.global.payment.sdk.viewmodel.p.a>> c0250e0 = InstrumentAPI.support(iSurgeon2, "141737824") ? (C0250e0) iSurgeon2.surgeon$dispatch("141737824", new Object[]{this}) : this.f11495d;
            if (str2 == null) {
                str2 = "common";
            }
            c0250e0.j(new com.alibaba.arch.lifecycle.b<>(new com.alibaba.global.payment.sdk.viewmodel.p.a(str, str2, z10, null, 8)));
            if (getData().getFields().containsKey("collectRuleList")) {
                V0("click", kotlin.collections.h0.b(new Pair("redirectUrl", str)));
            }
        }

        @Override // com.alibaba.global.payment.sdk.viewmodel.p
        public final LiveData u() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "141737824") ? (C0250e0) iSurgeon.surgeon$dispatch("141737824", new Object[]{this}) : this.f11495d;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentResultContentOperationViewHolder(@NotNull View view, @NotNull AEPaymentBaseFragment2 aEPaymentBaseFragment2) {
        super(view, 0);
        kotlin.jvm.internal.i.f(aEPaymentBaseFragment2, "lifecycleOwner");
        this.f11491c = aEPaymentBaseFragment2;
        View viewFindViewById = view.findViewById(2131364761);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.ll_operation_vertical)");
        this.f11492d = (LinearLayout) viewFindViewById;
    }

    public static void U(OperationButtonGroupData.ButtonItemData buttonItemData, b bVar, OperationButtonGroupData.ButtonItemData buttonItemData2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1561070155")) {
            iSurgeon.surgeon$dispatch("-1561070155", new Object[]{buttonItemData, bVar, buttonItemData2});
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
        List<OperationButtonGroupData.ButtonItemData> list2;
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1119831764")) {
            iSurgeon.surgeon$dispatch("1119831764", new Object[]{this, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "viewModel");
        LinearLayout linearLayout = this.f11492d;
        linearLayout.removeAllViews();
        OperationButtonGroupData operationButtonGroupDataX0 = bVar.X0();
        boolean z10 = (operationButtonGroupDataX0 == null || (list2 = operationButtonGroupDataX0.buttons) == null || 1 != list2.size()) ? false : true;
        OperationButtonGroupData operationButtonGroupDataX1 = bVar.X0();
        if (operationButtonGroupDataX1 == null || (list = operationButtonGroupDataX1.buttons) == null) {
            return;
        }
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            OperationButtonGroupData.ButtonItemData buttonItemData = (OperationButtonGroupData.ButtonItemData) obj;
            if (i10 != 0) {
                View view = new View(linearLayout.getContext());
                Context context = linearLayout.getContext();
                kotlin.jvm.internal.i.e(context, "mLlOperation.context");
                linearLayout.addView(view, new LinearLayout.LayoutParams(1, com.alibaba.global.payment.sdk.util.h.a(context, 16.0f)));
            }
            OperationContentLayout operationContentLayout = new OperationContentLayout(linearLayout.getContext());
            operationContentLayout.setData(buttonItemData, this.f11491c);
            operationContentLayout.setOnItemClickListener(new l0(buttonItemData, bVar));
            linearLayout.addView(operationContentLayout, new LinearLayout.LayoutParams(z10 ? -2 : -1, -2));
            com.alibaba.global.payment.sdk.util.p.h("paymentresultpage_btn_exp", kotlin.collections.i0.k(new Pair[]{new Pair("type", buttonItemData.type)}), "operation");
            i10 = i11;
        }
    }
}
