package com.alibaba.felin.core.step.vertical;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ClipOvalFrameLayout extends FrameLayout {
    public ClipOvalFrameLayout(Context context) {
        super(context);
        new Path();
        setClipToOutline(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
    }

    public ClipOvalFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new Path();
        setClipToOutline(true);
    }

    public ClipOvalFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        new Path();
        setClipToOutline(true);
    }
}
