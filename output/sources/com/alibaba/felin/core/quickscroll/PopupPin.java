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
    public final Context f12067a;
    public static final int GREY_LIGHT = Color.parseColor("#f0888888");
    public static final int GREY_DARK = Color.parseColor("#e0585858");

    public PopupPin(Context context) {
        super(context);
        this.f12067a = context;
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
        int iA = d.a(this.f12067a, 4.0f);
        setPadding(iA, iA, iA, iA);
    }

    @Override // com.alibaba.felin.core.quickscroll.b
    public TextView getTextView() {
        return this;
    }

    public void setPopupColor(int i12, int i13, int i14, int i15, float f12) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f12 * getResources().getDisplayMetrics().density);
        gradientDrawable.setStroke((int) (i14 * getResources().getDisplayMetrics().density), i13);
        gradientDrawable.setColor(i12);
        setBackground(gradientDrawable);
        setTextColor(i15);
    }

    public PopupPin(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12067a = context;
        a();
    }
}
