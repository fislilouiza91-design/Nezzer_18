package com.aliexpress.android.home.base.lawfulpermission.ru;

import android.os.Bundle;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ RuLawfulBanner a;
    public final /* synthetic */ URLSpan b;

    public a(RuLawfulBanner ruLawfulBanner, URLSpan uRLSpan) {
        this.a = ruLawfulBanner;
        this.b = uRLSpan;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1817133959")) {
            iSurgeon.surgeon$dispatch("1817133959", new Object[]{this, view});
            return;
        }
        i.f(view, "view");
        URLSpan uRLSpan = this.b;
        String url = uRLSpan.getURL();
        RuLawfulBanner ruLawfulBanner = this.a;
        RuLawfulBanner.access$handleUrlClicked(ruLawfulBanner, url);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isSupportZoom", true);
        Nav.d(ruLawfulBanner.getContext()).C(bundle).z(uRLSpan.getURL());
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NotNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068257168")) {
            iSurgeon.surgeon$dispatch("2068257168", new Object[]{this, textPaint});
            return;
        }
        i.f(textPaint, "ds");
        textPaint.setColor(ContextCompat.b(com.aidc.immortal.a.a, 2131100037));
        textPaint.setUnderlineText(false);
    }
}
