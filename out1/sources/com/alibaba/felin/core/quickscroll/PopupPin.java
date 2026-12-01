package com.alibaba.felin.core.quickscroll;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PopupPin extends TextView implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9958a;
    public static final int GREY_LIGHT = Color.parseColor("#f0888888");
    public static final int GREY_DARK = Color.parseColor("#e0585858");

    public PopupPin(Context context) {
        super(context);
        this.f9958a = context;
        a();
    }

    public final void a() {
        setVisibility(4);
        setTextColor(-1);
        setVisibility(4);
        setGravity(17);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        setLayoutParams(layoutParams);
        setTextSize(1, 32.0f);
        setPopupColor(GREY_LIGHT, GREY_DARK, 1, -1, 1.0f);
        int iA = d.a(this.f9958a, 4.0f);
        setPadding(iA, iA, iA, iA);
    }

    @Override // com.alibaba.felin.core.quickscroll.b
    public TextView getTextView() {
        return this;
    }

    public void setPopupColor(int i10, int i11, int i12, int i13, float f10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f10 * getResources().getDisplayMetrics().density);
        gradientDrawable.setStroke((int) (i12 * getResources().getDisplayMetrics().density), i11);
        gradientDrawable.setColor(i10);
        setBackground(gradientDrawable);
        setTextColor(i13);
    }

    public PopupPin(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9958a = context;
        a();
    }
}
