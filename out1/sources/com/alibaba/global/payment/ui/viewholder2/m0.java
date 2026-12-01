package com.alibaba.global.payment.ui.viewholder2;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m0 extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentResultDescriptionViewHolder f11622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ URLSpan f11623b;

    public m0(PaymentResultDescriptionViewHolder paymentResultDescriptionViewHolder, URLSpan uRLSpan) {
        this.f11622a = paymentResultDescriptionViewHolder;
        this.f11623b = uRLSpan;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View view) {
        dp0.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1841688300")) {
            iSurgeon.surgeon$dispatch("1841688300", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, "widget");
        ANCHolder aNCHolder = this.f11622a;
        if (aNCHolder.itemView.getContext() != null) {
            URLSpan uRLSpan = this.f11623b;
            if (TextUtils.isEmpty(uRLSpan.getURL()) || (hVar = yj.a.f17351e) == null) {
                return;
            }
            Context context = aNCHolder.itemView.getContext();
            kotlin.jvm.internal.i.e(context, "itemView.context");
            rh.g.a(hVar, context, uRLSpan.getURL(), null, null, 16);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NotNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270798923")) {
            iSurgeon.surgeon$dispatch("1270798923", new Object[]{this, textPaint});
            return;
        }
        kotlin.jvm.internal.i.f(textPaint, "ds");
        super.updateDrawState(textPaint);
        textPaint.setColor(-16776961);
        textPaint.setUnderlineText(false);
    }
}
