package com.alibaba.felin.core.sticky;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StickyLinearlayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f12234b;

    public StickyLinearlayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i12, int i13) {
        int i14 = this.f12233a;
        if (i14 == -1) {
            return i13;
        }
        if (i13 == i12 - 1) {
            return i14;
        }
        return i13 >= i14 ? i13 + 1 : i13;
    }

    public void setStickView(View view, int i12) {
        if (view != null) {
            this.f12233a = indexOfChild(view);
            this.f12234b = view;
        } else {
            this.f12233a = -1;
            this.f12234b = null;
        }
    }

    public StickyLinearlayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StickyLinearlayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12233a = -1;
        setChildrenDrawingOrderEnabled(true);
    }
}
