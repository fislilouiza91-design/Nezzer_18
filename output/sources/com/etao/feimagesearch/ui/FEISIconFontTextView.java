package com.etao.feimagesearch.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FEISIconFontTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Typeface f42102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f42103b;

    public FEISIconFontTextView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        if (f42102a == null) {
            try {
                f42102a = Typeface.createFromAsset(getContext().getAssets(), "feis_iconfont.ttf");
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        return f42102a;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (f42102a == null) {
            try {
                f42102a = Typeface.createFromAsset(getContext().getAssets(), "feis_iconfont.ttf");
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        setTypeface(f42102a);
        setIncludeFontPadding(false);
        f42103b++;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        setTypeface(null);
        int i12 = f42103b - 1;
        f42103b = i12;
        if (i12 == 0) {
            f42102a = null;
        }
        super.onDetachedFromWindow();
    }

    public FEISIconFontTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FEISIconFontTextView(Context context) {
        super(context);
    }
}
