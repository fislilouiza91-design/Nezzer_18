package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SNSLoginView a;
    public final /* synthetic */ String b;

    public b(SNSLoginView sNSLoginView, String str) {
        this.a = sNSLoginView;
        this.b = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1698577958")) {
            iSurgeon.surgeon$dispatch("1698577958", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        q61.g gVarF = com.aliexpress.sky.user.manager.c0.g().f();
        SNSLoginView sNSLoginView = this.a;
        if (gVarF != null) {
            gVarF.i(sNSLoginView.h, "Agreement_Click");
        }
        Context context = sNSLoginView.getContext();
        kotlin.jvm.internal.i.e(context, "context");
        SNSLoginView.access$navTo(sNSLoginView, context, this.b);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NotNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725706415")) {
            iSurgeon.surgeon$dispatch("-725706415", new Object[]{this, textPaint});
            return;
        }
        kotlin.jvm.internal.i.f(textPaint, "ds");
        textPaint.setColor(this.a.getResources().getColor(2131101014));
        textPaint.setUnderlineText(false);
    }
}
