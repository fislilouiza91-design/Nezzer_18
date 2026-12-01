package com.aliexpress.legacy.transaction.common;

import android.text.TextPaint;
import android.text.style.UnderlineSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class NoUnderlineSpan extends UnderlineSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290950886")) {
            iSurgeon.surgeon$dispatch("-290950886", new Object[]{this, textPaint});
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
