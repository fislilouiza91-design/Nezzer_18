package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.global.payment.ui.pojo.PaymentInstallmentFieldData;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/PaymentInstallmentListView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/global/payment/ui/pojo/PaymentInstallmentFieldData;", "paymentInstallmentFieldData", "Lkotlin/l;", "setData", "(Lcom/alibaba/global/payment/ui/pojo/PaymentInstallmentFieldData;)V", "Lkotlin/Function1;", "Lcom/alibaba/global/payment/ui/pojo/PaymentInstallmentFieldData$Installment;", "listener", "setOnSelectListener", "(Lkv1/l;)V", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentInstallmentListView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentInstallmentListView.kt\ncom/alibaba/global/payment/ui/widgets/PaymentInstallmentListView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1864#2,3:95\n1864#2,3:98\n*S KotlinDebug\n*F\n+ 1 PaymentInstallmentListView.kt\ncom/alibaba/global/payment/ui/widgets/PaymentInstallmentListView\n*L\n43#1:95,3\n85#1:98,3\n*E\n"})
public final class PaymentInstallmentListView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final LinearLayout f12143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final View f12144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final TextView f12145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public kv1.l<? super PaymentInstallmentFieldData.Installment, kotlin.l> f12146d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaymentInstallmentListView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(PaymentInstallmentFieldData paymentInstallmentFieldData, PaymentInstallmentFieldData.Installment installment, PaymentInstallmentListView paymentInstallmentListView, View view) {
        kv1.l<? super PaymentInstallmentFieldData.Installment, kotlin.l> lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1231585608")) {
            iSurgeon.surgeon$dispatch("1231585608", new Object[]{paymentInstallmentFieldData, installment, paymentInstallmentListView, view});
            return;
        }
        kotlin.jvm.internal.i.f(paymentInstallmentListView, "this$0");
        if (kotlin.jvm.internal.i.a(paymentInstallmentFieldData.selectedId, installment.planId) || (lVar = paymentInstallmentListView.f12146d) == null) {
            return;
        }
        lVar.invoke(installment);
    }

    public static void b(PaymentInstallmentListView paymentInstallmentListView, PaymentInstallmentFieldData paymentInstallmentFieldData, View view) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1172706335")) {
            iSurgeon.surgeon$dispatch("-1172706335", new Object[]{paymentInstallmentListView, paymentInstallmentFieldData, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-508846765")) {
            iSurgeon2.surgeon$dispatch("-508846765", new Object[]{paymentInstallmentListView, paymentInstallmentFieldData});
            return;
        }
        List<PaymentInstallmentFieldData.Installment> list = paymentInstallmentFieldData.foldInstallments;
        if (list != null) {
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                PaymentInstallmentFieldData.Installment installment = (PaymentInstallmentFieldData.Installment) obj;
                kotlin.jvm.internal.i.e(installment, "item");
                paymentInstallmentListView.c(i10, installment, paymentInstallmentFieldData);
                i10 = i11;
            }
        }
        View view2 = paymentInstallmentListView.f12144b;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public final void c(int i10, final PaymentInstallmentFieldData.Installment installment, final PaymentInstallmentFieldData paymentInstallmentFieldData) {
        String str;
        TextView textView = this.f12145c;
        final int i11 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647393898")) {
            iSurgeon.surgeon$dispatch("1647393898", new Object[]{this, Integer.valueOf(i10), installment, paymentInstallmentFieldData});
            return;
        }
        Context context = getContext();
        kotlin.jvm.internal.i.e(context, "context");
        PaymentInstallmentItemView paymentInstallmentItemView = new PaymentInstallmentItemView(context, null, 0, 6, null);
        paymentInstallmentItemView.setData(installment);
        String str2 = paymentInstallmentFieldData.selectedId;
        if (str2 != null && (!kotlin.text.w.E(str2)) && (str = installment.planId) != null && (!kotlin.text.w.E(str))) {
            paymentInstallmentItemView.setChecked(kotlin.jvm.internal.i.a(paymentInstallmentFieldData.selectedId, installment.planId));
        }
        paymentInstallmentItemView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i11) {
                    case 0:
                        PaymentInstallmentListView.a((PaymentInstallmentFieldData) paymentInstallmentFieldData, (PaymentInstallmentFieldData.Installment) installment, (PaymentInstallmentListView) this, view);
                        break;
                    default:
                        com.aliexpress.android.aesearch.category.module.categorynav.a.a.S((com.aliexpress.android.aesearch.category.module.categorynav.a) paymentInstallmentFieldData, (hx.m) installment, (com.aliexpress.android.aesearch.category.module.categorynav.a.a) this, view);
                        break;
                }
            }
        });
        List<PaymentInstallmentFieldData.Installment> list = paymentInstallmentFieldData.unfoldInstallments;
        if (i10 == (list != null ? list.size() : 0) - 1) {
            String str3 = paymentInstallmentFieldData.simulationDescription;
            if (str3 != null && (!kotlin.text.w.E(str3))) {
                if (textView != null) {
                    textView.setText(paymentInstallmentFieldData.simulationDescription);
                }
                if (textView != null) {
                    textView.setVisibility(0);
                }
            } else if (textView != null) {
                textView.setVisibility(8);
            }
        }
        LinearLayout linearLayout = this.f12143a;
        if (linearLayout != null) {
            linearLayout.addView(paymentInstallmentItemView);
        }
    }

    public final void setData(@NotNull PaymentInstallmentFieldData paymentInstallmentFieldData) {
        View view = this.f12144b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821376745")) {
            iSurgeon.surgeon$dispatch("-821376745", new Object[]{this, paymentInstallmentFieldData});
            return;
        }
        kotlin.jvm.internal.i.f(paymentInstallmentFieldData, "paymentInstallmentFieldData");
        LinearLayout linearLayout = this.f12143a;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        List<PaymentInstallmentFieldData.Installment> list = paymentInstallmentFieldData.unfoldInstallments;
        if (list != null) {
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                PaymentInstallmentFieldData.Installment installment = (PaymentInstallmentFieldData.Installment) obj;
                kotlin.jvm.internal.i.e(installment, "item");
                c(i10, installment, paymentInstallmentFieldData);
                i10 = i11;
            }
        }
        List<PaymentInstallmentFieldData.Installment> list2 = paymentInstallmentFieldData.foldInstallments;
        if (list2 == null || true != (!list2.isEmpty())) {
            if (view == null) {
                return;
            }
            view.setVisibility(8);
        } else {
            if (view != null) {
                view.setOnClickListener(new z0(this, paymentInstallmentFieldData));
            }
            if (view == null) {
                return;
            }
            view.setVisibility(0);
        }
    }

    public final void setOnSelectListener(@NotNull kv1.l<? super PaymentInstallmentFieldData.Installment, kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410637162")) {
            iSurgeon.surgeon$dispatch("-410637162", new Object[]{this, listener});
        } else {
            kotlin.jvm.internal.i.f(listener, "listener");
            this.f12146d = listener;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaymentInstallmentListView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ PaymentInstallmentListView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaymentInstallmentListView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083070169")) {
            iSurgeon.surgeon$dispatch("1083070169", new Object[]{this});
            return;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131560370, (ViewGroup) this, true);
        this.f12143a = (LinearLayout) viewInflate.findViewById(2131365330);
        this.f12144b = viewInflate.findViewById(2131368416);
        this.f12145c = (TextView) viewInflate.findViewById(2131365325);
    }
}
