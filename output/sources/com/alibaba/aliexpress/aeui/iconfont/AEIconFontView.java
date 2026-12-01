package com.alibaba.aliexpress.aeui.iconfont;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.res.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AEIconFontView extends AppCompatTextView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Typeface f8710b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8711a;

    public AEIconFontView(Context context) {
        super(context);
        this.f8711a = 0;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (f8710b == null) {
            try {
                f8710b = a.c(2131296256, getContext());
            } catch (Exception unused) {
            }
        }
        Typeface typeface = f8710b;
        if (typeface != null) {
            setTypeface(typeface);
            setGravity(17);
        }
        this.f8711a++;
        setIncludeFontPadding(false);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int i12 = this.f8711a - 1;
        this.f8711a = i12;
        if (i12 == 0) {
            f8710b = null;
        }
        super.onDetachedFromWindow();
    }

    public AEIconFontView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8711a = 0;
    }

    public AEIconFontView(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f8711a = 0;
    }
}
