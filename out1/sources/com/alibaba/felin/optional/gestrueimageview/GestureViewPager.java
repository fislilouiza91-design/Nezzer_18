package com.alibaba.felin.optional.gestrueimageview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GestureViewPager extends ViewPager {
    public boolean allowFling;

    public GestureViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.allowFling = true;
    }

    public boolean isAllowFling() {
        return this.allowFling;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.allowFling) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    public void setAllowFling(boolean z10) {
        this.allowFling = z10;
    }
}
