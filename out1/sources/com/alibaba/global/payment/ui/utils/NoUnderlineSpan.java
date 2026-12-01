package com.alibaba.global.payment.ui.utils;

import android.text.TextPaint;
import android.text.style.UnderlineSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NoUnderlineSpan extends UnderlineSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1087104276")) {
            iSurgeon.surgeon$dispatch("1087104276", new Object[]{this, textPaint});
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
