package com.lazada.msg.ui.view.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import com.taobao.message.kit.util.MessageLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SuppressLint({"AppCompatCustomView"})
public class IconFontTextView extends TextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    Typeface customFont;

    public IconFontTextView(Context context) {
        super(context);
        this.customFont = null;
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-293449784") ? (Typeface) iSurgeon.surgeon$dispatch("-293449784", new Object[]{this}) : wp1.a.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300690083")) {
            iSurgeon.surgeon$dispatch("-300690083", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        Typeface typeface = this.customFont;
        if (typeface != null) {
            setTypeface(typeface);
        }
        setIncludeFontPadding(false);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2109912768")) {
            iSurgeon.surgeon$dispatch("-2109912768", new Object[]{this});
            return;
        }
        setTypeface(null);
        wp1.a.b(this);
        super.onDetachedFromWindow();
    }

    public IconFontTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.customFont = null;
        String string = getContext().obtainStyledAttributes(attributeSet, d.H1).getString(0);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            this.customFont = Typeface.createFromAsset(getContext().getResources().getAssets(), string);
        } catch (RuntimeException unused) {
            MessageLog.e("IconFontTextView", string + " not found");
        }
    }

    public IconFontTextView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.customFont = null;
    }
}
