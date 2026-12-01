package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.front.ChosenChannel;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.pojo.RightTip;
import com.alibaba.global.payment.ui.widgets.IconTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentIconTextViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentIconTextViewHolder$c;", "a", "b", "c", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentIconTextViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IconTextView f11426c;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1727291467")) {
                return (hk.a) iSurgeon.surgeon$dispatch("1727291467", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$iconText")) {
                return new c(iDMComponent);
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-954309779")) {
                return (PaymentIconTextViewHolder) iSurgeon.surgeon$dispatch("-954309779", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentIconTextViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560365, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public static final class c extends hk.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final Object f11427c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull final IDMComponent iDMComponent) {
            super(iDMComponent, "native$iconText");
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            this.f11427c = kotlin.f.a(LazyThreadSafetyMode.NONE, new kv1.a<IconTextData>() { // from class: com.alibaba.global.payment.ui.viewholder2.PaymentIconTextViewHolder$PaymentIconTextViewModel$iconTextData$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final IconTextData m223invoke() {
                    Object obj;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1565476167")) {
                        return (IconTextData) iSurgeon.surgeon$dispatch("-1565476167", new Object[]{this});
                    }
                    try {
                        obj = Result.constructor-impl((IconTextData) JSON.parseObject(iDMComponent.getFields().toString(), IconTextData.class));
                    } catch (Throwable th2) {
                        obj = Result.constructor-impl(kotlin.g.a(th2));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    IconTextData iconTextData = (IconTextData) obj;
                    if (iconTextData == null) {
                        return null;
                    }
                    iconTextData.iconWidth = 15;
                    iconTextData.iconHeight = 15;
                    return iconTextData;
                }
            });
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
        @Nullable
        public final IconTextData X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-893602705") ? (IconTextData) iSurgeon.surgeon$dispatch("-893602705", new Object[]{this}) : (IconTextData) this.f11427c.getValue();
        }
    }

    public PaymentIconTextViewHolder(@NotNull final View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131363879);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.icon_text_view)");
        IconTextView iconTextView = (IconTextView) viewFindViewById;
        this.f11426c = iconTextView;
        iconTextView.setUrlClickHandler(new com.alibaba.global.payment.ui.widgets.c0() { // from class: com.alibaba.global.payment.ui.viewholder2.p
            @Override // com.alibaba.global.payment.ui.widgets.c0
            public final boolean a(String str) {
                return PaymentIconTextViewHolder.U(this.f11629a, view, str);
            }
        });
    }

    public static boolean U(PaymentIconTextViewHolder paymentIconTextViewHolder, View view, String str) {
        IconTextData iconTextDataX0;
        ChosenChannel.DetailData detailData;
        RightTip rightTip;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1867291087")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1867291087", new Object[]{paymentIconTextViewHolder, view, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(paymentIconTextViewHolder, "this$0");
        if (!ChosenChannel.Information.LOAN_DETAILS_URL.equalsIgnoreCase(str)) {
            return false;
        }
        c cVar = (c) paymentIconTextViewHolder.f11179b;
        if (cVar != null && (iconTextDataX0 = cVar.X0()) != null && (detailData = iconTextDataX0.detailData) != null && (rightTip = detailData.installmentSummary) != null) {
            com.alibaba.global.payment.ui.widgets.l0.a aVar = com.alibaba.global.payment.ui.widgets.l0.f12372l;
            Context context = view.getContext();
            kotlin.jvm.internal.i.e(context, "itemView.context");
            aVar.a(context, rightTip);
        }
        return true;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-11326065")) {
            iSurgeon.surgeon$dispatch("-11326065", new Object[]{this, cVar});
        } else {
            kotlin.jvm.internal.i.f(cVar, "viewModel");
            IconTextView.bindData$default(this.f11426c, cVar.X0(), null, 2, null);
        }
    }
}
