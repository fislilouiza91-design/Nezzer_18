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
    public static Typeface f6606b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6607a;

    public AEIconFontView(Context context) {
        super(context);
        this.f6607a = 0;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (f6606b == null) {
            try {
                f6606b = a.c(2131296256, getContext());
            } catch (Exception unused) {
            }
        }
        Typeface typeface = f6606b;
        if (typeface != null) {
            setTypeface(typeface);
            setGravity(17);
        }
        this.f6607a++;
        setIncludeFontPadding(false);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int i10 = this.f6607a - 1;
        this.f6607a = i10;
        if (i10 == 0) {
            f6606b = null;
        }
        super.onDetachedFromWindow();
    }

    public AEIconFontView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6607a = 0;
    }

    public AEIconFontView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f6607a = 0;
    }
}
