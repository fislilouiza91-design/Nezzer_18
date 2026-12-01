package com.alibaba.felin.core.refresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PagerOptimizeSwipeRefreshLayout extends SwipeRefreshLayout {
    float downX;
    float downY;

    public PagerOptimizeSwipeRefreshLayout(Context context) {
        this(context, null);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.downX = motionEvent.getX();
            this.downY = motionEvent.getY();
        } else if (motionEvent.getAction() == 2 && Math.abs(motionEvent.getX() - this.downX) - Math.abs(motionEvent.getY() - this.downY) > 0.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public PagerOptimizeSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.downX = 0.0f;
        this.downY = 0.0f;
    }
}
