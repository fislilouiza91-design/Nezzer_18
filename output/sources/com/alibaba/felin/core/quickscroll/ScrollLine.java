package com.alibaba.felin.core.quickscroll;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ScrollLine extends View {
    protected static final int SCROLLBAR_MARGIN = 10;

    public ScrollLine(Context context) {
        super(context);
    }

    public void init(int i12, int i13) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(1, -1);
        layoutParams.addRule(11);
        layoutParams.topMargin = 10;
        layoutParams.rightMargin = (i13 - i12) / 2;
        layoutParams.bottomMargin = 10;
        setLayoutParams(layoutParams);
    }

    public void setColor(int i12) {
        setBackgroundColor(i12);
    }

    public ScrollLine(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
