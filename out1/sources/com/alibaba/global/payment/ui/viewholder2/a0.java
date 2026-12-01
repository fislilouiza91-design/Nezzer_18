package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.Html;
import android.widget.TextView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.MessageFormat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a0 extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentKrGpResultFeedbackViewHolder f11567a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(PaymentKrGpResultFeedbackViewHolder paymentKrGpResultFeedbackViewHolder, long j10) {
        super(j10, 1000L);
        this.f11567a = paymentKrGpResultFeedbackViewHolder;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, com.alibaba.global.payment.ui.viewholder2.PaymentKrGpResultFeedbackViewHolder] */
    @Override // android.os.CountDownTimer
    public final void onFinish() {
        CharSequence charSequenceFromHtml;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "691735153")) {
            iSurgeon.surgeon$dispatch("691735153", new Object[]{this});
            return;
        }
        ?? r6 = this.f11567a;
        if (r6.itemView.isAttachedToWindow()) {
            TextView textView = r6.f11441c;
            Context context = sj.f.f15910b;
            if (context == null || (charSequenceFromHtml = Html.fromHtml(MessageFormat.format(r6.f11442d, com.alibaba.global.payment.ui.utils.m.a(context, 0L)))) == null) {
                charSequenceFromHtml = CodeInputView.EMPTY_TEXT;
            }
            textView.setText(charSequenceFromHtml);
        }
        cancel();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, com.alibaba.global.payment.ui.viewholder2.PaymentKrGpResultFeedbackViewHolder] */
    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        CharSequence charSequenceFromHtml;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1107464893")) {
            iSurgeon.surgeon$dispatch("1107464893", new Object[]{this, Long.valueOf(j10)});
            return;
        }
        ?? r6 = this.f11567a;
        if (!r6.itemView.isAttachedToWindow()) {
            cancel();
            return;
        }
        TextView textView = r6.f11441c;
        Context context = sj.f.f15910b;
        if (context == null || (charSequenceFromHtml = Html.fromHtml(MessageFormat.format(r6.f11442d, com.alibaba.global.payment.ui.utils.m.a(context, j10)))) == null) {
            charSequenceFromHtml = CodeInputView.EMPTY_TEXT;
        }
        textView.setText(charSequenceFromHtml);
    }
}
