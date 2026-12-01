package com.alibaba.global.payment.ui.widgets;

import android.app.Dialog;
import android.content.Context;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.impl.page.PageStatusDelegate;
import com.aliexpress.android.moduleaisku.ui.AISkuAddCartToastActivity;
import com.aliexpress.module.cart.anc.biz.ANCCartChoiceBarImpl;
import com.aliexpress.module.cart.cod.dialog.CODPaymentMethodDialog;
import com.aliexpress.module.home.homev3.view.dialog.HomeBenefitSheetActivity;
import com.aliexpress.module.placeorder.biz.ui.HtmlDialogFragment;
import com.aliexpress.sky.user.widgets.ChooseLocationDialogFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u1 extends Dialog {

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f12471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public View f12472b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12473c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public TextView f12474d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ImageView f12475e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public TextView f12476f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Button f12477g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Button f12478h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public i1 f12479i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public u1 f12480j;

        /* JADX INFO: renamed from: com.alibaba.global.payment.ui.widgets.u1$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC0099a implements View.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public ViewOnClickListenerC0099a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1908224491")) {
                    iSurgeon.surgeon$dispatch("1908224491", new Object[]{this, view});
                } else {
                    a.this.f12480j.dismiss();
                }
            }
        }

        public final u1 a() {
            final int i10 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-637295848")) {
                return (u1) iSurgeon.surgeon$dispatch("-637295848", new Object[]{this});
            }
            u1 u1Var = this.f12480j;
            View view = this.f12472b;
            u1Var.setContentView(view);
            this.f12475e.setOnClickListener(new ViewOnClickListenerC0099a());
            this.f12477g.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.t1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (i10) {
                        case 0:
                            u1.a aVar = (u1.a) this;
                            if (aVar.f12479i != null) {
                                RadioItemView.Companion.a(view2);
                            }
                            aVar.f12480j.dismiss();
                            break;
                        case 1:
                            PageStatusDelegate.b((PageStatusDelegate) this, view2);
                            break;
                        case 2:
                            AISkuAddCartToastActivity.q((AISkuAddCartToastActivity) this, view2);
                            break;
                        case 3:
                            ANCCartChoiceBarImpl.c((ANCCartChoiceBarImpl) this, view2);
                            break;
                        case 4:
                            HtmlDialogFragment.I2((HtmlDialogFragment) this, view2);
                            break;
                        case 5:
                            ChooseLocationDialogFragment.E2((ChooseLocationDialogFragment) this, view2);
                            break;
                        case 6:
                            HomeBenefitSheetActivity.n((HomeBenefitSheetActivity) this, view2);
                            break;
                        default:
                            CODPaymentMethodDialog.G2((CODPaymentMethodDialog) this, view2);
                            break;
                    }
                }
            });
            this.f12478h.setOnClickListener(new com.alibaba.global.payment.ui.viewholder2.j(this, 1));
            u1Var.setCancelable(true);
            u1Var.setCanceledOnTouchOutside(true);
            WindowManager.LayoutParams attributes = u1Var.getWindow().getAttributes();
            attributes.height = -2;
            attributes.width = this.f12473c == 17 ? (int) (((double) this.f12471a.getResources().getDisplayMetrics().widthPixels) * 0.8d) : -1;
            attributes.gravity = this.f12473c;
            u1Var.getWindow().setAttributes(attributes);
            u1Var.getWindow().setAttributes(attributes);
            com.alibaba.global.payment.ui.edge.a.d(view);
            return u1Var;
        }

        public final a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2111518270")) {
                return (a) iSurgeon.surgeon$dispatch("2111518270", new Object[]{this, 17});
            }
            this.f12473c = 17;
            return this;
        }

        public final a c(@NonNull String str) {
            TextView textView = this.f12476f;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1589261182")) {
                return (a) iSurgeon.surgeon$dispatch("-1589261182", new Object[]{this, str});
            }
            try {
                textView.setText(Html.fromHtml(str));
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                com.alibaba.global.payment.ui.utils.e.f(textView);
            } catch (Exception unused) {
            }
            return this;
        }

        public final a d(@NonNull String str, i1 i1Var) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1321136527")) {
                return (a) iSurgeon.surgeon$dispatch("1321136527", new Object[]{this, str, i1Var});
            }
            Button button = this.f12477g;
            button.setVisibility(0);
            button.setText(str);
            this.f12479i = i1Var;
            return this;
        }

        public final a e(@NonNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-663630639")) {
                return (a) iSurgeon.surgeon$dispatch("-663630639", new Object[]{this, str});
            }
            this.f12474d.setText(str);
            return this;
        }
    }
}
