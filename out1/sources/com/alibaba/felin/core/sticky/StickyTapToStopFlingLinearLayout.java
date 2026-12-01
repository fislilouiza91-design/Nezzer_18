package com.alibaba.felin.core.sticky;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StickyTapToStopFlingLinearLayout extends LinearLayout {
    public boolean forStopFlip;

    public StickyTapToStopFlingLinearLayout(Context context) {
        super(context);
        this.forStopFlip = false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) != 0 || !this.forStopFlip) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.forStopFlip = false;
        return true;
    }

    public StickyTapToStopFlingLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.forStopFlip = false;
    }

    public StickyTapToStopFlingLinearLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.forStopFlip = false;
    }
}
