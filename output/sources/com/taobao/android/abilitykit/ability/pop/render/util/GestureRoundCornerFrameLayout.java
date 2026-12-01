package com.taobao.android.abilitykit.ability.pop.render.util;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class GestureRoundCornerFrameLayout extends FrameLayout {
    private IGestureHandler mGestureHandler;
    private AKRoundCornerLayoutUtil mRoundCornerLayoutHelper;

    public GestureRoundCornerFrameLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(final Canvas canvas) {
        this.mRoundCornerLayoutHelper.dispatchDraw(canvas, new Runnable() { // from class: com.taobao.android.abilitykit.ability.pop.render.util.GestureRoundCornerFrameLayout.1
            @Override // java.lang.Runnable
            public void run() {
                GestureRoundCornerFrameLayout.super.dispatchDraw(canvas);
            }
        });
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        IGestureHandler iGestureHandler = this.mGestureHandler;
        return iGestureHandler != null ? iGestureHandler.onInterceptTouchEvent(motionEvent, this) : super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        IGestureHandler iGestureHandler = this.mGestureHandler;
        if (iGestureHandler == null) {
            return true;
        }
        iGestureHandler.onTouchEvent(motionEvent, this);
        return true;
    }

    public void setGestureHandler(IGestureHandler iGestureHandler) {
        this.mGestureHandler = iGestureHandler;
    }

    public void setRadius(float f12) {
        setRadius(f12, f12, f12, f12);
    }

    public GestureRoundCornerFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setRadius(float f12, float f13, float f14, float f15) {
        this.mRoundCornerLayoutHelper.setRadius(f12, f13, f14, f15);
    }

    public GestureRoundCornerFrameLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.mRoundCornerLayoutHelper = new AKRoundCornerLayoutUtil(this);
    }
}
