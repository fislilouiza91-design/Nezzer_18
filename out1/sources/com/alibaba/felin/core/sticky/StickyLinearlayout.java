package com.alibaba.felin.core.sticky;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class StickyLinearlayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f10125b;

    public StickyLinearlayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f10124a;
        if (i12 == -1) {
            return i11;
        }
        if (i11 == i10 - 1) {
            return i12;
        }
        return i11 >= i12 ? i11 + 1 : i11;
    }

    public void setStickView(View view, int i10) {
        if (view != null) {
            this.f10124a = indexOfChild(view);
            this.f10125b = view;
        } else {
            this.f10124a = -1;
            this.f10125b = null;
        }
    }

    public StickyLinearlayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StickyLinearlayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10124a = -1;
        setChildrenDrawingOrderEnabled(true);
    }
}
