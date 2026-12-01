package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.alibaba.global.payment.ui.dialog.CommonDialog;
import com.alibaba.global.payment.ui.pojo.PaymentInstallmentFieldData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;
import com.aliexpress.android.order.ui.widget.OrderConfirmDialog;
import com.aliexpress.module.addon.anc.ANCAddOnFragment;
import com.aliexpress.module.global.payment.test.AEFrontPaymentSceneTestFragment;
import com.aliexpress.module.placeorder.biz.ui.AEGProductRemarksEditDialogV2Fragment;
import com.aliexpress.sky.user.ui.passkey.MoreWaysToLoginDialog;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PaymentInstallmentDialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f12124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public PaymentInstallmentEntryView$inflateInstallmentDialog$1$1 f12125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final View f12126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final ScrollView f12127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final TextView f12128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final ImageView f12129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final CommonDialog f12130g;

    public PaymentInstallmentDialog(@NotNull Context context) {
        this.f12124a = context;
        View viewInflate = View.inflate(context, 2131560367, null);
        kotlin.jvm.internal.i.e(viewInflate, "inflate(context, R.layou…installment_dialog, null)");
        this.f12126c = viewInflate;
        CommonDialog commonDialog = new CommonDialog(context, viewInflate, 2131952166);
        this.f12130g = commonDialog;
        commonDialog.e();
        commonDialog.d(CommonDialog.DiyDialogGravity.GRAVITY_BOTTOM);
        this.f12127d = (ScrollView) viewInflate.findViewById(2131365324);
        this.f12128e = (TextView) viewInflate.findViewById(2131365327);
        this.f12129f = (ImageView) viewInflate.findViewById(2131365326);
        com.alibaba.global.payment.ui.edge.a.d(viewInflate);
    }

    public static void a(PaymentInstallmentDialog paymentInstallmentDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1723962284")) {
            iSurgeon.surgeon$dispatch("1723962284", new Object[]{paymentInstallmentDialog, view});
        } else {
            kotlin.jvm.internal.i.f(paymentInstallmentDialog, "this$0");
            paymentInstallmentDialog.b();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1700093668")) {
            iSurgeon.surgeon$dispatch("-1700093668", new Object[]{this});
            return;
        }
        CommonDialog commonDialog = this.f12130g;
        if (commonDialog != null) {
            commonDialog.a();
        }
    }

    public final void c(@NotNull PaymentInstallmentFieldData paymentInstallmentFieldData) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-504046468")) {
            iSurgeon.surgeon$dispatch("-504046468", new Object[]{this, paymentInstallmentFieldData});
            return;
        }
        ImageView imageView = this.f12129f;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.w0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i10) {
                        case 0:
                            PaymentInstallmentDialog.a((PaymentInstallmentDialog) this, view);
                            break;
                        case 1:
                            AISkuSKUBottomBarView.p((AISkuSKUBottomBarView) this, view);
                            break;
                        case 2:
                            OrderConfirmDialog.f((OrderConfirmDialog) this, view);
                            break;
                        case 3:
                            AEFrontPaymentSceneTestFragment.initData.2.b((com.aliexpress.module.global.payment.test.b) this, view);
                            break;
                        case 4:
                            AEGProductRemarksEditDialogV2Fragment.I2((AEGProductRemarksEditDialogV2Fragment) this, view);
                            break;
                        case 5:
                            ANCAddOnFragment.F2((ANCAddOnFragment) this, view);
                            break;
                        default:
                            MoreWaysToLoginDialog.H2((MoreWaysToLoginDialog) this, view);
                            break;
                    }
                }
            });
        }
        ScrollView scrollView = this.f12127d;
        if (scrollView != null) {
            scrollView.removeAllViews();
        }
        PaymentInstallmentListView paymentInstallmentListView = new PaymentInstallmentListView(this.f12124a, null, 0, 6, null);
        paymentInstallmentListView.setOnSelectListener(new kv1.l<PaymentInstallmentFieldData.Installment, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.PaymentInstallmentDialog$setData$paymentInstallmentListView$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PaymentInstallmentFieldData.Installment) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull PaymentInstallmentFieldData.Installment installment) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1736026675")) {
                    iSurgeon2.surgeon$dispatch("-1736026675", new Object[]{this, installment});
                    return;
                }
                kotlin.jvm.internal.i.f(installment, "it");
                PaymentInstallmentEntryView$inflateInstallmentDialog$1$1 paymentInstallmentEntryView$inflateInstallmentDialog$1$1 = this.this$0.f12125b;
                if (paymentInstallmentEntryView$inflateInstallmentDialog$1$1 != null) {
                    paymentInstallmentEntryView$inflateInstallmentDialog$1$1.invoke(installment);
                }
            }
        });
        paymentInstallmentListView.setData(paymentInstallmentFieldData);
        TextView textView = this.f12128e;
        if (textView != null) {
            String str = paymentInstallmentFieldData.installmentListTitle;
            if (str == null) {
                str = CodeInputView.EMPTY_TEXT;
            }
            textView.setText(str);
        }
        if (scrollView != null) {
            scrollView.addView(paymentInstallmentListView);
        }
    }

    public final void d(@NotNull PaymentInstallmentEntryView$inflateInstallmentDialog$1$1 paymentInstallmentEntryView$inflateInstallmentDialog$1$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572985733")) {
            iSurgeon.surgeon$dispatch("-1572985733", new Object[]{this, paymentInstallmentEntryView$inflateInstallmentDialog$1$1});
        } else {
            this.f12125b = paymentInstallmentEntryView$inflateInstallmentDialog$1$1;
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110637433")) {
            iSurgeon.surgeon$dispatch("-1110637433", new Object[]{this});
            return;
        }
        CommonDialog commonDialog = this.f12130g;
        if (commonDialog != null) {
            commonDialog.i();
        }
    }
}
