package com.aliexpress.android.aesearch.recommend.module.tabbar;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends ClickableSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-854069266")) {
            iSurgeon.surgeon$dispatch("-854069266", new Object[]{this, view});
        } else {
            i.f(view, "widget");
            Nav.d(view.getContext()).z("https://www.aliexpress.com/p/search-dsa-description-page/index.html?pha_manifest=search&adc_popup=true&adc_popup_ratio=0.5&type=recommend&disableNav=YES");
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NotNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2093871991")) {
            iSurgeon.surgeon$dispatch("-2093871991", new Object[]{this, textPaint});
        } else {
            i.f(textPaint, "ds");
        }
    }
}
