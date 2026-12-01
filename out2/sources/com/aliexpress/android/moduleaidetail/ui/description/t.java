package com.aliexpress.android.moduleaidetail.ui.description;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ Context b;

    public t(Context context, String str) {
        this.a = str;
        this.b = context;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196277708")) {
            iSurgeon.surgeon$dispatch("196277708", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        String str = this.a;
        if (str == null || str.length() == 0) {
            return;
        }
        Nav.d(this.b).z(str);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NotNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270611819")) {
            iSurgeon.surgeon$dispatch("1270611819", new Object[]{this, textPaint});
        } else {
            kotlin.jvm.internal.i.f(textPaint, "ds");
            textPaint.setUnderlineText(false);
        }
    }
}
