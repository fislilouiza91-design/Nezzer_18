package com.alibaba.global.payment.ui.viewholder2;

import android.graphics.Color;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.CashierNoticeFieldData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentNoticeViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentNoticeViewHolder$c;", "a", "b", "c", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentNoticeViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final LinearLayout f11458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f11459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final ImageView f11460e;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "11309103")) {
                return (hk.a) iSurgeon.surgeon$dispatch("11309103", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$cashierNotice")) {
                return new c(iDMComponent);
            }
            return null;
        }
    }

    public static final class b extends PaymentBaseComponent<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2009885065")) {
                return (PaymentNoticeViewHolder) iSurgeon.surgeon$dispatch("-2009885065", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentNoticeViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560389, viewGroup, viewGroup, "from(parent.context).inf…iewholder, parent, false)", false));
        }
    }

    public static final class c extends hk.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final CashierNoticeFieldData f11461c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull IDMComponent iDMComponent) {
            Object obj;
            super(iDMComponent, "native$cashierNotice");
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            try {
                obj = Result.constructor-impl((CashierNoticeFieldData) JSON.parseObject(iDMComponent.getFields().toString(), CashierNoticeFieldData.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            this.f11461c = (CashierNoticeFieldData) (Result.isFailure-impl(obj) ? null : obj);
        }

        @Nullable
        public final CashierNoticeFieldData X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1761955737") ? (CashierNoticeFieldData) iSurgeon.surgeon$dispatch("1761955737", new Object[]{this}) : this.f11461c;
        }
    }

    public PaymentNoticeViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131368406);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.…iew_pay_notice_container)");
        this.f11458c = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131367211);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.tv_content)");
        this.f11459d = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131363870);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.icon_notice)");
        this.f11460e = (ImageView) viewFindViewById3;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        String str;
        kotlin.l lVar;
        String str2;
        String str3;
        c cVar = (c) aVar;
        TextView textView = this.f11459d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560549535")) {
            iSurgeon.surgeon$dispatch("-560549535", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "viewModel");
        try {
            CashierNoticeFieldData cashierNoticeFieldDataX0 = cVar.X0();
            if (cashierNoticeFieldDataX0 != null && (str3 = cashierNoticeFieldDataX0.bgColor) != null) {
                this.itemView.setBackgroundColor(Color.parseColor(str3));
            }
            CashierNoticeFieldData cashierNoticeFieldDataX1 = cVar.X0();
            if (cashierNoticeFieldDataX1 == null || (str2 = cashierNoticeFieldDataX1.textColor) == null) {
                lVar = null;
            } else {
                textView.setTextColor(Color.parseColor(str2));
                lVar = kotlin.l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        CashierNoticeFieldData cashierNoticeFieldDataX2 = cVar.X0();
        boolean zIsEmpty = TextUtils.isEmpty(cashierNoticeFieldDataX2 != null ? cashierNoticeFieldDataX2.content : null);
        LinearLayout linearLayout = this.f11458c;
        if (zIsEmpty) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        CashierNoticeFieldData cashierNoticeFieldDataX3 = cVar.X0();
        textView.setText(Html.fromHtml(cashierNoticeFieldDataX3 != null ? cashierNoticeFieldDataX3.content : null));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setVisibility(0);
        CashierNoticeFieldData cashierNoticeFieldDataX4 = cVar.X0();
        ImageView imageView = this.f11460e;
        if (cashierNoticeFieldDataX4 == null || (str = cashierNoticeFieldDataX4.iconUrl) == null || str.length() <= 0) {
            imageView.setVisibility(8);
            return;
        }
        imageView.setVisibility(0);
        dp0.f fVar = yj.a.f17348b;
        if (fVar != null) {
            fVar.b(imageView, cVar.X0().iconUrl);
        }
    }
}
