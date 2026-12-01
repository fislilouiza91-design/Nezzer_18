package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/global/payment/ui/viewholder2/PaymentResultFeedbackViewHolder;", "Lcom/alibaba/global/payment/sdk/viewholder/base/PaymentBaseComponent$GBPaymentFloorViewHolder2;", "Lcom/alibaba/global/payment/ui/viewholder2/PaymentResultFeedbackViewHolder$c;", "b", "c", "d", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaymentResultFeedbackViewHolder extends PaymentBaseComponent.GBPaymentFloorViewHolder2<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ImageView f11501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f11502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final TextView f11503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public String f11504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f11505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public o0 f11506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public SoundPool f11507i;

    public static final class a implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1159333044")) {
                iSurgeon.surgeon$dispatch("1159333044", new Object[]{this, view});
            } else {
                kotlin.jvm.internal.i.f(view, "v");
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1846029361")) {
                iSurgeon.surgeon$dispatch("1846029361", new Object[]{this, view});
                return;
            }
            kotlin.jvm.internal.i.f(view, "v");
            PaymentResultFeedbackViewHolder paymentResultFeedbackViewHolder = PaymentResultFeedbackViewHolder.this;
            o0 o0Var = paymentResultFeedbackViewHolder.f11506h;
            if (o0Var != null) {
                o0Var.cancel();
            }
            paymentResultFeedbackViewHolder.f11506h = null;
        }
    }

    public static final class b implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1728397827")) {
                return (hk.a) iSurgeon.surgeon$dispatch("1728397827", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$feedback")) {
                return new c(iDMComponent);
            }
            return null;
        }
    }

    public static final class c extends hk.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final FeedbackData f11509c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull IDMComponent iDMComponent) {
            Object obj;
            super(iDMComponent, "native$feedback");
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            try {
                String string = iDMComponent.getFields().toString();
                kotlin.jvm.internal.i.e(string, "component.fields.toString()");
                obj = Result.constructor-impl((FeedbackData) JSON.parseObject(string, FeedbackData.class));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            this.f11509c = (FeedbackData) (Result.isFailure-impl(obj) ? null : obj);
        }

        @Nullable
        public final FeedbackData X0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1234640967") ? (FeedbackData) iSurgeon.surgeon$dispatch("-1234640967", new Object[]{this}) : this.f11509c;
        }
    }

    public static final class d extends PaymentBaseComponent<c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ANCHolder create(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1006130260")) {
                return (PaymentResultFeedbackViewHolder) iSurgeon.surgeon$dispatch("1006130260", new Object[]{this, viewGroup});
            }
            kotlin.jvm.internal.i.f(viewGroup, "parent");
            return new PaymentResultFeedbackViewHolder(com.alibaba.aliexpress.android.search.widget.j.a(2131560412, viewGroup, viewGroup, "from(parent.context).inf…back_item, parent, false)", false));
        }
    }

    public PaymentResultFeedbackViewHolder(@NotNull View view) {
        super(view, 0);
        View viewFindViewById = view.findViewById(2131364319);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.iv_payment_result_flag)");
        this.f11501c = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131367695);
        kotlin.jvm.internal.i.e(viewFindViewById2, "itemView.findViewById(R.….tv_payment_result_title)");
        this.f11502d = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131367693);
        kotlin.jvm.internal.i.e(viewFindViewById3, "itemView.findViewById(R.…v_payment_result_content)");
        this.f11503e = (TextView) viewFindViewById3;
        view.addOnAttachStateChangeListener(new a());
    }

    public static void U(SoundPool soundPool, SoundPool soundPool2, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-687226151")) {
            iSurgeon.surgeon$dispatch("-687226151", new Object[]{soundPool, soundPool2, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else if (i11 == 0) {
            soundPool.play(1, 1.0f, 1.0f, 0, 0, 1.0f);
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewholder.base.PaymentBaseComponent.GBPaymentFloorViewHolder2
    /* JADX INFO: renamed from: T */
    public final void U(hk.a aVar) {
        CharSequence charSequenceFromHtml;
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1844522229")) {
            iSurgeon.surgeon$dispatch("-1844522229", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "viewModel");
        FeedbackData feedbackDataX0 = cVar.X0();
        if (feedbackDataX0 == null) {
            return;
        }
        ImageView imageView = this.f11501c;
        imageView.setVisibility(0);
        if (feedbackDataX0.needPlayMusic && kotlin.jvm.internal.i.a(feedbackDataX0.state, "SUCCESS")) {
            final SoundPool soundPoolBuild = this.f11507i;
            if (soundPoolBuild == null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                soundPoolBuild = InstrumentAPI.support(iSurgeon2, "809376286") ? (SoundPool) iSurgeon2.surgeon$dispatch("809376286", new Object[]{this}) : new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(3).build()).build();
                if (soundPoolBuild != null) {
                    dp0.f fVar = yj.a.f17348b;
                    if (fVar != null) {
                        String str = feedbackDataX0.gifUrl;
                        kotlin.jvm.internal.i.e(str, "feedbackData.gifUrl");
                        fVar.a(imageView, str);
                    }
                    soundPoolBuild.load(imageView.getContext(), 2131820552, 1);
                    soundPoolBuild.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: com.alibaba.global.payment.ui.viewholder2.n0
                        @Override // android.media.SoundPool.OnLoadCompleteListener
                        public final void onLoadComplete(SoundPool soundPool, int i10, int i11) {
                            PaymentResultFeedbackViewHolder.U(soundPoolBuild, soundPool, i10, i11);
                        }
                    });
                } else {
                    soundPoolBuild = null;
                }
            }
            this.f11507i = soundPoolBuild;
        } else {
            String str2 = feedbackDataX0.state;
            if (kotlin.jvm.internal.i.a(str2, "SUCCESS")) {
                imageView.setImageResource(2131233705);
            } else if (kotlin.jvm.internal.i.a(str2, "FAIL")) {
                imageView.setImageResource(2131233703);
            } else {
                imageView.setImageResource(2131233704);
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(feedbackDataX0.title);
        TextView textView = this.f11502d;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(feedbackDataX0.title);
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(feedbackDataX0.content);
        TextView textView2 = this.f11503e;
        if (zIsEmpty2) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            String str3 = feedbackDataX0.content;
            kotlin.jvm.internal.i.e(str3, "feedbackData.content");
            if (kotlin.text.w.u(str3, "{0}", false)) {
                String str4 = feedbackDataX0.content;
                kotlin.jvm.internal.i.e(str4, "feedbackData.content");
                String string = this.itemView.getContext().getString(2131890555);
                kotlin.jvm.internal.i.e(string, "itemView.context.getString(R.string.reminderTime)");
                this.f11504f = kotlin.text.t.p(str4, "{0}", string);
                try {
                    String str5 = feedbackDataX0.timeStamp;
                    kotlin.jvm.internal.i.e(str5, "feedbackData.timeStamp");
                    this.f11505g = (Long.parseLong(str5) * ((long) 1000)) - System.currentTimeMillis();
                } catch (NumberFormatException e10) {
                    e10.printStackTrace();
                }
                long j10 = this.f11505g;
                if (j10 > 0) {
                    o0 o0Var = new o0(this, j10);
                    this.f11506h = o0Var;
                    o0Var.start();
                } else {
                    Context context = sj.f.f15910b;
                    if (context == null || (charSequenceFromHtml = Html.fromHtml(MessageFormat.format(this.f11504f, com.alibaba.global.payment.ui.utils.m.a(context, 0L)))) == null) {
                        charSequenceFromHtml = CodeInputView.EMPTY_TEXT;
                    }
                    textView2.setText(charSequenceFromHtml);
                }
            } else {
                textView2.setText(Html.fromHtml(feedbackDataX0.content));
            }
            com.alibaba.global.payment.ui.utils.e.b(textView2);
        }
        cVar.V0("exposure", null);
    }
}
