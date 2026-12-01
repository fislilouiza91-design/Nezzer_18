package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.payment.ui.pojo.PaymentInstallmentFieldData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\"R\u001b\u0010&\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\u0018¨\u0006'"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/PaymentInstallmentEntryView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/global/payment/ui/pojo/PaymentInstallmentFieldData;", AHEScrollableLayout.MSG_PROPERTY_data, "Lkotlin/l;", "setData", "(Lcom/alibaba/global/payment/ui/pojo/PaymentInstallmentFieldData;)V", "Lkotlin/Function1;", "Lcom/alibaba/global/payment/ui/pojo/PaymentInstallmentFieldData$Installment;", "listener", "setOnSelectListener", "(Lkv1/l;)V", "Landroid/widget/TextView;", "a", "Lkotlin/e;", "getTvTextInputTitle", "()Landroid/widget/TextView;", "tvTextInputTitle", "Landroid/widget/LinearLayout;", "b", "getViewTextInputContainer", "()Landroid/widget/LinearLayout;", "viewTextInputContainer", "Landroid/view/View;", "c", "getSelectSpinnerContainer", "()Landroid/view/View;", "selectSpinnerContainer", "d", "getSelectSpinnerTitle", "selectSpinnerTitle", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentInstallmentEntryView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final kotlin.e tvTextInputTitle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final kotlin.e viewTextInputContainer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final kotlin.e selectSpinnerContainer;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final kotlin.e selectSpinnerTitle;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public kv1.l<? super PaymentInstallmentFieldData.Installment, kotlin.l> f12135e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaymentInstallmentEntryView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.alibaba.global.payment.ui.widgets.PaymentInstallmentEntryView$inflateInstallmentDialog$1$1] */
    public static void a(final PaymentInstallmentEntryView paymentInstallmentEntryView, PaymentInstallmentFieldData paymentInstallmentFieldData, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619954227")) {
            iSurgeon.surgeon$dispatch("1619954227", new Object[]{paymentInstallmentEntryView, paymentInstallmentFieldData, view});
            return;
        }
        Context context = paymentInstallmentEntryView.getContext();
        kotlin.jvm.internal.i.e(context, "context");
        final PaymentInstallmentDialog paymentInstallmentDialog = new PaymentInstallmentDialog(context);
        paymentInstallmentDialog.d(new kv1.l<PaymentInstallmentFieldData.Installment, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.PaymentInstallmentEntryView$inflateInstallmentDialog$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PaymentInstallmentFieldData.Installment) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull PaymentInstallmentFieldData.Installment installment) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-610164480")) {
                    iSurgeon2.surgeon$dispatch("-610164480", new Object[]{this, installment});
                    return;
                }
                kotlin.jvm.internal.i.f(installment, "it");
                paymentInstallmentDialog.b();
                kv1.l lVar = paymentInstallmentEntryView.f12135e;
                if (lVar != null) {
                    lVar.invoke(installment);
                }
            }
        });
        paymentInstallmentDialog.c(paymentInstallmentFieldData);
        paymentInstallmentDialog.e();
    }

    private final View getSelectSpinnerContainer() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-451272531")) {
            return (View) iSurgeon.surgeon$dispatch("-451272531", new Object[]{this});
        }
        Object value = this.selectSpinnerContainer.getValue();
        kotlin.jvm.internal.i.e(value, "<get-selectSpinnerContainer>(...)");
        return (View) value;
    }

    private final TextView getSelectSpinnerTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681404904")) {
            return (TextView) iSurgeon.surgeon$dispatch("1681404904", new Object[]{this});
        }
        Object value = this.selectSpinnerTitle.getValue();
        kotlin.jvm.internal.i.e(value, "<get-selectSpinnerTitle>(...)");
        return (TextView) value;
    }

    private final TextView getTvTextInputTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1976761126")) {
            return (TextView) iSurgeon.surgeon$dispatch("1976761126", new Object[]{this});
        }
        Object value = this.tvTextInputTitle.getValue();
        kotlin.jvm.internal.i.e(value, "<get-tvTextInputTitle>(...)");
        return (TextView) value;
    }

    private final LinearLayout getViewTextInputContainer() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1038810365")) {
            return (LinearLayout) iSurgeon.surgeon$dispatch("1038810365", new Object[]{this});
        }
        Object value = this.viewTextInputContainer.getValue();
        kotlin.jvm.internal.i.e(value, "<get-viewTextInputContainer>(...)");
        return (LinearLayout) value;
    }

    public final void setData(@NotNull PaymentInstallmentFieldData data) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-631738757")) {
            iSurgeon.surgeon$dispatch("-631738757", new Object[]{this, data});
            return;
        }
        kotlin.jvm.internal.i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        PaymentInstallmentFieldData.SelectInstallment selectInstallment = data.selectInstallment;
        if (selectInstallment == null || (str = selectInstallment.title) == null || str.length() <= 0) {
            getTvTextInputTitle().setVisibility(8);
        } else {
            getTvTextInputTitle().setVisibility(0);
            TextView tvTextInputTitle = getTvTextInputTitle();
            PaymentInstallmentFieldData.SelectInstallment selectInstallment2 = data.selectInstallment;
            kotlin.jvm.internal.i.c(selectInstallment2);
            tvTextInputTitle.setText(selectInstallment2.title);
        }
        List<PaymentInstallmentFieldData.Installment> list = data.unfoldInstallments;
        if (list != null && !list.isEmpty()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1362978711")) {
                iSurgeon2.surgeon$dispatch("1362978711", new Object[]{this, data});
                return;
            }
            getViewTextInputContainer().removeAllViews();
            List<PaymentInstallmentFieldData.Installment> list2 = data.unfoldInstallments;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            Context context = getContext();
            kotlin.jvm.internal.i.e(context, "context");
            PaymentInstallmentListView paymentInstallmentListView = new PaymentInstallmentListView(context, null, 0, 6, null);
            paymentInstallmentListView.setOnSelectListener(new kv1.l<PaymentInstallmentFieldData.Installment, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.PaymentInstallmentEntryView$inflateInstallmentList$paymentInstallmentListView$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((PaymentInstallmentFieldData.Installment) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull PaymentInstallmentFieldData.Installment installment) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1926990342")) {
                        iSurgeon3.surgeon$dispatch("-1926990342", new Object[]{this, installment});
                        return;
                    }
                    kotlin.jvm.internal.i.f(installment, "it");
                    kv1.l lVar = this.this$0.f12135e;
                    if (lVar != null) {
                        lVar.invoke(installment);
                    }
                }
            });
            paymentInstallmentListView.setData(data);
            getViewTextInputContainer().addView(paymentInstallmentListView);
            return;
        }
        data.unfoldInstallments = data.installments;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1178704685")) {
            iSurgeon3.surgeon$dispatch("1178704685", new Object[]{this, data});
            return;
        }
        if (data.selectInstallment == null) {
            getSelectSpinnerContainer().setVisibility(8);
            return;
        }
        TextView selectSpinnerTitle = getSelectSpinnerTitle();
        PaymentInstallmentFieldData.SelectInstallment selectInstallment3 = data.selectInstallment;
        kotlin.jvm.internal.i.c(selectInstallment3);
        String str2 = selectInstallment3.hint;
        if (str2 == null) {
            str2 = CodeInputView.EMPTY_TEXT;
        }
        selectSpinnerTitle.setHint(str2);
        TextView selectSpinnerTitle2 = getSelectSpinnerTitle();
        PaymentInstallmentFieldData.SelectInstallment selectInstallment4 = data.selectInstallment;
        kotlin.jvm.internal.i.c(selectInstallment4);
        selectSpinnerTitle2.setText(selectInstallment4.value);
        getSelectSpinnerContainer().setOnClickListener(new x0(this, data, 0));
    }

    public final void setOnSelectListener(@NotNull kv1.l<? super PaymentInstallmentFieldData.Installment, kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "304704506")) {
            iSurgeon.surgeon$dispatch("304704506", new Object[]{this, listener});
        } else {
            kotlin.jvm.internal.i.f(listener, "listener");
            this.f12135e = listener;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaymentInstallmentEntryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ PaymentInstallmentEntryView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PaymentInstallmentEntryView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        this.tvTextInputTitle = kotlin.f.b(new kv1.a<TextView>() { // from class: com.alibaba.global.payment.ui.widgets.PaymentInstallmentEntryView$tvTextInputTitle$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final TextView m230invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-416098960") ? (TextView) iSurgeon.surgeon$dispatch("-416098960", new Object[]{this}) : (TextView) this.this$0.findViewById(2131368049);
            }
        });
        this.viewTextInputContainer = kotlin.f.b(new kv1.a<LinearLayout>() { // from class: com.alibaba.global.payment.ui.widgets.PaymentInstallmentEntryView$viewTextInputContainer$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final LinearLayout m231invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1190081671") ? (LinearLayout) iSurgeon.surgeon$dispatch("1190081671", new Object[]{this}) : (LinearLayout) this.this$0.findViewById(2131368482);
            }
        });
        this.selectSpinnerContainer = kotlin.f.b(new kv1.a<View>() { // from class: com.alibaba.global.payment.ui.widgets.PaymentInstallmentEntryView$selectSpinnerContainer$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final View m228invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2141435273") ? (View) iSurgeon.surgeon$dispatch("-2141435273", new Object[]{this}) : this.this$0.findViewById(2131366295);
            }
        });
        this.selectSpinnerTitle = kotlin.f.b(new kv1.a<TextView>() { // from class: com.alibaba.global.payment.ui.widgets.PaymentInstallmentEntryView$selectSpinnerTitle$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final TextView m229invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1020407950") ? (TextView) iSurgeon.surgeon$dispatch("-1020407950", new Object[]{this}) : (TextView) this.this$0.findViewById(2131366296);
            }
        });
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1478765557")) {
            iSurgeon.surgeon$dispatch("1478765557", new Object[]{this});
        } else {
            LayoutInflater.from(getContext()).inflate(2131560368, (ViewGroup) this, true);
        }
        setClickable(true);
    }
}
