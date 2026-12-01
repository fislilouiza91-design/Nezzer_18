package com.alibaba.felin.core.quickscroll;

import android.R;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ScrollBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9959a;

    public ScrollBar(Context context) {
        super(context);
        this.f9959a = 0;
    }

    public void init(int i10, int i11, int i12) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i10, i11);
        layoutParams.rightMargin = (i12 - i10) / 2;
        layoutParams.addRule(11);
        setLayoutParams(layoutParams);
        this.f9959a = i10;
    }

    public void setHandlebarColor(int i10, int i11, int i12) {
        float f10 = getResources().getDisplayMetrics().density;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f10);
        gradientDrawable.setColor(i10);
        gradientDrawable.setStroke(this.f9959a / 2, 0);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(f10);
        gradientDrawable2.setColor(i11);
        gradientDrawable2.setStroke(this.f9959a / 2, i12);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawable2);
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, gradientDrawable);
        setBackground(stateListDrawable);
    }

    public ScrollBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9959a = 0;
    }
}
