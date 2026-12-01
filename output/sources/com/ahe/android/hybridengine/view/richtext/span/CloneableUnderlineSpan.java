package com.ahe.android.hybridengine.view.richtext.span;

import android.text.TextPaint;
import android.text.style.UnderlineSpan;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CloneableUnderlineSpan extends UnderlineSpan implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int UNDERLINE_WIDTH = 4;
    private int mColor;

    public CloneableUnderlineSpan(int i12) {
        this.mColor = i12;
    }

    @NonNull
    public Object clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958840074")) {
            return iSurgeon.surgeon$dispatch("-1958840074", new Object[]{this});
        }
        return null;
    }

    @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NonNull TextPaint textPaint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1837697493")) {
            iSurgeon.surgeon$dispatch("1837697493", new Object[]{this, textPaint});
        } else {
            super.updateDrawState(textPaint);
        }
    }
}
