package com.alibaba.global.payment.ui.viewholder2;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent;
import com.alibaba.global.payment.ui.pojo.FeedbackData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentResultStatusBlockViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentResultStatusBlockViewHolder$b;", "a", "b", "c", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentResultStatusBlockViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ImageView f11520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final TextView f11521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final TextView f11522f;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1552227105")) {
                return (hk.a) iSurgeon.surgeon$dispatch("1552227105", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (!com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$result_status_block")) {
                return null;
            }
            b bVar = new b(iDMComponent, "native$result_status_block");
            try {
                String string = iDMComponent.getFields().toString();
                kotlin.jvm.internal.i.e(string, "component.fields.toString()");
                obj = Result.constructor-impl((FeedbackData) JSON.parseObject(string, FeedbackData.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            bVar.f11523c = (FeedbackData) (Result.isFailure-impl(obj) ? null : obj);
            return bVar;
        }
    }

    public static final class b extends hk.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public FeedbackData f11523c;

        @Nullable
        public final FeedbackData X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-355257149") ? (FeedbackData) iSurgeon.surgeon$dispatch("-355257149", new Object[]{this}) : this.f11523c;
        }
    }

    public static final class c extends PaymentBaseComponent<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2101757703")) {
                return (PaymentResultStatusBlockViewHolder) iSurgeon.surgeon$dispatch("-2101757703", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentResultStatusBlockViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560420, viewGroup, viewGroup, "from(parent.context).inf…atus_area, parent, false)", false));
        }
    }

    public PaymentResultStatusBlockViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131364319);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.iv_payment_result_flag)");
        this.f11520d = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131367695);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.….tv_payment_result_title)");
        this.f11521e = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131367694);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.id.tv_payment_result_desc)");
        this.f11522f = (TextView) viewFindViewById3;
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        dp0.f fVar;
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2106652203")) {
            iSurgeon.surgeon$dispatch("2106652203", new Object[]{this, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "viewModel");
        FeedbackData feedbackDataX0 = bVar.X0();
        if (feedbackDataX0 == null) {
            return;
        }
        if (!TextUtils.isEmpty(feedbackDataX0.gifUrl) && (fVar = yj.a.f17348b) != null) {
            String str = feedbackDataX0.gifUrl;
            kotlin.jvm.internal.i.e(str, "feedbackData.gifUrl");
            fVar.a(this.f11520d, str);
        }
        boolean zIsEmpty = TextUtils.isEmpty(feedbackDataX0.title);
        TextView textView = this.f11521e;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(feedbackDataX0.title);
            textView.setVisibility(0);
            String str2 = feedbackDataX0.content;
            TextView textView2 = this.f11522f;
            com.alibaba.global.payment.ui.utils.e.c(textView2, str2);
            textView2.setVisibility(0);
            if (!this.f11519c) {
                textView.startAnimation(AnimationUtils.loadAnimation(this.itemView.getContext(), 2130772131));
                textView2.startAnimation(AnimationUtils.loadAnimation(this.itemView.getContext(), 2130772131));
            }
        }
        bVar.V0("exposure", null);
        this.f11519c = true;
    }
}
