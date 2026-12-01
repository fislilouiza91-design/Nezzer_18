package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.FeedbackData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.text.MessageFormat;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentKrGpResultFeedbackViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentKrGpResultFeedbackViewHolder$c;", "b", "c", "d", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentKrGpResultFeedbackViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f11441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f11442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public a0 f11444f;

    public static final class a implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "889761796")) {
                iSurgeon.surgeon$dispatch("889761796", new Object[]{this, view});
            } else {
                kotlin.jvm.internal.i.f(view, "v");
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "486097793")) {
                iSurgeon.surgeon$dispatch("486097793", new Object[]{this, view});
                return;
            }
            kotlin.jvm.internal.i.f(view, "v");
            PaymentKrGpResultFeedbackViewHolder paymentKrGpResultFeedbackViewHolder = PaymentKrGpResultFeedbackViewHolder.this;
            a0 a0Var = paymentKrGpResultFeedbackViewHolder.f11444f;
            if (a0Var != null) {
                a0Var.cancel();
            }
            paymentKrGpResultFeedbackViewHolder.f11444f = null;
        }
    }

    public static final class b implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1266690983")) {
                return (hk.a) iSurgeon.surgeon$dispatch("1266690983", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$feedback_kr_group")) {
                return null;
            }
            c cVar = new c(iDMComponent, "native$feedback_kr_group");
            try {
                String string = iDMComponent.getFields().toString();
                kotlin.jvm.internal.i.e(string, "component.fields.toString()");
                obj = Result.constructor-impl((FeedbackData) JSON.parseObject(string, FeedbackData.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            cVar.Y0((FeedbackData) (Result.isFailure-impl(obj) ? null : obj));
            return cVar;
        }
    }

    public static final class c extends hk.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public FeedbackData f11446c;

        @Nullable
        public final FeedbackData X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1391034471") ? (FeedbackData) iSurgeon.surgeon$dispatch("-1391034471", new Object[]{this}) : this.f11446c;
        }

        public final void Y0(@Nullable FeedbackData feedbackData) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1492240033")) {
                iSurgeon.surgeon$dispatch("-1492240033", new Object[]{this, feedbackData});
            } else {
                this.f11446c = feedbackData;
            }
        }
    }

    public static final class d extends PaymentBaseComponent<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1584917664")) {
                return (PaymentKrGpResultFeedbackViewHolder) iSurgeon.surgeon$dispatch("-1584917664", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentKrGpResultFeedbackViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560376, viewGroup, viewGroup, "from(parent.context).inf…back_item, parent, false)", false));
        }
    }

    public PaymentKrGpResultFeedbackViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131367693);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.…v_payment_result_content)");
        this.f11441c = (TextView) viewFindViewById;
        view.addOnAttachStateChangeListener(new a());
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        CharSequence charSequenceFromHtml;
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2067179739")) {
            iSurgeon.surgeon$dispatch("2067179739", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "viewModel");
        FeedbackData feedbackDataX0 = cVar.X0();
        if (feedbackDataX0 == null) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(feedbackDataX0.content);
        TextView textView = this.f11441c;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            String str = feedbackDataX0.content;
            kotlin.jvm.internal.i.e(str, "feedbackData.content");
            if (kotlin.text.w.u(str, "{0}", false)) {
                String str2 = feedbackDataX0.content;
                kotlin.jvm.internal.i.e(str2, "feedbackData.content");
                String string = this.itemView.getContext().getString(2131890555);
                kotlin.jvm.internal.i.e(string, "itemView.context.getString(R.string.reminderTime)");
                this.f11442d = kotlin.text.t.p(str2, "{0}", string);
                try {
                    String str3 = feedbackDataX0.timeStamp;
                    kotlin.jvm.internal.i.e(str3, "feedbackData.timeStamp");
                    this.f11443e = (Long.parseLong(str3) * ((long) 1000)) - System.currentTimeMillis();
                } catch (NumberFormatException e10) {
                    e10.printStackTrace();
                }
                long j10 = this.f11443e;
                if (j10 > 0) {
                    a0 a0Var = new a0(this, j10);
                    this.f11444f = a0Var;
                    a0Var.start();
                } else {
                    Context context = sj.f.f15910b;
                    if (context == null || (charSequenceFromHtml = Html.fromHtml(MessageFormat.format(this.f11442d, com.alibaba.global.payment.ui.utils.m.a(context, 0L)))) == null) {
                        charSequenceFromHtml = CodeInputView.EMPTY_TEXT;
                    }
                    textView.setText(charSequenceFromHtml);
                }
            } else {
                textView.setText(Html.fromHtml(feedbackDataX0.content));
            }
            com.alibaba.global.payment.ui.utils.e.b(textView);
        }
        cVar.V0("exposure", null);
    }
}
