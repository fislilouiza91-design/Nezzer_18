package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.global.payment.ui.pojo.PaymentInstallmentFieldData;
import com.alibaba.global.payment.ui.pojo.RightTip;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/PaymentInstallmentItemView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", CodeInputView.EMPTY_TEXT, "isChecked", "Lkotlin/l;", "setChecked", "(Z)V", "Lcom/alibaba/global/payment/ui/pojo/PaymentInstallmentFieldData$Installment;", "item", "setData", "(Lcom/alibaba/global/payment/ui/pojo/PaymentInstallmentFieldData$Installment;)V", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentInstallmentItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentInstallmentItemView.kt\ncom/alibaba/global/payment/ui/widgets/PaymentInstallmentItemView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1#2:112\n1855#3,2:113\n*S KotlinDebug\n*F\n+ 1 PaymentInstallmentItemView.kt\ncom/alibaba/global/payment/ui/widgets/PaymentInstallmentItemView\n*L\n95#1:113,2\n*E\n"})
public final class PaymentInstallmentItemView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RadioButton f12136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f12137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f12138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f12139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f12140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f12141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RemoteImageView f12142g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaymentInstallmentItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(PaymentInstallmentItemView paymentInstallmentItemView, PaymentInstallmentFieldData.Installment installment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1476605120")) {
            iSurgeon.surgeon$dispatch("-1476605120", new Object[]{paymentInstallmentItemView, installment, view});
            return;
        }
        RightTip rightTip = installment.installmentSummary;
        kotlin.jvm.internal.i.c(rightTip);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-626492570")) {
            iSurgeon2.surgeon$dispatch("-626492570", new Object[]{paymentInstallmentItemView, rightTip});
            return;
        }
        l0.a aVar = l0.f12372l;
        Context context = paymentInstallmentItemView.getContext();
        kotlin.jvm.internal.i.e(context, "context");
        aVar.a(context, rightTip);
    }

    public final void setChecked(boolean isChecked) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "187366757")) {
            iSurgeon.surgeon$dispatch("187366757", new Object[]{this, Boolean.valueOf(isChecked)});
            return;
        }
        RadioButton radioButton = this.f12136a;
        if (radioButton != null) {
            radioButton.setChecked(isChecked);
        } else {
            kotlin.jvm.internal.i.o("rbInstallmentItemSelectedStatus");
            throw null;
        }
    }

    public final void setData(@NotNull PaymentInstallmentFieldData.Installment item) {
        View view = this.f12140e;
        LinearLayout linearLayout = this.f12141f;
        TextView textView = this.f12139d;
        TextView textView2 = this.f12138c;
        RemoteImageView remoteImageView = this.f12142g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-314080073")) {
            iSurgeon.surgeon$dispatch("-314080073", new Object[]{this, item});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        String str = item.plan;
        if (str != null) {
            TextView textView3 = this.f12137b;
            if (textView3 == null) {
                kotlin.jvm.internal.i.o("tvInstallmentPlan");
                throw null;
            }
            textView3.setText(str);
        }
        if (textView2 == null) {
            kotlin.jvm.internal.i.o("tvPlanExplain");
            throw null;
        }
        textView2.setVisibility(8);
        if (!TextUtils.isEmpty(item.planExplain)) {
            if (textView2 == null) {
                kotlin.jvm.internal.i.o("tvPlanExplain");
                throw null;
            }
            textView2.setVisibility(0);
            if (textView2 == null) {
                kotlin.jvm.internal.i.o("tvPlanExplain");
                throw null;
            }
            textView2.setText(item.planExplain);
        }
        if (textView == null) {
            kotlin.jvm.internal.i.o("tvInstallmentDesc");
            throw null;
        }
        textView.setVisibility(8);
        String str2 = item.description;
        if (str2 != null && str2.length() != 0) {
            if (textView == null) {
                kotlin.jvm.internal.i.o("tvInstallmentDesc");
                throw null;
            }
            textView.setVisibility(0);
            if (textView == null) {
                kotlin.jvm.internal.i.o("tvInstallmentDesc");
                throw null;
            }
            textView.setText(Html.fromHtml(item.description));
        }
        RightTip rightTip = item.installmentSummary;
        if (TextUtils.isEmpty(rightTip != null ? rightTip.getIcon() : null)) {
            if (remoteImageView == null) {
                kotlin.jvm.internal.i.o("iv_pmt_item_help_icon");
                throw null;
            }
            remoteImageView.setVisibility(8);
        } else {
            if (remoteImageView == null) {
                kotlin.jvm.internal.i.o("iv_pmt_item_help_icon");
                throw null;
            }
            remoteImageView.setVisibility(0);
            if (remoteImageView == null) {
                kotlin.jvm.internal.i.o("iv_pmt_item_help_icon");
                throw null;
            }
            remoteImageView.setOnClickListener(new y0(this, item));
            dp0.f fVar = yj.a.f17348b;
            if (fVar != null) {
                if (remoteImageView == null) {
                    kotlin.jvm.internal.i.o("iv_pmt_item_help_icon");
                    throw null;
                }
                RightTip rightTip2 = item.installmentSummary;
                kotlin.jvm.internal.i.c(rightTip2);
                fVar.b(remoteImageView, rightTip2.getIcon());
            }
        }
        List<PaymentInstallmentFieldData.RepayPlan> list = item.paymentSummaryItems;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1196432531")) {
            iSurgeon2.surgeon$dispatch("1196432531", new Object[]{this, list});
            return;
        }
        List<PaymentInstallmentFieldData.RepayPlan> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            if (view != null) {
                view.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.i.o("ll_plan_detail_card");
                throw null;
            }
        }
        if (view == null) {
            kotlin.jvm.internal.i.o("ll_plan_detail_card");
            throw null;
        }
        view.setVisibility(0);
        if (linearLayout == null) {
            kotlin.jvm.internal.i.o("ll_plan_detail_container");
            throw null;
        }
        linearLayout.removeAllViews();
        for (PaymentInstallmentFieldData.RepayPlan repayPlan : list) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            if (linearLayout == null) {
                kotlin.jvm.internal.i.o("ll_plan_detail_container");
                throw null;
            }
            View viewInflate = layoutInflaterFrom.inflate(2131559569, (ViewGroup) linearLayout, false);
            ((TextView) viewInflate.findViewById(2131365464)).setText(repayPlan.date);
            ((TextView) viewInflate.findViewById(2131365462)).setText(repayPlan.amount);
            TextView textView4 = (TextView) viewInflate.findViewById(2131365463);
            String str3 = repayPlan.interestFee;
            textView4.setText(str3 != null ? com.aliexpress.htmlspannable.a.a(textView4, str3) : null);
            if (linearLayout == null) {
                kotlin.jvm.internal.i.o("ll_plan_detail_container");
                throw null;
            }
            linearLayout.addView(viewInflate);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaymentInstallmentItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ PaymentInstallmentItemView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaymentInstallmentItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-389746044")) {
            iSurgeon.surgeon$dispatch("-389746044", new Object[]{this});
        } else {
            View viewInflate = LayoutInflater.from(getContext()).inflate(2131560369, (ViewGroup) this, true);
            View viewFindViewById = viewInflate.findViewById(2131363849);
            kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.icon)");
            this.f12136a = (RadioButton) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(2131367493);
            kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.tv_installment_plan)");
            this.f12137b = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(2131367717);
            kotlin.jvm.internal.i.e(viewFindViewById3, "view.findViewById(R.id.tv_plan_explain)");
            this.f12138c = (TextView) viewFindViewById3;
            View viewFindViewById4 = viewInflate.findViewById(2131367492);
            kotlin.jvm.internal.i.e(viewFindViewById4, "view.findViewById(R.id.tv_installment_desc)");
            this.f12139d = (TextView) viewFindViewById4;
            View viewFindViewById5 = viewInflate.findViewById(2131364783);
            kotlin.jvm.internal.i.e(viewFindViewById5, "view.findViewById(R.id.ll_plan_detail_card)");
            this.f12140e = viewFindViewById5;
            View viewFindViewById6 = viewInflate.findViewById(2131364784);
            kotlin.jvm.internal.i.e(viewFindViewById6, "view.findViewById(R.id.ll_plan_detail_container)");
            this.f12141f = (LinearLayout) viewFindViewById6;
            View viewFindViewById7 = viewInflate.findViewById(2131364333);
            kotlin.jvm.internal.i.e(viewFindViewById7, "view.findViewById(R.id.iv_pmt_item_help_icon)");
            this.f12142g = (RemoteImageView) viewFindViewById7;
        }
        setClickable(true);
    }
}
