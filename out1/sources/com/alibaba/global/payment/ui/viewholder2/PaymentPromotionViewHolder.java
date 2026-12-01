package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.Promotion;
import com.alibaba.global.payment.ui.pojo.PromotionItem;
import com.alibaba.global.payment.ui.widgets.PaymentPromotionItemLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentPromotionViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentPromotionViewHolder$d;", "b", "c", "d", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentPromotionViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentPromotionViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentPromotionViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1855#2,2:126\n*S KotlinDebug\n*F\n+ 1 PaymentPromotionViewHolder.kt\ncom/alibaba/global/payment/ui/viewholder2/PaymentPromotionViewHolder\n*L\n62#1:126,2\n*E\n"})
public final class PaymentPromotionViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ImageView f11468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f11469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final LinearLayout f11470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11471f;

    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1448967850")) {
                iSurgeon.surgeon$dispatch("1448967850", new Object[]{this});
                return;
            }
            PaymentPromotionViewHolder paymentPromotionViewHolder = PaymentPromotionViewHolder.this;
            paymentPromotionViewHolder.f11470e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            paymentPromotionViewHolder.f11471f = paymentPromotionViewHolder.f11470e.getWidth();
            paymentPromotionViewHolder.U();
        }
    }

    public static final class b implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1714978073")) {
                return (hk.a) iSurgeon.surgeon$dispatch("1714978073", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$promotion")) {
                return null;
            }
            d dVar = new d(iDMComponent, "native$promotion");
            try {
                obj = Result.constructor-impl((Promotion) JSON.parseObject(iDMComponent.getFields().toString(), Promotion.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            dVar.f11473c = (Promotion) (Result.isFailure-impl(obj) ? null : obj);
            return dVar;
        }
    }

    public static final class c extends PaymentBaseComponent<d> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-6737012")) {
                return (PaymentPromotionViewHolder) iSurgeon.surgeon$dispatch("-6737012", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentPromotionViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560401, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public static final class d extends hk.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public Promotion f11473c;

        @Nullable
        public final Promotion X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-302318733") ? (Promotion) iSurgeon.surgeon$dispatch("-302318733", new Object[]{this}) : this.f11473c;
        }
    }

    public PaymentPromotionViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131365880);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.riv_title_icon)");
        this.f11468c = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131368062);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.tv_title)");
        this.f11469d = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131364796);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.ll_promotion_list)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById3;
        this.f11470e = linearLayout;
        linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        List<PromotionItem> list;
        d dVar = (d) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1851783322")) {
            iSurgeon.surgeon$dispatch("-1851783322", new Object[]{this, dVar});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "viewModel");
        Promotion promotionX0 = dVar.X0();
        TextView textView = this.f11469d;
        ImageView imageView = this.f11468c;
        LinearLayout linearLayout = this.f11470e;
        if (promotionX0 == null) {
            imageView.setVisibility(8);
            textView.setVisibility(8);
            linearLayout.removeAllViews();
            linearLayout.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        textView.setVisibility(0);
        linearLayout.removeAllViews();
        linearLayout.setVisibility(0);
        Promotion promotionX1 = dVar.X0();
        textView.setText(promotionX1 != null ? promotionX1.title : null);
        Promotion promotionX2 = dVar.X0();
        String str = promotionX2 != null ? promotionX2.titleIcon : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-40729546")) {
            iSurgeon2.surgeon$dispatch("-40729546", new Object[]{this, str, imageView});
        } else if (TextUtils.isEmpty(str)) {
            dp0.f fVar = yj.a.f17348b;
            if (fVar != null) {
                fVar.b(imageView, (String) null);
            }
        } else {
            dp0.f fVar2 = yj.a.f17348b;
            if (fVar2 != null) {
                fVar2.b(imageView, str);
            }
        }
        Promotion promotionX3 = dVar.X0();
        if (promotionX3 != null && (list = promotionX3.itemList) != null) {
            for (PromotionItem promotionItem : list) {
                PaymentPromotionItemLayout paymentPromotionItemLayout = new PaymentPromotionItemLayout(this.itemView.getContext());
                paymentPromotionItemLayout.setData(promotionItem);
                paymentPromotionItemLayout.setMyViewWidth(this.f11471f);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                Context context = this.itemView.getContext();
                kotlin.jvm.internal.i.e(context, "itemView.context");
                marginLayoutParams.topMargin = com.alibaba.global.payment.sdk.util.h.a(context, 12.0f);
                linearLayout.addView(paymentPromotionItemLayout, marginLayoutParams);
            }
        }
        U();
    }

    public final void U() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1713409497")) {
            iSurgeon.surgeon$dispatch("1713409497", new Object[]{this});
            return;
        }
        int i10 = this.f11471f;
        if (i10 <= 0) {
            return;
        }
        int i11 = (int) ((i10 * 0.24f) + 0.5f);
        LinearLayout linearLayout = this.f11470e;
        int childCount = linearLayout.getChildCount();
        if (childCount <= 0) {
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = linearLayout.getChildAt(i12);
            PaymentPromotionItemLayout paymentPromotionItemLayout = childAt instanceof PaymentPromotionItemLayout ? (PaymentPromotionItemLayout) childAt : null;
            if (paymentPromotionItemLayout != null) {
                ViewGroup.LayoutParams layoutParams = paymentPromotionItemLayout.getLayoutParams();
                layoutParams.width = this.f11471f;
                layoutParams.height = i11;
                paymentPromotionItemLayout.setLayoutParams(layoutParams);
                paymentPromotionItemLayout.setMyViewWidth(this.f11471f);
            }
        }
    }
}
