package com.alibaba.global.payment.ui.viewholder2;

import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.PayResultDescriptionFieldData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentKrGpResultDescriptionViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentKrGpResultDescriptionViewHolder$b;", "a", "b", "c", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentKrGpResultDescriptionViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f11437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final View f11438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final TextView f11439e;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "408393168")) {
                return (hk.a) iSurgeon.surgeon$dispatch("408393168", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$result_description_kr_group")) {
                return null;
            }
            b bVar = new b(iDMComponent, "native$result_description_kr_group");
            try {
                obj = Result.constructor-impl((PayResultDescriptionFieldData) JSON.parseObject(iDMComponent.getFields().toString(), PayResultDescriptionFieldData.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            bVar.f11440c = (PayResultDescriptionFieldData) (Result.isFailure-impl(obj) ? null : obj);
            return bVar;
        }
    }

    public static final class b extends hk.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public PayResultDescriptionFieldData f11440c;

        @Nullable
        public final PayResultDescriptionFieldData X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1993869266") ? (PayResultDescriptionFieldData) iSurgeon.surgeon$dispatch("1993869266", new Object[]{this}) : this.f11440c;
        }
    }

    public static final class c extends PaymentBaseComponent<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-624427945")) {
                return (PaymentKrGpResultDescriptionViewHolder) iSurgeon.surgeon$dispatch("-624427945", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentKrGpResultDescriptionViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560375, viewGroup, viewGroup, "from(parent.context).inf…scription, parent, false)", false));
        }
    }

    public PaymentKrGpResultDescriptionViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131368062);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.tv_title)");
        this.f11437c = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131368258);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.id.v_splitter)");
        this.f11438d = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131367211);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.tv_content)");
        this.f11439e = (TextView) viewFindViewById3;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        boolean z10;
        View view;
        SpannableStringBuilder spannableStringBuilder;
        boolean z11 = true;
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-797307844")) {
            iSurgeon.surgeon$dispatch("-797307844", new Object[]{this, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "viewModel");
        PayResultDescriptionFieldData payResultDescriptionFieldDataX0 = bVar.X0();
        TextView textView = this.f11437c;
        TextView textView2 = this.f11439e;
        if (payResultDescriptionFieldDataX0 != null) {
            PayResultDescriptionFieldData payResultDescriptionFieldDataX1 = bVar.X0();
            if (TextUtils.isEmpty(payResultDescriptionFieldDataX1 != null ? payResultDescriptionFieldDataX1.content : null)) {
                z10 = false;
            } else {
                PayResultDescriptionFieldData payResultDescriptionFieldDataX2 = bVar.X0();
                String str = payResultDescriptionFieldDataX2 != null ? payResultDescriptionFieldDataX2.content : null;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1028195601")) {
                    spannableStringBuilder = (SpannableStringBuilder) iSurgeon2.surgeon$dispatch("-1028195601", new Object[]{this, str});
                } else if (TextUtils.isEmpty(str)) {
                    if (str == null) {
                        str = CodeInputView.EMPTY_TEXT;
                    }
                    spannableStringBuilder = new SpannableStringBuilder(str);
                } else {
                    Spanned spannedFromHtml = Html.fromHtml(str);
                    if (spannedFromHtml instanceof SpannableStringBuilder) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) spannedFromHtml.getSpans(0, spannedFromHtml.length(), URLSpan.class);
                        if (uRLSpanArr != null) {
                            if (!(uRLSpanArr.length == 0)) {
                                for (URLSpan uRLSpan : uRLSpanArr) {
                                    int spanStart = spannedFromHtml.getSpanStart(uRLSpan);
                                    int spanEnd = spannedFromHtml.getSpanEnd(uRLSpan);
                                    uRLSpan.getURL();
                                    SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) spannedFromHtml;
                                    spannableStringBuilder2.removeSpan(uRLSpan);
                                    spannableStringBuilder2.setSpan(new z(this, uRLSpan), spanStart, spanEnd, 17);
                                }
                            }
                        }
                        spannableStringBuilder = (SpannableStringBuilder) spannedFromHtml;
                    } else {
                        if (str == null) {
                            str = CodeInputView.EMPTY_TEXT;
                        }
                        spannableStringBuilder = new SpannableStringBuilder(str);
                    }
                }
                textView2.setText(spannableStringBuilder);
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
                textView2.setVisibility(0);
                z10 = true;
            }
            PayResultDescriptionFieldData payResultDescriptionFieldDataX3 = bVar.X0();
            if (!TextUtils.isEmpty(payResultDescriptionFieldDataX3 != null ? payResultDescriptionFieldDataX3.title : null)) {
                PayResultDescriptionFieldData payResultDescriptionFieldDataX4 = bVar.X0();
                textView.setText(payResultDescriptionFieldDataX4 != null ? payResultDescriptionFieldDataX4.title : null);
                textView.setVisibility(0);
            }
            view = this.f11438d;
            if (z11 || !z10) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
            if (!z11) {
                textView.setVisibility(8);
            }
            if (z10) {
            }
            textView2.setVisibility(8);
        }
        z10 = false;
        z11 = false;
        view = this.f11438d;
        if (z11) {
            view.setVisibility(8);
        } else {
            view.setVisibility(8);
        }
        if (!z11) {
            textView.setVisibility(8);
        }
        if (z10) {
            textView2.setVisibility(8);
        }
    }
}
