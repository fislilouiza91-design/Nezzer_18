package com.lazada.msg.ui.view.viewwraper;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import wp1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IconFontTextView extends TextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public IconFontTextView(Context context) {
        super(context);
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1689809847") ? (Typeface) iSurgeon.surgeon$dispatch("1689809847", new Object[]{this}) : a.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1123275214")) {
            iSurgeon.surgeon$dispatch("1123275214", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        setTypeface(a.a(this));
        setIncludeFontPadding(false);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "521137521")) {
            iSurgeon.surgeon$dispatch("521137521", new Object[]{this});
            return;
        }
        setTypeface(null);
        a.b(this);
        super.onDetachedFromWindow();
    }

    public IconFontTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public IconFontTextView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }
}
